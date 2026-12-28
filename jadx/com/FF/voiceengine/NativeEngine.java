package com.FF.voiceengine;

import java.nio.ByteBuffer;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class NativeEngine {
    public static final int LOG_LEVEL_DEBUG = 50;
    public static final int LOG_LEVEL_DISABLED = 0;
    public static final int LOG_LEVEL_ERROR = 10;
    public static final int LOG_LEVEL_FATAL = 1;
    public static final int LOG_LEVEL_INFO = 40;
    public static final int LOG_LEVEL_VERBOSE = 60;
    public static final int LOG_LEVEL_WARNING = 20;
    public static final int SERVER_MODE_DEMO = 3;
    public static final int SERVER_MODE_DEV = 2;
    public static final int SERVER_MODE_FIXED_IP_MCU = 6;
    public static final int SERVER_MODE_FIXED_IP_REDIRECT = 5;
    public static final int SERVER_MODE_FIXED_IP_VALIDATE = 4;
    public static final int SERVER_MODE_FORMAL = 0;
    public static final int SERVER_MODE_TEST = 1;

    public static native void AudioPlayerBufRefresh(ByteBuffer byteBuffer, int i5, int i6, int i7);

    public static native void AudioRecorderBufRefresh(ByteBuffer byteBuffer, int i5, int i6, int i7);

    public static native void WriteLog(int i5, String str, String str2);

    public static native void callbackMagicVoiceEffectSwitch(int i5, int i6);

    public static native void callbackPermissionStatus(int i5);

    public static native String getSoVersion();

    public static native void onHeadSetPlugin(int i5);

    public static native void onNetWorkChanged(int i5);

    public static native void resetMicrophone();

    public static native void setBrand(String str);

    public static native void setCPUArch(String str);

    public static native void setCPUChip(String str);

    public static native void setCachePath(String str);

    public static native void setDeviceIMEI(String str);

    public static native void setDeviceURN(String str);

    public static native void setDocumentPath(String str);

    public static native void setModel(String str);

    public static native void setPackageName(String str);

    public static native void setPcmCallbackEnable(int i5);

    public static native void setServerIpPort(String str, int i5);

    public static native void setServerMode(int i5);

    public static native void setSysName(String str);

    public static native void setSysVersion(String str);

    public static native void setUUID(String str);

    public static native void setVersionName(String str);

    public static native void setVoiceStatusCallbacksCdTime(int i5, int i6, int i7);
}
