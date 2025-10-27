package frontend.lexer;

import error.ErrorRecorder;
import error.ErrorType;
import error.Error;
import java.util.ArrayList;

/**
 * 词法分析器
 * 将源代码字符串转化为Token流
 *
 * 设计思想
 * - 使用单一方法getToken()返回单个Token职责清晰
 * - 提供各种is*()判断方法来识别Token类型
 * - 提供各种lexer*()方法来处理不同类型的Token
 * - 采用模块化设计便于扩展新的Token类型
 */
public class Lexer {
    private static final Lexer instance = new Lexer();

    private String source;        // 源程序字符串
    private int curPos;           // 当前字符位置指针
    private int lineNum;          // 当前行号

    /**
     * 私有构造函数确保单例
     */
    private Lexer() {
    }

    /**
     * 获取Lexer单例
     * @return Lexer实例
     */
    public static Lexer getInstance() {
        return instance;
    }

    /**
     * 初始化词法分析器
     * @param sourceCode 源程序字符串
     */
    public void init(String sourceCode) {
        this.source = sourceCode;
        this.curPos = 0;
        this.lineNum = 1;
    }

    /**
     * 执行词法分析
     * 循环调用getToken()获取Token直到EOF
     * @return 包含所有Token的TokenStream
     */
    public TokenStream analyze() {
        if (source == null) {
            throw new RuntimeException("Lexer not initialized");
        }

        source += "\0\0";  // 避免指针越界
        ArrayList<Token> tokens = new ArrayList<>();

        // 循环获取Token直到EOF
        Token token = getToken();
        while (token.getTokenType() != TokenType.EOF) {
            tokens.add(token);
            token = getToken();
        }

        tokens.add(token);  // 添加EOF
        return new TokenStream(tokens);
    }

    /**
     * 获取下一个Token
     * 这是核心方法负责识别一个完整的Token
     * 流程跳过空白 -> 判断Token类型 -> 调用对应的lexer方法处理
     * @return 下一个Token
     */
    private Token getToken() {
        skipBlank();  // 跳过空白字符和换行

        // 根据当前字符判断Token类型分别处理
        if (isEof()) {
            return new Token(TokenType.EOF, "EOF", lineNum);
        } else if (isDigit()) {
            return lexerDigit();  // 处理数字常数
        } else if (isStringConst()) {
            return lexerStringConst();  // 处理字符串常数
        } else if (isIdentifier()) {
            return lexerIdentifier();  // 处理标识符和关键字
        } else if (isAnnotation()) {
            return lexerAnnotation();  // 处理注释
        } else {
            return lexerOp();  // 处理运算符和分界符
        }
    }

    /**
     * 跳过空白字符空格、制表符、换行、回车
     * 同时记录换行以更新行号
     */
    private void skipBlank() {
        while (curPos < source.length() && isBlank()) {
            if (isNewLine()) {
                lineNum++;  // 遇到换行时行号加1
            }
            curPos++;
        }
    }

    /**
     * 判断当前字符是否为空白字符
     * @return true表示是空白字符
     */
    private boolean isBlank() {
        if (curPos >= source.length()) return false;
        char c = source.charAt(curPos);
        return c == ' ' || c == '\t' || c == '\n' || c == '\r';
    }

    /**
     * 判断当前字符是否为换行符
     * @return true表示是换行符
     */
    private boolean isNewLine() {
        if (curPos >= source.length()) return false;
        return source.charAt(curPos) == '\n' || source.charAt(curPos) == '\r';
    }

    /**
     * 判断是否到达文件末尾
     * @return true表示到达EOF
     */
    private boolean isEof() {
        return curPos >= source.length() || source.charAt(curPos) == '\0';
    }

    /**
     * 判断当前字符是否为数字
     * @return true表示是数字
     */
    private boolean isDigit() {
        if (curPos >= source.length()) return false;
        return Character.isDigit(source.charAt(curPos));
    }

