package com.garena.sdkunity;

import com.beetalk.sdk.X;
import com.beetalk.sdk.sns.r;
import com.garena.pay.android.l;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SocialMediaProfile {

    /* renamed from: a, reason: collision with root package name */
    private ICallback f12353a;

    /* renamed from: b, reason: collision with root package name */
    private HashMap f12354b = new HashMap();

    public interface ICallback {
        void onGetProfileInfo(String str);

        void onLink(String str);

        void onOpenProfile(String str);

        void onUnlink(String str);
    }

    private static class LinkResult {

        @SerializedName("errorCode")
        public int errorCode;

        @SerializedName("errorMsg")
        public String errorMsg;

        @SerializedName("profile")
        public SocialMediaProfileData profile;

        private LinkResult() {
        }
    }

    private static class OpenProfileResult {

        @SerializedName("errorCode")
        public int errorCode;

        @SerializedName("errorMsg")
        public String errorMsg;

        @SerializedName("success")
        public boolean success;

        private OpenProfileResult() {
        }
    }

    private static class ProfileInfoResult {

        @SerializedName("availablePlatformsToLink")
        public int[] availablePlatformsToLink;

        @SerializedName("errorCode")
        public int errorCode;

        @SerializedName("errorMsg")
        public String errorMsg;

        @SerializedName("profiles")
        public SocialMediaProfileData[] profiles;

        private ProfileInfoResult() {
        }
    }

    private static class SocialMediaProfileData {

        @SerializedName("deeplink")
        public String deeplink;

        @SerializedName("icon")
        public String icon;

        @SerializedName("isTokenValid")
        public boolean isTokenValid;

        @SerializedName("name")
        public String name;

        @SerializedName("platform")
        public int platform;

        @SerializedName("platformUID")
        public String platformUID;

        @SerializedName("updateTime")
        public long updateTime;

        @SerializedName("webUrl")
        public String webUrl;

        private SocialMediaProfileData() {
        }
    }

    private static class UnlinkResult {

        @SerializedName("errorCode")
        public int errorCode;

        @SerializedName("errorMsg")
        public String errorMsg;

        @SerializedName("platform")
        public int platform;

        private UnlinkResult() {
        }
    }

    public void getProfileInfo(boolean z5) {
        SdkUnity.Log("@SocialMediaProfile.getProfileInfo: refresh=" + z5);
        r.d(SdkUnity.getGameActivity(), z5, new X.e<F2.a>() { // from class: com.garena.sdkunity.SocialMediaProfile.1
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                ProfileInfoResult profileInfoResult = new ProfileInfoResult();
                if (aVar.h()) {
                    B1.b bVar = (B1.b) aVar.j();
                    profileInfoResult.errorCode = l.SUCCESS.b().intValue();
                    profileInfoResult.errorMsg = null;
                    List a5 = bVar.a();
                    profileInfoResult.availablePlatformsToLink = new int[a5.size()];
                    for (int i5 = 0; i5 < a5.size(); i5++) {
                        profileInfoResult.availablePlatformsToLink[i5] = ((Integer) a5.get(i5)).intValue();
                    }
                    List b5 = bVar.b();
                    profileInfoResult.profiles = new SocialMediaProfileData[b5.size()];
                    SocialMediaProfile.this.f12354b.clear();
                    for (int i6 = 0; i6 < b5.size(); i6++) {
                        B1.a aVar2 = (B1.a) b5.get(i6);
                        SocialMediaProfileData socialMediaProfileData = new SocialMediaProfileData();
                        socialMediaProfileData.name = aVar2.c();
                        socialMediaProfileData.platformUID = aVar2.e();
                        socialMediaProfileData.platform = aVar2.d();
                        socialMediaProfileData.icon = aVar2.b();
                        socialMediaProfileData.webUrl = aVar2.g();
                        socialMediaProfileData.deeplink = aVar2.a();
                        socialMediaProfileData.updateTime = aVar2.f();
                        socialMediaProfileData.isTokenValid = aVar2.h();
                        profileInfoResult.profiles[i6] = socialMediaProfileData;
                        SocialMediaProfile.this.f12354b.put(Integer.valueOf(aVar2.d()), aVar2);
                    }
                } else {
                    profileInfoResult.errorCode = aVar.d().b().intValue();
                    profileInfoResult.errorMsg = aVar.e() != null ? aVar.e().getMessage() : "Unknown error";
                }
                if (SocialMediaProfile.this.f12353a == null) {
                    SdkUnity.Log("@SocialMediaProfile.onGetProfileInfo: using UnityMessage fallback");
                    UnityMessage.getInstance().sendToUnity("OnGetProfileInfo", profileInfoResult);
                    return;
                }
                String json = UnityMessage.getInstance().toJson(profileInfoResult);
                SdkUnity.Log("@SocialMediaProfile.onGetProfileInfo: " + json);
                SocialMediaProfile.this.f12353a.onGetProfileInfo(json);
            }
        });
    }

    public void link(int i5) {
        SdkUnity.Log("@SocialMediaProfile.link: platform=" + i5);
        r.f(SdkUnity.getGameActivity(), i5, new X.e<F2.a>() { // from class: com.garena.sdkunity.SocialMediaProfile.4
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                LinkResult linkResult = new LinkResult();
                if (aVar.h()) {
                    B1.a aVar2 = (B1.a) aVar.j();
                    linkResult.errorCode = l.SUCCESS.b().intValue();
                    linkResult.errorMsg = null;
                    SocialMediaProfileData socialMediaProfileData = new SocialMediaProfileData();
                    socialMediaProfileData.name = aVar2.c();
                    socialMediaProfileData.platformUID = aVar2.e();
                    socialMediaProfileData.platform = aVar2.d();
                    socialMediaProfileData.icon = aVar2.b();
                    socialMediaProfileData.webUrl = aVar2.g();
                    socialMediaProfileData.deeplink = aVar2.a();
                    socialMediaProfileData.updateTime = aVar2.f();
                    socialMediaProfileData.isTokenValid = aVar2.h();
                    linkResult.profile = socialMediaProfileData;
                } else {
                    linkResult.errorCode = aVar.d().b().intValue();
                    linkResult.errorMsg = aVar.e() != null ? aVar.e().getMessage() : "Unknown error";
                    linkResult.profile = null;
                }
                if (SocialMediaProfile.this.f12353a == null) {
                    SdkUnity.Log("@SocialMediaProfile.onLink: using UnityMessage fallback");
                    UnityMessage.getInstance().sendToUnity("OnLink", linkResult);
                    return;
                }
                String json = UnityMessage.getInstance().toJson(linkResult);
                SdkUnity.Log("@SocialMediaProfile.onLink: " + json);
                SocialMediaProfile.this.f12353a.onLink(json);
            }
        });
    }

    public void openProfile(int i5) {
        SdkUnity.Log("@SocialMediaProfile.openProfile: platform=" + i5);
        B1.a aVar = (B1.a) this.f12354b.get(Integer.valueOf(i5));
        if (aVar == null) {
            SdkUnity.LogError("@SocialMediaProfile.openProfile: Profile not found for platform " + i5 + ". Call getProfileInfo first.");
            OpenProfileResult openProfileResult = new OpenProfileResult();
            openProfileResult.errorCode = 2999;
            openProfileResult.errorMsg = "Profile not found for platform " + i5 + ". Call getProfileInfo first.";
            openProfileResult.success = false;
            if (this.f12353a == null) {
                UnityMessage.getInstance().sendToUnity("OnOpenProfile", openProfileResult);
                return;
            } else {
                this.f12353a.onOpenProfile(UnityMessage.getInstance().toJson(openProfileResult));
                return;
            }
        }
        try {
            r.g(SdkUnity.getGameActivity(), aVar, new X.e<F2.a>() { // from class: com.garena.sdkunity.SocialMediaProfile.3
                @Override // com.beetalk.sdk.plugin.b
                public void onPluginResult(F2.a aVar2) {
                    OpenProfileResult openProfileResult2 = new OpenProfileResult();
                    if (aVar2.h()) {
                        openProfileResult2.errorCode = l.SUCCESS.b().intValue();
                        openProfileResult2.errorMsg = null;
                        openProfileResult2.success = ((Boolean) aVar2.j()).booleanValue();
                    } else {
                        openProfileResult2.errorCode = aVar2.d().b().intValue();
                        openProfileResult2.errorMsg = aVar2.e() != null ? aVar2.e().getMessage() : "Unknown error";
                        openProfileResult2.success = false;
                    }
                    if (SocialMediaProfile.this.f12353a == null) {
                        SdkUnity.Log("@SocialMediaProfile.onOpenProfile: using UnityMessage fallback");
                        UnityMessage.getInstance().sendToUnity("OnOpenProfile", openProfileResult2);
                        return;
                    }
                    String json = UnityMessage.getInstance().toJson(openProfileResult2);
                    SdkUnity.Log("@SocialMediaProfile.onOpenProfile: " + json);
                    SocialMediaProfile.this.f12353a.onOpenProfile(json);
                }
            });
        } catch (Exception e5) {
            SdkUnity.LogError("@SocialMediaProfile.openProfile: Failed to open profile - " + e5.getMessage());
            OpenProfileResult openProfileResult2 = new OpenProfileResult();
            openProfileResult2.errorCode = l.ERROR.b().intValue();
            openProfileResult2.errorMsg = "Failed to open profile: " + e5.getMessage();
            openProfileResult2.success = false;
            if (this.f12353a == null) {
                UnityMessage.getInstance().sendToUnity("OnOpenProfile", openProfileResult2);
            } else {
                this.f12353a.onOpenProfile(UnityMessage.getInstance().toJson(openProfileResult2));
            }
        }
    }

    public void setCallback(ICallback iCallback) {
        this.f12353a = iCallback;
    }

    public void unlink(final int i5) {
        SdkUnity.Log("@SocialMediaProfile.unlink: platform=" + i5);
        r.i(SdkUnity.getGameActivity(), i5, new X.e<F2.a>() { // from class: com.garena.sdkunity.SocialMediaProfile.2
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                UnlinkResult unlinkResult = new UnlinkResult();
                if (aVar.h()) {
                    unlinkResult.errorCode = l.SUCCESS.b().intValue();
                    unlinkResult.errorMsg = null;
                    unlinkResult.platform = ((Integer) aVar.j()).intValue();
                } else {
                    unlinkResult.errorCode = aVar.d().b().intValue();
                    unlinkResult.errorMsg = aVar.e() != null ? aVar.e().getMessage() : "Unknown error";
                    unlinkResult.platform = i5;
                }
                if (SocialMediaProfile.this.f12353a == null) {
                    SdkUnity.Log("@SocialMediaProfile.onUnlink: using UnityMessage fallback");
                    UnityMessage.getInstance().sendToUnity("OnUnlink", unlinkResult);
                    return;
                }
                String json = UnityMessage.getInstance().toJson(unlinkResult);
                SdkUnity.Log("@SocialMediaProfile.onUnlink: " + json);
                SocialMediaProfile.this.f12353a.onUnlink(json);
            }
        });
    }
}
