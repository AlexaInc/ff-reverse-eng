package com.garena.sdkunity;

import S1.p;
import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.X;
import com.beetalk.sdk.registration.O;
import com.beetalk.sdk.registration.model.RegistrationFormResult;
import com.beetalk.sdk.registration.model.i;
import com.beetalk.sdk.registration.model.j;
import com.facebook.e;
import com.garena.pay.android.C0802d;
import com.garena.pay.android.l;
import com.google.gson.annotations.SerializedName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SdkUnity {
    private static boolean _EnableDebugLog;
    private static boolean _SensitiveLogHiding;
    private static boolean _ShouldWriteLog;
    private static boolean _ShouldWriteLogError;
    public static String appId;
    public static String appKey;
    private static Activity gameActivity;
    public static String pushAppKey;
    private IRegFormCallback iRegFormCallback;
    private Login loginMgr = new Login(this);
    private Bind bindMgr = new Bind(this);
    private OTP otpMgr = new OTP(this);

    public interface IRegFormCallback {
        void onBindGuardianEmail(String str);

        void onGetIdentificationFormRequirement(String str);

        void onGetUserVerificationInfo(String str);

        void onRegFormClosed(int i5);

        void onRegFormCompleted(String str);

        void onRegFormShown();
    }

    private class RegFormRet {

        @SerializedName("ageGroup")
        public String ageGroup;

        @SerializedName("errorCode")
        public int errorCode;

        @SerializedName("errorMsg")
        public String errorMsg;

        @SerializedName("gameMinAge")
        public int gameMinAge;

        @SerializedName("govMinAge")
        public int govMinAge;

        @SerializedName("guardianBindEnabled")
        public boolean guardianBindEnabled;

        @SerializedName("hasBoundGuardian")
        public boolean hasBoundGuardian;

        @SerializedName("identified")
        public boolean identified;

        @SerializedName("policyRegion")
        public String policyRegion;

        @SerializedName("required")
        public boolean required;

        @SerializedName("skippable")
        public boolean skippable;

        @SerializedName("skipped")
        public boolean skipped;

        @SerializedName("verificationStatus")
        public int verificationStatus;

        @SerializedName("verifyOrder")
        public String[] verifyOrder;

        @SerializedName("verifySource")
        public int verifySource;

        @SerializedName("wasFormDisplayed")
        public boolean wasFormDisplayed;

        private RegFormRet() {
        }
    }

    private class RequirementInfo {

        @SerializedName("flag")
        public int flag;

        @SerializedName("gameMinAge")
        public int gameMinAge;

        @SerializedName("govMinAge")
        public int govMinAge;

        @SerializedName("guardianBindEnabled")
        public boolean guardianBindEnabled;

        @SerializedName("policyRegion")
        public String policyRegion;

        @SerializedName("required")
        public boolean required;

        @SerializedName("skippable")
        public boolean skippable;

        @SerializedName("verifyOrder")
        public String[] verifyOrder;

        private RequirementInfo() {
        }
    }

    private class VerificationInfo {

        @SerializedName("ageGroup")
        public String ageGroup;

        @SerializedName("flag")
        public int flag;

        @SerializedName("hasBoundGuardian")
        public boolean hasBoundGuardian;

        @SerializedName("verificationStatus")
        public int verificationStatus;

        @SerializedName("verifySource")
        public int verifySource;

        private VerificationInfo() {
        }
    }

    public enum VerificationStatus {
        Unknown(0),
        VerifiedSuccess(1),
        Verifying(2),
        VerifyFailed(3),
        Unverified(4);


        /* renamed from: a, reason: collision with root package name */
        private final int f12344a;

        VerificationStatus(int i5) {
            this.f12344a = i5;
        }

        public int getValue() {
            return this.f12344a;
        }
    }

    public static void Log(String str) {
        if (ShouldLog()) {
            Log.i(Const.LogTag, str);
        }
    }

    public static void LogError(String str) {
        if (ShouldLogError()) {
            Log.e(Const.LogTag, str);
        }
    }

    public static void SetLog(boolean z5, boolean z6) {
        _ShouldWriteLog = z5;
        _ShouldWriteLogError = z6;
    }

    public static boolean ShouldLog() {
        return _EnableDebugLog && _ShouldWriteLog;
    }

    public static boolean ShouldLogError() {
        return _ShouldWriteLogError;
    }

    public static void clearFacebookUserData() {
        p.a();
    }

    public static void clearFacebookUserID() {
        p.b();
    }

    public static void enableSensitiveLogHiding(boolean z5) {
        _SensitiveLogHiding = z5;
        X.I(z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fillVerificationInfo(VerificationInfo verificationInfo, j jVar) {
        if (verificationInfo == null || jVar == null) {
            return;
        }
        verificationInfo.verificationStatus = getVerificationStatus(jVar.c()).getValue();
        verificationInfo.ageGroup = jVar.a();
        verificationInfo.verifySource = jVar.d();
        verificationInfo.hasBoundGuardian = jVar.b();
    }

    public static boolean getFacebookAdvertisingIDCollectionEnabled() {
        return e.k();
    }

    public static boolean getFacebookAutoLogAppEventsEnabled() {
        return e.p();
    }

    public static Activity getGameActivity() {
        return gameActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static VerificationStatus getVerificationStatus(String str) {
        str.getClass();
        switch (str) {
            case "VERIFIED_FAILED":
                return VerificationStatus.VerifyFailed;
            case "UNVERIFIED":
                return VerificationStatus.Unverified;
            case "VERIFYING":
                return VerificationStatus.Verifying;
            case "VERIFIED_SUCCESS":
                return VerificationStatus.VerifiedSuccess;
            default:
                return VerificationStatus.Unknown;
        }
    }

    public static void onActivityResult(Activity activity, int i5, int i6, Intent intent) {
        Log("@SdkUnity.onActivityResult: " + i5 + ": " + i6);
        if (i5 == 1001) {
            Login.onMigrateGuestResult(i6, intent);
            return;
        }
        if (i5 == 2001) {
            Login.onBackupGuestResult(i6, intent);
            return;
        }
        if (i5 == 3001) {
            Login.onAutosaveGuestResult(i6, intent);
            return;
        }
        if (i5 == 4001) {
            Login.onResetGuestResult(i6, intent);
        } else if (i5 != 4658) {
            X.X(activity, i5, i6, intent);
        } else {
            C0802d.y(intent);
        }
    }

    public static void overrideFacebookGraphAPIVersion(String str) {
        e.Y(str);
    }

    public static void setActivity(Activity activity) {
        gameActivity = activity;
    }

    public static void setEnvirment(int i5) {
        if (i5 == 0) {
            X.B(A0.e.TEST);
        } else {
            if (i5 != 1) {
                return;
            }
            X.B(A0.e.PRODUCTION);
        }
    }

    public static void setFacebookAdvertisingIDCollectionEnabled(boolean z5) {
        e.V(z5);
    }

    public static void setFacebookAutoLogAppEventsEnabled(boolean z5) {
        e.W(z5);
    }

    public static void setOverrideNewRootUrl(String str) {
        A0.f0(str);
    }

    public static void setOverrideRootUrl(String str) {
        A0.g0(str);
    }

    public void autosaveGuest() {
        this.loginMgr.autosaveGuest();
    }

    public void backupGuest() {
        this.loginMgr.backupGuest();
    }

    public void bindGuardianEmail(String str, String str2) {
        X.F(getGameActivity(), new com.beetalk.sdk.registration.model.c(str, str2), new X.e<F2.a>() { // from class: com.garena.sdkunity.SdkUnity.4
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                MSDKResult mSDKResult = new MSDKResult();
                mSDKResult.errorCode = (aVar.h() ? l.SUCCESS : aVar.d()).b().intValue();
                mSDKResult.errorMessage = (aVar.h() || aVar.e() == null) ? "" : aVar.e().getMessage();
                if (SdkUnity.this.iRegFormCallback != null) {
                    SdkUnity.this.iRegFormCallback.onBindGuardianEmail(UnityMessage.getInstance().toJson(mSDKResult));
                }
            }
        });
    }

    public void bindOrUpdatePhoneNum(String str, String str2) {
        this.otpMgr.bindOrUpdatePhoneNum(str, str2);
    }

    public void cancelRequest() {
        this.otpMgr.cancelRequest();
    }

    public void clearSwapSession() {
        this.otpMgr.clearSwapSession();
    }

    public void clearThirdPartySession() {
        this.bindMgr.clearThirdPartySession();
    }

    public void closeRegistrationForm() {
        X.H();
    }

    public void completeSwap() {
        this.otpMgr.completeSwap();
    }

    public void createBindRequest(String str, int i5, String str2) {
        this.otpMgr.createBindRequest(str, i5, str2);
    }

    public void createRebindRequest(int i5, String str) {
        this.otpMgr.createRebindRequest(i5, str);
    }

    public void createUnbindRequest() {
        this.otpMgr.createUnbindRequest();
    }

    public void enableDebugLog() {
        _EnableDebugLog = true;
        Log("open msdk debug log");
        X.j();
    }

    public void getAuthStatusInPGS() {
        this.loginMgr.getAuthStatusInPGS();
    }

    public void getBindAccountOTP(String str, int i5, String str2, int i6) {
        this.otpMgr.getBindAccountOTP(str, i5, str2, i6);
    }

    public void getBindInfo() {
        this.otpMgr.getBindInfo();
    }

    public void getBindSession(int i5) {
        this.bindMgr.getBindSession(i5);
    }

    public void getBindSessionWithRegion(int i5, String str) {
        this.bindMgr.getBindSessionWithRegion(i5, str);
    }

    public void getCurrentPGSPlayerId() {
        this.loginMgr.getCurrentPGSPlayerId();
    }

    public void getGOPDeviceID() {
        X.P(new X.e() { // from class: com.garena.sdkunity.c
            @Override // com.beetalk.sdk.plugin.b
            public final void onPluginResult(Object obj) {
                UnityMessage.getInstance().sendToUnity("OnGetGOPDeviceID", (String) obj);
            }
        });
    }

    public void getIdentificationFormRequirement(String str) {
        X.T(getGameActivity(), str, new X.e<F2.a>() { // from class: com.garena.sdkunity.SdkUnity.3
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                RequirementInfo requirementInfo = new RequirementInfo();
                requirementInfo.flag = (aVar.h() ? l.SUCCESS : aVar.d()).b().intValue();
                if (aVar.h()) {
                    com.beetalk.sdk.registration.model.d dVar = (com.beetalk.sdk.registration.model.d) aVar.j();
                    requirementInfo.required = dVar.f();
                    requirementInfo.gameMinAge = dVar.a();
                    requirementInfo.govMinAge = dVar.b();
                    requirementInfo.skippable = dVar.g();
                    requirementInfo.verifyOrder = (String[]) dVar.e().toArray(new String[0]);
                    requirementInfo.policyRegion = dVar.d();
                    requirementInfo.guardianBindEnabled = dVar.c();
                }
                if (SdkUnity.this.iRegFormCallback != null) {
                    SdkUnity.this.iRegFormCallback.onGetIdentificationFormRequirement(UnityMessage.getInstance().toJson(requirementInfo));
                }
            }
        });
    }

    public int getLoginRecord() {
        return this.loginMgr.getLoginRecord();
    }

    public void getOTP(String str, String str2) {
        this.otpMgr.getOTP(str, str2);
    }

    public void getPlatformBindingInfo() {
        this.bindMgr.getPlatformBindingInfo();
    }

    public void getPlatformBindingSession(int i5) {
        this.bindMgr.getPlatformBindingSession(i5);
    }

    public void getPlatformBindingSessionWithRegion(int i5, String str) {
        this.bindMgr.getPlatformBindingSessionWithRegion(i5, str);
    }

    public void getSwapAccountOTP(String str, int i5, String str2) {
        this.otpMgr.getSwapAccountOTP(str, i5, str2);
    }

    public void getSwapSession(int i5) {
        this.otpMgr.getSwapSession(i5);
    }

    public void getSwapSessionWithRegion(int i5, String str) {
        this.otpMgr.getSwapSessionWithRegion(i5, str);
    }

    public void getUserVerificationInfo(String str) {
        X.W(getGameActivity(), str, new X.e<F2.a>() { // from class: com.garena.sdkunity.SdkUnity.2
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                VerificationInfo verificationInfo = new VerificationInfo();
                if (aVar.h()) {
                    j jVar = (j) aVar.j();
                    verificationInfo.flag = l.SUCCESS.b().intValue();
                    SdkUnity.fillVerificationInfo(verificationInfo, jVar);
                } else {
                    verificationInfo.flag = aVar.d().b().intValue();
                    verificationInfo.verificationStatus = VerificationStatus.Unknown.getValue();
                    verificationInfo.ageGroup = "";
                    verificationInfo.verifySource = 0;
                }
                if (SdkUnity.this.iRegFormCallback == null) {
                    UnityMessage.getInstance().sendToUnity("OnGetUserVerificationInfo", verificationInfo);
                } else {
                    SdkUnity.this.iRegFormCallback.onGetUserVerificationInfo(UnityMessage.getInstance().toJson(verificationInfo));
                }
            }
        });
    }

    public void init(String str, String str2, String str3, boolean z5) {
        Log("init used activity: " + gameActivity.getClass().getSimpleName());
        appId = str;
        appKey = str2;
        pushAppKey = pushAppKey;
        X.Z(gameActivity);
        X.r0(str);
        X.s0(str2);
        X.u0("user login");
        X.B(z5 ? A0.e.PRODUCTION : A0.e.TEST);
    }

    public boolean isPlatformInstalled(int i5) {
        return X.s(getGameActivity(), i5);
    }

    public void login(int i5, boolean z5) {
        this.loginMgr.login(i5, z5);
    }

    public void loginWithRegion(int i5, boolean z5, String str) {
        this.loginMgr.loginWithRegion(i5, z5, str);
    }

    public void logout() {
        this.loginMgr.logout();
    }

    public void migrateGuest() {
        this.loginMgr.migrateGuest();
    }

    public boolean needGuestBackup() {
        return this.loginMgr.needGuestBackup();
    }

    public boolean needGuestMigration() {
        return this.loginMgr.needGuestMigration();
    }

    public void openRegistrationForm(String str, String str2, boolean z5) {
        openRegistrationFormWithIpRegion(str, "", z5);
    }

    public void openRegistrationFormWithIpRegion(String str, String str2, boolean z5) {
        X.h0(getGameActivity(), new i(str, str2, z5), new O() { // from class: com.garena.sdkunity.SdkUnity.1
            @Override // com.beetalk.sdk.registration.O
            public void onDialogClosed(int i5) {
                if (SdkUnity.this.iRegFormCallback != null) {
                    SdkUnity.this.iRegFormCallback.onRegFormClosed(i5);
                    return;
                }
                UnityMessage.getInstance().sendToUnity("OnRegFormClosed", i5 + "");
            }

            @Override // com.beetalk.sdk.registration.O
            public void onDialogShown() {
                if (SdkUnity.this.iRegFormCallback != null) {
                    SdkUnity.this.iRegFormCallback.onRegFormShown();
                } else {
                    UnityMessage.getInstance().sendToUnity("OnRegFormShown", "");
                }
            }

            @Override // com.beetalk.sdk.registration.O
            public void onResult(F2.a aVar) {
                RegFormRet regFormRet = new RegFormRet();
                if (aVar.h()) {
                    RegistrationFormResult registrationFormResult = (RegistrationFormResult) aVar.j();
                    regFormRet.errorCode = l.SUCCESS.b().intValue();
                    regFormRet.errorMsg = null;
                    regFormRet.required = registrationFormResult.B();
                    regFormRet.gameMinAge = registrationFormResult.l();
                    regFormRet.govMinAge = registrationFormResult.m();
                    regFormRet.skippable = registrationFormResult.C();
                    regFormRet.skipped = registrationFormResult.q();
                    regFormRet.identified = registrationFormResult.p();
                    regFormRet.wasFormDisplayed = registrationFormResult.z();
                    regFormRet.verificationStatus = SdkUnity.getVerificationStatus(registrationFormResult.v()).getValue();
                    regFormRet.ageGroup = registrationFormResult.i();
                    regFormRet.verifySource = registrationFormResult.y();
                    regFormRet.verifyOrder = (String[]) registrationFormResult.w().toArray(new String[0]);
                    regFormRet.policyRegion = registrationFormResult.r();
                    regFormRet.guardianBindEnabled = registrationFormResult.n();
                    regFormRet.hasBoundGuardian = registrationFormResult.o();
                } else {
                    regFormRet.errorCode = aVar.d().b().intValue();
                    regFormRet.errorMsg = aVar.e().getMessage();
                    regFormRet.verificationStatus = VerificationStatus.Unknown.getValue();
                    regFormRet.ageGroup = "";
                    regFormRet.verifySource = 0;
                }
                if (SdkUnity.this.iRegFormCallback == null) {
                    UnityMessage.getInstance().sendToUnity("OnRegFormCompleted", regFormRet);
                } else {
                    SdkUnity.this.iRegFormCallback.onRegFormCompleted(UnityMessage.getInstance().toJson(regFormRet));
                }
            }
        });
    }

    public void performPlatformBinding() {
        this.bindMgr.performPlatformBinding();
    }

    public void protectWebViewForRegistrationForm(boolean z5) {
        X.i0(z5);
    }

    public void readSessionFromPGS() {
        this.loginMgr.readSessionFromPGS();
    }

    public void requestAuthCodePGS(String str, boolean z5) {
        this.loginMgr.requestAuthCodePGS(str, z5);
    }

    public void resetGuest() {
        this.bindMgr.resetGuest();
        this.loginMgr.resetGuest();
    }

    public String restoreSwapSession() {
        return this.otpMgr.restoreSwapSession();
    }

    public void retrieveBoundPhoneNumInfo() {
        this.otpMgr.retrieveBoundPhoneNumInfo();
    }

    public void setDataDomeActivateLogger(boolean z5) {
        this.otpMgr.setDataDomeActivateLogger(z5);
    }

    public void setDataDomeSdkKey(String str) {
        this.otpMgr.setDataDomeSDKKey(str);
    }

    public void setGOPDeviceIDEnabled(boolean z5) {
        X.t0(z5);
    }

    public void setGoogleClientID(String str) {
        this.loginMgr.setGoogleClientID(str);
    }

    public void setRegFormCallback(IRegFormCallback iRegFormCallback) {
        this.iRegFormCallback = iRegFormCallback;
    }

    public void signInPGS() {
        this.loginMgr.signInPGS();
    }

    public boolean supportGuestBackup() {
        return this.loginMgr.supportGuestBackup();
    }

    public boolean supportGuestMigration() {
        return this.loginMgr.supportGuestMigration();
    }

    public void unbindPhoneNum(String str, String str2) {
        this.otpMgr.unbindPhoneNum(str, str2);
    }

    public void verifyBindAccountOTP(String str, int i5, String str2) {
        this.otpMgr.verifyBindAccountOTP(str, i5, str2);
    }

    public void verifyIdentityByOTP(String str, int i5, String str2) {
        this.otpMgr.verifyIdentityByOTP(str, i5, str2);
    }

    public void verifyIdentityByPassword(String str, int i5, String str2) {
        this.otpMgr.verifyIdentityByPassword(str, i5, str2);
    }

    public void verifyOTP(String str, String str2) {
        this.otpMgr.verifyOTP(str, str2);
    }

    public void verifySwapByOTP(String str, int i5, String str2) {
        this.otpMgr.verifySwapByOTP(str, i5, str2);
    }

    public void writeSessionToPGS() {
        this.loginMgr.writeSessionToPGS();
    }
}
