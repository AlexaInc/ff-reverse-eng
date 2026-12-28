package j3;

/* renamed from: j3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2306b extends j3.AbstractC2315k {

    /* renamed from: a, reason: collision with root package name */
    private final long f25979a;

    /* renamed from: b, reason: collision with root package name */
    private final b3.p f25980b;

    /* renamed from: c, reason: collision with root package name */
    private final b3.i f25981c;

    C2306b(long j9, b3.p pVar, b3.i iVar) {
        this.f25979a = j9;
        if (pVar == null) {
            throw new java.lang.NullPointerException("Null transportContext");
        }
        this.f25980b = pVar;
        if (iVar == null) {
            throw new java.lang.NullPointerException("Null event");
        }
        this.f25981c = iVar;
    }

    @Override // j3.AbstractC2315k
    public b3.i b() {
        return this.f25981c;
    }

    @Override // j3.AbstractC2315k
    public long c() {
        return this.f25979a;
    }

    @Override // j3.AbstractC2315k
    public b3.p d() {
        return this.f25980b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j3.AbstractC2315k) {
            j3.AbstractC2315k abstractC2315k = (j3.AbstractC2315k) obj;
            if (this.f25979a == abstractC2315k.c() && this.f25980b.equals(abstractC2315k.d()) && this.f25981c.equals(abstractC2315k.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j9 = this.f25979a;
        return this.f25981c.hashCode() ^ ((((((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003) ^ this.f25980b.hashCode()) * 1000003);
    }

    public java.lang.String toString() {
        return "PersistedEvent{id=" + this.f25979a + ", transportContext=" + this.f25980b + ", event=" + this.f25981c + "}";
    }
}
