package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;

/**
 * 常量表达式节点
 * 文法规则：ConstExp → AddExp
 * 注：ConstExp在语义分析阶段需要检查使用的Ident是否为常量
 *
 * 前置条件：当前指针指向常量表达式的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class ConstExp extends Node {
    public ConstExp() {
        super(SyntaxType.CONST_EXP);
    }

    @Override
    public void parse() {
        // ConstExp → AddExp
        addNode(new AddExp());
    }
}