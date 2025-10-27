package frontend.parser.ast.decl;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;
import frontend.parser.ast.exp.Exp;

/**
 * 变量初值节点
 * 文法规则：InitVal → Exp | '{' [ Exp { ',' Exp } ] '}'
 *
 * 前置条件：当前指针指向初值的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class InitVal extends Node {
    public InitVal() {
        super(SyntaxType.INIT_VAL);
    }

    @Override
    public void parse() {
        if (getCurrentTokenType() == TokenType.LBRACE) {
            // '{' [ Exp { ',' Exp } ] '}'
            addNode(new Leaf());  // '{'

            // [ Exp { ',' Exp } ]
            if (getCurrentTokenType() != TokenType.RBRACE) {
                addNode(new Exp());

                while (getCurrentTokenType() == TokenType.COMMA) {
                    addNode(new Leaf());  // ','
                    addNode(new Exp());
                }
            }

            addNode(new Leaf());  // '}'
        } else {
            // Exp
            addNode(new Exp());
        }
    }
}