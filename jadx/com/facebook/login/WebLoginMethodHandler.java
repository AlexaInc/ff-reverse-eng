package com.facebook.login;

import R1.EnumC0328c;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import androidx.fragment.app.AbstractActivityC0504h;
import com.facebook.AccessToken;
import com.facebook.FacebookRequestError;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginMethodHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.W;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class WebLoginMethodHandler extends LoginMethodHandler {

    /* renamed from: e, reason: collision with root package name */
    public static final a f11296e = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private String f11297d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
    }

    private final String J() {
        Context v5 = n().v();
        if (v5 == null) {
            v5 = com.facebook.e.l();
        }
        return v5.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).getString("TOKEN", "");
    }

    private final void N(String str) {
        Context v5 = n().v();
        if (v5 == null) {
            v5 = com.facebook.e.l();
        }
        v5.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", str).apply();
    }

    protected Bundle E(Bundle bundle, LoginClient.Request request) {
        Intrinsics.checkNotNullParameter(bundle, "parameters");
        Intrinsics.checkNotNullParameter(request, "request");
        bundle.putString("redirect_uri", q());
        if (request.F()) {
            bundle.putString("app_id", request.O());
        } else {
            bundle.putString("client_id", request.O());
        }
        bundle.putString("e2e", LoginClient.f11245v.a());
        if (request.F()) {
            bundle.putString("response_type", "token,signed_request,graph_domain,granted_scopes");
        } else {
            if (request.B().contains("openid")) {
                bundle.putString("nonce", request.z());
            }
            bundle.putString("response_type", "id_token,token,signed_request,graph_domain");
        }
        bundle.putString("code_challenge", request.m());
        EnumC0781a n5 = request.n();
        bundle.putString("code_challenge_method", n5 != null ? n5.name() : null);
        bundle.putString("return_scopes", "true");
        bundle.putString("auth_type", request.l());
        bundle.putString("login_behavior", request.v().name());
        bundle.putString("sdk", "android-" + com.facebook.e.B());
        if (H() != null) {
            bundle.putString("sso", H());
        }
        bundle.putString("cct_prefetching", com.facebook.e.f11128q ? "1" : "0");
        if (request.E()) {
            bundle.putString("fx_app", request.w().toString());
        }
        if (request.T()) {
            bundle.putString("skip_dedupe", "true");
        }
        if (request.y() != null) {
            bundle.putString("messenger_page_id", request.y());
            bundle.putString("reset_messenger_state", request.C() ? "1" : "0");
        }
        return bundle;
    }

    protected Bundle F(LoginClient.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Bundle bundle = new Bundle();
        if (!W.e0(request.B())) {
            String join = TextUtils.join(",", request.B());
            bundle.putString("scope", join);
            i("scope", join);
        }
        EnumC0784d p5 = request.p();
        if (p5 == null) {
            p5 = EnumC0784d.f11324b;
        }
        bundle.putString("default_audience", p5.b());
        bundle.putString("state", m(request.i()));
        AccessToken e5 = AccessToken.f10947l.e();
        String z5 = e5 != null ? e5.z() : null;
        if (z5 == null || !Intrinsics.a(z5, J())) {
            AbstractActivityC0504h v5 = n().v();
            if (v5 != null) {
                W.i(v5);
            }
            i("access_token", "0");
        } else {
            bundle.putString("access_token", z5);
            i("access_token", "1");
        }
        bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
        bundle.putString("ies", com.facebook.e.p() ? "1" : "0");
        return bundle;
    }

    protected String H() {
        return null;
    }

    public abstract EnumC0328c I();

    public void K(LoginClient.Request request, Bundle bundle, R1.j jVar) {
        String str;
        LoginClient.Result c5;
        Intrinsics.checkNotNullParameter(request, "request");
        LoginClient n5 = n();
        this.f11297d = null;
        if (bundle != null) {
            if (bundle.containsKey("e2e")) {
                this.f11297d = bundle.getString("e2e");
            }
            try {
                LoginMethodHandler.a aVar = LoginMethodHandler.f11292c;
                AccessToken b5 = aVar.b(request.B(), bundle, I(), request.O());
                c5 = LoginClient.Result.f11277i.b(n5.D(), b5, aVar.d(bundle, request.z()));
                if (n5.v() != null) {
                    try {
                        CookieSyncManager.createInstance(n5.v()).sync();
                    } catch (Exception unused) {
                    }
                    if (b5 != null) {
                        N(b5.z());
                    }
                }
            } catch (R1.j e5) {
                c5 = LoginClient.Result.c.d(LoginClient.Result.f11277i, n5.D(), null, e5.getMessage(), null, 8, null);
            }
        } else if (jVar instanceof R1.l) {
            c5 = LoginClient.Result.f11277i.a(n5.D(), "User canceled log in.");
        } else {
            this.f11297d = null;
            String message = jVar != null ? jVar.getMessage() : null;
            if (jVar instanceof R1.w) {
                FacebookRequestError c6 = ((R1.w) jVar).c();
                str = String.valueOf(c6.l());
                message = c6.toString();
            } else {
                str = null;
            }
            c5 = LoginClient.Result.f11277i.c(n5.D(), null, message, str);
        }
        if (!W.d0(this.f11297d)) {
            r(this.f11297d);
        }
        n5.q(c5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "source");
    }
}
