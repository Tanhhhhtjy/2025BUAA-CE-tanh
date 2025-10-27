package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 一元表达式节点
 * 文法规则：UnaryExp → PrimaryExp | Ident '(' [FuncRParams] ')' | UnaryOp UnaryExp
 * 错误类型：j (缺少右小括号)
 *
 * 前置条件：当前指针指向表达式的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class UnaryExp extends Node {
    public UnaryExp() {
        super(SyntaxType.UNARY_EXP);
    }

    @Override
    public void parse() {
        // 函数调用：Ident '(' [FuncRParams] ')'
        if (getCurrentTokenType() == TokenType.IDENFR &&
            peek(1).getTokenType() == TokenType.LPARENT) {
            addNode(new Leaf());  // Ident，自动后移
            addNode(new Leaf());  // '('，自动后移

            // [FuncRParams]
            if (getCurrentTokenType() != TokenType.RPARENT) {
                addNode(new FuncRParams());
            }

            // 检查 ')'
            if (getCurrentTokenType() == TokenType.RPARENT) {
                addNode(new Leaf());  // ')'，自动后移
            } else {
                addMissRParentError();
            }
        }
        // 一元运算符：UnaryOp UnaryExp
        else if (getCurrentTokenType() == TokenType.PLUS ||
                 getCurrentTokenType() == TokenType.MINU ||
                 getCurrentTokenType() == TokenType.NOT) {
            addNode(new UnaryOp());
            addNode(new UnaryExp());
        }
        // 基本表达式：PrimaryExp
        else {
            addNode(new PrimaryExp());
        }
    }
}