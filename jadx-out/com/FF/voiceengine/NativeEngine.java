package com.FF.voiceengine;

/* loaded from: /home/user/ff_apk/classes.dex */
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

    public static native void AudioPlayerBufRefresh(java.nio.ByteBuffer byteBuffer, int i9, int i10, int i11);

    public static native void AudioRecorderBufRefresh(java.nio.ByteBuffer byteBuffer, int i9, int i10, int i11);

    public static native void WriteLog(int i9, java.lang.String str, java.lang.String str2);

    public static native void callbackMagicVoiceEffectSwitch(int i9, int i10);

    public static native void callbackPermissionStatus(int i9);

    public static native java.lang.String getSoVersion();

    public static native void onHeadSetPlugin(int i9);

    public static native void onNetWorkChanged(int i9);

    public static native void resetMicrophone();

    public static native void setBrand(java.lang.String str);

    public static native void setCPUArch(java.lang.String str);

    public static native void setCPUChip(java.lang.String str);

    public static native void setCachePath(java.lang.String str);

    public static native void setDeviceIMEI(java.lang.String str);

    public static native void setDeviceURN(java.lang.String str);

    public static native void setDocumentPath(java.lang.String str);

    public static native void setModel(java.lang.String str);

    public static native void setPackageName(java.lang.String str);

    public static native void setPcmCallbackEnable(int i9);

    public static native void setServerIpPort(java.lang.String str, int i9);

    public static native void setServerMode(int i9);

    public static native void setSysName(java.lang.String str);

    public static native void setSysVersion(java.lang.String str);

    public static native void setUUID(java.lang.String str);

    public static native void setVersionName(java.lang.String str);

    public static native void setVoiceStatusCallbacksCdTime(int i9, int i10, int i11);
}
