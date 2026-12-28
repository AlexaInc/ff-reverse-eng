package l4;

/* renamed from: l4.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2013e implements InterfaceC2048j {

    /* renamed from: a, reason: collision with root package name */
    private final int f21331a;

    /* renamed from: b, reason: collision with root package name */
    private final EnumC2041i f21332b;

    C2013e(int i5, EnumC2041i enumC2041i) {
        this.f21331a = i5;
        this.f21332b = enumC2041i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC2048j.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC2048j)) {
            return false;
        }
        InterfaceC2048j interfaceC2048j = (InterfaceC2048j) obj;
        return this.f21331a == interfaceC2048j.zza() && this.f21332b.equals(interfaceC2048j.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f21331a ^ 14552422) + (this.f21332b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f21331a + "intEncoding=" + this.f21332b + ')';
    }

    @Override // l4.InterfaceC2048j
    public final int zza() {
        return this.f21331a;
    }

    @Override // l4.InterfaceC2048j
    public final EnumC2041i zzb() {
        return this.f21332b;
    }
}
