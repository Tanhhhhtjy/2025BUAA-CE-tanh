package frontend.parser.ast.decl;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 常量声明节点
 * 文法规则：ConstDecl → 'const' BType ConstDef { ',' ConstDef } ';'
 * 错误类型：i (缺少分号)
 *
 * 前置条件：当前指针指向 'const'
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class ConstDecl extends Node {
    public ConstDecl() {
        super(SyntaxType.CONST_DECL);
    }

    @Override
    public void parse() {
        // 'const'
        addNode(new Leaf());

        // BType
        addNode(new BType());

        // ConstDef
        addNode(new ConstDef());

        // { ',' ConstDef }
        while (getCurrentTokenType() == TokenType.COMMA) {
            addNode(new Leaf());  // ','
            addNode(new ConstDef());
        }

        // ';'
        if (getCurrentTokenType() == TokenType.SEMICN) {
            addNode(new Leaf());
        } else {
            addMissSemicnError();
        }
    }
}