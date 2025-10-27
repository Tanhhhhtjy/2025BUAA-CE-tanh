package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 逻辑与表达式节点
 * 文法规则：LAndExp → EqExp | LAndExp '&&' EqExp
 * 错误类型：a (非法符号 & 或 |)
 * 注：左递归转换为循环实现
 *
 * 前置条件：当前指针指向表达式的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class LAndExp extends Node {
    public LAndExp() {
        super(SyntaxType.LAND_EXP);
    }

    @Override
    public void parse() {
        // 首先解析 EqExp
        addNode(new EqExp());

        // 循环解析 '&&' EqExp
        while (getCurrentTokenType() == TokenType.AND) {
            addNode(new Leaf());  // '&&'，自动后移
            addNode(new EqExp());
        }
    }
}