package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a extends s8.j {

    /* renamed from: c, reason: collision with root package name */
    private static final char[] f30747c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    protected final byte[] f30748a;

    /* renamed from: b, reason: collision with root package name */
    protected final int f30749b;

    public a(byte[] bArr, int i9) {
        if (bArr == null) {
            throw new java.lang.NullPointerException("data cannot be null");
        }
        if (bArr.length == 0 && i9 != 0) {
            throw new java.lang.IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i9 > 7 || i9 < 0) {
            throw new java.lang.IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f30748a = J8.a.c(bArr);
        this.f30749b = i9;
    }

    protected static byte[] g(byte[] bArr, int i9) {
        byte[] c9 = J8.a.c(bArr);
        if (i9 > 0) {
            int length = bArr.length - 1;
            c9[length] = (byte) ((com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE << i9) & c9[length]);
        }
        return c9;
    }

    @Override // s8.j
    protected boolean c(s8.j jVar) {
        if (!(jVar instanceof s8.a)) {
            return false;
        }
        s8.a aVar = (s8.a) jVar;
        return this.f30749b == aVar.f30749b && J8.a.a(h(), aVar.h());
    }

    @Override // s8.j
    s8.j f() {
        return new s8.l(this.f30748a, this.f30749b);
    }

    public byte[] h() {
        return g(this.f30748a, this.f30749b);
    }

    @Override // s8.j, s8.e
    public int hashCode() {
        return this.f30749b ^ J8.a.h(h());
    }

    public int j() {
        return this.f30749b;
    }

    public java.lang.String k() {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer("#");
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            new s8.h(byteArrayOutputStream).f(this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i9 = 0; i9 != byteArray.length; i9++) {
                char[] cArr = f30747c;
                stringBuffer.append(cArr[(byteArray[i9] >>> 4) & 15]);
                stringBuffer.append(cArr[byteArray[i9] & 15]);
            }
            return stringBuffer.toString();
        } catch (java.io.IOException e9) {
            throw new s8.i("Internal error encoding BitString: " + e9.getMessage(), e9);
        }
    }

    public java.lang.String toString() {
        return k();
    }
}
