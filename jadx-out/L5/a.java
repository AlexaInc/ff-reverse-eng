package L5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class a extends L5.l {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f2092a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f2093b;

    a(java.lang.String str, java.util.List list) {
        if (str == null) {
            throw new java.lang.NullPointerException("Null userAgent");
        }
        this.f2092a = str;
        if (list == null) {
            throw new java.lang.NullPointerException("Null usedDates");
        }
        this.f2093b = list;
    }

    @Override // L5.l
    public java.util.List b() {
        return this.f2093b;
    }

    @Override // L5.l
    public java.lang.String c() {
        return this.f2092a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof L5.l) {
            L5.l lVar = (L5.l) obj;
            if (this.f2092a.equals(lVar.c()) && this.f2093b.equals(lVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f2092a.hashCode() ^ 1000003) * 1000003) ^ this.f2093b.hashCode();
    }

    public java.lang.String toString() {
        return "HeartBeatResult{userAgent=" + this.f2092a + ", usedDates=" + this.f2093b + "}";
    }
}
