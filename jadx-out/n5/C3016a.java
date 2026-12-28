package n5;

/* renamed from: n5.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3016a {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f29674a;

    private C3016a(byte[] bArr, int i9, int i10) {
        byte[] bArr2 = new byte[i10];
        this.f29674a = bArr2;
        java.lang.System.arraycopy(bArr, i9, bArr2, 0, i10);
    }

    public static n5.C3016a a(byte[] bArr) {
        if (bArr != null) {
            return b(bArr, 0, bArr.length);
        }
        throw new java.lang.NullPointerException("data must be non-null");
    }

    public static n5.C3016a b(byte[] bArr, int i9, int i10) {
        if (bArr != null) {
            return new n5.C3016a(bArr, i9, i10);
        }
        throw new java.lang.NullPointerException("data must be non-null");
    }

    public int c() {
        return this.f29674a.length;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof n5.C3016a) {
            return java.util.Arrays.equals(((n5.C3016a) obj).f29674a, this.f29674a);
        }
        return false;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(this.f29674a);
    }

    public java.lang.String toString() {
        return "Bytes(" + m5.k.b(this.f29674a) + ")";
    }
}
