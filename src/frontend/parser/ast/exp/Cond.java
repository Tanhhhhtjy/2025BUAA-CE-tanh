package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;

/**
 * 条件表达式节点
 * 文法规则：Cond → LOrExp
 *
 * 前置条件：当前指针指向条件表达式的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class Cond extends Node {
    public Cond() {
        super(SyntaxType.COND);
    }

    @Override
    public void parse() {
        // Cond → LOrExp
        addNode(new LOrExp());
    }
}