    /**
     * 判断当前字符是否为字符串开始符号(")
     * @return true表示是字符串开始
     */
    private boolean isStringConst() {
        if (curPos >= source.length()) return false;
        return source.charAt(curPos) == '"';
    }

    /**
     * 判断当前字符是否为标识符开始符号字母或下划线
     * @return true表示可以开始标识符
     */
    private boolean isIdentifier() {
        if (curPos >= source.length()) return false;
        char c = source.charAt(curPos);
        return Character.isLetter(c) || c == '_';
    }

    /**
     * 判断当前字符是否为注释开始符号(/)
     * @return true表示是注释开始
     */
    private boolean isAnnotation() {
        if (curPos >= source.length()) return false;
        return source.charAt(curPos) == '/';
    }

    /**
     * 处理数字常数
     * 贪婪匹配连续读取数字直到非数字字符
     * @return INTCON类型的Token
     */
    private Token lexerDigit() {
        StringBuilder num = new StringBuilder();
        int startLine = lineNum;

        while (curPos < source.length() && Character.isDigit(source.charAt(curPos))) {
            num.append(source.charAt(curPos));
            curPos++;
        }

        return new Token(TokenType.INTCON, num.toString(), startLine);
    }

    /**
     * 处理字符串常数
     * 流程读取开始的"收集字符串内容读取结束的"
     * @return STRCON类型的Token
     */
    private Token lexerStringConst() {
        StringBuilder str = new StringBuilder();
        int startLine = lineNum;
        str.append('"');  // 包含开始的"
        curPos++;

        // 读取到结束的"为止
        while (curPos < source.length() && source.charAt(curPos) != '"') {
            char c = source.charAt(curPos);
            if (c == '\n') {
                lineNum++;  // 字符串内可能有换行
            }
            str.append(c);
            curPos++;
        }

        if (curPos < source.length()) {
            str.append('"');  // 包含结束的"
            curPos++;
        }

        return new Token(TokenType.STRCON, str.toString(), startLine);
    }

    /**
     * 处理标识符和关键字
     * 流程贪婪匹配字母、数字、下划线然后查关键字表
     * @return IDENFR(标识符)或对应的关键字Token
     */
    private Token lexerIdentifier() {
        StringBuilder identifier = new StringBuilder();
        int startLine = lineNum;

        // 贪婪匹配读取标识符的所有字符
        while (curPos < source.length()) {
            char c = source.charAt(curPos);
            if (Character.isLetterOrDigit(c) || c == '_') {
                identifier.append(c);
                curPos++;
            } else {
                break;  // 遇到非标识符字符则停止
            }
        }

        String identContent = identifier.toString();
        // 使用TokenType.getTokenType()查表如果是关键字返回对应类型否则返回IDENFR
        TokenType type = TokenType.getTokenType(identContent);
        return new Token(type, identContent, startLine);
    }

    /**
     * 处理注释
     * 注意： 注释被完全跳过，递归调用getToken()返回下一个Token
     * @return 注释之后的下一个Token
     */
    private Token lexerAnnotation() {
        int startLine = lineNum;
        curPos++;  // 跳过第一个 /

        if (curPos < source.length()) {
            char c = source.charAt(curPos);
            if (c == '/') {
                // 单行注释: // 开头, 读到换行为止
                curPos++;
                while (curPos < source.length() && source.charAt(curPos) != '\n') {
                    curPos++;
                }
                if (curPos < source.length() && source.charAt(curPos) == '\n') {
                    lineNum++;
                    curPos++;
                }
                // 递归调用获取注释之后的下一个Token
                return getToken();
            } else if (c == '*') {
                // 多行注释: /* */ 之间的内容
                curPos++;
                while (curPos < source.length() - 1) {
                    if (source.charAt(curPos) == '\n') {
                        lineNum++;  // 多行注释中可能有换行
                    }
                    // 查找注释结束标记 */
                    if (source.charAt(curPos) == '*' && source.charAt(curPos + 1) == '/') {
                        curPos += 2;  // 跳过 */
                        // 递归调用获取注释之后的下一个Token
                        return getToken();
                    }
                    curPos++;
                }
                return new Token(TokenType.EOF, "EOF", lineNum);
            }
        }

        // 如果/后面不是/或*则视为除法符号
        return new Token(TokenType.DIV, "/", startLine);
    }

