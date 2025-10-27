package frontend.parser;

import frontend.parser.ast.CompUnit;
import frontend.lexer.TokenStream;

/**
 * 语法分析器（Parser）
 * 负责将Token流转换为抽象语法树（AST）
 *
 * 设计原则：
 * - Parser只负责语法分析，不负责词法分析
 * - Lexer（词法分析）应由调用者（Compiler或IOHandler）负责
 * - Parser接收已经生成的TokenStream作为输入
 * - 使用递归下降法进行语法分析
 *
 * 工作流程：
 * 1. 调用者通过setTokenStream()设置Token流
 * 2. 调用generateAstTree()启动语法分析
 * 3. 通过getAstTree()获取生成的AST根节点
 */
public class Parser {
    private TokenStream tokenStream;
    private CompUnit rootNode;

    /**
     * 构造函数
     * 初始化tokenStream和rootNode为null
     */
    public Parser() {
        this.tokenStream = null;
        this.rootNode = null;
    }

    /**
     * 设置Token流
     * 语法分析前必须设置Token流
     * @param tokenStream 由词法分析器生成的Token流
     */
    public void setTokenStream(TokenStream tokenStream) {
        this.tokenStream = tokenStream;
    }

    /**
     * 生成抽象语法树
     * 核心方法，执行递归下降法语法分析
     *
     * 步骤：
     * 1. 将TokenStream设置到Node基类（所有节点共享访问）
     * 2. 创建CompUnit节点（程序的最高级语法成分）
     * 3. 调用CompUnit.parse()启动递归下降解析
     * 4. CompUnit及其子节点会递归解析整个程序
     */
    public void generateAstTree() {
        // 将TokenStream设置为Node的静态字段，所有Node子类都可以访问
        Node.setTokenStream(this.tokenStream);

        // 创建并解析CompUnit节点
        // CompUnit代表整个编译单元（程序）
        this.rootNode = new CompUnit();
        this.rootNode.parse();
    }

    /**
     * 获取生成的AST根节点
     * 必须在调用generateAstTree()之后调用
     * @return 抽象语法树的根节点（CompUnit）
     */
    public CompUnit getAstTree() {
        return this.rootNode;
    }
}