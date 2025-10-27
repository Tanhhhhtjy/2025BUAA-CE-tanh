package frontend.parser.ast.decl;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 函数形参表节点
 * 文法规则：FuncFParams → FuncFParam { ',' FuncFParam }
 *
 * 前置条件：当前指针指向第一个形参
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class FuncFParams extends Node {
    public FuncFParams() {
        super(SyntaxType.FUNC_F_PARAMS);
    }

    @Override
    public void parse() {
        // FuncFParam
        addNode(new FuncFParam());

        // { ',' FuncFParam }
        while (getCurrentTokenType() == TokenType.COMMA) {
            addNode(new Leaf());  // ','
            addNode(new FuncFParam());
        }
    }
}