package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;

/**
 * 单目运算符节点
 * 文法规则：UnaryOp → '+' | '−' | '!'
 * 前置条件：当前指针指向 '+' 或 '-' 或 '!'
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class UnaryOp extends Node {
    public UnaryOp() {
        super(SyntaxType.UNARY_OP);
    }

    @Override
    public void parse() {
        // 当前Token已验证为 '+' 或 '-' 或 '!'
        // addNode(new Leaf()) 会自动调用Leaf.parse()进行读取和后移
        addNode(new Leaf());
    }
}
