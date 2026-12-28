package com.FF.voiceengine;

@android.annotation.SuppressLint({"InlinedApi"})
/* loaded from: /home/user/ff_apk/classes.dex */
public class AudioMgr {
    private static java.lang.String NET_CHANGE_ACTION = null;
    private static final java.lang.String TAG = "AudioMgr";
    private static final int audioPermissionRequestCode = 1;
    private static android.hardware.display.DisplayManager.DisplayListener displayListener;
    private static android.hardware.display.DisplayManager displayManager;
    private static boolean isCheckedPermission;
    private static boolean isStopedByExternalNotify;
    private static android.media.AudioManager mAudioManager;
    private static android.content.Context mContext;
    private static java.lang.Boolean mHasChangedBoolean;
    private static boolean mHasHeadSet;
    private static boolean mIsBluetoothOn;
    private static java.lang.Boolean mIsBluetoothScoOn;
    private static java.lang.Boolean mIsHDMIDisplay;
    private static java.lang.Boolean mIsOutputToSpeaker;
    private static int mMode;
    private static com.FF.voiceengine.AudioMgr.PermissionCheckThread mPermissionCheckThread;
    private static android.content.BroadcastReceiver mReceiver;
    private static java.lang.Boolean mSpeakerOnBoolean;
    private static int requestPermissionCount;

