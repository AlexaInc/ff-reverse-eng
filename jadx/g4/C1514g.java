package g4;

import java.util.Arrays;

/* renamed from: g4.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1514g {

    /* renamed from: a, reason: collision with root package name */
    private final String f18956a;

    /* renamed from: b, reason: collision with root package name */
    private final C1512e f18957b;

    /* renamed from: c, reason: collision with root package name */
    private C1512e f18958c;

    /* synthetic */ C1514g(String str, AbstractC1513f abstractC1513f) {
        C1512e c1512e = new C1512e(null);
        this.f18957b = c1512e;
        this.f18958c = c1512e;
        str.getClass();
        this.f18956a = str;
    }

    public final C1514g a(String str, int i5) {
        String valueOf = String.valueOf(i5);
        C1510c c1510c = new C1510c(null);
        this.f18958c.f18955c = c1510c;
        this.f18958c = c1510c;
        c1510c.f18954b = valueOf;
        c1510c.f18953a = "errorCode";
        return this;
    }

    public final C1514g b(String str, Object obj) {
        C1512e c1512e = new C1512e(null);
        this.f18958c.f18955c = c1512e;
        this.f18958c = c1512e;
        c1512e.f18954b = obj;
        c1512e.f18953a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f18956a);
        sb.append('{');
        C1512e c1512e = this.f18957b.f18955c;
        String str = "";
        while (c1512e != null) {
            Object obj = c1512e.f18954b;
            boolean z5 = c1512e instanceof C1510c;
            sb.append(str);
            String str2 = c1512e.f18953a;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r3.length() - 1);
            }
            c1512e = c1512e.f18955c;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
