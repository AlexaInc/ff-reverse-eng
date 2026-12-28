package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class C {

    /* renamed from: a, reason: collision with root package name */
    private static final g4.C f24116a = new g4.C1991A("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* renamed from: b, reason: collision with root package name */
    private static final g4.C f24117b = new g4.C1991A("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* renamed from: c, reason: collision with root package name */
    private static final g4.C f24118c = new g4.B("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* renamed from: d, reason: collision with root package name */
    private static final g4.C f24119d = new g4.B("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* renamed from: e, reason: collision with root package name */
    private static final g4.C f24120e = new g4.z("base16()", "0123456789ABCDEF");

    C() {
    }

    public static g4.C c() {
        return f24120e;
    }

    abstract void a(java.lang.Appendable appendable, byte[] bArr, int i9, int i10);

    abstract int b(int i9);

    public final java.lang.String d(byte[] bArr, int i9, int i10) {
        g4.j.e(0, i10, bArr.length);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(b(i10));
        try {
            a(sb, bArr, 0, i10);
            return sb.toString();
        } catch (java.io.IOException e9) {
            throw new java.lang.AssertionError(e9);
        }
    }
}
