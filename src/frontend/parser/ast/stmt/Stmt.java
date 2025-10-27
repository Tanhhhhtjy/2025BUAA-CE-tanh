package frontend.parser.ast.stmt;

import frontend.parser.Node;
import frontend.parser.SyntaxType;
import frontend.parser.Leaf;
import frontend.parser.ast.block.Block;
import frontend.parser.ast.exp.Cond;
import frontend.parser.ast.exp.Exp;
import frontend.parser.ast.exp.LVal;
import frontend.lexer.TokenType;

/**
 * 语句节点
 * 文法规则：Stmt → LVal '=' Exp ';'
 *              | [Exp] ';'
 *              | Block
 *              | 'if' '(' Cond ')' Stmt [ 'else' Stmt ]
 *              | 'for' '(' [ForStmt] ';' [Cond] ';' [ForStmt] ')' Stmt
 *              | 'break' ';'
 *              | 'continue' ';'
 *              | 'return' [Exp] ';'
 *              | 'printf' '(' StringConst { ',' Exp } ')' ';'
 * 错误类型：i (缺少分号), j (缺少右小括号)
 *
 * 前置条件：当前指针指向Stmt的第一个Token
 * 后置条件：返回时，指针已预先读取下一个Token
 */
public class Stmt extends Node {
    public Stmt() {
        super(SyntaxType.STMT);
    }

    @Override
    public void parse() {
        TokenType currentType = getCurrentTokenType();

        if (currentType == TokenType.LBRACE) {
            // Block
            addNode(new Block());
        } else if (currentType == TokenType.IFTK) {
            // 'if' '(' Cond ')' Stmt [ 'else' Stmt ]
            addNode(new Leaf());  // 'if'
            addNode(new Leaf());  // '('

            addNode(new Cond());

            if (getCurrentTokenType() == TokenType.RPARENT) {
                addNode(new Leaf());  // ')'
            } else {
                addMissRParentError();
            }

            addNode(new Stmt());

            // [ 'else' Stmt ]
            if (getCurrentTokenType() == TokenType.ELSETK) {
                addNode(new Leaf());  // 'else'
                addNode(new Stmt());
            }
        } else if (currentType == TokenType.FORTK) {
            // 'for' '(' [ForStmt] ';' [Cond] ';' [ForStmt] ')' Stmt
            addNode(new Leaf());  // 'for'
            addNode(new Leaf());  // '('

            // [ForStmt]
            if (getCurrentTokenType() != TokenType.SEMICN) {
                addNode(new ForStmt());
            }

            if (getCurrentTokenType() == TokenType.SEMICN) {
                addNode(new Leaf());  // ';'
            } else {
                addMissSemicnError();
            }

            // [Cond]
            if (getCurrentTokenType() != TokenType.SEMICN) {
                addNode(new Cond());
            }

            if (getCurrentTokenType() == TokenType.SEMICN) {
                addNode(new Leaf());  // ';'
            } else {
                addMissSemicnError();
            }

            // [ForStmt]
            if (getCurrentTokenType() != TokenType.RPARENT) {
                addNode(new ForStmt());
            }

            if (getCurrentTokenType() == TokenType.RPARENT) {
                addNode(new Leaf());  // ')'
            } else {
                addMissRParentError();
            }

            addNode(new Stmt());
        } else if (currentType == TokenType.BREAKTK) {
            // 'break' ';'
            addNode(new Leaf());  // 'break'

            if (getCurrentTokenType() == TokenType.SEMICN) {
                addNode(new Leaf());  // ';'
            } else {
                addMissSemicnError();
            }
        } else if (currentType == TokenType.CONTINUETK) {
            // 'continue' ';'
            addNode(new Leaf());  // 'continue'

            if (getCurrentTokenType() == TokenType.SEMICN) {
                addNode(new Leaf());  // ';'
            } else {
                addMissSemicnError();
            }
        } else if (currentType == TokenType.RETURNTK) {
            // 'return' [Exp] ';'
            addNode(new Leaf());  // 'return'

            // [Exp]
            if (getCurrentTokenType() != TokenType.SEMICN) {
                addNode(new Exp());
            }

            if (getCurrentTokenType() == TokenType.SEMICN) {
                addNode(new Leaf());  // ';'
            } else {
                addMissSemicnError();
            }
        } else if (currentType == TokenType.PRINTFTK) {
            // 'printf' '(' StringConst { ',' Exp } ')' ';'
            addNode(new Leaf());  // 'printf'
            addNode(new Leaf());  // '('

            addNode(new Leaf());  // StringConst

            // { ',' Exp }
            while (getCurrentTokenType() == TokenType.COMMA) {
                addNode(new Leaf());  // ','
                addNode(new Exp());
            }

            if (getCurrentTokenType() == TokenType.RPARENT) {
                addNode(new Leaf());  // ')'
            } else {
                addMissRParentError();
            }

            if (getCurrentTokenType() == TokenType.SEMICN) {
                addNode(new Leaf());  // ';'
            } else {
                addMissSemicnError();
            }
        } else {
            // LVal '=' Exp ';' 或 [Exp] ';'
            // 需要判断是否是LVal assignment
            if (currentType == TokenType.IDENFR && peek(1).getTokenType() == TokenType.ASSIGN) {
                // LVal '=' Exp ';'
                addNode(new LVal());
                addNode(new Leaf());  // '='
                addNode(new Exp());
            } else if (currentType != TokenType.SEMICN) {
                // [Exp] ';' - 有Exp
                addNode(new Exp());
            }
            // else: [Exp] ';' - 空语句，什么都不做

            if (getCurrentTokenType() == TokenType.SEMICN) {
                addNode(new Leaf());  // ';'
            } else {
                addMissSemicnError();
            }
        }
    }
}