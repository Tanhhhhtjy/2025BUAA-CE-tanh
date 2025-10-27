package error;

import java.util.ArrayList;
import java.util.TreeMap;

/**
 * 错误管理器
 * 负责收集和管理编译过程中的所有错误
 * 使用TreeMap实现自动按行号排序，保证每一行最多一个错误
 */
public class ErrorRecorder {
    private static final TreeMap<Integer, Error> errorList = new TreeMap<>();
    private static boolean recordError = true;

    /**
     * 检查是否没有错误
     * @return 如果没有错误返回true
     */
    public static boolean haveNoError() {
        return errorList.isEmpty();
    }

    /**
     * 添加一个错误
     * 如果该行已有错误，则不添加（保证每行最多一个错误）
     * @param error 错误对象
     */
    public static void addError(Error error) {
        if (recordError) {
            if (!errorList.containsKey(error.getLineNum())) {
                errorList.put(error.getLineNum(), error);
            }
        }
    }

    /**
     * 停止记录错误
     */
    public static void setStopRecordError() {
        recordError = false;
    }

    /**
     * 开始记录错误
     */
    public static void setStartRecordError() {
        recordError = true;
    }

    /**
     * 获取所有错误的列表
     * TreeMap保证返回的列表按行号递增排序
     * @return 错误列表（已按行号排序）
     */
    public static ArrayList<Error> getErrorList() {
        return new ArrayList<>(errorList.values());
    }
}