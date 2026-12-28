package com.beetalk.sdk;

import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.helper.C0713k;
import com.facebook.AccessToken;
import java.util.concurrent.Callable;
import k1.C1678a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class F {

    @Metadata
    static final class a<TTaskResult, TContinuationResult> implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.j f10052a;

        a(c1.j jVar) {
            this.f10052a = jVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Void a(c1.i iVar) {
            if (iVar.z()) {
                this.f10052a.c(iVar.u());
                return null;
            }
            if (iVar.x()) {
                this.f10052a.c(new W2.b(com.garena.pay.android.l.UNKNOWN_ERROR));
                return null;
            }
            Object v5 = iVar.v();
            Intrinsics.c(v5);
            C0693d.e eVar = (C0693d.e) v5;
            C1678a c1678a = eVar.f10203b;
            if (c1678a != null) {
                this.f10052a.d(c1678a);
                return null;
            }
            this.f10052a.c(new W2.b(com.garena.pay.android.l.c(eVar.f10205d), eVar.f10204c));
            return null;
        }
    }

    @Metadata
    public static final class b implements AccessToken.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.j f10053a;

        b(c1.j jVar) {
            this.f10053a = jVar;
        }

        @Override // com.facebook.AccessToken.a
        public void a(R1.j jVar) {
            if (jVar != null) {
                C0713k.a("facebook token refresh failed:" + jVar.getMessage(), new Object[0]);
            }
            c1.j jVar2 = this.f10053a;
            com.garena.pay.android.l lVar = com.garena.pay.android.l.REFRESH_TOKEN_FAILED;
            String message = jVar != null ? jVar.getMessage() : null;
            if (message == null) {
                message = "";
            }
            jVar2.c(new W2.b(lVar, message));
        }

        @Override // com.facebook.AccessToken.a
        public void b(AccessToken accessToken) {
            C0713k.a("facebook token refreshed", new Object[0]);
            if (accessToken == null) {
                this.f10053a.c(new W2.b(com.garena.pay.android.l.REFRESH_TOKEN_FAILED, "AccessToken is null"));
            } else {
                this.f10053a.d(accessToken);
            }
        }
    }

    private static final c1.i d(final AccessToken accessToken, final C0697f c0697f, final C0755s c0755s) {
        c1.j jVar = new c1.j();
        c1.i.f(new Callable() { // from class: com.beetalk.sdk.E
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0693d.e e5;
                e5 = F.e(AccessToken.this, c0755s, c0697f);
                return e5;
            }
        }).k(new a(jVar));
        c1.i a5 = jVar.a();
        Intrinsics.checkNotNullExpressionValue(a5, "getTask(...)");
        return a5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0693d.e e(AccessToken accessToken, C0755s c0755s, C0697f c0697f) {
        Intrinsics.checkNotNullParameter(accessToken, "$token");
        Intrinsics.checkNotNullParameter(c0755s, "$session");
        Intrinsics.checkNotNullParameter(c0697f, "$authRequest");
        return com.beetalk.sdk.networking.service.j.k(accessToken.z(), "gop" + c0755s.r() + "://auth/", c0755s.r(), c0755s.s(), true, c0697f.d());
    }

    private static final c1.i f() {
        c1.j jVar = new c1.j();
        AccessToken.c cVar = AccessToken.f10947l;
        AccessToken e5 = cVar.e();
        if (e5 == null) {
            jVar.b();
        } else if (e5.C()) {
            cVar.h(new b(jVar));
        } else {
            jVar.d(e5);
        }
        c1.i a5 = jVar.a();
        Intrinsics.checkNotNullExpressionValue(a5, "getTask(...)");
        return a5;
    }

    public static final c1.i g(final C0697f c0697f, final C0755s c0755s) {
        Intrinsics.checkNotNullParameter(c0697f, "authRequest");
        Intrinsics.checkNotNullParameter(c0755s, "session");
        c1.i n5 = f().C(new c1.g() { // from class: com.beetalk.sdk.C
            @Override // c1.g
            public final Object a(c1.i iVar) {
                c1.i h5;
                h5 = F.h(C0697f.this, c0755s, iVar);
                return h5;
            }
        }).n(new c1.g() { // from class: com.beetalk.sdk.D
            @Override // c1.g
            public final Object a(c1.i iVar) {
                c1.i i5;
                i5 = F.i(iVar);
                return i5;
            }
        });
        Intrinsics.checkNotNullExpressionValue(n5, "continueWithTask(...)");
        return n5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1.i h(C0697f c0697f, C0755s c0755s, c1.i iVar) {
        Intrinsics.checkNotNullParameter(c0697f, "$authRequest");
        Intrinsics.checkNotNullParameter(c0755s, "$session");
        Object v5 = iVar.v();
        Intrinsics.c(v5);
        return d((AccessToken) v5, c0697f, c0755s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1.i i(c1.i iVar) {
        if (iVar.z()) {
            AccessToken.f10947l.i(null);
        }
        return iVar;
    }
}
