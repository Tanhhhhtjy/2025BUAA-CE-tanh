package frontend.parser.ast;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.lexer.TokenType;
import frontend.parser.ast.decl.Decl;
import frontend.parser.ast.decl.FuncDef;
import frontend.parser.ast.decl.MainFuncDef;

/**
 * 编译单元节点（程序入口）
 * 文法规则：CompUnit → {Decl} {FuncDef} MainFuncDef
 *
 * 前置条件：当前指针指向编译单元的第一个Token（或EOF）
 * 后置条件：返回时，指针已预先读取下一个Token或到达EOF
 */
public class CompUnit extends Node {
    public CompUnit() {
        super(SyntaxType.COMP_UNIT);
    }

    @Override
    public void parse() {
        // {Decl}
        while (getCurrentTokenType() == TokenType.CONSTTK ||
               (getCurrentTokenType() == TokenType.INTTK &&
                peek(1).getTokenType() != TokenType.MAINTK) ||
               getCurrentTokenType() == TokenType.STATICTK) {
            addNode(new Decl());
        }

        // {FuncDef}
        while (getCurrentTokenType() == TokenType.VOIDTK ||
               (getCurrentTokenType() == TokenType.INTTK &&
                peek(1).getTokenType() != TokenType.MAINTK)) {
            addNode(new FuncDef());
        }

        // MainFuncDef
        addNode(new MainFuncDef());
    }
}