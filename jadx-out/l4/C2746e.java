package l4;

/* renamed from: l4.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2746e implements l4.InterfaceC2781j {

    /* renamed from: a, reason: collision with root package name */
    private final int f28146a;

    /* renamed from: b, reason: collision with root package name */
    private final l4.EnumC2774i f28147b;

    C2746e(int i9, l4.EnumC2774i enumC2774i) {
        this.f28146a = i9;
        this.f28147b = enumC2774i;
    }

    @Override // java.lang.annotation.Annotation
    public final java.lang.Class annotationType() {
        return l4.InterfaceC2781j.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l4.InterfaceC2781j)) {
            return false;
        }
        l4.InterfaceC2781j interfaceC2781j = (l4.InterfaceC2781j) obj;
        return this.f28146a == interfaceC2781j.zza() && this.f28147b.equals(interfaceC2781j.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f28146a ^ 14552422) + (this.f28147b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final java.lang.String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f28146a + "intEncoding=" + this.f28147b + ')';
    }

    @Override // l4.InterfaceC2781j
    public final int zza() {
        return this.f28146a;
    }

    @Override // l4.InterfaceC2781j
    public final l4.EnumC2774i zzb() {
        return this.f28147b;
    }
}
