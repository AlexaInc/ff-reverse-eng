package com.beetalk.sdk.sns;

import android.app.Activity;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.helper.C0712j;
import com.beetalk.sdk.helper.r;
import com.beetalk.sdk.helper.t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f10857a = new o();

    @Metadata
    public static final class a implements r.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.j f10858a;

        a(c1.j jVar) {
            this.f10858a = jVar;
        }

        @Override // com.beetalk.sdk.helper.r.c
        public void a() {
            this.f10858a.g(Boolean.TRUE);
        }

        @Override // com.beetalk.sdk.helper.r.c
        public void b(com.garena.pay.android.l lVar) {
            Intrinsics.checkNotNullParameter(lVar, "error");
            this.f10858a.f(new W2.b(lVar));
        }

        @Override // com.beetalk.sdk.helper.r.c
        public void c(String str) {
            Intrinsics.checkNotNullParameter(str, "url");
        }

        @Override // com.beetalk.sdk.helper.r.c
        public void onCanceled() {
            this.f10858a.f(new W2.b(com.garena.pay.android.l.USER_CANCELLED));
        }
    }

    private o() {
    }

    private final c1.i c(final Activity activity, final String str, final String str2) {
        if (StringsKt.b0(str2)) {
            c1.i s5 = c1.i.s(new W2.b(com.garena.pay.android.l.UNSUPPORTED_API, "invalid deeplink"));
            Intrinsics.c(s5);
            return s5;
        }
        final c1.j jVar = new c1.j();
        c1.i.f9285k.execute(new Runnable() { // from class: com.beetalk.sdk.sns.m
            @Override // java.lang.Runnable
            public final void run() {
                o.d(activity, str, str2, jVar);
            }
        });
        c1.i a5 = jVar.a();
        Intrinsics.c(a5);
        return a5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Activity activity, String str, String str2, c1.j jVar) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(str, "$targetPackageName");
        Intrinsics.checkNotNullParameter(str2, "$deeplink");
        Intrinsics.checkNotNullParameter(jVar, "$launchResultTaskCompletionSource");
        if (t.C(activity, str, str2) == -1) {
            jVar.g(Boolean.TRUE);
        } else {
            jVar.f(new W2.b(com.garena.pay.android.l.CANNOT_START_ACTIVITY));
        }
    }

    private final c1.i e(final Activity activity, final String str) {
        if (!com.beetalk.sdk.helper.r.f10300c.d(activity)) {
            c1.i s5 = c1.i.s(new W2.b(com.garena.pay.android.l.UNSUPPORTED_API, "custom tabs not supported"));
            Intrinsics.checkNotNullExpressionValue(s5, "forError(...)");
            return s5;
        }
        if (StringsKt.b0(str)) {
            c1.i s6 = c1.i.s(new W2.b(com.garena.pay.android.l.UNSUPPORTED_API, "invalid webUrl"));
            Intrinsics.checkNotNullExpressionValue(s6, "forError(...)");
            return s6;
        }
        final c1.j jVar = new c1.j();
        c1.i.f9285k.execute(new Runnable() { // from class: com.beetalk.sdk.sns.n
            @Override // java.lang.Runnable
            public final void run() {
                o.f(activity, str, jVar);
            }
        });
        c1.i a5 = jVar.a();
        Intrinsics.checkNotNullExpressionValue(a5, "getTask(...)");
        return a5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Activity activity, String str, c1.j jVar) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(str, "$webUrl");
        Intrinsics.checkNotNullParameter(jVar, "$launchResultTaskCompletionSource");
        com.beetalk.sdk.helper.r rVar = new com.beetalk.sdk.helper.r(activity);
        rVar.m(new a(jVar));
        com.beetalk.sdk.helper.r.j(rVar, str, null, 2, null);
    }

    public final c1.i g(Activity activity, B1.a aVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aVar, "profile");
        int d5 = aVar.d();
        String a5 = aVar.a();
        String g5 = aVar.g();
        if (C0755s.M()) {
            String a6 = C0712j.f10283a.a(d5);
            return (a6.length() <= 0 || d5 == 3) ? e(activity, g5) : c(activity, a6, a5);
        }
        c1.i s5 = c1.i.s(new W2.b(com.garena.pay.android.l.GOP_ERROR_TOKEN, "login required"));
        Intrinsics.checkNotNullExpressionValue(s5, "forError(...)");
        return s5;
    }
}
