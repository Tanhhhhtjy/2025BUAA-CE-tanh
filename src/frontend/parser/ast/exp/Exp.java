package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;

/**
 * 表达式节点
 * 文法规则：Exp → AddExp
 *
 * 前置条件：当前指针指向表达式的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class Exp extends Node {
    public Exp() {
        super(SyntaxType.EXP);
    }

    @Override
    public void parse() {
        // Exp → AddExp
        addNode(new AddExp());
    }
}