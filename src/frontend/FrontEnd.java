package frontend;

import frontend.lexer.Lexer;
import frontend.lexer.Token;
import frontend.lexer.TokenStream;
import frontend.parser.Parser;
import frontend.parser.ast.CompUnit;
import utils.IOHandler;

import java.io.IOException;
import java.util.ArrayList;

/**
 * 前端编排器（FrontEnd）
 * 负责协调词法分析和语法分析
 *
 * 职责：
 * 1. 管理Lexer和Parser的实例
 * 2. 编排词法分析流程
 * 3. 编排语法分析流程
 * 4. 对外提供简洁的前端分析接口
 * 5. 隐藏Lexer和Parser的复杂性
 *
 * 设计原则：
 * - 所有方法都是static
 * - 对Compiler类隐藏词法分析和语法分析的细节
 * - 只暴露必要的方法
 */
public class FrontEnd {
    private static Lexer lexer = null;
    private static Parser parser = null;
    private static TokenStream tokenStream = null;

    /**
     * 初始化前端
     * 读取源程序文件并初始化Lexer和Parser
     * @throws IOException 文件读取异常
     */
    public static void setInput() throws IOException {
        // 读取源程序文件
        String sourceCode = IOHandler.readSourceCode();

        // 初始化Lexer
        lexer = Lexer.getInstance();
        lexer.init(sourceCode);

        // 初始化Parser
        parser = new Parser();
    }

    /**
     * 执行词法分析
     * 生成Token流
     */
    public static void generateTokenList() {
        // 执行词法分析，获取TokenStream
        tokenStream = lexer.analyze();
    }

    /**
     * 执行语法分析
     * 生成抽象语法树
     */
    public static void generateAstTree() {
        // 设置Token流到Parser
        parser.setTokenStream(tokenStream);

        // 执行语法分析
        parser.generateAstTree();
    }

    /**
     * 获取词法分析的结果（Token列表）
     * @return Token列表
     */
    public static ArrayList<Token> getTokenList() {
        return tokenStream.getAllTokens();
    }

    /**
     * 获取语法分析的结果（AST根节点）
     * @return CompUnit节点（程序的最高级语法成分）
     */
    public static CompUnit getAstTree() {
        return parser.getAstTree();
    }
}