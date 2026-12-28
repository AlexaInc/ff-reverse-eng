package D2;

import G7.D;
import G7.p;
import L7.i;
import com.beetalk.sdk.helper.J;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f344a;

    /* renamed from: b, reason: collision with root package name */
    static final /* synthetic */ i[] f345b = {D.d(new p(a.class, "isPaymentTestChannelEnabled", "isPaymentTestChannelEnabled()Z", 0)), D.d(new p(a.class, "isObfuscateToken", "isObfuscateToken()Z", 0)), D.d(new p(a.class, "extraUserAgent", "getExtraUserAgent()[Ljava/lang/String;", 0))};

    /* renamed from: c, reason: collision with root package name */
    private static final J f346c;

    /* renamed from: d, reason: collision with root package name */
    private static final J f347d;

    /* renamed from: e, reason: collision with root package name */
    private static final J f348e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f349f;

    static {
        a aVar = new a();
        f344a = aVar;
        Boolean bool = Boolean.FALSE;
        f346c = new J(aVar, bool);
        f347d = new J(aVar, bool);
        f348e = new J(aVar, new String[0]);
    }

    private a() {
    }

    public final String[] a() {
        return (String[]) f348e.a(this, f345b[2]);
    }

    public final boolean b() {
        return f349f;
    }

    public final boolean c() {
        return ((Boolean) f347d.a(this, f345b[1])).booleanValue();
    }

    public final boolean d() {
        return ((Boolean) f346c.a(this, f345b[0])).booleanValue();
    }

    public final void e(boolean z5) {
        f349f = z5;
    }

    public final void f(boolean z5) {
        f347d.b(this, f345b[1], Boolean.valueOf(z5));
    }

    public final void g(boolean z5) {
        f346c.b(this, f345b[0], Boolean.valueOf(z5));
    }
}
