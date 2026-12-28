package com.garena.android.vodka;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Keep;
import androidx.core.app.AbstractC0471b;
import com.garena.android.vodka.InterfaceC0788d;
import com.garena.android.vodka.model.ErrorCode;
import com.garena.android.vodka.model.VodkaConfig;
import com.garena.android.vodka.model.VoiceAccountInfo;
import com.garena.android.vodka.model.unity.BaseResult;
import com.garena.android.vodka.model.unity.ChannelEnvType;
import com.garena.android.vodka.model.unity.ChannelType;
import com.garena.android.vodka.model.unity.MemberEventType;
import com.garena.android.vodka.model.unity.MsgType;
import com.garena.android.vodka.model.unity.ReconnectResult;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.unity3d.player.UnityPlayer;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

@Keep
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class VodkaUnity {
    private static final String EMPTY_SUCCESS_RESULT_JSON = "{\"message\":\"\",\"resultCode\":0}";
    private static final int JSON_BUILDER_INITIAL_CAPACITY = 256;
    private static final boolean LOG_MEMBER_EVENTS = false;
    private static final boolean LOG_UNITY_PAYLOADS = false;
    private static final int MAX_RETAINED_JSON_BUILDER_CAPACITY = 4096;
    public static final int PERMISSION_REQUEST_CODE = 198;
    private static final String SDK_UNITY_OBJECT_NAME = "VodkaHandler";
    public static Activity gameActivity;
    private static boolean memberSyncRunning;
    private static final Gson GSON = new Gson();
    private static String currentAccountId = "";
    private static final Handler memberSyncHandler = new Handler(Looper.getMainLooper());
    private static final Set<String> knownMemberIds = new LinkedHashSet();
    private static final Set<String> currentMemberIdBuffer = new LinkedHashSet();
    private static final Map<String, String> memberPlatforms = new LinkedHashMap();
    private static final ThreadLocal<StringBuilder> jsonBuilder = new a();
    private static final Runnable memberSyncRunnable = new b();

    @Keep
    private static class MuteUserUnityPayload {

        @SerializedName("isMute")
        public boolean isMute;

        @SerializedName("message")
        public String message;

        @SerializedName("resultCode")
        public int resultCode;

        @SerializedName("userIds")
        public List<String> userIds;

        private MuteUserUnityPayload() {
        }
    }

    @Keep
    private static class PcmDumpUploadUnityPayload {

        @SerializedName("message")
        public String message;

        @SerializedName("status")
        public String status;

        private PcmDumpUploadUnityPayload() {
        }
    }

    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder(VodkaUnity.JSON_BUILDER_INITIAL_CAPACITY);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VodkaUnity.memberSyncRunning) {
                VodkaUnity.syncCurrentMembersToUnity();
                VodkaUnity.memberSyncHandler.postDelayed(this, 1000L);
            }
        }
    }

    class c implements InterfaceC0785a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f11648a;

        c() {
        }

        private void l(String str, List list) {
            if (this.f11648a) {
                VodkaUnity.sendMemberJoinsToUnity(list);
                return;
            }
            this.f11648a = true;
            VodkaUnity.sendJoinSuccessToUnity(str, list);
            VodkaUnity.startMemberSync();
        }

        private void m(String str, List list) {
            if (this.f11648a) {
                VodkaUnity.sendMemberJoinDetailsToUnity(list);
                return;
            }
            this.f11648a = true;
            VodkaUnity.sendJoinSuccessDetailToUnity(str, list);
            VodkaUnity.startMemberSync();
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void a(ReconnectResult reconnectResult) {
            VodkaUnity.sendToGame(MsgType.OnReconnectResult, reconnectResult);
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void b() {
            VodkaUnity.sendToGame(MsgType.OnStartReconnect, new BaseResult(0, "Start Reconnect"));
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void c(String str, String str2) {
            VodkaUnity.sendMemberJoinToUnity(str, str2);
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void d(String str, MemberEventType memberEventType) {
            String str2;
            if (memberEventType == null || memberEventType == MemberEventType.JOIN) {
                return;
            }
            if (memberEventType == MemberEventType.LEAVE) {
                VodkaUnity.knownMemberIds.remove(str);
                VodkaUnity.memberPlatforms.remove(str);
                str2 = VodkaUnity.getCurrentChannelId();
            } else {
                str2 = "";
            }
            VodkaUnity.sendMemberEventToUnity(str2, str, null, memberEventType.getValue());
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void e(BaseResult baseResult) {
            VodkaUnity.sendToGame(MsgType.OnChannelResumeResult, baseResult);
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void f(String str, List list) {
            l(str, list);
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void g(String str) {
            VodkaUnity.stopMemberSync();
            VodkaUnity.sendToGame(MsgType.OnLeaveChannel, str);
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void h(String str, List list) {
            m(str, list);
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void i(int i5, String str) {
            VodkaUnity.stopMemberSync();
            VodkaUnity.sendToGame(MsgType.OnJoinResult, new BaseResult(i5, str));
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void j(BaseResult baseResult) {
            VodkaUnity.sendToGame(MsgType.OnChannelPauseResult, baseResult);
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void k(int i5, String str) {
            VodkaUnity.sendToGame(MsgType.OnKickoff, new BaseResult(i5, str));
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void onError(int i5, String str) {
            O8.a.b("VodkaUnity Error occurred: %s, message: %s", new Object[]{Integer.valueOf(i5), str});
            VodkaUnity.sendToGame(MsgType.OnChannelError, new BaseResult(i5, str));
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void onSpeakingStart() {
            VodkaUnity.sendJsonToGame(MsgType.OnSpeakingStart, VodkaUnity.EMPTY_SUCCESS_RESULT_JSON);
        }

        @Override // com.garena.android.vodka.InterfaceC0785a
        public void onSpeakingStop() {
            VodkaUnity.sendJsonToGame(MsgType.OnSpeakingStop, VodkaUnity.EMPTY_SUCCESS_RESULT_JSON);
        }
    }

    class d implements InterfaceC0788d {
        d() {
        }

        @Override // com.garena.android.vodka.InterfaceC0788d
        public void a(InterfaceC0788d.a aVar, String str) {
            VodkaUnity.sendPcmDumpUploadStatusToUnity(aVar, str);
        }
    }

    public static void CheckAndJoinChannel(String str) {
        if (androidx.core.content.b.a(gameActivity, "android.permission.RECORD_AUDIO") != 0) {
            AbstractC0471b.v(gameActivity, new String[]{"android.permission.RECORD_AUDIO"}, PERMISSION_REQUEST_CODE);
        } else {
            JoinChannel(str);
        }
    }

    public static void Configure(String str, String str2, String str3, VodkaConfig vodkaConfig) {
        Activity activity = UnityPlayer.currentActivity;
        gameActivity = activity;
        if (activity == null) {
            O8.a.b("VodkaUnity.init: gameActivity is null", new Object[0]);
            sendToGame(MsgType.OnConfigResult, new BaseResult(ErrorCode.INTERNAL_ERROR.getCode(), "Game activity is null"));
            return;
        }
        O8.a.d("VodkaUnity Configure: appKey=%s, accountId=%s", new Object[]{str, str3});
        currentAccountId = str3 != null ? str3 : "";
        resetKnownMembers();
        VodkaSDK.getInstance().init(gameActivity, vodkaConfig);
        VodkaSDK.getInstance().login(str3, new InterfaceC0786b() { // from class: com.garena.android.vodka.M
            @Override // com.garena.android.vodka.InterfaceC0786b
            public final void a(int i5, String str4) {
                VodkaUnity.sendToGame(MsgType.OnConfigResult, new BaseResult(i5, str4));
            }
        });
    }

    public static String GetAlgorithmInfo() {
        try {
            VodkaSDK vodkaSDK = VodkaSDK.getInstance();
            StringBuilder sb = new StringBuilder();
            sb.append("=== Vodka Algorithm Info ===\n");
            sb.append("Mic Enabled: ");
            sb.append(vodkaSDK.isMicrophoneEnabled());
            sb.append("\n");
            sb.append("Speaker On: ");
            sb.append(vodkaSDK.isSpeakerphoneOn());
            sb.append("\n");
            sb.append("Channel ID: ");
            sb.append(getCurrentChannelId());
            sb.append("\n");
            sb.append("SDK Version: ");
            sb.append(GetSdkVersion());
            sb.append("\n");
            sb.append("PCM Dump Enabled: ");
            sb.append(vodkaSDK.isPcmDumpEnable());
            sb.append("\n");
            sb.append("PCM Dump Exist: ");
            sb.append(vodkaSDK.isPcmDumpFilesExist());
            sb.append("\n");
            sb.append("Voice Server IP: ");
            sb.append(vodkaSDK.getVoiceServerIp());
            sb.append("\n");
            sb.append("Voice Server Port: ");
            sb.append(vodkaSDK.getVoiceServerPort());
            sb.append("\n");
            sb.append("\n=== SDK Algorithm Info ===\n");
            String algorithmInfo = vodkaSDK.getAlgorithmInfo();
            if (algorithmInfo != null) {
                if (algorithmInfo.isEmpty()) {
                }
                sb.append(algorithmInfo);
                String sb2 = sb.toString();
                O8.a.d("VodkaUnity GetAlgorithmInfo: %s", new Object[]{sb2});
                return sb2;
            }
            algorithmInfo = "Algorithm info is empty. Please call after SDK init/join.";
            sb.append(algorithmInfo);
            String sb22 = sb.toString();
            O8.a.d("VodkaUnity GetAlgorithmInfo: %s", new Object[]{sb22});
            return sb22;
        } catch (Exception e5) {
            O8.a.c(e5, "VodkaUnity GetAlgorithmInfo failed", new Object[0]);
            return "Error: " + e5.getMessage();
        }
    }

    public static String GetCurrentMemberIds() {
        try {
            List<String> currentMemberIds = VodkaSDK.getInstance().getCurrentMemberIds();
            if (currentMemberIds != null && !currentMemberIds.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (String str : currentMemberIds) {
                    if (!isNullOrEmpty(str)) {
                        if (sb.length() > 0) {
                            sb.append('\n');
                        }
                        sb.append(str);
                    }
                }
                String sb2 = sb.toString();
                O8.a.d("VodkaUnity GetCurrentMemberIds: %s", new Object[]{sb2.replace('\n', ',')});
                return sb2;
            }
            O8.a.d("VodkaUnity GetCurrentMemberIds: empty", new Object[0]);
            return "";
        } catch (Exception e5) {
            O8.a.c(e5, "VodkaUnity GetCurrentMemberIds failed", new Object[0]);
            return "";
        }
    }

    public static String GetCurrentMemberInfos() {
        try {
            List<String> currentMemberIds = VodkaSDK.getInstance().getCurrentMemberIds();
            if (currentMemberIds != null && !currentMemberIds.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (String str : currentMemberIds) {
                    if (!isNullOrEmpty(str)) {
                        if (sb.length() > 0) {
                            sb.append('\n');
                        }
                        String str2 = memberPlatforms.get(str);
                        sb.append(str);
                        sb.append('\t');
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                    }
                }
                String sb2 = sb.toString();
                O8.a.d("VodkaUnity GetCurrentMemberInfos: %s", new Object[]{sb2.replace('\n', ',')});
                return sb2;
            }
            O8.a.d("VodkaUnity GetCurrentMemberInfos: empty", new Object[0]);
            return "";
        } catch (Exception e5) {
            O8.a.c(e5, "VodkaUnity GetCurrentMemberInfos failed", new Object[0]);
            return "";
        }
    }

    public static String[] GetEffectiveJoinRoomParams() {
        try {
            Map<String, String> effectiveJoinRoomParams = VodkaSDK.getInstance().getEffectiveJoinRoomParams();
            if (effectiveJoinRoomParams != null && !effectiveJoinRoomParams.isEmpty()) {
                String[] strArr = new String[effectiveJoinRoomParams.size() * 2];
                int i5 = 0;
                for (Map.Entry<String, String> entry : effectiveJoinRoomParams.entrySet()) {
                    int i6 = i5 + 1;
                    strArr[i5] = entry.getKey();
                    i5 += 2;
                    strArr[i6] = entry.getValue();
                }
                return strArr;
            }
            return new String[0];
        } catch (Exception e5) {
            O8.a.c(e5, "VodkaUnity GetEffectiveJoinRoomParams failed", new Object[0]);
            return new String[0];
        }
    }

    public static String GetSdkLogContent(int i5) {
        try {
            Activity activity = gameActivity;
            if (activity == null) {
                return "gameActivity is null";
            }
            File externalFilesDir = activity.getExternalFilesDir(null);
            File filesDir = gameActivity.getFilesDir();
            File findFileRecursive = findFileRecursive(externalFilesDir, "vodka_sdk.log");
            if (findFileRecursive == null) {
                findFileRecursive = findFileRecursive(filesDir, "vodka_sdk.log");
            }
            if (findFileRecursive == null) {
                StringBuilder sb = new StringBuilder();
                sb.append("No vodka_sdk.log found\n\n");
                sb.append("Timber.treeCount: ");
                sb.append(O8.a.g());
                sb.append("\n");
                sb.append("== externalFilesDir ==\n");
                listAllFiles(externalFilesDir, sb, "  ");
                sb.append("\n== filesDir ==\n");
                listAllFiles(filesDir, sb, "  ");
                return sb.toString();
            }
            LinkedList linkedList = new LinkedList();
            BufferedReader bufferedReader = new BufferedReader(new FileReader(findFileRecursive));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                linkedList.add(readLine);
                if (linkedList.size() > i5) {
                    linkedList.removeFirst();
                }
            }
            bufferedReader.close();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(findFileRecursive.getName());
            sb2.append(" (");
            sb2.append(findFileRecursive.length() / 1024);
            sb2.append(" KB)\n\n");
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
                sb2.append("\n");
            }
            return sb2.toString();
        } catch (Exception e5) {
            return "Failed to read SDK log: " + e5.getMessage();
        }
    }

    public static String GetSdkVersion() {
        String sdkVersion = VodkaSDK.getInstance().getSdkVersion();
        return sdkVersion != null ? sdkVersion : "";
    }

    public static String GetVoiceServerIp() {
        try {
            return VodkaSDK.getInstance().getVoiceServerIp();
        } catch (Exception unused) {
            return null;
        }
    }

    public static int GetVoiceServerPort() {
        return VodkaSDK.getInstance().getVoiceServerPort();
    }

    public static void JoinChannel(String str) {
        JoinChannel(str, 0);
    }

    public static void LeaveChannel() {
        O8.a.a("VodkaUnity LeaveChannel", new Object[0]);
        stopMemberSync();
        VodkaSDK.getInstance().leaveRoom();
    }

    public static void MicControl(boolean z5) {
        Activity activity = gameActivity;
        if (activity == null) {
            O8.a.b("VodkaUnity MicControl: gameActivity is null, please call Configure first", new Object[0]);
            return;
        }
        if (z5 && androidx.core.content.b.a(activity, "android.permission.RECORD_AUDIO") != 0) {
            AbstractC0471b.v(gameActivity, new String[]{"android.permission.RECORD_AUDIO"}, PERMISSION_REQUEST_CODE);
            O8.a.b("VodkaUnity MicControl: RECORD_AUDIO permission not granted, requested permission", new Object[0]);
        } else {
            O8.a.d("VodkaUnity MicControl: microphone usable=%s, enable=%s", new Object[]{Boolean.valueOf(P2.h.c(gameActivity)), Boolean.valueOf(z5)});
            VodkaSDK.getInstance().micControl(z5);
            O8.a.d("VodkaUnity MicControl: sdk microphone enabled=%s", new Object[]{Boolean.valueOf(VodkaSDK.getInstance().isMicrophoneEnabled())});
        }
    }

    public static void MuteOther(final boolean z5, final String[] strArr) {
        O8.a.a("VodkaUnity MuteUser: mute=%s, userIds=%s", new Object[]{Boolean.valueOf(z5), Arrays.toString(strArr)});
        VodkaSDK.getInstance().muteUser(Arrays.asList(strArr), z5, new InterfaceC0787c() { // from class: com.garena.android.vodka.L
            @Override // com.garena.android.vodka.InterfaceC0787c
            public final void a(boolean z6, String str) {
                VodkaUnity.sendMuteUserResultToUnity(z6, str, z5, Arrays.asList(strArr));
            }
        });
    }

    public static void Report(String str) {
        O8.a.a("VodkaUnity Report: userId=%s", new Object[]{str});
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        VodkaSDK.getInstance().reportUser(arrayList);
    }

    public static void ReportUser(String[] strArr) {
        O8.a.a("VodkaUnity ReportUser: userIds=%s", new Object[]{Arrays.toString(strArr)});
        VodkaSDK.getInstance().reportUser(Arrays.asList(strArr));
    }

    public static void SetPlayVolume(float f5) {
        O8.a.a("VodkaUnity setPlayVolume: volume=%s", new Object[]{Float.valueOf(f5)});
        VodkaSDK.getInstance().setPlayVolume(f5);
    }

    public static void SetReleaseMicWhenMute(boolean z5) {
        O8.a.a("VodkaUnity SetReleaseMicWhenMute: enabled=%s", new Object[]{Boolean.valueOf(z5)});
        VodkaSDK.getInstance().setReleaseMicWhenMute(z5);
    }

    public static void SetUserVolume(String str, float f5) {
        O8.a.a("VodkaUnity setUserVolume: userId=%s, volume=%s", new Object[]{str, Float.valueOf(f5)});
        if (str == null || str.isEmpty()) {
            O8.a.b("VodkaUnity setUserVolume: userId is null or empty, skipping call", new Object[0]);
        } else {
            VodkaSDK.getInstance().setUserVolume(str, f5);
        }
    }

    public static void SetVoiceReceivers(boolean z5, String[] strArr) {
        O8.a.a("VodkaUnity setReceivers: isAll=%s, userIds=%s", new Object[]{Boolean.valueOf(z5), Arrays.toString(strArr)});
        VodkaSDK.getInstance().setVoiceReceivers(Arrays.asList(strArr), z5);
    }

    public static void SpeakerControl(boolean z5) {
        O8.a.a("VodkaUnity SpeakerControl: enable=%s", new Object[]{Boolean.valueOf(z5)});
        VodkaSDK.getInstance().setSpeakerphoneOn(z5);
    }

    private static void appendJoinResultPrefix(StringBuilder sb, String str) {
        sb.append("{\"resultCode\":");
        sb.append(0);
        sb.append(",\"message\":\"\",\"channelInfo\":{\"channelID\":");
        appendJsonString(sb, nonNullString(str));
        sb.append("},\"members\":[");
    }

    private static void appendJsonString(StringBuilder sb, String str) {
        if (str == null) {
            sb.append("null");
            return;
        }
        sb.append('\"');
        for (int i5 = 0; i5 < str.length(); i5++) {
            char charAt = str.charAt(i5);
            if (charAt == '\f') {
                sb.append("\\f");
            } else if (charAt == '\r') {
                sb.append("\\r");
            } else if (charAt == '\"') {
                sb.append("\\\"");
            } else if (charAt != '\\') {
                switch (charAt) {
                    case '\b':
                        sb.append("\\b");
                        break;
                    case '\t':
                        sb.append("\\t");
                        break;
                    case '\n':
                        sb.append("\\n");
                        break;
                    default:
                        if (charAt <= 31) {
                            sb.append("\\u");
                            String hexString = Integer.toHexString(charAt);
                            for (int length = hexString.length(); length < 4; length++) {
                                sb.append('0');
                            }
                            sb.append(hexString);
                            break;
                        } else {
                            sb.append(charAt);
                            break;
                        }
                }
            } else {
                sb.append("\\\\");
            }
        }
        sb.append('\"');
    }

    private static void appendUnityMemberRow(StringBuilder sb, String str, String str2) {
        sb.append("{\"memberID\":");
        appendJsonString(sb, nonNullString(str));
        if (!isNullOrEmpty(str2)) {
            sb.append(",\"platform\":");
            appendJsonString(sb, str2);
        }
        sb.append('}');
    }

    public static boolean cancelPcmDumpUploadFiles() {
        try {
            return VodkaSDK.getInstance().cancelPcmDumpUploadFiles();
        } catch (Exception e5) {
            O8.a.c(e5, "VodkaUnity cancelPcmDumpUploadFiles failed", new Object[0]);
            return false;
        }
    }

    private static String channelEnvTypeName(int i5) {
        return i5 == 1 ? "COMPLEX" : "SIMPLE";
    }

    private static ChannelEnvType channelEnvTypeValue(int i5) {
        return i5 == 1 ? ChannelEnvType.COMPLEX : ChannelEnvType.SIMPLE;
    }

    public static boolean deletePcmDumpFiles() {
        try {
            return VodkaSDK.getInstance().deletePcmDumpFiles();
        } catch (Exception e5) {
            O8.a.c(e5, "VodkaUnity deletePcmDumpFiles failed", new Object[0]);
            return false;
        }
    }

    public static boolean dumpThreadStates(String str) {
        if (str == null) {
            str = "";
        }
        try {
            boolean dumpThreadStates = VodkaSDK.getInstance().dumpThreadStates(str);
            O8.a.d("VodkaUnity dumpThreadStates: dumped=%s, reason=%s", new Object[]{Boolean.valueOf(dumpThreadStates), str});
            return dumpThreadStates;
        } catch (Exception e5) {
            O8.a.c(e5, "VodkaUnity dumpThreadStates failed: reason=%s", new Object[]{str});
            return false;
        }
    }

    private static File findFileRecursive(File file, String str) {
        File findFileRecursive;
        if (file != null && file.exists()) {
            File file2 = new File(file, str);
            if (file2.exists()) {
                return file2;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file3 : listFiles) {
                    if (file3.isDirectory() && (findFileRecursive = findFileRecursive(file3, str)) != null) {
                        return findFileRecursive;
                    }
                }
            }
        }
        return null;
    }

    public static Object getAverageTrafficStats() {
        try {
            return VodkaSDK.getInstance().getAverageTrafficStats();
        } catch (Exception e5) {
            O8.a.c(e5, "VodkaUnity getAverageTrafficStats failed", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getCurrentChannelId() {
        String currentChannelId = VodkaSDK.getInstance().getCurrentChannelId();
        return currentChannelId != null ? currentChannelId : "";
    }

    public static boolean isMicrophoneEnabled() {
        boolean isMicrophoneEnabled = VodkaSDK.getInstance().isMicrophoneEnabled();
        O8.a.a("VodkaUnity isMicrophoneEnabled: %s", new Object[]{Boolean.valueOf(isMicrophoneEnabled)});
        return isMicrophoneEnabled;
    }

    private static boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty();
    }

    public static boolean isPcmDumpEnabled() {
        try {
            return VodkaSDK.getInstance().isPcmDumpEnable();
        } catch (Exception e5) {
            O8.a.c(e5, "VodkaUnity isPcmDumpEnabled failed", new Object[0]);
            return false;
        }
    }

    public static boolean isPcmDumpFilesExist() {
        try {
            return VodkaSDK.getInstance().isPcmDumpFilesExist();
        } catch (Exception e5) {
            O8.a.c(e5, "VodkaUnity isPcmDumpFilesExist failed", new Object[0]);
            return false;
        }
    }

    public static boolean isSpeakerphoneOn() {
        boolean isSpeakerphoneOn = VodkaSDK.getInstance().isSpeakerphoneOn();
        O8.a.a("VodkaUnity isSpeakerphoneOn: %s", new Object[]{Boolean.valueOf(isSpeakerphoneOn)});
        return isSpeakerphoneOn;
    }

    private static void listAllFiles(File file, StringBuilder sb, String str) {
        if (file == null || !file.exists()) {
            sb.append(str);
            sb.append("(not exists)\n");
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null || listFiles.length == 0) {
            sb.append(str);
            sb.append("(empty)\n");
            return;
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                sb.append(str);
                sb.append("[DIR] ");
                sb.append(file2.getName());
                sb.append("/\n");
                listAllFiles(file2, sb, str + "  ");
            } else {
                sb.append(str);
                sb.append(file2.getName());
                sb.append(" (");
                sb.append(file2.length());
                sb.append(" bytes)\n");
            }
        }
    }

    private static String nonNullString(String str) {
        return str != null ? str : "";
    }

    private static String normalizePlatform(String str) {
        if (isNullOrEmpty(str)) {
            return null;
        }
        return str.toUpperCase(Locale.ROOT);
    }

    private static StringBuilder obtainJsonBuilder(int i5) {
        ThreadLocal<StringBuilder> threadLocal = jsonBuilder;
        StringBuilder sb = threadLocal.get();
        if (sb.capacity() > 4096) {
            StringBuilder sb2 = new StringBuilder(Math.max(JSON_BUILDER_INITIAL_CAPACITY, i5));
            threadLocal.set(sb2);
            return sb2;
        }
        sb.setLength(0);
        if (sb.capacity() < i5) {
            sb.ensureCapacity(i5);
        }
        return sb;
    }

    public static int pauseChannel() {
        O8.a.a("VodkaUnity pauseChannel", new Object[0]);
        return VodkaSDK.getInstance().pauseChannel();
    }

    private static void rememberMemberId(String str) {
        if (isNullOrEmpty(str)) {
            return;
        }
        knownMemberIds.add(str);
    }

    private static void rememberMemberPlatform(String str, String str2) {
        if (isNullOrEmpty(str) || isNullOrEmpty(str2)) {
            return;
        }
        memberPlatforms.put(str, normalizePlatform(str2));
    }

    private static void resetKnownMembers() {
        knownMemberIds.clear();
        memberPlatforms.clear();
        rememberMemberId(currentAccountId);
    }

    public static int resumeChannel() {
        O8.a.a("VodkaUnity resumeChannel", new Object[0]);
        return VodkaSDK.getInstance().resumeChannel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendJoinSuccessDetailToUnity(String str, List<VoiceAccountInfo> list) {
        StringBuilder obtainJsonBuilder = obtainJsonBuilder(((list != null ? list.size() : 0) * 80) + 128);
        appendJoinResultPrefix(obtainJsonBuilder, str);
        if (list != null) {
            Iterator<VoiceAccountInfo> it = list.iterator();
            boolean z5 = true;
            while (it.hasNext()) {
                VoiceAccountInfo next = it.next();
                String nonNullString = next != null ? nonNullString(next.getAccountId()) : "";
                String normalizePlatform = next != null ? normalizePlatform(next.getPlatform()) : null;
                rememberMemberId(nonNullString);
                rememberMemberPlatform(nonNullString, normalizePlatform);
                if (!z5) {
                    obtainJsonBuilder.append(',');
                }
                appendUnityMemberRow(obtainJsonBuilder, nonNullString, normalizePlatform);
                z5 = false;
            }
        }
        obtainJsonBuilder.append("]}");
        sendJsonToGame(MsgType.OnJoinResult, obtainJsonBuilder.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendJoinSuccessToUnity(String str, List<String> list) {
        StringBuilder obtainJsonBuilder = obtainJsonBuilder(((list != null ? list.size() : 0) * 64) + 128);
        appendJoinResultPrefix(obtainJsonBuilder, str);
        if (list != null) {
            Iterator<String> it = list.iterator();
            boolean z5 = true;
            while (it.hasNext()) {
                String nonNullString = nonNullString(it.next());
                String str2 = memberPlatforms.get(nonNullString);
                rememberMemberId(nonNullString);
                if (!z5) {
                    obtainJsonBuilder.append(',');
                }
                appendUnityMemberRow(obtainJsonBuilder, nonNullString, str2);
                z5 = false;
            }
        }
        obtainJsonBuilder.append("]}");
        sendJsonToGame(MsgType.OnJoinResult, obtainJsonBuilder.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendJsonToGame(MsgType msgType, String str) {
        sendJsonToUnity(msgType.name(), str);
    }

    private static void sendJsonToUnity(String str, String str2) {
        UnityPlayer.UnitySendMessage(SDK_UNITY_OBJECT_NAME, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendMemberEventToUnity(String str, String str2, String str3, int i5) {
        StringBuilder obtainJsonBuilder = obtainJsonBuilder(128);
        obtainJsonBuilder.append("{\"channelId\":");
        appendJsonString(obtainJsonBuilder, nonNullString(str));
        obtainJsonBuilder.append(",\"member\":");
        appendUnityMemberRow(obtainJsonBuilder, str2, str3);
        obtainJsonBuilder.append(",\"eventType\":");
        obtainJsonBuilder.append(i5);
        obtainJsonBuilder.append('}');
        sendJsonToGame(MsgType.OnMemberChange, obtainJsonBuilder.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendMemberJoinDetailsToUnity(List<VoiceAccountInfo> list) {
        String accountId;
        if (list == null) {
            return;
        }
        for (VoiceAccountInfo voiceAccountInfo : list) {
            if (voiceAccountInfo != null && ((accountId = voiceAccountInfo.getAccountId()) == null || !accountId.equals(currentAccountId))) {
                sendMemberJoinToUnity(accountId, voiceAccountInfo.getPlatform());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendMemberJoinToUnity(String str, String str2) {
        String nonNullString = nonNullString(str);
        String normalizePlatform = normalizePlatform(str2);
        rememberMemberId(nonNullString);
        rememberMemberPlatform(nonNullString, normalizePlatform);
        sendMemberEventToUnity(getCurrentChannelId(), nonNullString, normalizePlatform, MemberEventType.JOIN.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendMemberJoinsToUnity(List<String> list) {
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (str == null || !str.equals(currentAccountId)) {
                sendMemberJoinToUnity(str, memberPlatforms.get(nonNullString(str)));
            }
        }
    }

    private static void sendMemberLeaveToUnity(String str) {
        sendMemberEventToUnity(getCurrentChannelId(), str, null, MemberEventType.LEAVE.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendMuteUserResultToUnity(boolean z5, String str, boolean z6, List<String> list) {
        MuteUserUnityPayload muteUserUnityPayload = new MuteUserUnityPayload();
        muteUserUnityPayload.resultCode = z5 ? ErrorCode.SUCCESS.getCode() : ErrorCode.TCP_MESSAGE_SEND_FAILED.getCode();
        if (str == null) {
            str = "";
        }
        muteUserUnityPayload.message = str;
        muteUserUnityPayload.isMute = z6;
        muteUserUnityPayload.userIds = list;
        sendToGame(MsgType.OnMuteUserResult, muteUserUnityPayload);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendPcmDumpUploadStatusToUnity(InterfaceC0788d.a aVar, String str) {
        PcmDumpUploadUnityPayload pcmDumpUploadUnityPayload = new PcmDumpUploadUnityPayload();
        if (aVar == null) {
            aVar = InterfaceC0788d.a.FAILED;
        }
        pcmDumpUploadUnityPayload.status = aVar.name();
        if (str == null) {
            str = "";
        }
        pcmDumpUploadUnityPayload.message = str;
        sendToUnity("OnPcmDumpUploadStatus", pcmDumpUploadUnityPayload);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendToGame(MsgType msgType, Object obj) {
        sendToUnity(msgType.name(), obj);
    }

    private static void sendToUnity(String str, Object obj) {
        sendJsonToUnity(str, GSON.toJson(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startMemberSync() {
        if (memberSyncRunning) {
            return;
        }
        memberSyncRunning = true;
        Handler handler = memberSyncHandler;
        Runnable runnable = memberSyncRunnable;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void stopMemberSync() {
        memberSyncRunning = false;
        memberSyncHandler.removeCallbacks(memberSyncRunnable);
        resetKnownMembers();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void syncCurrentMembersToUnity() {
        try {
            List<String> currentMemberIds = VodkaSDK.getInstance().getCurrentMemberIds();
            if (currentMemberIds != null) {
                currentMemberIdBuffer.clear();
                for (String str : currentMemberIds) {
                    if (!isNullOrEmpty(str)) {
                        currentMemberIdBuffer.add(str);
                        if (!knownMemberIds.contains(str)) {
                            sendMemberJoinToUnity(str, null);
                        }
                    }
                }
                Iterator<String> it = knownMemberIds.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!next.equals(currentAccountId) && !currentMemberIdBuffer.contains(next)) {
                        it.remove();
                        memberPlatforms.remove(next);
                        sendMemberLeaveToUnity(next);
                    }
                }
            }
        } catch (Exception e5) {
            O8.a.c(e5, "VodkaUnity syncCurrentMembersToUnity failed", new Object[0]);
        } finally {
            currentMemberIdBuffer.clear();
        }
    }

    public static boolean uploadPcmDumpFiles() {
        try {
            boolean uploadPcmDumpFiles = VodkaSDK.getInstance().uploadPcmDumpFiles(new d());
            if (uploadPcmDumpFiles) {
                return uploadPcmDumpFiles;
            }
            O8.a.h("VodkaUnity uploadPcmDumpFiles did not start; waiting for SDK status callback", new Object[0]);
            return uploadPcmDumpFiles;
        } catch (Exception e5) {
            O8.a.c(e5, "VodkaUnity uploadPcmDumpFiles failed", new Object[0]);
            sendPcmDumpUploadStatusToUnity(InterfaceC0788d.a.FAILED, e5.getMessage());
            return false;
        }
    }

    public static void JoinChannel(String str, int i5) {
        Activity activity = gameActivity;
        if (activity == null) {
            O8.a.b("VodkaUnity JoinChannel: gameActivity is null, please call Configure first", new Object[0]);
            sendToGame(MsgType.OnJoinResult, new BaseResult(ErrorCode.INTERNAL_ERROR.getCode(), "Game activity is null, please call Configure first"));
        } else {
            O8.a.d("VodkaUnity JoinChannel: microphone usable=%s, channelEnvType=%s", new Object[]{Boolean.valueOf(P2.h.c(activity)), channelEnvTypeName(i5)});
            VodkaSDK.getInstance().joinRoom(str, ChannelType.SFU, channelEnvTypeValue(i5), new c());
        }
    }
}
