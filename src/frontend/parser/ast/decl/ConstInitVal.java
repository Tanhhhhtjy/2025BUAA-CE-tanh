package frontend.parser.ast.decl;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.parser.ast.exp.ConstExp;
import frontend.lexer.TokenType;

/**
 * 常量初值节点
 * 文法规则：ConstInitVal → ConstExp | '{' [ ConstExp { ',' ConstExp } ] '}'
 *
 * 前置条件：当前指针指向初值表达式的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class ConstInitVal extends Node {
    public ConstInitVal() {
        super(SyntaxType.CONST_INIT_VAL);
    }

    @Override
    public void parse() {
        if (getCurrentTokenType() == TokenType.LBRACE) {
            // '{' [ ConstExp { ',' ConstExp } ] '}'
            addNode(new Leaf());  // '{'

            // [ ConstExp { ',' ConstExp } ]
            if (getCurrentTokenType() != TokenType.RBRACE) {
                addNode(new ConstExp());

                while (getCurrentTokenType() == TokenType.COMMA) {
                    addNode(new Leaf());  // ','
                    addNode(new ConstExp());
                }
            }

            addNode(new Leaf());  // '}'
        } else {
            // ConstExp
            addNode(new ConstExp());
        }
    }
}