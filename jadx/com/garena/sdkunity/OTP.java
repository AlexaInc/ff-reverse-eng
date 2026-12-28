package com.garena.sdkunity;

import F2.a;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.B0;
import com.beetalk.sdk.C0689b;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.EnumC0695e;
import com.beetalk.sdk.X;
import com.beetalk.sdk.account.security.model.SecurityVerifierBindInfo;
import com.beetalk.sdk.account.security.model.SwapTokenInfo;
import com.beetalk.sdk.networking.model.BaseResp;
import com.beetalk.sdk.networking.model.BoundMobileNumberResponse;
import com.beetalk.sdk.networking.s;
import com.garena.pay.android.l;
import com.google.gson.Gson;
import h1.AbstractC1527a;
import h1.EnumC1528b;
import p1.C2264a;
import p1.C2266c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class OTP implements C0755s.h {

    /* renamed from: a, reason: collision with root package name */
    private SdkUnity f12260a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12261b = "OnGetOTP";

    /* renamed from: c, reason: collision with root package name */
    private final String f12262c = "OnVerifyOTP";

    /* renamed from: d, reason: collision with root package name */
    private final String f12263d = "OnBindOrUpdatePhoneNum";

    /* renamed from: e, reason: collision with root package name */
    private final String f12264e = "OnUnbindPhoneNum";

    /* renamed from: f, reason: collision with root package name */
    private final String f12265f = "OnRetrieveBoundPhoneNumInfo";

    /* renamed from: g, reason: collision with root package name */
    private final String f12266g = "OnGetBindInfo";

    /* renamed from: h, reason: collision with root package name */
    private final String f12267h = "OnGetBindAccountOTP";

    /* renamed from: i, reason: collision with root package name */
    private final String f12268i = "OnVerifyBindAccountOTP";

    /* renamed from: j, reason: collision with root package name */
    private final String f12269j = "OnCreateBindRequest";

    /* renamed from: k, reason: collision with root package name */
    private final String f12270k = "OnCreateRebindRequest";

    /* renamed from: l, reason: collision with root package name */
    private final String f12271l = "OnCreateUnbindRequest";

    /* renamed from: m, reason: collision with root package name */
    private final String f12272m = "OnVerifyIdentityByOTP";

    /* renamed from: n, reason: collision with root package name */
    private final String f12273n = "OnVerifyIdentityByPassword";

    /* renamed from: o, reason: collision with root package name */
    private final String f12274o = "OnCancelRequest";

    /* renamed from: p, reason: collision with root package name */
    private final String f12275p = "OnGetSwapAccountOTP";

    /* renamed from: q, reason: collision with root package name */
    private final String f12276q = "OnVerifySwapByOTP";

    /* renamed from: r, reason: collision with root package name */
    private final String f12277r = "OnGetSwapSession";

    /* renamed from: s, reason: collision with root package name */
    private final String f12278s = "OnClearSwapSession";

    /* renamed from: t, reason: collision with root package name */
    private final String f12279t = "OnSwapCompleted";

    public class OTPFlowType {
        public static final int Bind = 1;
        public static final int Rebind = 2;
        public static final int Unbind = 3;
        public static final int Verify = 4;

        public OTPFlowType() {
        }
    }

    public class OTPRecipientType {
        public static final int Email = 2;
        public static final int Mobile = 1;
        public static final int WhatsApp = 3;

        public OTPRecipientType() {
        }
    }

    public OTP(SdkUnity sdkUnity) {
        this.f12260a = sdkUnity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseResp b(F2.a aVar) {
        if (!(aVar instanceof a.b)) {
            return aVar instanceof a.C0017a ? new BaseResp(0, ((a.C0017a) aVar).f527a.b().intValue(), aVar.e().getMessage()) : new BaseResp(s.ERR_PARSE.b(), l.ERROR.b().intValue(), null);
        }
        Object j5 = aVar.j();
        if (j5 == null || !(j5 instanceof BaseResp)) {
            return null;
        }
        return (BaseResp) j5;
    }

    private EnumC1528b c(int i5) {
        if (i5 == 1) {
            return EnumC1528b.f19042b;
        }
        if (i5 == 2) {
            return EnumC1528b.f19043c;
        }
        if (i5 == 3) {
            return EnumC1528b.f19045e;
        }
        if (i5 != 4) {
            return null;
        }
        return EnumC1528b.f19044d;
    }

    private h1.c d(int i5, String str) {
        if (i5 == 1) {
            return h1.c.c(str);
        }
        if (i5 == 2) {
            return h1.c.a(str);
        }
        if (i5 != 3) {
            return null;
        }
        return h1.c.d(str);
    }

    private void e(String str, h1.c cVar) {
        C0689b.q(SdkUnity.getGameActivity(), AbstractC1527a.c(str), cVar, new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.13
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnVerifyIdentityByPassword", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnVerifyIdentityByPassword", OTP.this.b(aVar));
                }
            }
        });
    }

    public void bindOrUpdatePhoneNum(String str, String str2) {
        X.G(SdkUnity.getGameActivity(), str, str2, new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.3
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnBindOrUpdatePhoneNum", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnBindOrUpdatePhoneNum", OTP.this.b(aVar));
                }
            }
        });
    }

    public void cancelRequest() {
        C0689b.b(SdkUnity.getGameActivity(), new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.14
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnCancelRequest", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnCancelRequest", OTP.this.b(aVar));
                }
            }
        });
    }

    public void clearSwapSession() {
        C0755s.n(new C0755s.g() { // from class: com.garena.sdkunity.OTP.17
            @Override // com.beetalk.sdk.C0755s.g
            public void onComplete() {
                UnityMessage.getInstance().sendToUnity("OnClearSwapSession", "");
            }
        });
    }

    public void completeSwap() {
        C0689b.m(SdkUnity.getGameActivity(), new C0755s.h() { // from class: com.garena.sdkunity.OTP.18
            @Override // com.beetalk.sdk.C0755s.h
            public void onSessionProcessed(C0755s c0755s, Exception exc) {
                UnityMessage.getInstance().sendToUnity("OnSwapCompleted", LoginResp.OnSessionProcessed(c0755s, exc));
            }
        });
    }

    public void createBindRequest(String str, int i5, String str2) {
        C0689b.c(SdkUnity.getGameActivity(), d(i5, str2), str, new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.9
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnCreateBindRequest", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnCreateBindRequest", OTP.this.b(aVar));
                }
            }
        });
    }

    public void createRebindRequest(int i5, String str) {
        C0689b.d(SdkUnity.getGameActivity(), d(i5, str), new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.10
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnCreateRebindRequest", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnCreateRebindRequest", OTP.this.b(aVar));
                }
            }
        });
    }

    public void createUnbindRequest() {
        C0689b.e(SdkUnity.getGameActivity(), new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.11
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnCreateUnbindRequest", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnCreateUnbindRequest", OTP.this.b(aVar));
                }
            }
        });
    }

    public void getBindAccountOTP(String str, int i5, String str2, int i6) {
        h1.c d5 = d(i5, str2);
        EnumC1528b c5 = c(i6);
        if (d5 == null || c5 == null) {
            UnityMessage.getInstance().sendToUnity("OnGetBindAccountOTP", new BaseResp(0, l.ERROR_IN_PARAMS.b().intValue(), "Invalid OTP recipient or flow"));
        } else {
            C0689b.f(SdkUnity.getGameActivity(), str, d5, c5, new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.7
                @Override // com.beetalk.sdk.plugin.b
                public void onPluginResult(F2.a aVar) {
                    if (aVar.h()) {
                        UnityMessage.getInstance().sendToUnity("OnGetBindAccountOTP", "");
                    } else {
                        UnityMessage.getInstance().sendToUnity("OnGetBindAccountOTP", OTP.this.b(aVar));
                    }
                }
            });
        }
    }

    public void getBindInfo() {
        C0689b.i(SdkUnity.getGameActivity(), new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.6
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (!aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnGetBindInfo", OTP.this.b(aVar));
                } else {
                    UnityMessage.getInstance().sendToUnity("OnGetBindInfo", (SecurityVerifierBindInfo) aVar.j());
                }
            }
        });
    }

    public void getOTP(String str, String str2) {
        X.V(SdkUnity.getGameActivity(), str, str2, new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.1
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnGetOTP", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnGetOTP", OTP.this.b(aVar));
                }
            }
        });
    }

    public void getSwapAccountOTP(String str, int i5, String str2) {
        C0689b.j(SdkUnity.getGameActivity(), str, d(i5, str2), new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.15
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnGetSwapAccountOTP", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnGetSwapAccountOTP", OTP.this.b(aVar));
                }
            }
        });
    }

    public void getSwapSession(int i5) {
        X.d0(new C0755s.f(SdkUnity.getGameActivity()).b(SdkUnity.appId).c(SdkUnity.appKey).d(EnumC0695e.LEGACY_ENABLED).g(Utility.getProvider(i5)).f(56302).a());
        X.q(SdkUnity.getGameActivity(), this);
    }

    public void getSwapSessionWithRegion(int i5, String str) {
        X.d0(new C0755s.f(SdkUnity.getGameActivity()).b(SdkUnity.appId).c(SdkUnity.appKey).d(EnumC0695e.LEGACY_ENABLED).g(Utility.getProvider(i5)).f(56302).a());
        C0755s.i provider = Utility.getProvider(i5);
        X.r(SdkUnity.getGameActivity(), provider == C0755s.i.EMAIL ? new C2264a(str) : new C2266c(provider), this);
    }

    @Override // com.beetalk.sdk.C0755s.h
    public void onSessionProcessed(C0755s c0755s, Exception exc) {
        if (c0755s.G() == B0.OPENING) {
            SdkUnity.Log("opening new session");
        } else {
            UnityMessage.getInstance().sendToUnity("OnGetSwapSession", LoginResp.OnSessionProcessed(c0755s, exc));
        }
    }

    public String restoreSwapSession() {
        Gson gson = new Gson();
        try {
            C0755s n02 = X.n0();
            if (n02 == null) {
                return null;
            }
            return gson.toJson(LoginResp.OnSessionProcessed(n02, null));
        } catch (Exception e5) {
            return gson.toJson(LoginResp.OnSessionProcessed(null, e5));
        }
    }

    public void retrieveBoundPhoneNumInfo() {
        X.o0(SdkUnity.getGameActivity(), new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.5
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (!aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnRetrieveBoundPhoneNumInfo", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnRetrieveBoundPhoneNumInfo", (BoundMobileNumberResponse) aVar.j());
                }
            }
        });
    }

    public void setDataDomeActivateLogger(boolean z5) {
        A0.b0(z5);
    }

    public void setDataDomeSDKKey(String str) {
        A0.c0(str);
    }

    public void unbindPhoneNum(String str, String str2) {
        X.x0(SdkUnity.getGameActivity(), str, str2, new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.4
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnUnbindPhoneNum", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnUnbindPhoneNum", OTP.this.b(aVar));
                }
            }
        });
    }

    public void verifyBindAccountOTP(String str, int i5, String str2) {
        C0689b.o(SdkUnity.getGameActivity(), str, d(i5, str2), new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.8
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnVerifyBindAccountOTP", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnVerifyBindAccountOTP", OTP.this.b(aVar));
                }
            }
        });
    }

    public void verifyIdentityByOTP(String str, int i5, String str2) {
        C0689b.p(SdkUnity.getGameActivity(), AbstractC1527a.b(str), d(i5, str2), new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.12
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnVerifyIdentityByOTP", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnVerifyIdentityByOTP", OTP.this.b(aVar));
                }
            }
        });
    }

    public void verifyIdentityByPassword(String str, int i5, String str2) {
        h1.c d5 = d(i5, str2);
        if (d5 == null) {
            UnityMessage.getInstance().sendToUnity("OnVerifyIdentityByPassword", new BaseResp(0, l.ERROR_IN_PARAMS.b().intValue(), "Invalid OTP recipient"));
        } else {
            e(str, d5);
        }
    }

    public void verifyOTP(String str, String str2) {
        X.y0(SdkUnity.getGameActivity(), str, str2, new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.2
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnVerifyOTP", "");
                } else {
                    UnityMessage.getInstance().sendToUnity("OnVerifyOTP", OTP.this.b(aVar));
                }
            }
        });
    }

    public void verifySwapByOTP(String str, int i5, String str2) {
        C0689b.r(SdkUnity.getGameActivity(), str, d(i5, str2), new X.e<F2.a>() { // from class: com.garena.sdkunity.OTP.16
            @Override // com.beetalk.sdk.plugin.b
            public void onPluginResult(F2.a aVar) {
                if (!aVar.h()) {
                    UnityMessage.getInstance().sendToUnity("OnVerifySwapByOTP", OTP.this.b(aVar));
                } else {
                    UnityMessage.getInstance().sendToUnity("OnVerifySwapByOTP", (SwapTokenInfo) aVar.j());
                }
            }
        });
    }
}
