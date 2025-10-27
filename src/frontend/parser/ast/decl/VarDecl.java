package frontend.parser.ast.decl;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 变量声明节点
 * 文法规则：VarDecl → [ 'static' ] BType VarDef { ',' VarDef } ';'
 * 错误类型：i (缺少分号)
 *
 * 前置条件：当前指针指向声明的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class VarDecl extends Node {
    public VarDecl() {
        super(SyntaxType.VAR_DECL);
    }

    @Override
    public void parse() {
        // [ 'static' ]
        if (getCurrentTokenType() == TokenType.STATICTK) {
            addNode(new Leaf());
        }

        // BType
        addNode(new BType());

        // VarDef
        addNode(new VarDef());

        // { ',' VarDef }
        while (getCurrentTokenType() == TokenType.COMMA) {
            addNode(new Leaf());  // ','
            addNode(new VarDef());
        }

        // ';'
        if (getCurrentTokenType() == TokenType.SEMICN) {
            addNode(new Leaf());
        } else {
            addMissSemicnError();
        }
    }
}