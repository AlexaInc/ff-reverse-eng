package com.garena.sdkunity;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.beetalk.sdk.B0;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.EnumC0695e;
import com.beetalk.sdk.X;
import com.beetalk.sdk.account.MigrateGuestActivity;
import com.beetalk.sdk.j0;
import com.beetalk.sdk.networking.model.RecallToken;
import com.beetalk.sdk.networking.model.RecallTokenResponse;
import com.beetalk.sdk.networking.model.SaveTokenResponse;
import com.beetalk.sdk.networking.s;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import p1.C2264a;
import p1.C2266c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Login implements C0755s.h {
    public static final String UnityCallback_OnGetCurrentPGSPlayerId = "OnGetCurrentPGSPlayerId";
    public static final String UnityCallback_OnRecvAuthStatusInPGS = "OnRecvAuthStatusInPGS";
    public static final String UnityCallback_OnRequestAuthCodePGS = "OnRequestAuthCodePGS";
    public static final String UnityCallback_OnSignedInPGS = "OnSignedInPGS";
    public static final String UnityCallback_ReadSessionFromkPGS = "OnReadSessionFromPGS";
    public static final String UnityCallback_WriteSessionToPGS = "OnWriteSessionToPGS";
    private final String UnityOnLogin = "OnLogin";
    private String onSessionProcessedCallback;
    SdkUnity sdkUnity;

    public static class GetCurrentPGSPlayerIdResult {

        @SerializedName("error")
        public String error;

        @SerializedName("playerId")
        public String playerId;

        public GetCurrentPGSPlayerIdResult(String str, String str2) {
            this.playerId = str;
            this.error = str2;
        }
    }

    public static class RequestAuthCodePGSResult {

        @SerializedName("authCode")
        public String authCode;

        @SerializedName("error")
        public String error;

        public RequestAuthCodePGSResult(String str, String str2) {
            this.authCode = str;
            this.error = str2;
        }
    }

    private static class SAFResult {
        public String msg;
        public int result;

        private SAFResult() {
        }
    }

    public Login(SdkUnity sdkUnity) {
        this.sdkUnity = sdkUnity;
    }

    private C2266c getLoginParams(int i5, String str) {
        if (i5 == 13) {
            return (str == null || str.length() == 0) ? new C2264a() : new C2264a(str);
        }
        return null;
    }

    public static void onAutosaveGuestResult(int i5, Intent intent) {
        SAFResult sAFResult = new SAFResult();
        sAFResult.result = 3;
        if (intent != null) {
            try {
            } catch (Throwable th) {
                sAFResult.result = 3;
                sAFResult.msg = "autosave exception: " + th.getMessage();
            }
            if (intent.hasExtra("KEY_SAF_PERMISSION_RET")) {
                sAFResult.result = intent.getIntExtra("KEY_SAF_PERMISSION_RET", 3);
                sAFResult.msg = intent.getStringExtra("KEY_SAF_EXCEPTION");
                UnityMessage.getInstance().sendToUnity("OnAutosaveGuestResult", sAFResult);
            }
        }
        sAFResult.result = 3;
        sAFResult.msg = "autosave returned null";
        UnityMessage.getInstance().sendToUnity("OnAutosaveGuestResult", sAFResult);
    }

    public static void onBackupGuestResult(int i5, Intent intent) {
        SAFResult sAFResult = new SAFResult();
        sAFResult.result = 3;
        if (intent != null) {
            try {
            } catch (Throwable th) {
                sAFResult.result = 3;
                sAFResult.msg = "backup exception: " + th.getMessage();
            }
            if (intent.hasExtra("KEY_SAF_PERMISSION_RET")) {
                sAFResult.result = intent.getIntExtra("KEY_SAF_PERMISSION_RET", 3);
                sAFResult.msg = intent.getStringExtra("KEY_SAF_EXCEPTION");
                UnityMessage.getInstance().sendToUnity("OnBackupGuestResult", sAFResult);
            }
        }
        sAFResult.result = 3;
        sAFResult.msg = "backup returned null";
        UnityMessage.getInstance().sendToUnity("OnBackupGuestResult", sAFResult);
    }

    public static void onMigrateGuestResult(int i5, Intent intent) {
        SAFResult sAFResult = new SAFResult();
        sAFResult.result = 3;
        if (intent != null) {
            try {
            } catch (Throwable th) {
                sAFResult.result = 3;
                sAFResult.msg = "migrate exception: " + th.getMessage();
            }
            if (intent.hasExtra("KEY_SAF_PERMISSION_RET")) {
                sAFResult.result = intent.getIntExtra("KEY_SAF_PERMISSION_RET", 3);
                sAFResult.msg = intent.getStringExtra("KEY_SAF_EXCEPTION");
                UnityMessage.getInstance().sendToUnity("OnMigrateGuestResult", sAFResult);
            }
        }
        sAFResult.result = 3;
        sAFResult.msg = "migrate returned null";
        UnityMessage.getInstance().sendToUnity("OnMigrateGuestResult", sAFResult);
    }

    public static void onResetGuestResult(int i5, Intent intent) {
        SAFResult sAFResult = new SAFResult();
        sAFResult.result = 3;
        if (intent != null) {
            try {
            } catch (Throwable th) {
                sAFResult.result = 3;
                sAFResult.msg = "reset exception: " + th.getMessage();
            }
            if (intent.hasExtra("KEY_SAF_PERMISSION_RET")) {
                sAFResult.result = intent.getIntExtra("KEY_SAF_PERMISSION_RET", 3);
                sAFResult.msg = intent.getStringExtra("KEY_SAF_EXCEPTION");
                UnityMessage.getInstance().sendToUnity("OnResetGuestResult", sAFResult);
            }
        }
        sAFResult.result = 3;
        sAFResult.msg = "reset returned null";
        UnityMessage.getInstance().sendToUnity("OnResetGuestResult", sAFResult);
    }

    private void requestLogin(final int i5, boolean z5, C2266c c2266c) {
        C0755s.h hVar = new C0755s.h() { // from class: com.garena.sdkunity.Login.1
            @Override // com.beetalk.sdk.C0755s.h
            public void onSessionProcessed(C0755s c0755s, Exception exc) {
                Login.this.sendSessionProcessed("OnLogin", c0755s, exc, i5);
            }
        };
        if (z5) {
            if (c2266c != null) {
                X.f0(SdkUnity.getGameActivity(), c2266c, hVar);
                return;
            } else {
                X.e0(SdkUnity.getGameActivity(), hVar);
                return;
            }
        }
        C0755s.f d5 = new C0755s.f(SdkUnity.getGameActivity()).b(SdkUnity.appId).c(SdkUnity.appKey).d(EnumC0695e.LEGACY_ENABLED);
        d5.g(Utility.getProvider(i5));
        if (i5 == 3) {
            d5.f(56227);
        } else if (i5 == 5) {
            d5.f(56228);
        } else if (i5 == 8) {
            d5.f(56230);
        } else if (i5 == 11) {
            d5.f(56232);
        }
        X.a0(d5.a());
        if (c2266c != null) {
            X.f0(SdkUnity.getGameActivity(), c2266c, hVar);
        } else {
            X.e0(SdkUnity.getGameActivity(), hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendSessionProcessed(String str, C0755s c0755s, Exception exc, int i5) {
        if (c0755s == null || c0755s.G() != B0.OPENING) {
            UnityMessage.getInstance().sendToUnity(str, LoginResp.OnSessionProcessed(c0755s, exc, i5));
        }
    }

    private static boolean stringIsNullOrEmpty(String str) {
        return str == null || str.length() <= 0;
    }

    public void autosaveGuest() {
        com.beetalk.sdk.account.b.a(SdkUnity.getGameActivity());
    }

    public void backupGuest() {
        com.beetalk.sdk.account.b.b(SdkUnity.getGameActivity());
    }

    public void getAuthStatusInPGS() {
        try {
            X.Y(SdkUnity.getGameActivity(), new X.e<F2.a>() { // from class: com.garena.sdkunity.Login.3
                @Override // com.beetalk.sdk.plugin.b
                public void onPluginResult(F2.a aVar) {
                    if (!aVar.h()) {
                        UnityMessage.getInstance().sendToUnity(Login.UnityCallback_OnRecvAuthStatusInPGS, "");
                        return;
                    }
                    Object obj = (Boolean) aVar.j();
                    UnityMessage unityMessage = UnityMessage.getInstance();
                    if (obj == null) {
                        obj = "null";
                    }
                    unityMessage.sendToUnity(Login.UnityCallback_OnRecvAuthStatusInPGS, obj);
                }
            });
        } catch (Throwable th) {
            UnityMessage.getInstance().sendToUnity(UnityCallback_OnRecvAuthStatusInPGS, th.getMessage());
        }
    }

    public void getCurrentPGSPlayerId() {
        try {
            X.O(SdkUnity.getGameActivity(), new X.e<F2.a>() { // from class: com.garena.sdkunity.Login.5
                @Override // com.beetalk.sdk.plugin.b
                public void onPluginResult(F2.a aVar) {
                    GetCurrentPGSPlayerIdResult getCurrentPGSPlayerIdResult;
                    if (aVar.h()) {
                        String str = (String) aVar.j();
                        if (str == null) {
                            str = "";
                        }
                        getCurrentPGSPlayerIdResult = new GetCurrentPGSPlayerIdResult(str, "");
                    } else {
                        getCurrentPGSPlayerIdResult = new GetCurrentPGSPlayerIdResult(null, aVar.e() != null ? aVar.e().getMessage() : "Unknown error");
                    }
                    UnityMessage.getInstance().sendToUnity(Login.UnityCallback_OnGetCurrentPGSPlayerId, getCurrentPGSPlayerIdResult);
                }
            });
        } catch (Throwable th) {
            UnityMessage.getInstance().sendToUnity(UnityCallback_OnGetCurrentPGSPlayerId, new GetCurrentPGSPlayerIdResult("", th.getMessage()));
        }
    }

    public int getLoginRecord() {
        if (X.U(SdkUnity.getGameActivity())) {
            return C0755s.w().D().intValue();
        }
        return 0;
    }

    public void login(int i5, boolean z5) {
        requestLogin(i5, z5, null);
    }

    public void loginWithRegion(int i5, boolean z5, String str) {
        requestLogin(i5, z5, getLoginParams(i5, str));
    }

    public void logout() {
        SdkUnity.getGameActivity().runOnUiThread(new Runnable() { // from class: com.garena.sdkunity.Login.2
            @Override // java.lang.Runnable
            public void run() {
                C0755s.k();
            }
        });
    }

    public void migrateGuest() {
        com.beetalk.sdk.account.b.c(SdkUnity.getGameActivity());
    }

    public boolean needGuestBackup() {
        return (stringIsNullOrEmpty(X.S()) || stringIsNullOrEmpty(X.R())) ? false : true;
    }

    public boolean needGuestMigration() {
        return stringIsNullOrEmpty(X.S()) || stringIsNullOrEmpty(X.R());
    }

    @Override // com.beetalk.sdk.C0755s.h
    public void onSessionProcessed(C0755s c0755s, Exception exc) {
        sendSessionProcessed(this.onSessionProcessedCallback, c0755s, exc, 0);
    }

    public void readSessionFromPGS() {
        try {
            X.j0(SdkUnity.getGameActivity(), new X.e<F2.a>() { // from class: com.garena.sdkunity.Login.8
                @Override // com.beetalk.sdk.plugin.b
                public void onPluginResult(F2.a aVar) {
                    List c5;
                    RecallToken recallToken;
                    if (!aVar.h()) {
                        UnityMessage.getInstance().sendToUnity(Login.UnityCallback_ReadSessionFromkPGS, "failure");
                        return;
                    }
                    RecallTokenResponse recallTokenResponse = (RecallTokenResponse) aVar.j();
                    if (recallTokenResponse == null || (c5 = recallTokenResponse.c()) == null || c5.size() <= 0 || (recallToken = (RecallToken) c5.get(0)) == null) {
                        UnityMessage.getInstance().sendToUnity(Login.UnityCallback_ReadSessionFromkPGS, "success without data");
                        return;
                    }
                    if (recallToken.c() == 0) {
                        recallToken.g(recallToken.f());
                    }
                    Login.this.onSessionProcessedCallback = Login.UnityCallback_ReadSessionFromkPGS;
                    try {
                        SdkUnity sdkUnity = Login.this.sdkUnity;
                        X.m0(SdkUnity.getGameActivity(), recallToken, Login.this);
                    } catch (Throwable th) {
                        UnityMessage.getInstance().sendToUnity(Login.UnityCallback_ReadSessionFromkPGS, th.getMessage());
                    }
                }
            });
        } catch (Throwable th) {
            UnityMessage.getInstance().sendToUnity(UnityCallback_ReadSessionFromkPGS, th.getMessage());
        }
    }

    public void requestAuthCodePGS(String str, boolean z5) {
        try {
            X.k0(SdkUnity.getGameActivity(), str, z5, new X.e<F2.a>() { // from class: com.garena.sdkunity.Login.6
                @Override // com.beetalk.sdk.plugin.b
                public void onPluginResult(F2.a aVar) {
                    RequestAuthCodePGSResult requestAuthCodePGSResult;
                    if (aVar.h()) {
                        String str2 = (String) aVar.j();
                        if (str2 == null) {
                            str2 = "";
                        }
                        requestAuthCodePGSResult = new RequestAuthCodePGSResult(str2, "");
                    } else {
                        requestAuthCodePGSResult = new RequestAuthCodePGSResult("", aVar.e() != null ? aVar.e().getMessage() : "Unknown error");
                    }
                    UnityMessage.getInstance().sendToUnity(Login.UnityCallback_OnRequestAuthCodePGS, requestAuthCodePGSResult);
                }
            });
        } catch (Throwable th) {
            UnityMessage.getInstance().sendToUnity(UnityCallback_OnRequestAuthCodePGS, new RequestAuthCodePGSResult("", th.getMessage()));
        }
    }

    public void resetGuest() {
        com.beetalk.sdk.account.b.d(SdkUnity.getGameActivity());
    }

    public void setGoogleClientID(String str) {
        j0.q(str);
    }

    public void signInPGS() {
        try {
            X.w0(SdkUnity.getGameActivity(), new X.e<F2.a>() { // from class: com.garena.sdkunity.Login.4
                @Override // com.beetalk.sdk.plugin.b
                public void onPluginResult(F2.a aVar) {
                    if (aVar.h()) {
                        UnityMessage.getInstance().sendToUnity(Login.UnityCallback_OnSignedInPGS, "");
                    } else {
                        UnityMessage.getInstance().sendToUnity(Login.UnityCallback_OnSignedInPGS, aVar.e().getMessage());
                    }
                }
            });
        } catch (Throwable th) {
            UnityMessage.getInstance().sendToUnity(UnityCallback_OnSignedInPGS, th.getMessage());
        }
    }

    public boolean supportGuestBackup() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public boolean supportGuestMigration() {
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        try {
            List<ResolveInfo> queryIntentActivities = SdkUnity.getGameActivity().getPackageManager().queryIntentActivities(MigrateGuestActivity.h(), 0);
            if (queryIntentActivities != null) {
                if (queryIntentActivities.size() > 0) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public void writeSessionToPGS() {
        try {
            X.p0(SdkUnity.getGameActivity(), new X.e<F2.a>() { // from class: com.garena.sdkunity.Login.7
                @Override // com.beetalk.sdk.plugin.b
                public void onPluginResult(F2.a aVar) {
                    if (!aVar.h()) {
                        UnityMessage.getInstance().sendToUnity(Login.UnityCallback_WriteSessionToPGS, "");
                        return;
                    }
                    SaveTokenResponse saveTokenResponse = (SaveTokenResponse) aVar.j();
                    s c5 = saveTokenResponse != null ? saveTokenResponse.c() : s.ERR_PARSE;
                    UnityMessage.getInstance().sendToUnity(Login.UnityCallback_WriteSessionToPGS, c5.b() + "");
                }
            });
        } catch (Throwable th) {
            UnityMessage.getInstance().sendToUnity(UnityCallback_WriteSessionToPGS, th.getMessage());
        }
    }
}
