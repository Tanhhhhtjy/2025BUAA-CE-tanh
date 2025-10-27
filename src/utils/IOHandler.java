package utils;

import error.Error;
import error.ErrorRecorder;
import frontend.lexer.Token;
import frontend.parser.ast.CompUnit;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/**
 * 输入输出处理器（IOHandler）
 * 负责编译器的文件I/O操作
 *
 * 职责：
 * 1. 管理文件生命周期（打开/关闭）
 * 2. 读取源程序文件（testfile.txt）
 * 3. 输出结果到指定文件：
 *    - lexer.txt：词法分析结果（Token列表）
 *    - parser.txt：语法分析结果（AST）
 *    - error.txt：错误信息
 *
 * 设计原则：
 * - 所有方法都是static
 * - 不参与编译流程，只负责I/O
 * - 使用长连接：SetIO()一次性打开所有文件，避免频繁打开关闭
 */
public class IOHandler {
    private static final String INPUT_FILE = "testfile.txt";
    private static final String LEXER_OUTPUT_FILE = "lexer.txt";
    private static final String PARSER_OUTPUT_FILE = "parser.txt";
    private static final String ERROR_OUTPUT_FILE = "error.txt";

    private static FileOutputStream lexerOutputFile = null;
    private static FileOutputStream parserOutputFile = null;
    private static FileOutputStream errorOutputFile = null;

    /**
     * 初始化I/O
     * 一次性打开所有输出文件
     * @throws FileNotFoundException 文件打开失败
     */
    public static void setIO() throws FileNotFoundException {
        lexerOutputFile = new FileOutputStream(LEXER_OUTPUT_FILE);
        parserOutputFile = new FileOutputStream(PARSER_OUTPUT_FILE);
        errorOutputFile = new FileOutputStream(ERROR_OUTPUT_FILE);
    }

    /**
     * 读取源程序文件
     * @return 源程序代码字符串，读取失败返回null
     * @throws IOException 读取异常
     */
    public static String readSourceCode() throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(INPUT_FILE), StandardCharsets.UTF_8))) {
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            return content.toString();
        }
    }

    /**
     * 输出词法分析结果
     * 格式：TokenType stringValue（每行一个）
     * 注：跳过EOF Token不输出
     * @param tokenList Token列表
     * @throws IOException 写入异常
     */
    public static void printTokenList(ArrayList<Token> tokenList) throws IOException {
        for (Token token : tokenList) {
            // 跳过EOF Token
            if (token.getTokenType().toString().equals("EOF")) {
                continue;
            }
            String line = token.getTokenType() + " " + token.getStringValue() + "\n";
            lexerOutputFile.write(line.getBytes(StandardCharsets.UTF_8));
        }
    }

    /**
     * 输出语法分析结果
     * 格式：Token或<NonTerminal>（每行一个）
     * @param compUnit AST根节点
     * @throws IOException 写入异常
     */
    public static void printAstTree(CompUnit compUnit) throws IOException {
        String output = compUnit.toString();
        parserOutputFile.write(output.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 输出错误信息
     * 格式：line errorCode（按行号排序）
     * @throws IOException 写入异常
     */
    public static void printErrorMessage() throws IOException {
        ArrayList<Error> errorList = ErrorRecorder.getErrorList();
        for (Error error : errorList) {
            String line = error.getLineNum() + " " + error.getErrorCode() + "\n";
            errorOutputFile.write(line.getBytes(StandardCharsets.UTF_8));
        }
    }

    /**
     * 关闭所有输出文件
     * @throws IOException 关闭异常
     */
    public static void closeIO() throws IOException {
        if (lexerOutputFile != null) {
            lexerOutputFile.close();
        }
        if (parserOutputFile != null) {
            parserOutputFile.close();
        }
        if (errorOutputFile != null) {
            errorOutputFile.close();
        }
    }
}
