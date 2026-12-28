package j3;

/* renamed from: j3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1617b extends AbstractC1626k {

    /* renamed from: a, reason: collision with root package name */
    private final long f19460a;

    /* renamed from: b, reason: collision with root package name */
    private final b3.p f19461b;

    /* renamed from: c, reason: collision with root package name */
    private final b3.i f19462c;

    C1617b(long j5, b3.p pVar, b3.i iVar) {
        this.f19460a = j5;
        if (pVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f19461b = pVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f19462c = iVar;
    }

    @Override // j3.AbstractC1626k
    public b3.i b() {
        return this.f19462c;
    }

    @Override // j3.AbstractC1626k
    public long c() {
        return this.f19460a;
    }

    @Override // j3.AbstractC1626k
    public b3.p d() {
        return this.f19461b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1626k) {
            AbstractC1626k abstractC1626k = (AbstractC1626k) obj;
            if (this.f19460a == abstractC1626k.c() && this.f19461b.equals(abstractC1626k.d()) && this.f19462c.equals(abstractC1626k.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j5 = this.f19460a;
        return this.f19462c.hashCode() ^ ((((((int) (j5 ^ (j5 >>> 32))) ^ 1000003) * 1000003) ^ this.f19461b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f19460a + ", transportContext=" + this.f19461b + ", event=" + this.f19462c + "}";
    }
}
