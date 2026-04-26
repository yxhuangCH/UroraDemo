package cn.urora.app;

import android.app.Application;

import cn.urora.core.api.Address;
import cn.urora.core.api.MTCorePrivatesApi;
import cn.urora.core.constants.MTCoreConstants;
import cn.urora.push.api.MTPushPrivatesApi;

/**
 * 用于演示URORA-sdk配置
 */
public class MainApplication extends Application {

    private static final String TAG = "MainApplication";

    @Override
    public void onCreate() {
        super.onCreate();

        MTCorePrivatesApi.configServiceNode(this, MTCorePrivatesApi.ServiceNode.REGION_CHINA);

        MTCorePrivatesApi.setTcpSSl(this, false);
        MTCorePrivatesApi.configDebugMode(this, true);
        
        // 初始化
        MTPushPrivatesApi.init(this);
    }

}
