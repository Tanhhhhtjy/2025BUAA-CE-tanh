package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 乘除模表达式节点
 * 文法规则：MulExp → UnaryExp | MulExp ('*' | '/' | '%') UnaryExp
 * 注：左递归转换为循环实现
 *
 * 前置条件：当前指针指向表达式的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class MulExp extends Node {
    public MulExp() {
        super(SyntaxType.MUL_EXP);
    }

    @Override
    public void parse() {
        // 首先解析 UnaryExp
        addNode(new UnaryExp());

        // 循环解析 ('*' | '/' | '%') UnaryExp
        while (getCurrentTokenType() == TokenType.MULT ||
               getCurrentTokenType() == TokenType.DIV ||
               getCurrentTokenType() == TokenType.MOD) {
            addNode(new Leaf());  // 运算符，自动后移
            addNode(new UnaryExp());
        }
    }
}