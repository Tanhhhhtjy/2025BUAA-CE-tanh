package frontend.parser.ast.exp;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.lexer.TokenType;

/**
 * 逻辑或表达式节点
 * 文法规则：LOrExp → LAndExp | LOrExp '||' LAndExp
 * 错误类型：a (非法符号 & 或 |)
 * 注：左递归转换为循环实现
 *
 * 前置条件：当前指针指向表达式的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class LOrExp extends Node {
    public LOrExp() {
        super(SyntaxType.LOR_EXP);
    }

    @Override
    public void parse() {
        // 首先解析 LAndExp
        addNode(new LAndExp());

        // 循环解析 '||' LAndExp
        while (getCurrentTokenType() == TokenType.OR) {
            addNode(new Leaf());  // '||'，自动后移
            addNode(new LAndExp());
        }
    }
}