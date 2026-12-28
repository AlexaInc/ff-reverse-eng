package com.facebook;

import R1.C0329d;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.W;
import w0.C2433a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AuthenticationTokenManager {

    /* renamed from: d, reason: collision with root package name */
    public static final a f10995d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static AuthenticationTokenManager f10996e;

    /* renamed from: a, reason: collision with root package name */
    private final C2433a f10997a;

    /* renamed from: b, reason: collision with root package name */
    private final C0329d f10998b;

    /* renamed from: c, reason: collision with root package name */
    private AuthenticationToken f10999c;

    @Metadata
    public static final class CurrentAuthenticationTokenChangedBroadcastReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
        }
    }

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AuthenticationTokenManager a() {
            AuthenticationTokenManager authenticationTokenManager;
            AuthenticationTokenManager authenticationTokenManager2 = AuthenticationTokenManager.f10996e;
            if (authenticationTokenManager2 != null) {
                return authenticationTokenManager2;
            }
            synchronized (this) {
                authenticationTokenManager = AuthenticationTokenManager.f10996e;
                if (authenticationTokenManager == null) {
                    C2433a b5 = C2433a.b(e.l());
                    Intrinsics.checkNotNullExpressionValue(b5, "getInstance(...)");
                    AuthenticationTokenManager authenticationTokenManager3 = new AuthenticationTokenManager(b5, new C0329d());
                    AuthenticationTokenManager.f10996e = authenticationTokenManager3;
                    authenticationTokenManager = authenticationTokenManager3;
                }
            }
            return authenticationTokenManager;
        }

        private a() {
        }
    }

    public AuthenticationTokenManager(C2433a c2433a, C0329d c0329d) {
        Intrinsics.checkNotNullParameter(c2433a, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(c0329d, "authenticationTokenCache");
        this.f10997a = c2433a;
        this.f10998b = c0329d;
    }

    private final void d(AuthenticationToken authenticationToken, AuthenticationToken authenticationToken2) {
        Intent intent = new Intent(e.l(), (Class<?>) CurrentAuthenticationTokenChangedBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_AUTHENTICATION_TOKEN", authenticationToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_AUTHENTICATION_TOKEN", authenticationToken2);
        this.f10997a.d(intent);
    }

    private final void f(AuthenticationToken authenticationToken, boolean z5) {
        AuthenticationToken c5 = c();
        this.f10999c = authenticationToken;
        if (z5) {
            if (authenticationToken != null) {
                this.f10998b.b(authenticationToken);
            } else {
                this.f10998b.a();
                W.i(e.l());
            }
        }
        if (W.e(c5, authenticationToken)) {
            return;
        }
        d(c5, authenticationToken);
    }

    public final AuthenticationToken c() {
        return this.f10999c;
    }

    public final void e(AuthenticationToken authenticationToken) {
        f(authenticationToken, true);
    }
}
