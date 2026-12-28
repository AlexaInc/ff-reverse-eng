package com.beetalk.sdk.sns;

import F2.a;
import android.net.Uri;
import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse;
import g2.o;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p1.C2265b;
import s7.p;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final String f10832a;

    /* renamed from: b, reason: collision with root package name */
    private final p1.f f10833b;

    public c(@NotNull String str, @NotNull p1.f fVar) {
        Intrinsics.checkNotNullParameter(str, "loginScenario");
        Intrinsics.checkNotNullParameter(fVar, "webAuthType");
        this.f10832a = str;
        this.f10833b = fVar;
    }

    private final C0693d.e c(String str, String str2, int i5) {
        C0693d.e m5 = com.beetalk.sdk.networking.service.j.m(str, C2265b.f22788a.a(), X.J(), X.L(), str2, i5);
        Intrinsics.checkNotNullExpressionValue(m5, "exchangeGarenaTokenSync(...)");
        if (m5.g()) {
            throw new W2.b(com.garena.pay.android.l.c(m5.e()));
        }
        return m5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e(F2.a aVar, c cVar) {
        Intrinsics.checkNotNullParameter(aVar, "$parseResult");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        String str = (String) aVar.j();
        Intrinsics.c(str);
        return cVar.c(str, cVar.f10832a, 1).f().c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SocialMediaProfileResponse f(g2.o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "task");
        Object r5 = oVar.r();
        Intrinsics.c(r5);
        return g.b((String) r5);
    }

    private final F2.a g(String str, String str2) {
        Object b5;
        try {
            p.a aVar = s7.p.b;
            b5 = s7.p.b(Uri.parse(str));
        } catch (Throwable th) {
            p.a aVar2 = s7.p.b;
            b5 = s7.p.b(s7.q.a(th));
        }
        if (s7.p.f(b5)) {
            b5 = null;
        }
        Uri uri = (Uri) b5;
        if (uri == null) {
            a.C0017a b6 = F2.a.b(com.garena.pay.android.l.ERROR_IN_PARAMS, "Redirect url parse failed");
            Intrinsics.checkNotNullExpressionValue(b6, "failure(...)");
            return b6;
        }
        String queryParameter = uri.getQueryParameter(str2);
        if (queryParameter != null && queryParameter.length() > 0) {
            C0713k.a("parseAuthorizeUrl success " + str + " " + queryParameter, new Object[0]);
            a.b i5 = F2.a.i(queryParameter);
            Intrinsics.checkNotNullExpressionValue(i5, "success(...)");
            return i5;
        }
        C0713k.l("parseAuthorizeUrl failed", new Object[0]);
        String queryParameter2 = uri.getQueryParameter("error");
        if (queryParameter2 != null && queryParameter2.length() > 0 && queryParameter2 != null) {
            int hashCode = queryParameter2.hashCode();
            if (hashCode != -847806252) {
                if (hashCode != -444618026) {
                    if (hashCode == 204969059 && queryParameter2.equals("error_channel_not_found")) {
                        a.C0017a b7 = F2.a.b(com.garena.pay.android.l.UNSUPPORTED_API, queryParameter2);
                        Intrinsics.checkNotNullExpressionValue(b7, "failure(...)");
                        return b7;
                    }
                } else if (queryParameter2.equals("access_denied")) {
                    a.C0017a b8 = F2.a.b(com.garena.pay.android.l.ERROR_USER_BANNED, "");
                    Intrinsics.checkNotNullExpressionValue(b8, "failure(...)");
                    return b8;
                }
            } else if (queryParameter2.equals("invalid_grant")) {
                a.C0017a b9 = F2.a.b(com.garena.pay.android.l.ACCESS_TOKEN_INVALID_GRANT, "");
                Intrinsics.checkNotNullExpressionValue(b9, "failure(...)");
                return b9;
            }
        }
        a.C0017a b10 = F2.a.b(com.garena.pay.android.l.ERROR_IN_PARAMS, "");
        Intrinsics.checkNotNullExpressionValue(b10, "failure(...)");
        return b10;
    }

    public final g2.o d(String str) {
        Intrinsics.checkNotNullParameter(str, "url");
        final F2.a g5 = g(str, this.f10833b.b());
        if (!g5.g()) {
            return (this.f10833b == p1.f.f22793d ? g2.o.f18891j.s(g5.j()) : g2.o.f18891j.j(new Callable() { // from class: com.beetalk.sdk.sns.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String e5;
                    e5 = c.e(F2.a.this, this);
                    return e5;
                }
            })).w(new g2.f() { // from class: com.beetalk.sdk.sns.b
                @Override // g2.f
                public final Object a(g2.o oVar) {
                    SocialMediaProfileResponse f5;
                    f5 = c.f(oVar);
                    return f5;
                }
            }, g2.o.f18892k);
        }
        o.a aVar = g2.o.f18891j;
        com.garena.pay.android.l d5 = g5.d();
        String message = g5.e().getMessage();
        if (message == null) {
            message = "";
        }
        return aVar.r(new W2.b(d5, message));
    }
}
