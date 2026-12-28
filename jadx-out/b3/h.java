package b3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final Z2.c f12007a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f12008b;

    public h(Z2.c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new java.lang.NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new java.lang.NullPointerException("bytes is null");
        }
        this.f12007a = cVar;
        this.f12008b = bArr;
    }

    public byte[] a() {
        return this.f12008b;
    }

    public Z2.c b() {
        return this.f12007a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3.h)) {
            return false;
        }
        b3.h hVar = (b3.h) obj;
        if (this.f12007a.equals(hVar.f12007a)) {
            return java.util.Arrays.equals(this.f12008b, hVar.f12008b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f12007a.hashCode() ^ 1000003) * 1000003) ^ java.util.Arrays.hashCode(this.f12008b);
    }

    public java.lang.String toString() {
        return "EncodedPayload{encoding=" + this.f12007a + ", bytes=[...]}";
    }
}