    /**
     * 处理运算符和分界符
     * 根据第一个字符分类处理
     * - 单字符符号(+,-,*,等)
     * - 可能是两字符的符号(<,>,!,=)
     * - 需要配对的符号(&,|必须是&&或||)
     * @return 对应的Token
     */
    private Token lexerOp() {
        char c = source.charAt(curPos);
        int startLine = lineNum;

        return switch (c) {
            // 单字符符号直接处理
            case '+', '-', '*', '%', ';', ',', '(', ')', '[', ']', '{', '}' ->
                lexerSingleOp(startLine);
            // 可能是两字符的符号需要查看下一个字符
            case '<', '>', '!', '=' ->
                lexerTwoCharOp(startLine);
            // 特殊符号&和|必须配对成&&或||否则报错
            case '&', '|' ->
                lexerOpWithError(startLine);
            default -> {
                curPos++;
                yield new Token(TokenType.ERROR, "" + c, startLine);
            }
        };
    }

    /**
     * 处理单字符运算符和分界符
     * @param startLine 该Token所在的行号
     * @return 单字符运算符Token
     */
    private Token lexerSingleOp(int startLine) {
        char c = source.charAt(curPos);
        curPos++;
        TokenType type = TokenType.getTokenType(c);  // 通过TokenType.getTokenType(char)查表
        return new Token(type, "" + c, startLine);
    }

    /**
     * 处理可能是两字符的运算符(<, >, !, =)
     * 流程读取第一个字符查看下一个是否为=
     * 如果下一个是=则组成两字符运算符否则只是单字符
     * @param startLine 该Token所在的行号
     * @return 运算符Token
     */
    private Token lexerTwoCharOp(int startLine) {
        char first = source.charAt(curPos);
        curPos++;

        // 查看下一个字符如果是=则组成两字符运算符
        if (curPos < source.length() && source.charAt(curPos) == '=') {
            String twoChar = "" + first + '=';  // <=, >=, ==, !=
            curPos++;
            TokenType type = TokenType.getTokenType(twoChar);
            return new Token(type, twoChar, startLine);
        }

        // 否则只是单字符符号 <, >, !, =
        TokenType type = TokenType.getTokenType(first);
        return new Token(type, "" + first, startLine);
    }

    /**
     * 处理需要配对的符号(&和|)
     * 根据CLAUDE.md&和|必须分别成对出现为&&或||
     * 如果出现单独的&或|则报错(ErrorType.ILLEGAL_SYMBOL)
     * @param startLine 该Token所在的行号
     * @return 运算符Token&&或||或错误Token
     */
    private Token lexerOpWithError(int startLine) {
        char first = source.charAt(curPos);
        curPos++;

        // 检查下一个字符是否与当前字符相同
        if (curPos < source.length() && source.charAt(curPos) == first) {
            // 形成&&或||
            String twoChar = "" + first + first;
            curPos++;
            TokenType type = TokenType.getTokenType(twoChar);
            return new Token(type, twoChar, startLine);
        } else {
            // 单独的&或|是非法符号
            ErrorRecorder.addError(new Error(startLine, ErrorType.ILLEGAL_SYMBOL));
            return new Token(TokenType.ERROR, "" + first, startLine);
        }
    }

    /**
     * 检查是否有词法错误
     * @return true表示有错误
     */
    public boolean hasError() {
        return !ErrorRecorder.haveNoError();
    }
}