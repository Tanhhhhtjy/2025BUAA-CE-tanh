package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 关系表达式节点
 * 文法规则：RelExp → AddExp | RelExp ('<' | '>' | '<=' | '>=') AddExp
 * 注：左递归转换为循环实现
 *
 * 前置条件：当前指针指向表达式的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class RelExp extends Node {
    public RelExp() {
        super(SyntaxType.REL_EXP);
    }

    @Override
    public void parse() {
        // 首先解析 AddExp
        addNode(new AddExp());

        // 循环解析 ('<' | '>' | '<=' | '>=') AddExp
        while (getCurrentTokenType() == TokenType.LSS ||
               getCurrentTokenType() == TokenType.GRE ||
               getCurrentTokenType() == TokenType.LEQ ||
               getCurrentTokenType() == TokenType.GEQ) {
            addNode(new Leaf());  // 关系运算符，自动后移
            addNode(new AddExp());
        }
    }
}