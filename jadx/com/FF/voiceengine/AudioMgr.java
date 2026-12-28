package com.FF.voiceengine;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.display.DisplayManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.view.Display;
import androidx.core.app.AbstractC0471b;
import com.FF.voiceengine.FFVoiceConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

@SuppressLint({"InlinedApi"})
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AudioMgr {
    private static String NET_CHANGE_ACTION = null;
    private static final String TAG = "AudioMgr";
    private static final int audioPermissionRequestCode = 1;
    private static DisplayManager.DisplayListener displayListener;
    private static DisplayManager displayManager;
    private static boolean isCheckedPermission;
    private static boolean isStopedByExternalNotify;
    private static AudioManager mAudioManager;
    private static Context mContext;
    private static Boolean mHasChangedBoolean;
    private static boolean mHasHeadSet;
    private static boolean mIsBluetoothOn;
    private static Boolean mIsBluetoothScoOn;
    private static Boolean mIsHDMIDisplay;
    private static Boolean mIsOutputToSpeaker;
    private static int mMode;
    private static PermissionCheckThread mPermissionCheckThread;
    private static BroadcastReceiver mReceiver;
    private static Boolean mSpeakerOnBoolean;
    private static int requestPermissionCount;

    private static class PermissionCheckThread extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                NativeEngine.WriteLog(40, AudioMgr.TAG, "PermissionCheck starts...");
                while (true) {
                    if (Thread.interrupted()) {
                        break;
                    }
                    AudioMgr.requestPermissionCount++;
                    Thread.sleep(5000L);
                    if (AudioMgr.mContext != null && (AudioMgr.mContext instanceof Activity)) {
                        int a5 = androidx.core.content.b.a((Activity) AudioMgr.mContext, "android.permission.RECORD_AUDIO");
                        int a6 = Build.VERSION.SDK_INT >= 31 ? androidx.core.content.b.a((Activity) AudioMgr.mContext, "android.permission.BLUETOOTH_CONNECT") : 0;
                        if (a5 == 0 && a6 == 0) {
                            NativeEngine.resetMicrophone();
                            break;
                        }
                    }
                    if (AudioMgr.requestPermissionCount > 3) {
                        AudioMgr.requestPermissionCount = 0;
                        NativeEngine.callbackPermissionStatus(FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_REC_NO_PERMISSION);
                        break;
                    }
                }
            } catch (InterruptedException unused) {
                NativeEngine.WriteLog(40, AudioMgr.TAG, "PermissionCheck interrupted");
            } catch (Throwable th) {
                NativeEngine.WriteLog(10, AudioMgr.TAG, "PermissionCheck caught a throwable:" + th.getMessage());
            }
            NativeEngine.WriteLog(40, AudioMgr.TAG, "PermissionCheck exit");
        }

        private PermissionCheckThread() {
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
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

    public static void OnHeadsetChange(final AudioManager audioManager, Boolean bool, Boolean bool2) {
        NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "hasHeadSet:" + bool + ", isBluetoothOn:" + bool2 + ", isBluetoothScoOn:" + isBluetoothScoOn(audioManager) + ", isBluetoothA2dpOn:" + isBluetoothA2dpOn(audioManager));
        if (bool.booleanValue()) {
            setSpeakerphoneOn(audioManager, Boolean.FALSE);
            NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "setSpeakerphoneOn(false):" + mSpeakerOnBoolean);
            stopBluetoothSco(audioManager);
            AppPara.onHeadSetPlugin(1);
            NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "onHeadSetPlugin(1)");
            return;
        }
        if (bool2.booleanValue()) {
            new Timer().schedule(new TimerTask() { // from class: com.FF.voiceengine.AudioMgr.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    try {
                        boolean isBluetoothScoOn = AudioMgr.isBluetoothScoOn(audioManager);
                        NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "mIsBluetoothOn:" + AudioMgr.mIsBluetoothOn + " isBluetoothScoOn:" + Boolean.valueOf(isBluetoothScoOn) + " mode:" + AudioMgr.mMode);
                        if (AudioMgr.mIsBluetoothOn && AudioMgr.mMode > -1) {
                            NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "not isBluetoothScoOn, need to startBluetoothSco");
                            if (!isBluetoothScoOn) {
                                if (AudioMgr.isSpeakerphoneOn(audioManager)) {
                                    AudioMgr.setSpeakerphoneOn(audioManager, Boolean.FALSE);
                                    NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "isSpeakerphoneOn and setSpeakerphoneOn(false)");
                                }
                                AudioMgr.startBluetoothSco(audioManager);
                                NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "startBluetoothSco");
                            }
                        }
                        AppPara.onHeadSetPlugin(0);
                        NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "onHeadSetPlugin(0)");
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }, 200L);
            return;
        }
        stopBluetoothSco(audioManager);
        setSpeakerphoneOn(audioManager, mIsOutputToSpeaker);
        NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "stopBluetoothSco and setSpeakerphoneOn(" + mIsOutputToSpeaker + ")");
        AppPara.onHeadSetPlugin(0);
        NativeEngine.WriteLog(40, "AudioMgr::OnHeadsetChange", "onHeadSetPlugin(0)");
    }

    public static boolean hasChangedCoutum() {
        return mHasChangedBoolean.booleanValue();
    }

    public static void hdmiDisplayCheck() {
        if (mContext != null) {
            displayManager = (DisplayManager) mContext.getSystemService("display");
            DisplayManager.DisplayListener displayListener2 = new DisplayManager.DisplayListener() { // from class: com.FF.voiceengine.AudioMgr.2
                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayAdded(int i5) {
                    try {
                        String name = AudioMgr.displayManager.getDisplay(i5).getName();
                        NativeEngine.WriteLog(40, AudioMgr.TAG, "onDisplayAdded:" + i5 + ", name:" + name);
                        if (name.contains("HDMI")) {
                            api.pauseChannel();
                            api.resumeChannel();
                        }
                    } catch (Throwable th) {
                        NativeEngine.WriteLog(10, AudioMgr.TAG, "onDisplayAdded fail:");
                        th.printStackTrace();
                    }
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayChanged(int i5) {
                    NativeEngine.WriteLog(40, AudioMgr.TAG, "mark onDisplayChanged:" + i5);
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayRemoved(int i5) {
                    NativeEngine.WriteLog(40, AudioMgr.TAG, "onDisplayRemoved:" + i5);
                    if (AudioMgr.mIsHDMIDisplay.booleanValue()) {
                        api.pauseChannel();
                        api.resumeChannel();
                    }
                }
            };
            displayListener = displayListener2;
            try {
                displayManager.registerDisplayListener(displayListener2, null);
            } catch (Throwable th) {
                NativeEngine.WriteLog(10, TAG, "registerDisplayListener fail:");
                th.printStackTrace();
            }
        }
    }

    public static void init(Context context) {
        NativeEngine.WriteLog(40, TAG, "init");
        if (mContext != null) {
            if (context instanceof Activity) {
                mContext = context;
                return;
            }
            return;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        mAudioManager = audioManager;
        if (audioManager == null) {
            NativeEngine.WriteLog(10, TAG, "init, null AudioManager");
            return;
        }
        mContext = context;
        mIsOutputToSpeaker = Boolean.valueOf(isSpeakerphoneOn(audioManager));
        AppPara.onNetWorkChange(NetUtil.getNetworkState(mContext));
        mReceiver = new BroadcastReceiver() { // from class: com.FF.voiceengine.AudioMgr.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                try {
                    if (com.FF.voiceengine.mgr.FFVoiceManager.mInited.booleanValue() && api.isJoined()) {
                        AudioManager audioManager2 = (AudioManager) AudioMgr.mContext.getSystemService("audio");
                        String action = intent.getAction();
                        NativeEngine.WriteLog(40, "AudioMgr::onReceive", "action:" + action + " state:" + intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1));
                        if (action.equals(AudioMgr.NET_CHANGE_ACTION)) {
                            AppPara.onNetWorkChange(NetUtil.getNetworkState(AudioMgr.mContext));
                        }
                        if (action.equals("android.intent.action.HEADSET_PLUG")) {
                            AudioMgr.mHasHeadSet = intent.getIntExtra("state", 0) != 0;
                            AudioMgr.OnHeadsetChange(audioManager2, Boolean.valueOf(AudioMgr.mHasHeadSet), Boolean.valueOf(AudioMgr.mIsBluetoothOn));
                        }
                        if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                            if (intExtra == 2) {
                                NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothProfile.STATE_CONNECTED");
                                AudioMgr.mIsBluetoothOn = true;
                                AudioMgr.OnHeadsetChange(audioManager2, Boolean.valueOf(AudioMgr.mHasHeadSet), Boolean.valueOf(AudioMgr.mIsBluetoothOn));
                                if (AudioMgr.mAudioManager.getMode() != 0) {
                                    NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothProfile.STATE_CONNECTED restart audio channel");
                                    api.pauseChannel();
                                    api.resumeChannel();
                                    return;
                                }
                                return;
                            }
                            if (intExtra == 1) {
                                NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothProfile.STATE_CONNECTING");
                                return;
                            }
                            if (intExtra == 0) {
                                NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothProfile.STATE_DISCONNECTED");
                                AudioMgr.mIsBluetoothOn = false;
                                AudioMgr.OnHeadsetChange(audioManager2, Boolean.valueOf(AudioMgr.mHasHeadSet), Boolean.valueOf(AudioMgr.mIsBluetoothOn));
                                return;
                            } else {
                                if (intExtra == 3) {
                                    NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothProfile.STATE_DISCONNECTING");
                                    return;
                                }
                                return;
                            }
                        }
                        if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                            int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                            if (intExtra2 == 12) {
                                NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothHeadset.STATE_AUDIO_CONNECTED");
                                AudioMgr.mIsBluetoothOn = true;
                                AudioMgr.OnHeadsetChange(audioManager2, Boolean.valueOf(AudioMgr.mHasHeadSet), Boolean.valueOf(AudioMgr.mIsBluetoothOn));
                                return;
                            } else if (intExtra2 == 10) {
                                NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothHeadset.STATE_AUDIO_DISCONNECTED");
                                AudioMgr.mIsBluetoothOn = AudioMgr.isBluetoothScoOn(audioManager2);
                                AudioMgr.OnHeadsetChange(audioManager2, Boolean.valueOf(AudioMgr.mHasHeadSet), Boolean.valueOf(AudioMgr.mIsBluetoothOn));
                                return;
                            } else {
                                if (intExtra2 == 11) {
                                    NativeEngine.WriteLog(40, "AudioMgr::onReceive", "BluetoothHeadset.STATE_AUDIO_CONNECTING");
                                    return;
                                }
                                return;
                            }
                        }
                        if (action.equals("android.intent.action.PHONE_STATE")) {
                            String string = intent.getExtras().getString("state");
                            NativeEngine.WriteLog(40, "AudioMgr::onReceive", "stateStr:" + string);
                            if (string.equals(TelephonyManager.EXTRA_STATE_IDLE)) {
                                api.resumeChannel();
                            } else if (string.equals(TelephonyManager.EXTRA_STATE_OFFHOOK)) {
                                api.pauseChannel();
                            } else if (string.equals(TelephonyManager.EXTRA_STATE_RINGING)) {
                                api.pauseChannel();
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
        intentFilter.addAction("android.intent.action.PHONE_STATE");
        try {
            context.registerReceiver(mReceiver, intentFilter);
        } catch (Throwable th) {
            th.printStackTrace();
            NativeEngine.WriteLog(10, TAG, "registerReceiver exception:" + th.getMessage());
        }
        hdmiDisplayCheck();
    }

    public static void initAudioSettings(boolean z5) {
        AudioManager audioManager = mAudioManager;
        if (audioManager == null) {
            NativeEngine.WriteLog(10, "AudioMgr::initAudioSettings", "null AudioManager");
            return;
        }
        boolean isTheWiredHeadsetOn = isTheWiredHeadsetOn(audioManager);
        boolean isBluetoothScoOn = isBluetoothScoOn(mAudioManager);
        boolean isBluetoothA2dpOn = isBluetoothA2dpOn(mAudioManager);
        mIsOutputToSpeaker = Boolean.valueOf(z5);
        try {
            if (!isTheWiredHeadsetOn && !isBluetoothScoOn && !isBluetoothA2dpOn) {
                NativeEngine.WriteLog(40, "AudioMgr::initAudioSettings", "setSpeakerphoneOn:" + z5);
                setSpeakerphoneOn(mAudioManager, Boolean.valueOf(z5));
                return;
            }
            setSpeakerphoneOn(mAudioManager, Boolean.FALSE);
            NativeEngine.WriteLog(40, "AudioMgr::initAudioSettings", "setSpeakerphoneOn:false(isWiredHeadsetOn:" + isTheWiredHeadsetOn + " isBluetoothScoOn:" + isBluetoothScoOn + " isBluetoothA2dpOn:" + isBluetoothA2dpOn + ")");
        } catch (Throwable th) {
            th.printStackTrace();
            NativeEngine.WriteLog(10, "AudioMgr::initAudioSettings", "exception:" + th.getMessage());
        }
    }

    public static boolean isBluetoothA2dpOn(AudioManager audioManager) {
        AudioDeviceInfo[] devices;
        int type;
        CharSequence productName;
        boolean isSource;
        int type2;
        if (audioManager == null) {
            NativeEngine.WriteLog(10, "AudioMgr::isBluetoothA2dpOn", "null audiomgr");
            return false;
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 26) {
            boolean isBluetoothA2dpOn = audioManager.isBluetoothA2dpOn();
            NativeEngine.WriteLog(40, "AudioMgr::isBluetoothA2dpOn", "old system, isBluetoothA2dpOn return " + isBluetoothA2dpOn);
            return isBluetoothA2dpOn;
        }
        if (i5 >= 31 && androidx.core.content.b.a(mContext, "android.permission.BLUETOOTH_CONNECT") != 0) {
            NativeEngine.WriteLog(20, "AudioMgr::isBluetoothA2dpOn", "BLUETOOTH_CONNECT permission not granted");
            return false;
        }
        try {
            devices = audioManager.getDevices(2);
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                StringBuilder sb = new StringBuilder();
                sb.append("output device type:");
                type = audioDeviceInfo.getType();
                sb.append(type);
                sb.append(" name:");
                productName = audioDeviceInfo.getProductName();
                sb.append(productName.toString());
                sb.append(" isSource:");
                isSource = audioDeviceInfo.isSource();
                sb.append(isSource);
                NativeEngine.WriteLog(40, "AudioMgr::isBluetoothA2dpOn", sb.toString());
                type2 = audioDeviceInfo.getType();
                if (type2 == 8) {
                    NativeEngine.WriteLog(40, "AudioMgr::isBluetoothA2dpOn", "return true");
                    return true;
                }
            }
            NativeEngine.WriteLog(40, "AudioMgr::isBluetoothA2dpOn", "return false");
            return false;
        } catch (Exception e5) {
            e5.printStackTrace();
            boolean isBluetoothA2dpOn2 = audioManager.isBluetoothA2dpOn();
            NativeEngine.WriteLog(20, "AudioMgr::isBluetoothA2dpOn", "isBluetoothA2dpOn return " + isBluetoothA2dpOn2 + ", exception:" + e5.getMessage());
            return isBluetoothA2dpOn2;
        }
    }

    public static int isBluetoothOn() {
        return (isBluetoothScoOn(mAudioManager) || isBluetoothA2dpOn(mAudioManager)) ? 1 : 0;
    }

    public static boolean isBluetoothScoOn(AudioManager audioManager) {
        AudioDeviceInfo communicationDevice;
        int type;
        if (audioManager == null) {
            NativeEngine.WriteLog(10, "AudioMgr::isBluetoothScoOn", "null audiomgr");
            return false;
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 34) {
            boolean isBluetoothScoOn = audioManager.isBluetoothScoOn();
            NativeEngine.WriteLog(40, "AudioMgr::isBluetoothScoOn", "old system, isBluetoothScoOn return " + isBluetoothScoOn);
            return isBluetoothScoOn;
        }
        if (i5 >= 31 && androidx.core.content.b.a(mContext, "android.permission.BLUETOOTH_CONNECT") != 0) {
            NativeEngine.WriteLog(20, "AudioMgr::isBluetoothScoOn", "BLUETOOTH_CONNECT permission not granted");
            return false;
        }
        try {
            communicationDevice = audioManager.getCommunicationDevice();
            if (communicationDevice == null) {
                NativeEngine.WriteLog(20, "AudioMgr::isBluetoothScoOn", "getCommunicationDevice return null");
                return false;
            }
            type = communicationDevice.getType();
            boolean z5 = type == 7;
            NativeEngine.WriteLog(40, "AudioMgr::isBluetoothScoOn", "return " + z5 + ", device_type:" + type);
            return z5;
        } catch (Exception e5) {
            e5.printStackTrace();
            boolean isBluetoothScoOn2 = audioManager.isBluetoothScoOn();
            NativeEngine.WriteLog(10, "AudioMgr::isBluetoothScoOn", "isBluetoothScoOn return " + isBluetoothScoOn2 + ", exception:" + e5.getMessage());
            return isBluetoothScoOn2;
        }
    }

    public static boolean isHdmiOutput() {
        boolean z5 = false;
        try {
            Display[] displays = displayManager.getDisplays();
            int length = displays.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    break;
                }
                if (displays[i5].getName().contains("HDMI")) {
                    z5 = true;
                    break;
                }
                i5++;
            }
        } catch (Throwable th) {
            NativeEngine.WriteLog(10, TAG, "catch isHdmiOutput fail:");
            th.printStackTrace();
        }
        mIsHDMIDisplay = Boolean.valueOf(z5);
        NativeEngine.WriteLog(10, TAG, "mark hdmi:" + z5);
        return z5;
    }

    public static boolean isSpeakerphoneOn(AudioManager audioManager) {
        AudioDeviceInfo communicationDevice;
        int type;
        if (audioManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 34) {
            return audioManager.isSpeakerphoneOn();
        }
        try {
            communicationDevice = audioManager.getCommunicationDevice();
            if (communicationDevice == null) {
                return false;
            }
            type = communicationDevice.getType();
            return type == 2 || type == 24;
        } catch (Exception e5) {
            e5.printStackTrace();
            NativeEngine.WriteLog(40, "AudioMgr::isSpeakerphoneOn", "exception:" + e5.getMessage());
            return audioManager.isSpeakerphoneOn();
        }
    }

    public static boolean isTheWiredHeadsetOn(AudioManager audioManager) {
        AudioDeviceInfo[] devices;
        int type;
        CharSequence productName;
        boolean isSource;
        int type2;
        int type3;
        int type4;
        int type5;
        if (audioManager == null) {
            NativeEngine.WriteLog(10, "AudioMgr::isTheWiredHeadsetOn", "null audiomgr");
            return false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            boolean isWiredHeadsetOn = audioManager.isWiredHeadsetOn();
            NativeEngine.WriteLog(40, "AudioMgr::isTheWiredHeadsetOn", "old system, isWiredHeadsetOn return " + isWiredHeadsetOn);
            return isWiredHeadsetOn;
        }
        try {
            devices = audioManager.getDevices(2);
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                StringBuilder sb = new StringBuilder();
                sb.append("output device type:");
                type = audioDeviceInfo.getType();
                sb.append(type);
                sb.append(" name:");
                productName = audioDeviceInfo.getProductName();
                sb.append(productName.toString());
                sb.append(" isSource:");
                isSource = audioDeviceInfo.isSource();
                sb.append(isSource);
                NativeEngine.WriteLog(40, "AudioMgr::isTheWiredHeadsetOn", sb.toString());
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
                NativeEngine.WriteLog(40, "AudioMgr::isTheWiredHeadsetOn", "return true");
                return true;
            }
            NativeEngine.WriteLog(40, "AudioMgr::isTheWiredHeadsetOn", "return false");
            return false;
        } catch (Exception e5) {
            e5.printStackTrace();
            boolean isWiredHeadsetOn2 = audioManager.isWiredHeadsetOn();
            NativeEngine.WriteLog(20, "AudioMgr::isTheWiredHeadsetOn", "isWiredHeadsetOn return " + isWiredHeadsetOn2 + ", exception:" + e5.getMessage());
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
                mHasChangedBoolean = Boolean.FALSE;
                mSpeakerOnBoolean = Boolean.valueOf(isSpeakerphoneOn(mAudioManager));
                NativeEngine.WriteLog(40, "AudioMgr::restoreOldMode", "mMode:" + mMode + ", mIsBluetoothScoOn:" + isBluetoothScoOn(mAudioManager) + ", mSpeakerOnBoolean:" + mSpeakerOnBoolean);
                if (mMode != 0) {
                    mAudioManager.setMode(0);
                    setSpeakerphoneOn(mAudioManager, mSpeakerOnBoolean);
                    NativeEngine.WriteLog(40, "AudioMgr::restoreOldMode", "setMode:MODE_NORMAL and setSpeakerphoneOn: " + mSpeakerOnBoolean);
                }
                mMode = -1;
                if (isBluetoothScoOn(mAudioManager)) {
                    NativeEngine.WriteLog(40, "AudioMgr::restoreOldMode", "stop BluetoothSco");
                    stopBluetoothSco(mAudioManager);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            NativeEngine.WriteLog(10, "AudioMgr::restoreOldMode", "exception:" + th.getMessage());
        }
    }

    public static void setSpeakerphoneOn(AudioManager audioManager, Boolean bool) {
        List availableCommunicationDevices;
        AudioDeviceInfo audioDeviceInfo;
        boolean communicationDevice;
        int type;
        int type2;
        if (audioManager == null) {
            NativeEngine.WriteLog(10, "AudioMgr::setSpeakerphoneOn", "null audiomgr");
            return;
        }
        if (Build.VERSION.SDK_INT < 34) {
            audioManager.setSpeakerphoneOn(bool.booleanValue());
            NativeEngine.WriteLog(40, "AudioMgr::setSpeakerphoneOn", "audiomgr.setSpeakerphoneOn:" + bool);
            return;
        }
        if (!bool.booleanValue()) {
            audioManager.clearCommunicationDevice();
            NativeEngine.WriteLog(40, "AudioMgr::setSpeakerphoneOn", "turn off device");
            return;
        }
        availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
        Iterator it = availableCommunicationDevices.iterator();
        while (true) {
            if (!it.hasNext()) {
                audioDeviceInfo = null;
                break;
            }
            audioDeviceInfo = b.a(it.next());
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
            NativeEngine.WriteLog(10, "AudioMgr::setSpeakerphoneOn", "no speaker device found");
            return;
        }
        communicationDevice = audioManager.setCommunicationDevice(audioDeviceInfo);
        if (communicationDevice) {
            NativeEngine.WriteLog(40, "AudioMgr::setSpeakerphoneOn", "setCommunicationDevice success");
        } else {
            NativeEngine.WriteLog(10, "AudioMgr::setSpeakerphoneOn", "setCommunicationDevice failed");
        }
    }

    @TargetApi(16)
    public static void setVoiceModeRTCCoutum() {
        try {
            AudioManager audioManager = mAudioManager;
            if (audioManager == null) {
                NativeEngine.WriteLog(10, "AudioMgr::setVoiceModeRTCCoutum", "null audiomgr");
                return;
            }
            mSpeakerOnBoolean = Boolean.valueOf(isSpeakerphoneOn(audioManager));
            mIsBluetoothScoOn = Boolean.valueOf(isBluetoothScoOn(mAudioManager));
            NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "mMode:" + mMode + " mSpeakerOnBoolean:" + mSpeakerOnBoolean + " mIsBluetoothScoOn:" + mIsBluetoothScoOn + " isBluetoothA2dpOn:" + isBluetoothA2dpOn(mAudioManager));
            if (mMode == -1) {
                int mode = mAudioManager.getMode();
                mMode = mode;
                if (mode != 3) {
                    NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "start setmode:3");
                    mAudioManager.setMode(3);
                    mMode = 3;
                } else {
                    NativeEngine.WriteLog(20, "AudioMgr::setVoiceModeRTCCoutum", "Already in MODE_IN_COMMUNICATION");
                }
            }
            if (!isBluetoothA2dpOn(mAudioManager) && !mIsBluetoothScoOn.booleanValue()) {
                boolean z5 = !isTheWiredHeadsetOn(mAudioManager);
                setSpeakerphoneOn(mAudioManager, Boolean.valueOf(z5));
                NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "setSpeakerphoneOn(isToSpeaker:" + z5 + ")");
                NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "==");
                mHasChangedBoolean = Boolean.TRUE;
            }
            setSpeakerphoneOn(mAudioManager, Boolean.FALSE);
            startBluetoothSco(mAudioManager);
            NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "setSpeakerphoneOn(false) and startBluetoothSco");
            NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "==");
            mHasChangedBoolean = Boolean.TRUE;
        } catch (Throwable th) {
            th.printStackTrace();
            NativeEngine.WriteLog(40, "AudioMgr::setVoiceModeRTCCoutum", "exception:" + th.getMessage());
        }
    }

    public static void startBluetoothSco(AudioManager audioManager) {
        List availableCommunicationDevices;
        AudioDeviceInfo audioDeviceInfo;
        boolean communicationDevice;
        int type;
        if (audioManager == null) {
            NativeEngine.WriteLog(10, "AudioMgr::startBluetoothSco", "null audiomgr");
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || androidx.core.content.b.a(mContext, "android.permission.BLUETOOTH_CONNECT") == 0) {
            audioManager.startBluetoothSco();
            audioManager.setBluetoothScoOn(true);
            NativeEngine.WriteLog(40, "AudioMgr::startBluetoothSco", "startBluetoothSco and setBluetoothScoOn(true)");
            return;
        }
        availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
        Iterator it = availableCommunicationDevices.iterator();
        while (true) {
            if (!it.hasNext()) {
                audioDeviceInfo = null;
                break;
            }
            audioDeviceInfo = b.a(it.next());
            type = audioDeviceInfo.getType();
            if (type == 7) {
                break;
            }
        }
        if (audioDeviceInfo == null) {
            NativeEngine.WriteLog(10, "AudioMgr::startBluetoothSco", "no bluetooth device found");
            return;
        }
        communicationDevice = audioManager.setCommunicationDevice(audioDeviceInfo);
        if (communicationDevice) {
            NativeEngine.WriteLog(10, "AudioMgr::startBluetoothSco", "setCommunicationDevice success");
        } else {
            NativeEngine.WriteLog(10, "AudioMgr::startBluetoothSco", "setCommunicationDevice failed");
        }
    }

    public static boolean startRequestPermissionForApi23() {
        Context context;
        boolean z5 = true;
        isCheckedPermission = true;
        if (isStopedByExternalNotify) {
            return false;
        }
        try {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 23 && (context = mContext) != null && (context instanceof Activity)) {
                if (context.getApplicationInfo().targetSdkVersion >= 23) {
                    try {
                        int a5 = androidx.core.content.b.a((Activity) mContext, "android.permission.RECORD_AUDIO");
                        int a6 = i5 >= 31 ? androidx.core.content.b.a((Activity) mContext, "android.permission.BLUETOOTH_CONNECT") : 0;
                        ArrayList arrayList = new ArrayList();
                        if (a5 != 0) {
                            NativeEngine.WriteLog(40, TAG, "Request for RECORD_AUDIO permission");
                            arrayList.add("android.permission.RECORD_AUDIO");
                        }
                        if (a6 != 0) {
                            NativeEngine.WriteLog(40, TAG, "Request for BLUETOOTH_CONNECT permission");
                            arrayList.add("android.permission.BLUETOOTH_CONNECT");
                        }
                        if (arrayList.size() <= 0) {
                            NativeEngine.WriteLog(40, TAG, "Already got record and bluetooth permission");
                            return true;
                        }
                        AbstractC0471b.v((Activity) mContext, (String[]) arrayList.toArray(new String[0]), 1);
                        PermissionCheckThread permissionCheckThread = mPermissionCheckThread;
                        if (permissionCheckThread != null) {
                            permissionCheckThread.interrupt();
                            mPermissionCheckThread.join(2000L);
                        }
                        PermissionCheckThread permissionCheckThread2 = new PermissionCheckThread();
                        mPermissionCheckThread = permissionCheckThread2;
                        permissionCheckThread2.start();
                        return true;
                    } catch (Throwable th) {
                        th = th;
                        NativeEngine.WriteLog(10, TAG, "Exception for startRequirePermiForApi23");
                        th.printStackTrace();
                        return z5;
                    }
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            z5 = false;
        }
    }

    public static void stopBluetoothSco(AudioManager audioManager) {
        if (audioManager == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 34 && androidx.core.content.b.a(mContext, "android.permission.BLUETOOTH_CONNECT") != 0) {
            audioManager.clearCommunicationDevice();
        } else {
            audioManager.stopBluetoothSco();
            audioManager.setBluetoothScoOn(false);
        }
    }

    public static void stopRequestPermissionForApi23() {
        try {
            PermissionCheckThread permissionCheckThread = mPermissionCheckThread;
            if (permissionCheckThread != null) {
                permissionCheckThread.interrupt();
                mPermissionCheckThread.join(2000L);
                mPermissionCheckThread = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void uinit() {
        NativeEngine.WriteLog(40, TAG, "uinit");
        mContext.unregisterReceiver(mReceiver);
        mContext = null;
        mReceiver = null;
    }
}