    private static class PermissionCheckThread extends java.lang.Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                com.FF.voiceengine.NativeEngine.WriteLog(40, com.FF.voiceengine.AudioMgr.TAG, "PermissionCheck starts...");
                while (true) {
                    if (java.lang.Thread.interrupted()) {
                        break;
                    }
                    com.FF.voiceengine.AudioMgr.requestPermissionCount++;
                    java.lang.Thread.sleep(5000L);
                    if (com.FF.voiceengine.AudioMgr.mContext != null && (com.FF.voiceengine.AudioMgr.mContext instanceof android.app.Activity)) {
                        int a9 = androidx.core.content.b.a((android.app.Activity) com.FF.voiceengine.AudioMgr.mContext, "android.permission.RECORD_AUDIO");
                        int a10 = android.os.Build.VERSION.SDK_INT >= 31 ? androidx.core.content.b.a((android.app.Activity) com.FF.voiceengine.AudioMgr.mContext, "android.permission.BLUETOOTH_CONNECT") : 0;
                        if (a9 == 0 && a10 == 0) {
                            com.FF.voiceengine.NativeEngine.resetMicrophone();
                            break;
                        }
                    }
                    if (com.FF.voiceengine.AudioMgr.requestPermissionCount > 3) {
                        com.FF.voiceengine.AudioMgr.requestPermissionCount = 0;
                        com.FF.voiceengine.NativeEngine.callbackPermissionStatus(com.FF.voiceengine.FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_REC_NO_PERMISSION);
                        break;
                    }
                }
            } catch (java.lang.InterruptedException unused) {
                com.FF.voiceengine.NativeEngine.WriteLog(40, com.FF.voiceengine.AudioMgr.TAG, "PermissionCheck interrupted");
            } catch (java.lang.Throwable th) {
                com.FF.voiceengine.NativeEngine.WriteLog(10, com.FF.voiceengine.AudioMgr.TAG, "PermissionCheck caught a throwable:" + th.getMessage());
            }
            com.FF.voiceengine.NativeEngine.WriteLog(40, com.FF.voiceengine.AudioMgr.TAG, "PermissionCheck exit");
        }

        private PermissionCheckThread() {
        }
    }

    static {
        java.lang.Boolean bool = java.lang.Boolean.FALSE;
        mSpeakerOnBoolean = bool;
        mIsOutputToSpeaker = bool;
        mMode = -1;
        mHasChangedBoolean = bool;
        NET_CHANGE_ACTION = "android.net.conn.CONNECTIVITY_CHANGE";
        mReceiver = null;
        displayManager = null;
        displayListener = null;
        mIsHDMIDisplay = bool;
        mContext = null;
        mIsBluetoothScoOn = bool;
        mHasHeadSet = false;
        mIsBluetoothOn = false;
        requestPermissionCount = 0;
        isStopedByExternalNotify = false;
        isCheckedPermission = false;
        mPermissionCheckThread = null;
    }

    public static void OnHeadsetChange(final android.media.AudioManager audioManager, java.lang.Boolean bool, java.lang.Boolean bool2) {
        com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "hasHeadSet:" + bool + ", isBluetoothOn:" + bool2 + ", isBluetoothScoOn:" + isBluetoothScoOn(audioManager) + ", isBluetoothA2dpOn:" + isBluetoothA2dpOn(audioManager));
        if (bool.booleanValue()) {
            setSpeakerphoneOn(audioManager, java.lang.Boolean.FALSE);
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "setSpeakerphoneOn(false):" + mSpeakerOnBoolean);
            stopBluetoothSco(audioManager);
            com.FF.voiceengine.AppPara.onHeadSetPlugin(1);
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "onHeadSetPlugin(1)");
            return;
        }
        if (bool2.booleanValue()) {
            new java.util.Timer().schedule(new java.util.TimerTask() { // from class: com.FF.voiceengine.AudioMgr.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    try {
                        boolean isBluetoothScoOn = com.FF.voiceengine.AudioMgr.isBluetoothScoOn(audioManager);
                        com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "mIsBluetoothOn:" + com.FF.voiceengine.AudioMgr.mIsBluetoothOn + " isBluetoothScoOn:" + java.lang.Boolean.valueOf(isBluetoothScoOn) + " mode:" + com.FF.voiceengine.AudioMgr.mMode);
                        if (com.FF.voiceengine.AudioMgr.mIsBluetoothOn && com.FF.voiceengine.AudioMgr.mMode > -1) {
                            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "not isBluetoothScoOn, need to startBluetoothSco");
                            if (!isBluetoothScoOn) {
                                if (com.FF.voiceengine.AudioMgr.isSpeakerphoneOn(audioManager)) {
                                    com.FF.voiceengine.AudioMgr.setSpeakerphoneOn(audioManager, java.lang.Boolean.FALSE);
                                    com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "isSpeakerphoneOn and setSpeakerphoneOn(false)");
                                }
                                com.FF.voiceengine.AudioMgr.startBluetoothSco(audioManager);
                                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "startBluetoothSco");
                            }
                        }
                        com.FF.voiceengine.AppPara.onHeadSetPlugin(0);
                        com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "onHeadSetPlugin(0)");
                    } catch (java.lang.Throwable th) {
                        th.printStackTrace();
                    }
                }
            }, 200L);
            return;
        }
        stopBluetoothSco(audioManager);
        setSpeakerphoneOn(audioManager, mIsOutputToSpeaker);
        com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "stopBluetoothSco and setSpeakerphoneOn(" + mIsOutputToSpeaker + ")");
        com.FF.voiceengine.AppPara.onHeadSetPlugin(0);
        com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "onHeadSetPlugin(0)");
    }

    public static boolean hasChangedCoutum() {
        return mHasChangedBoolean.booleanValue();
    }

    public static void hdmiDisplayCheck() {
        if (mContext != null) {
            displayManager = (android.hardware.display.DisplayManager) mContext.getSystemService("display");
            android.hardware.display.DisplayManager.DisplayListener displayListener2 = new android.hardware.display.DisplayManager.DisplayListener() { // from class: com.FF.voiceengine.AudioMgr.2
                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayAdded(int i9) {
                    try {
                        java.lang.String name = com.FF.voiceengine.AudioMgr.displayManager.getDisplay(i9).getName();
                        com.FF.voiceengine.NativeEngine.WriteLog(40, com.FF.voiceengine.AudioMgr.TAG, "onDisplayAdded:" + i9 + ", name:" + name);
                        if (name.contains("HDMI")) {
                            com.FF.voiceengine.api.pauseChannel();
                            com.FF.voiceengine.api.resumeChannel();
                        }
                    } catch (java.lang.Throwable th) {
                        com.FF.voiceengine.NativeEngine.WriteLog(10, com.FF.voiceengine.AudioMgr.TAG, "onDisplayAdded fail:");
                        th.printStackTrace();
                    }
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayChanged(int i9) {
                    com.FF.voiceengine.NativeEngine.WriteLog(40, com.FF.voiceengine.AudioMgr.TAG, "mark onDisplayChanged:" + i9);
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayRemoved(int i9) {
                    com.FF.voiceengine.NativeEngine.WriteLog(40, com.FF.voiceengine.AudioMgr.TAG, "onDisplayRemoved:" + i9);
                    if (com.FF.voiceengine.AudioMgr.mIsHDMIDisplay.booleanValue()) {
                        com.FF.voiceengine.api.pauseChannel();
                        com.FF.voiceengine.api.resumeChannel();
                    }
                }
            };
            displayListener = displayListener2;
            try {
                displayManager.registerDisplayListener(displayListener2, null);
            } catch (java.lang.Throwable th) {
                com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "registerDisplayListener fail:");
                th.printStackTrace();
            }
        }
    }

    public static void init(android.content.Context context) {
        com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "init");
        if (mContext != null) {
            if (context instanceof android.app.Activity) {
                mContext = context;
                return;
            }
            return;
        }
        android.media.AudioManager audioManager = (android.media.AudioManager) context.getSystemService(org.webrtc.MediaStreamTrack.AUDIO_TRACK_KIND);
        mAudioManager = audioManager;
        if (audioManager == null) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "init, null AudioManager");
            return;
        }
        mContext = context;
        mIsOutputToSpeaker = java.lang.Boolean.valueOf(isSpeakerphoneOn(audioManager));
        com.FF.voiceengine.AppPara.onNetWorkChange(com.FF.voiceengine.NetUtil.getNetworkState(mContext));
        mReceiver = new android.content.BroadcastReceiver() { // from class: com.FF.voiceengine.AudioMgr.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(android.content.Context context2, android.content.Intent intent) {
                try {
                    if (com.FF.voiceengine.mgr.FFVoiceManager.mInited.booleanValue() && com.FF.voiceengine.api.isJoined()) {
                        android.media.AudioManager audioManager2 = (android.media.AudioManager) com.FF.voiceengine.AudioMgr.mContext.getSystemService(org.webrtc.MediaStreamTrack.AUDIO_TRACK_KIND);
                        java.lang.String action = intent.getAction();
                        com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::onReceive", "action:" + action + " state:" + intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1));
                        if (action.equals(com.FF.voiceengine.AudioMgr.NET_CHANGE_ACTION)) {
                            com.FF.voiceengine.AppPara.onNetWorkChange(com.FF.voiceengine.NetUtil.getNetworkState(com.FF.voiceengine.AudioMgr.mContext));
                        }
                        if (action.equals("android.intent.action.HEADSET_PLUG")) {
                            com.FF.voiceengine.AudioMgr.mHasHeadSet = intent.getIntExtra("state", 0) != 0;
                            com.FF.voiceengine.AudioMgr.OnHeadsetChange(audioManager2, java.lang.Boolean.valueOf(com.FF.voiceengine.AudioMgr.mHasHeadSet), java.lang.Boolean.valueOf(com.FF.voiceengine.AudioMgr.mIsBluetoothOn));
                        }
                        if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                            if (intExtra == 2) {
                                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothProfile.STATE_CONNECTED");
                                com.FF.voiceengine.AudioMgr.mIsBluetoothOn = true;
                                com.FF.voiceengine.AudioMgr.OnHeadsetChange(audioManager2, java.lang.Boolean.valueOf(com.FF.voiceengine.AudioMgr.mHasHeadSet), java.lang.Boolean.valueOf(com.FF.voiceengine.AudioMgr.mIsBluetoothOn));
                                if (com.FF.voiceengine.AudioMgr.mAudioManager.getMode() != 0) {
                                    com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothProfile.STATE_CONNECTED restart audio channel");
                                    com.FF.voiceengine.api.pauseChannel();
                                    com.FF.voiceengine.api.resumeChannel();
                                    return;
                                }
                                return;
                            }
                            if (intExtra == 1) {
                                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothProfile.STATE_CONNECTING");
                                return;
                            }
                            if (intExtra == 0) {
                                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothProfile.STATE_DISCONNECTED");
                                com.FF.voiceengine.AudioMgr.mIsBluetoothOn = false;
                                com.FF.voiceengine.AudioMgr.OnHeadsetChange(audioManager2, java.lang.Boolean.valueOf(com.FF.voiceengine.AudioMgr.mHasHeadSet), java.lang.Boolean.valueOf(com.FF.voiceengine.AudioMgr.mIsBluetoothOn));
                                return;
                            } else {
                                if (intExtra == 3) {
                                    com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothProfile.STATE_DISCONNECTING");
                                    return;
                                }
                                return;
                            }
                        }
                        if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                            int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                            if (intExtra2 == 12) {
                                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothHeadset.STATE_AUDIO_CONNECTED");
                                com.FF.voiceengine.AudioMgr.mIsBluetoothOn = true;
                                com.FF.voiceengine.AudioMgr.OnHeadsetChange(audioManager2, java.lang.Boolean.valueOf(com.FF.voiceengine.AudioMgr.mHasHeadSet), java.lang.Boolean.valueOf(com.FF.voiceengine.AudioMgr.mIsBluetoothOn));
                                return;
                            } else if (intExtra2 == 10) {
                                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothHeadset.STATE_AUDIO_DISCONNECTED");
                                com.FF.voiceengine.AudioMgr.mIsBluetoothOn = com.FF.voiceengine.AudioMgr.isBluetoothScoOn(audioManager2);
                                com.FF.voiceengine.AudioMgr.OnHeadsetChange(audioManager2, java.lang.Boolean.valueOf(com.FF.voiceengine.AudioMgr.mHasHeadSet), java.lang.Boolean.valueOf(com.FF.voiceengine.AudioMgr.mIsBluetoothOn));
                                return;
                            } else {
                                if (intExtra2 == 11) {
                                    com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothHeadset.STATE_AUDIO_CONNECTING");
                                    return;
                                }
                                return;
                            }
                        }
                        if (action.equals("android.intent.action.PHONE_STATE")) {
                            java.lang.String string = intent.getExtras().getString("state");
                            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::onReceive", "stateStr:" + string);
                            if (string.equals(android.telephony.TelephonyManager.EXTRA_STATE_IDLE)) {
                                com.FF.voiceengine.api.resumeChannel();
                            } else if (string.equals(android.telephony.TelephonyManager.EXTRA_STATE_OFFHOOK)) {
                                com.FF.voiceengine.api.pauseChannel();
                            } else if (string.equals(android.telephony.TelephonyManager.EXTRA_STATE_RINGING)) {
                                com.FF.voiceengine.api.pauseChannel();
                            }
                        }
                    }
                } catch (java.lang.Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        android.content.IntentFilter intentFilter = new android.content.IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
        intentFilter.addAction("android.intent.action.PHONE_STATE");
        try {
            context.registerReceiver(mReceiver, intentFilter);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "registerReceiver exception:" + th.getMessage());
        }
        hdmiDisplayCheck();
    }

    public static void initAudioSettings(boolean z9) {
        android.media.AudioManager audioManager = mAudioManager;
        if (audioManager == null) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::initAudioSettings", "null AudioManager");
            return;
        }
        boolean isTheWiredHeadsetOn = isTheWiredHeadsetOn(audioManager);
        boolean isBluetoothScoOn = isBluetoothScoOn(mAudioManager);
        boolean isBluetoothA2dpOn = isBluetoothA2dpOn(mAudioManager);
        mIsOutputToSpeaker = java.lang.Boolean.valueOf(z9);
        try {
            if (!isTheWiredHeadsetOn && !isBluetoothScoOn && !isBluetoothA2dpOn) {
                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::initAudioSettings", "setSpeakerphoneOn:" + z9);
                setSpeakerphoneOn(mAudioManager, java.lang.Boolean.valueOf(z9));
                return;
            }
            setSpeakerphoneOn(mAudioManager, java.lang.Boolean.FALSE);
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::initAudioSettings", "setSpeakerphoneOn:false(isWiredHeadsetOn:" + isTheWiredHeadsetOn + " isBluetoothScoOn:" + isBluetoothScoOn + " isBluetoothA2dpOn:" + isBluetoothA2dpOn + ")");
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::initAudioSettings", "exception:" + th.getMessage());
        }
    }

    public static boolean isBluetoothA2dpOn(android.media.AudioManager audioManager) {
        android.media.AudioDeviceInfo[] devices;
        int type;
        java.lang.CharSequence productName;
        boolean isSource;
        int type2;
        if (audioManager == null) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::isBluetoothA2dpOn", "null audiomgr");
            return false;
        }
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 < 26) {
            boolean isBluetoothA2dpOn = audioManager.isBluetoothA2dpOn();
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::isBluetoothA2dpOn", "old system, isBluetoothA2dpOn return " + isBluetoothA2dpOn);
            return isBluetoothA2dpOn;
        }
        if (i9 >= 31 && androidx.core.content.b.a(mContext, "android.permission.BLUETOOTH_CONNECT") != 0) {
            com.FF.voiceengine.NativeEngine.WriteLog(20, "AudioMgr::isBluetoothA2dpOn", "BLUETOOTH_CONNECT permission not granted");
            return false;
        }
        try {
            devices = audioManager.getDevices(2);
            for (android.media.AudioDeviceInfo audioDeviceInfo : devices) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append("output device type:");
                type = audioDeviceInfo.getType();
                sb.append(type);
                sb.append(" name:");
                productName = audioDeviceInfo.getProductName();
                sb.append(productName.toString());
                sb.append(" isSource:");
                isSource = audioDeviceInfo.isSource();
                sb.append(isSource);
                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::isBluetoothA2dpOn", sb.toString());
                type2 = audioDeviceInfo.getType();
                if (type2 == 8) {
                    com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::isBluetoothA2dpOn", "return true");
                    return true;
                }
            }
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::isBluetoothA2dpOn", "return false");
            return false;
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
            boolean isBluetoothA2dpOn2 = audioManager.isBluetoothA2dpOn();
            com.FF.voiceengine.NativeEngine.WriteLog(20, "AudioMgr::isBluetoothA2dpOn", "isBluetoothA2dpOn return " + isBluetoothA2dpOn2 + ", exception:" + e9.getMessage());
            return isBluetoothA2dpOn2;
        }
    }

    public static int isBluetoothOn() {
        return (isBluetoothScoOn(mAudioManager) || isBluetoothA2dpOn(mAudioManager)) ? 1 : 0;
    }

    public static boolean isBluetoothScoOn(android.media.AudioManager audioManager) {
        android.media.AudioDeviceInfo communicationDevice;
        int type;
        if (audioManager == null) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::isBluetoothScoOn", "null audiomgr");
            return false;
        }
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 < 34) {
            boolean isBluetoothScoOn = audioManager.isBluetoothScoOn();
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::isBluetoothScoOn", "old system, isBluetoothScoOn return " + isBluetoothScoOn);
            return isBluetoothScoOn;
        }
        if (i9 >= 31 && androidx.core.content.b.a(mContext, "android.permission.BLUETOOTH_CONNECT") != 0) {
            com.FF.voiceengine.NativeEngine.WriteLog(20, "AudioMgr::isBluetoothScoOn", "BLUETOOTH_CONNECT permission not granted");
            return false;
        }
        try {
            communicationDevice = audioManager.getCommunicationDevice();
            if (communicationDevice == null) {
                com.FF.voiceengine.NativeEngine.WriteLog(20, "AudioMgr::isBluetoothScoOn", "getCommunicationDevice return null");
                return false;
            }
            type = communicationDevice.getType();
            boolean z9 = type == 7;
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::isBluetoothScoOn", "return " + z9 + ", device_type:" + type);
            return z9;
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
            boolean isBluetoothScoOn2 = audioManager.isBluetoothScoOn();
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::isBluetoothScoOn", "isBluetoothScoOn return " + isBluetoothScoOn2 + ", exception:" + e9.getMessage());
            return isBluetoothScoOn2;
        }
    }

    public static boolean isHdmiOutput() {
        boolean z9 = false;
        try {
            android.view.Display[] displays = displayManager.getDisplays();
            int length = displays.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    break;
                }
                if (displays[i9].getName().contains("HDMI")) {
                    z9 = true;
                    break;
                }
                i9++;
            }
        } catch (java.lang.Throwable th) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "catch isHdmiOutput fail:");
            th.printStackTrace();
        }
        mIsHDMIDisplay = java.lang.Boolean.valueOf(z9);
        com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "mark hdmi:" + z9);
        return z9;
    }

    public static boolean isSpeakerphoneOn(android.media.AudioManager audioManager) {
        android.media.AudioDeviceInfo communicationDevice;
        int type;
        if (audioManager == null) {
            return false;
        }
        if (android.os.Build.VERSION.SDK_INT < 34) {
            return audioManager.isSpeakerphoneOn();
        }
        try {
            communicationDevice = audioManager.getCommunicationDevice();
            if (communicationDevice == null) {
                return false;
            }
            type = communicationDevice.getType();
            return type == 2 || type == 24;
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::isSpeakerphoneOn", "exception:" + e9.getMessage());
            return audioManager.isSpeakerphoneOn();
        }
    }

    public static boolean isTheWiredHeadsetOn(android.media.AudioManager audioManager) {
        android.media.AudioDeviceInfo[] devices;
        int type;
        java.lang.CharSequence productName;
        boolean isSource;
        int type2;
        int type3;
        int type4;
        int type5;
        if (audioManager == null) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::isTheWiredHeadsetOn", "null audiomgr");
            return false;
        }
        if (android.os.Build.VERSION.SDK_INT < 23) {
            boolean isWiredHeadsetOn = audioManager.isWiredHeadsetOn();
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::isTheWiredHeadsetOn", "old system, isWiredHeadsetOn return " + isWiredHeadsetOn);
            return isWiredHeadsetOn;
        }
        try {
            devices = audioManager.getDevices(2);
            for (android.media.AudioDeviceInfo audioDeviceInfo : devices) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append("output device type:");
                type = audioDeviceInfo.getType();
                sb.append(type);
                sb.append(" name:");
                productName = audioDeviceInfo.getProductName();
                sb.append(productName.toString());
                sb.append(" isSource:");
                isSource = audioDeviceInfo.isSource();
                sb.append(isSource);
                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::isTheWiredHeadsetOn", sb.toString());
                type2 = audioDeviceInfo.getType();
                if (type2 != 3) {
                    type3 = audioDeviceInfo.getType();
                    if (type3 != 4) {
                        type4 = audioDeviceInfo.getType();
                        if (type4 != 11) {
                            type5 = audioDeviceInfo.getType();
                            if (type5 != 22) {
                            }
                        }
                    }
                }
                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::isTheWiredHeadsetOn", "return true");
                return true;
            }
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::isTheWiredHeadsetOn", "return false");
            return false;
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
            boolean isWiredHeadsetOn2 = audioManager.isWiredHeadsetOn();
            com.FF.voiceengine.NativeEngine.WriteLog(20, "AudioMgr::isTheWiredHeadsetOn", "isWiredHeadsetOn return " + isWiredHeadsetOn2 + ", exception:" + e9.getMessage());
            return isWiredHeadsetOn2;
        }
    }

    public static int isWiredHeadsetOn() {
        return isTheWiredHeadsetOn(mAudioManager) ? 1 : 0;
    }

    public static void restoreOldMode() {
        try {
            if (mAudioManager == null) {
                return;
            }
            mIsOutputToSpeaker = mSpeakerOnBoolean;
            if (mHasChangedBoolean.booleanValue()) {
                mHasChangedBoolean = java.lang.Boolean.FALSE;
                mSpeakerOnBoolean = java.lang.Boolean.valueOf(isSpeakerphoneOn(mAudioManager));
                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::restoreOldMode", "mMode:" + mMode + ", mIsBluetoothScoOn:" + isBluetoothScoOn(mAudioManager) + ", mSpeakerOnBoolean:" + mSpeakerOnBoolean);
                if (mMode != 0) {
                    mAudioManager.setMode(0);
                    setSpeakerphoneOn(mAudioManager, mSpeakerOnBoolean);
                    com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::restoreOldMode", "setMode:MODE_NORMAL and setSpeakerphoneOn: " + mSpeakerOnBoolean);
                }
                mMode = -1;
                if (isBluetoothScoOn(mAudioManager)) {
                    com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::restoreOldMode", "stop BluetoothSco");
                    stopBluetoothSco(mAudioManager);
                }
            }
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::restoreOldMode", "exception:" + th.getMessage());
        }
    }

    public static void setSpeakerphoneOn(android.media.AudioManager audioManager, java.lang.Boolean bool) {
        java.util.List availableCommunicationDevices;
        android.media.AudioDeviceInfo audioDeviceInfo;
        boolean communicationDevice;
        int type;
        int type2;
        if (audioManager == null) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::setSpeakerphoneOn", "null audiomgr");
            return;
        }
        if (android.os.Build.VERSION.SDK_INT < 34) {
            audioManager.setSpeakerphoneOn(bool.booleanValue());
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::setSpeakerphoneOn", "audiomgr.setSpeakerphoneOn:" + bool);
            return;
        }
        if (!bool.booleanValue()) {
            audioManager.clearCommunicationDevice();
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::setSpeakerphoneOn", "turn off device");
            return;
        }
        availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
        java.util.Iterator it = availableCommunicationDevices.iterator();
        while (true) {
            if (!it.hasNext()) {
                audioDeviceInfo = null;
                break;
            }
            audioDeviceInfo = com.FF.voiceengine.b.a(it.next());
            type = audioDeviceInfo.getType();
            if (type == 2) {
                break;
            }
            type2 = audioDeviceInfo.getType();
            if (type2 == 24) {
                break;
            }
        }
        if (audioDeviceInfo == null) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::setSpeakerphoneOn", "no speaker device found");
            return;
        }
        communicationDevice = audioManager.setCommunicationDevice(audioDeviceInfo);
        if (communicationDevice) {
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::setSpeakerphoneOn", "setCommunicationDevice success");
        } else {
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::setSpeakerphoneOn", "setCommunicationDevice failed");
        }
    }

    @android.annotation.TargetApi(16)
    public static void setVoiceModeRTCCoutum() {
        try {
            android.media.AudioManager audioManager = mAudioManager;
            if (audioManager == null) {
                com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::setVoiceModeRTCCoutum", "null audiomgr");
                return;
            }
            mSpeakerOnBoolean = java.lang.Boolean.valueOf(isSpeakerphoneOn(audioManager));
            mIsBluetoothScoOn = java.lang.Boolean.valueOf(isBluetoothScoOn(mAudioManager));
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "mMode:" + mMode + " mSpeakerOnBoolean:" + mSpeakerOnBoolean + " mIsBluetoothScoOn:" + mIsBluetoothScoOn + " isBluetoothA2dpOn:" + isBluetoothA2dpOn(mAudioManager));
            if (mMode == -1) {
                int mode = mAudioManager.getMode();
                mMode = mode;
                if (mode != 3) {
                    com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "start setmode:3");
                    mAudioManager.setMode(3);
                    mMode = 3;
                } else {
                    com.FF.voiceengine.NativeEngine.WriteLog(20, "AudioMgr::setVoiceModeRTCCoutum", "Already in MODE_IN_COMMUNICATION");
                }
            }
            if (!isBluetoothA2dpOn(mAudioManager) && !mIsBluetoothScoOn.booleanValue()) {
                boolean z9 = !isTheWiredHeadsetOn(mAudioManager);
                setSpeakerphoneOn(mAudioManager, java.lang.Boolean.valueOf(z9));
                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "setSpeakerphoneOn(isToSpeaker:" + z9 + ")");
                com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "==");
                mHasChangedBoolean = java.lang.Boolean.TRUE;
            }
            setSpeakerphoneOn(mAudioManager, java.lang.Boolean.FALSE);
            startBluetoothSco(mAudioManager);
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "setSpeakerphoneOn(false) and startBluetoothSco");
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "==");
            mHasChangedBoolean = java.lang.Boolean.TRUE;
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "exception:" + th.getMessage());
        }
    }

    public static void startBluetoothSco(android.media.AudioManager audioManager) {
        java.util.List availableCommunicationDevices;
        android.media.AudioDeviceInfo audioDeviceInfo;
        boolean communicationDevice;
        int type;
        if (audioManager == null) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::startBluetoothSco", "null audiomgr");
            return;
        }
        if (android.os.Build.VERSION.SDK_INT < 34 || androidx.core.content.b.a(mContext, "android.permission.BLUETOOTH_CONNECT") == 0) {
            audioManager.startBluetoothSco();
            audioManager.setBluetoothScoOn(true);
            com.FF.voiceengine.NativeEngine.WriteLog(40, "AudioMgr::startBluetoothSco", "startBluetoothSco and setBluetoothScoOn(true)");
            return;
        }
        availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
        java.util.Iterator it = availableCommunicationDevices.iterator();
        while (true) {
            if (!it.hasNext()) {
                audioDeviceInfo = null;
                break;
            }
            audioDeviceInfo = com.FF.voiceengine.b.a(it.next());
            type = audioDeviceInfo.getType();
            if (type == 7) {
                break;
            }
        }
        if (audioDeviceInfo == null) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::startBluetoothSco", "no bluetooth device found");
            return;
        }
        communicationDevice = audioManager.setCommunicationDevice(audioDeviceInfo);
        if (communicationDevice) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::startBluetoothSco", "setCommunicationDevice success");
        } else {
            com.FF.voiceengine.NativeEngine.WriteLog(10, "AudioMgr::startBluetoothSco", "setCommunicationDevice failed");
        }
    }

    public static boolean startRequestPermissionForApi23() {
        android.content.Context context;
        boolean z9 = true;
        isCheckedPermission = true;
        if (isStopedByExternalNotify) {
            return false;
        }
        try {
            int i9 = android.os.Build.VERSION.SDK_INT;
            if (i9 >= 23 && (context = mContext) != null && (context instanceof android.app.Activity)) {
                if (context.getApplicationInfo().targetSdkVersion >= 23) {
                    try {
                        int a9 = androidx.core.content.b.a((android.app.Activity) mContext, "android.permission.RECORD_AUDIO");
                        int a10 = i9 >= 31 ? androidx.core.content.b.a((android.app.Activity) mContext, "android.permission.BLUETOOTH_CONNECT") : 0;
                        java.util.ArrayList arrayList = new java.util.ArrayList();
                        if (a9 != 0) {
                            com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "Request for RECORD_AUDIO permission");
                            arrayList.add("android.permission.RECORD_AUDIO");
                        }
                        if (a10 != 0) {
                            com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "Request for BLUETOOTH_CONNECT permission");
                            arrayList.add("android.permission.BLUETOOTH_CONNECT");
                        }
                        if (arrayList.size() <= 0) {
                            com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "Already got record and bluetooth permission");
                            return true;
                        }
                        androidx.core.app.AbstractC0809b.v((android.app.Activity) mContext, (java.lang.String[]) arrayList.toArray(new java.lang.String[0]), 1);
                        com.FF.voiceengine.AudioMgr.PermissionCheckThread permissionCheckThread = mPermissionCheckThread;
                        if (permissionCheckThread != null) {
                            permissionCheckThread.interrupt();
                            mPermissionCheckThread.join(2000L);
                        }
                        com.FF.voiceengine.AudioMgr.PermissionCheckThread permissionCheckThread2 = new com.FF.voiceengine.AudioMgr.PermissionCheckThread();
                        mPermissionCheckThread = permissionCheckThread2;
                        permissionCheckThread2.start();
                        return true;
                    } catch (java.lang.Throwable th) {
                        th = th;
                        com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "Exception for startRequirePermiForApi23");
                        th.printStackTrace();
                        return z9;
                    }
                }
            }
            return false;
        } catch (java.lang.Throwable th2) {
            th = th2;
            z9 = false;
        }
    }

    public static void stopBluetoothSco(android.media.AudioManager audioManager) {
        if (audioManager == null) {
            return;
        }
        if (android.os.Build.VERSION.SDK_INT >= 34 && androidx.core.content.b.a(mContext, "android.permission.BLUETOOTH_CONNECT") != 0) {
            audioManager.clearCommunicationDevice();
        } else {
            audioManager.stopBluetoothSco();
            audioManager.setBluetoothScoOn(false);
        }
    }

    public static void stopRequestPermissionForApi23() {
        try {
            com.FF.voiceengine.AudioMgr.PermissionCheckThread permissionCheckThread = mPermissionCheckThread;
            if (permissionCheckThread != null) {
                permissionCheckThread.interrupt();
                mPermissionCheckThread.join(2000L);
                mPermissionCheckThread = null;
            }
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void uinit() {
        com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "uinit");
        mContext.unregisterReceiver(mReceiver);
        mContext = null;
        mReceiver = null;
    }
}
