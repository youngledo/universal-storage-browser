package io.youngledo.usb.task;

/**
 * 任务类型枚举
 */
public enum TaskType {
    UPLOAD("上传"),
    DOWNLOAD("下载"),
    DELETE("删除"),
    CREATE_FOLDER("创建文件夹"),
    COPY("复制"),
    MOVE("移动"),
    LIST_BUCKETS("列出存储桶"),
    LIST_OBJECTS("列出对象");

    private final String displayName;

    TaskType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}