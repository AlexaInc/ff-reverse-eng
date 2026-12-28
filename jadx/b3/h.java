package b3;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final Z2.c f9041a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f9042b;

    public h(Z2.c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f9041a = cVar;
        this.f9042b = bArr;
    }

    public byte[] a() {
        return this.f9042b;
    }

    public Z2.c b() {
        return this.f9041a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f9041a.equals(hVar.f9041a)) {
            return Arrays.equals(this.f9042b, hVar.f9042b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f9041a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f9042b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f9041a + ", bytes=[...]}";
    }
}
