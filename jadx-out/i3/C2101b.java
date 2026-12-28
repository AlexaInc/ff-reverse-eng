package i3;

/* renamed from: i3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2101b extends i3.f {

    /* renamed from: a, reason: collision with root package name */
    private final l3.InterfaceC2712a f24822a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f24823b;

    C2101b(l3.InterfaceC2712a interfaceC2712a, java.util.Map map) {
        if (interfaceC2712a == null) {
            throw new java.lang.NullPointerException("Null clock");
        }
        this.f24822a = interfaceC2712a;
        if (map == null) {
            throw new java.lang.NullPointerException("Null values");
        }
        this.f24823b = map;
    }

    @Override // i3.f
    l3.InterfaceC2712a e() {
        return this.f24822a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i3.f) {
            i3.f fVar = (i3.f) obj;
            if (this.f24822a.equals(fVar.e()) && this.f24823b.equals(fVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // i3.f
    java.util.Map h() {
        return this.f24823b;
    }

    public int hashCode() {
        return ((this.f24822a.hashCode() ^ 1000003) * 1000003) ^ this.f24823b.hashCode();
    }

    public java.lang.String toString() {
        return "SchedulerConfig{clock=" + this.f24822a + ", values=" + this.f24823b + "}";
    }
}
