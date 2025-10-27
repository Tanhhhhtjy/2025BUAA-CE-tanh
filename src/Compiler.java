import error.ErrorRecorder;
import frontend.FrontEnd;
import utils.IOHandler;
import utils.Setting;

import java.io.IOException;

/**
 * 编译器主程序入口
 * 负责协调整个编译流程
 *
 * 工作流程：
 * 1. IOHandler.setIO() - 打开所有输出文件
 * 2. FrontEnd.setInput() - 读取源程序，初始化词法/语法分析器
 * 3. FrontEnd.generateTokenList() - 执行词法分析
 * 4. FrontEnd.generateAstTree() - 执行语法分析
 * 5. IOHandler.printXXX() - 输出各个阶段的结果（根据Setting中的开关）
 * 6. IOHandler.closeIO() - 关闭所有输出文件
 *
 * 设计原则：
 * - Compiler只负责编排，不实现具体编译逻辑
 * - 所有功能由FrontEnd（词法/语法）和IOHandler（I/O）提供
 * - 使用Setting类中的开关控制输出
 * - 流程清晰，易于理解和维护
 *
 * 输出开关控制（在Setting.java中配置）：
 * - Setting.OUTPUT_LEXER: 控制是否输出lexer.txt
 * - Setting.OUTPUT_PARSER: 控制是否输出parser.txt
 * - Setting.OUTPUT_ERROR: 控制是否输出error.txt
 */
public class Compiler {
    public static void main(String[] args) {
        try {
            // 第一步：初始化I/O（打开所有输出文件）
            IOHandler.setIO();

            // 第二步：初始化前端（读取源文件，初始化Lexer和Parser）
            FrontEnd.setInput();

            // 第三步：执行词法分析
            FrontEnd.generateTokenList();

            // 第四步：执行语法分析
            FrontEnd.generateAstTree();

            // 第五步：输出词法分析结果（如果启用了OUTPUT_LEXER开关）
            if (Setting.OUTPUT_LEXER) {
                IOHandler.printTokenList(FrontEnd.getTokenList());
            }

            // 第六步：输出语法分析结果或错误
            if (ErrorRecorder.haveNoError()) {
                // 没有错误，输出AST（如果启用了OUTPUT_PARSER开关）
                if (Setting.OUTPUT_PARSER) {
                    IOHandler.printAstTree(FrontEnd.getAstTree());
                }
            } else {
                // 有错误，输出错误信息（如果启用了OUTPUT_ERROR开关）
                if (Setting.OUTPUT_ERROR) {
                    IOHandler.printErrorMessage();
                }
            }

            // 第七步：关闭所有输出文件
            IOHandler.closeIO();

            // 调试输出（根据DEBUG开关）
            if (Setting.DEBUG) {
                System.out.println("Compilation completed successfully!");
            }

        } catch (IOException e) {
            System.err.println("Compilation error: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}