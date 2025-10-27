package frontend.lexer;

/**
 * Token类型枚举
 * 参考：D:\编译\课程组编译器示例\src\frontend\lexer\TokenType.java
 * 设计理念：纯枚举模式，枚举常量名=输出类别码
 * 定义基于CLAUDE.md的文法规则
 */
public enum TokenType {
    // 标识符和常数
    IDENFR,    // 标识符
    INTCON,    // 整数常数
    STRCON,    // 字符串常数

    // 关键字
    MAINTK,    // main
    CONSTTK,   // const
    INTTK,     // int
    VOIDTK,    // void
    STATICTK,  // static

    // 控制流关键字
    BREAKTK,   // break
    CONTINUETK,// continue
    IFTK,      // if
    ELSETK,    // else
    FORTK,     // for
    RETURNTK,  // return

    // 函数关键字
    PRINTFTK,  // printf

    // 逻辑运算符
    NOT,       // !
    AND,       // &&
    OR,        // ||

    // 算术运算符
    PLUS,      // +
    MINU,      // -
    MULT,      // *
    DIV,       // /
    MOD,       // %

    // 比较运算符
    LSS,       // <
    LEQ,       // <=
    GRE,       // >
    GEQ,       // >=
    EQL,       // ==
    NEQ,       // !=

    // 赋值和分界符
    ASSIGN,    // =
    SEMICN,    // ;
    COMMA,     // ,
    LPARENT,   // (
    RPARENT,   // )
    LBRACK,    // [
    RBRACK,    // ]
    LBRACE,    // {
    RBRACE,    // }

    // 特殊
    EOF,       // 文件末尾
    ERROR;     // 错误符号

    /**
     * 根据字符串标识符获取TokenType
     * 处理关键字和标识符
     * @param identifier 字符串标识符
     * @return 对应的TokenType，如果不是关键字返回IDENFR
     */
    public static TokenType getTokenType(String identifier) {
        return switch (identifier) {
            // 关键字
            case "main" -> TokenType.MAINTK;
            case "const" -> TokenType.CONSTTK;
            case "int" -> TokenType.INTTK;
            case "void" -> TokenType.VOIDTK;
            case "static" -> TokenType.STATICTK;
            case "break" -> TokenType.BREAKTK;
            case "continue" -> TokenType.CONTINUETK;
            case "if" -> TokenType.IFTK;
            case "else" -> TokenType.ELSETK;
            case "for" -> TokenType.FORTK;
            case "return" -> TokenType.RETURNTK;
            case "printf" -> TokenType.PRINTFTK;
            // 默认是标识符
            default -> TokenType.IDENFR;
        };
    }

    /**
     * 根据单字符获取TokenType
     * 处理运算符和分界符
     * @param character 单字符
     * @return 对应的TokenType
     */
    public static TokenType getTokenType(char character) {
        return switch (character) {
            // 算术运算符
            case '+' -> TokenType.PLUS;
            case '-' -> TokenType.MINU;
            case '*' -> TokenType.MULT;
            case '%' -> TokenType.MOD;
            // 分界符
            case ';' -> TokenType.SEMICN;
            case ',' -> TokenType.COMMA;
            case '(' -> TokenType.LPARENT;
            case ')' -> TokenType.RPARENT;
            case '[' -> TokenType.LBRACK;
            case ']' -> TokenType.RBRACK;
            case '{' -> TokenType.LBRACE;
            case '}' -> TokenType.RBRACE;
            // 逻辑运算符
            case '&' -> TokenType.AND;    // 可能是&，应当是&&，词法分析器会检查
            case '|' -> TokenType.OR;     // 可能是|，应当是||，词法分析器会检查
            case '!' -> TokenType.NOT;
            // 比较和赋值运算符
            case '<' -> TokenType.LSS;
            case '>' -> TokenType.GRE;
            case '=' -> TokenType.ASSIGN;
            // 错误
            default -> TokenType.ERROR;
        };
    }
}