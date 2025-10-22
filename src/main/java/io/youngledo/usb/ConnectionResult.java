package io.youngledo.usb;

import io.youngledo.usb.storage.StorageConfig;

/**
 * 连接对话框的返回结果
 * 包含存储配置和自定义显示名称
 */
public record ConnectionResult(StorageConfig config, String displayName) {

    @Override
    public String toString() {
        return "ConnectionResult{" +
                "config=" + config +
                ", displayName='" + displayName + '\'' +
                '}';
    }
}