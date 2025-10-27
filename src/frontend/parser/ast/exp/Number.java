package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;

/**
 * 数值节点
 * 文法规则：Number → IntConst
 * 前置条件：当前指针指向IntConst
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class Number extends Node {
    public Number() {
        super(SyntaxType.NUMBER);
    }

    @Override
    public void parse() {
        // IntConst 是终结符
        // addNode(new Leaf()) 会自动调用Leaf.parse()
        // Leaf.parse()会读取当前Token并后移指针，满足后置条件
        addNode(new Leaf());
    }
}
