package frontend.parser.ast.block;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 语句块节点
 * 文法规则：Block → '{' { BlockItem } '}'
 *
 * 前置条件：当前指针指向 '{'
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class Block extends Node {
    public Block() {
        super(SyntaxType.BLOCK);
    }

    @Override
    public void parse() {
        // '{'
        addNode(new Leaf());  // '{' 自动后移

        // { BlockItem }
        while (getCurrentTokenType() != TokenType.RBRACE) {
            addNode(new BlockItem());
        }

        // '}'
        addNode(new Leaf());  // '}'  自动后移
    }
}