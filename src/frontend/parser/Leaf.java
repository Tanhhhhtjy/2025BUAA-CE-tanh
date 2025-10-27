package frontend.parser;

import frontend.lexer.Token;

/**
 * 叶子节点类
 * 代表抽象语法树中的终结符（Token）
 *
 * 设计思想：
 * - Leaf是Node的子类，表示AST中的叶子节点
 * - 无参构造函数配合parse()方法，让parse()负责读取当前Token
 * - 在词法分析和语法分析之间起桥梁作用
 * - parse()方法读取当前Token并后移指针
 */
public class Leaf extends Node {
    private Token token;

    /**
     * 构造函数
     * Leaf节点通过无参构造，让parse()方法自动读取并处理当前Token
     */
    public Leaf() {
        super(null);  // 终结符不需要SyntaxType
        this.printSelf = false;  // 终结符不输出语法类型标签
    }

    /**
     * 获取包含的Token
     * @return Token对象
     */
    public Token getToken() {
        return this.token;
    }

    /**
     * Leaf节点的parse方法
     * 负责读取当前Token并后移指针
     * 这样调用addNode(new Leaf())时会自动完成Token的读取和指针移动
     */
    @Override
    public void parse() {
        // 读取当前Token
        this.token = getCurrentToken();
        // 指针后移到下一个Token
        read();
    }

    /**
     * 返回该Token的输出格式
     * 格式为：TokenType stringValue（中间用空格分隔）
     * @return Token的输出格式
     */
    @Override
    public String toString() {
        return token.getTokenType() + " " + token.getStringValue();
    }

    /**
     * 获取Token的字符串值
     * @return Token的原始字符串形式
     */
    @Override
    public String getSimpleName() {
        return token.getStringValue();
    }
}