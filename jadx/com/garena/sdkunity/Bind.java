package com.garena.sdkunity;

import com.beetalk.sdk.B0;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.EnumC0695e;
import com.beetalk.sdk.X;
import com.beetalk.sdk.networking.h;
import com.beetalk.sdk.networking.model.BindPlatformInfoResponse;
import com.beetalk.sdk.networking.service.j;
import org.json.JSONException;
import org.json.JSONObject;
import p1.C2264a;
import p1.C2266c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Bind {

    /* renamed from: a, reason: collision with root package name */
    SdkUnity f12225a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12226b = "OnGetBindSession";

    /* renamed from: c, reason: collision with root package name */
    private final String f12227c = "OnClearThirdPartySession";

    /* renamed from: d, reason: collision with root package name */
    private final String f12228d = "OnGetPlatformBindingInfoComplete";

    /* renamed from: e, reason: collision with root package name */
    private final String f12229e = "OnGetPlatformBindingSession";

    /* renamed from: f, reason: collision with root package name */
    private final String f12230f = "OnPerformPlatformBindingComplete";

    /* renamed from: g, reason: collision with root package name */
    private final String f12231g = "OnClearPlatformBindingSession";

    public class BindSessionRsp {
        public String accessToken;
        public int errCode;
        public String exception;
        public String extraMessage;
        public String openID;
        public int platform;

        public BindSessionRsp() {
        }
    }

    public Bind(SdkUnity sdkUnity) {
        this.f12225a = sdkUnity;
    }

    public static /* synthetic */ void a(Bind bind, BindPlatformInfoResponse bindPlatformInfoResponse) {
        bind.getClass();
        UnityMessage.getInstance().sendToUnity("OnGetPlatformBindingInfoComplete", bindPlatformInfoResponse);
    }

    private C0755s.h c(final int i5) {
        return new C0755s.h() { // from class: com.garena.sdkunity.Bind.1
            @Override // com.beetalk.sdk.C0755s.h
            public void onSessionProcessed(C0755s c0755s, Exception exc) {
                if (c0755s != null && c0755s.G() == B0.OPENING) {
                    SdkUnity.Log("opening new session");
                    return;
                }
                BindSessionRsp bindSessionRsp = Bind.this.new BindSessionRsp();
                bindSessionRsp.platform = i5;
                if (c0755s != null) {
                    bindSessionRsp.errCode = c0755s.y();
                    if (c0755s.D().intValue() != 0) {
                        bindSessionRsp.platform = c0755s.D().intValue();
                    }
                }
                if (exc != null) {
                    Bind.this.i(bindSessionRsp, exc);
                } else if (c0755s.G() == B0.TOKEN_AVAILABLE) {
                    SdkUnity.Log("Bind Login Success. Game can send the new token to game server");
                    bindSessionRsp.openID = c0755s.C();
                    bindSessionRsp.accessToken = c0755s.H().c();
                    if (c0755s.D().intValue() != 0) {
                        bindSessionRsp.platform = c0755s.D().intValue();
                    }
                } else if (c0755s.G() == B0.CLOSED_WITH_ERROR || c0755s.G() == B0.CLOSED) {
                    SdkUnity.LogError("Bind Login fail");
                    bindSessionRsp.errCode = c0755s.y();
                } else {
                    SdkUnity.LogError("unprocess seesion status: " + c0755s.G().toString());
                }
                UnityMessage.getInstance().sendToUnity("OnGetBindSession", bindSessionRsp);
            }
        };
    }

    private C2266c d(int i5, String str) {
        return i5 == 13 ? new C2264a(str) : new C2266c(Utility.getProvider(i5));
    }

    private C0755s.h e(final int i5) {
        return new C0755s.h() { // from class: com.garena.sdkunity.Bind.3
            @Override // com.beetalk.sdk.C0755s.h
            public void onSessionProcessed(C0755s c0755s, Exception exc) {
                if (c0755s == null || c0755s.G() != B0.OPENING) {
                    BindSessionRsp bindSessionRsp = Bind.this.new BindSessionRsp();
                    bindSessionRsp.platform = i5;
                    if (c0755s != null) {
                        bindSessionRsp.errCode = c0755s.y();
                        if (c0755s.D().intValue() != 0) {
                            bindSessionRsp.platform = c0755s.D().intValue();
                        }
                    }
                    if (exc != null) {
                        Bind.this.i(bindSessionRsp, exc);
                    } else if (c0755s.G() == B0.TOKEN_AVAILABLE) {
                        bindSessionRsp.openID = c0755s.C();
                        bindSessionRsp.accessToken = c0755s.H().c();
                        if (c0755s.D().intValue() != 0) {
                            bindSessionRsp.platform = c0755s.D().intValue();
                        }
                    } else if (c0755s.G() == B0.CLOSED_WITH_ERROR || c0755s.G() == B0.CLOSED) {
                        bindSessionRsp.errCode = c0755s.y();
                    } else {
                        SdkUnity.LogError("unprocess seesion status: " + c0755s.G().toString());
                    }
                    UnityMessage.getInstance().sendToUnity("OnGetPlatformBindingSession", bindSessionRsp);
                }
            }
        };
    }

    private void f(int i5) {
        X.c0(new C0755s.f(SdkUnity.getGameActivity()).b(X.J()).d(EnumC0695e.LEGACY_ENABLED).g(Utility.getProvider(i5)).f(56300).c(SdkUnity.appKey).a());
    }

    private void g(int i5) {
        X.b0(new C0755s.f(SdkUnity.getGameActivity()).b(X.J()).c(SdkUnity.appKey).d(EnumC0695e.LEGACY_ENABLED).g(Utility.getProvider(i5)).f(56301).a());
    }

    private void h(int i5, C2266c c2266c) {
        f(i5);
        X.p(SdkUnity.getGameActivity(), c2266c, c(i5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(BindSessionRsp bindSessionRsp, Exception exc) {
        String b5;
        bindSessionRsp.exception = exc.getMessage();
        if (!(exc instanceof W2.b) || (b5 = ((W2.b) exc).b()) == null || b5.length() <= 0) {
            return;
        }
        bindSessionRsp.extraMessage = b5;
    }

    public void clearSwapSession() {
        C0755s.n(new C0755s.g() { // from class: com.garena.sdkunity.Bind.5
            @Override // com.beetalk.sdk.C0755s.g
            public void onComplete() {
                UnityMessage.getInstance().sendToUnity("OnClearPlatformBindingSession", "");
            }
        });
    }

    public void clearThirdPartySession() {
        C0755s.o(new C0755s.g() { // from class: com.garena.sdkunity.Bind.2
            @Override // com.beetalk.sdk.C0755s.g
            public void onComplete() {
                UnityMessage.getInstance().sendToUnity("OnClearThirdPartySession", "");
            }
        });
    }

    public void getBindSession(int i5) {
        SdkUnity.Log("getBindSession");
        f(i5);
        X.o(SdkUnity.getGameActivity(), c(i5));
    }

    public void getBindSessionWithRegion(int i5, String str) {
        SdkUnity.Log("getBindSessionWithRegion");
        h(i5, d(i5, str));
    }

    public void getPlatformBindingInfo() {
        try {
            j.s(C0755s.w().H().c(), new X.e() { // from class: com.garena.sdkunity.a
                @Override // com.beetalk.sdk.plugin.b
                public final void onPluginResult(Object obj) {
                    Bind.a(Bind.this, (BindPlatformInfoResponse) obj);
                }
            });
        } catch (Throwable unused) {
            UnityMessage.getInstance().sendToUnity("OnGetPlatformBindingInfoComplete", "");
        }
    }

    public void getPlatformBindingSession(int i5) {
        try {
            g(i5);
            X.m(SdkUnity.getGameActivity(), e(i5));
        } catch (Throwable th) {
            BindSessionRsp bindSessionRsp = new BindSessionRsp();
            bindSessionRsp.platform = i5;
            bindSessionRsp.exception = th.getMessage();
            UnityMessage.getInstance().sendToUnity("OnGetPlatformBindingSession", bindSessionRsp);
        }
    }

    public void getPlatformBindingSessionWithRegion(int i5, String str) {
        try {
            g(i5);
            X.n(SdkUnity.getGameActivity(), d(i5, str), e(i5));
        } catch (Throwable th) {
            BindSessionRsp bindSessionRsp = new BindSessionRsp();
            bindSessionRsp.platform = i5;
            bindSessionRsp.exception = th.getMessage();
            UnityMessage.getInstance().sendToUnity("OnGetPlatformBindingSession", bindSessionRsp);
        }
    }

    public void performPlatformBinding() {
        try {
            if (C0755s.w() != null && C0755s.w().H() != null) {
                C0755s u5 = C0755s.u();
                if (u5 != null && u5.H() != null) {
                    j.i(C0755s.w().H().c(), u5.H().c(), new h.c() { // from class: com.garena.sdkunity.Bind.4
                        @Override // com.beetalk.sdk.networking.h.c
                        public void onCompleted(JSONObject jSONObject) {
                            UnityMessage.getInstance().sendToUnity("OnPerformPlatformBindingComplete", jSONObject);
                        }
                    });
                    return;
                }
                UnityMessage.getInstance().sendToUnity("OnPerformPlatformBindingComplete", "");
                return;
            }
            UnityMessage.getInstance().sendToUnity("OnPerformPlatformBindingComplete", "");
        } catch (Throwable th) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error", th.getMessage());
            } catch (JSONException unused) {
            }
            UnityMessage.getInstance().sendToUnity("OnPerformPlatformBindingComplete", jSONObject);
        }
    }

    public void resetGuest() {
        SdkUnity.Log("Bind.resetGuest");
        X.u(SdkUnity.getGameActivity());
    }
}
