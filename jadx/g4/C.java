package g4;

import java.io.IOException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class C {

    /* renamed from: a, reason: collision with root package name */
    private static final C f18916a = new C1507A("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* renamed from: b, reason: collision with root package name */
    private static final C f18917b = new C1507A("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* renamed from: c, reason: collision with root package name */
    private static final C f18918c = new B("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* renamed from: d, reason: collision with root package name */
    private static final C f18919d = new B("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* renamed from: e, reason: collision with root package name */
    private static final C f18920e = new z("base16()", "0123456789ABCDEF");

    C() {
    }

    public static C c() {
        return f18920e;
    }

    abstract void a(Appendable appendable, byte[] bArr, int i5, int i6);

    abstract int b(int i5);

    public final String d(byte[] bArr, int i5, int i6) {
        j.e(0, i6, bArr.length);
        StringBuilder sb = new StringBuilder(b(i6));
        try {
            a(sb, bArr, 0, i6);
            return sb.toString();
        } catch (IOException e5) {
            throw new AssertionError(e5);
        }
    }
}
