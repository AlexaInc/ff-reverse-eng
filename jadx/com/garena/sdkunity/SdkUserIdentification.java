package com.garena.sdkunity;

import com.beetalk.sdk.X;
import com.beetalk.sdk.registration.model.h;
import com.beetalk.sdk.registration.model.j;
import com.garena.pay.android.l;
import com.google.gson.annotations.SerializedName;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SdkUserIdentification {

    /* renamed from: a, reason: collision with root package name */
    private IUserIdentificationCallback f12345a;

    private class GoogleAgeRangeInfo {

        @SerializedName("ageLower")
        public int ageLower;

        @SerializedName("ageUpper")
        public int ageUpper;

        @SerializedName("verificationStatus")
        public int verificationStatus;

        private GoogleAgeRangeInfo() {
        }
    }

    private class GoogleUserIdentificationInfo {

        @SerializedName("errorMsg")
        public String errorMsg;

        @SerializedName("flag")
        public int flag;

        @SerializedName("thirdPartyAgeGroup")
        public GoogleAgeRangeInfo thirdPartyAgeGroup;

        @SerializedName("userVerificationInfo")
        public VerificationInfo userVerificationInfo;

        private GoogleUserIdentificationInfo() {
        }
    }

    public interface IUserIdentificationCallback {
        void onRequestGoogleUserIdentification(String str);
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
        private final int f12351a;

        VerificationStatus(int i5) {
            this.f12351a = i5;
        }

        public int getValue() {
            return this.f12351a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public GoogleAgeRangeInfo d(com.beetalk.sdk.registration.model.a aVar) {
        if (aVar == null) {
            return null;
        }
        GoogleAgeRangeInfo googleAgeRangeInfo = new GoogleAgeRangeInfo();
        googleAgeRangeInfo.verificationStatus = aVar.c();
        googleAgeRangeInfo.ageLower = aVar.a() != null ? aVar.a().intValue() : -1;
        googleAgeRangeInfo.ageUpper = aVar.b() != null ? aVar.b().intValue() : -1;
        return googleAgeRangeInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VerificationInfo e(j jVar) {
        if (jVar == null) {
            return null;
        }
        VerificationInfo verificationInfo = new VerificationInfo();
        verificationInfo.flag = l.SUCCESS.b().intValue();
        f(verificationInfo, jVar);
        return verificationInfo;
    }

    private static void f(VerificationInfo verificationInfo, j jVar) {
        if (verificationInfo == null || jVar == null) {
            return;
        }
        verificationInfo.verificationStatus = g(jVar.c()).getValue();
        verificationInfo.ageGroup = jVar.a();
        verificationInfo.verifySource = jVar.d();
        verificationInfo.hasBoundGuardian = jVar.b();
    }

    private static VerificationStatus g(String str) {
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

    public void clearGoogleFakeAgeRangeResult() {
        X.v0(null);
    }

    public void requestGoogleUserIdentification(String str) {
        X.l0(SdkUnity.getGameActivity(), str, new X.e<F2.a>() { // from class: com.garena.sdkunity.SdkUserIdentification.1
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                GoogleUserIdentificationInfo googleUserIdentificationInfo = new GoogleUserIdentificationInfo();
                if (aVar.h()) {
                    h hVar = (h) aVar.j();
                    googleUserIdentificationInfo.flag = l.SUCCESS.b().intValue();
                    googleUserIdentificationInfo.errorMsg = "";
                    googleUserIdentificationInfo.userVerificationInfo = SdkUserIdentification.this.e(hVar.b());
                    googleUserIdentificationInfo.thirdPartyAgeGroup = SdkUserIdentification.this.d(hVar.a());
                } else {
                    googleUserIdentificationInfo.flag = aVar.d().b().intValue();
                    googleUserIdentificationInfo.errorMsg = aVar.e().getMessage();
                    googleUserIdentificationInfo.userVerificationInfo = null;
                    googleUserIdentificationInfo.thirdPartyAgeGroup = null;
                }
                if (SdkUserIdentification.this.f12345a == null) {
                    UnityMessage.getInstance().sendToUnity("OnRequestGoogleUserIdentification", googleUserIdentificationInfo);
                } else {
                    SdkUserIdentification.this.f12345a.onRequestGoogleUserIdentification(UnityMessage.getInstance().toJson(googleUserIdentificationInfo));
                }
            }
        });
    }

    public void setGoogleFakeAgeRangeResult(int i5, int i6, int i7) {
        X.v0(new com.beetalk.sdk.registration.model.a(i5, i6 >= 0 ? Integer.valueOf(i6) : null, i7 >= 0 ? Integer.valueOf(i7) : null));
    }

    public void setUserIdentificationCallback(IUserIdentificationCallback iUserIdentificationCallback) {
        this.f12345a = iUserIdentificationCallback;
    }
}
