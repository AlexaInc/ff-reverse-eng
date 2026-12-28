package e1;

import G7.D;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.J;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f18384a;

    /* renamed from: b, reason: collision with root package name */
    static final /* synthetic */ L7.i[] f18385b = {D.d(new G7.p(c.class, "verifierToken", "getVerifierToken()Ljava/lang/String;", 0)), D.d(new G7.p(c.class, "identityToken", "getIdentityToken()Ljava/lang/String;", 0))};

    /* renamed from: c, reason: collision with root package name */
    private static final com.beetalk.sdk.cache.h f18386c;

    /* renamed from: d, reason: collision with root package name */
    private static final J f18387d;

    /* renamed from: e, reason: collision with root package name */
    private static final J f18388e;

    static {
        c cVar = new c();
        f18384a = cVar;
        f18386c = com.beetalk.sdk.cache.h.a(X.M());
        f18387d = new J(cVar, "");
        f18388e = new J(cVar, "");
    }

    private c() {
    }

    public final String a() {
        return (String) f18388e.a(this, f18385b[1]);
    }

    public final String b() {
        String b5 = f18386c.b("account_security_open_id", "");
        Intrinsics.checkNotNullExpressionValue(b5, "getString(...)");
        return b5;
    }

    public final String c() {
        return (String) f18387d.a(this, f18385b[0]);
    }

    public final void d() {
        synchronized (this) {
            c cVar = f18384a;
            cVar.g("");
            cVar.e("");
            Unit unit = Unit.a;
        }
    }

    public final void e(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f18388e.b(this, f18385b[1], str);
    }

    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        f18386c.c("account_security_open_id", str);
    }

    public final void g(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f18387d.b(this, f18385b[0], str);
    }
}
