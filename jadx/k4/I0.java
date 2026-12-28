package k4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class I0 implements N0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f19827a;

    /* renamed from: b, reason: collision with root package name */
    private final M0 f19828b;

    I0(int i5, M0 m02) {
        this.f19827a = i5;
        this.f19828b = m02;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return N0.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N0)) {
            return false;
        }
        N0 n02 = (N0) obj;
        return this.f19827a == n02.zza() && this.f19828b.equals(n02.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f19827a ^ 14552422) + (this.f19828b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f19827a + "intEncoding=" + this.f19828b + ')';
    }

    @Override // k4.N0
    public final int zza() {
        return this.f19827a;
    }

    @Override // k4.N0
    public final M0 zzb() {
        return this.f19828b;
    }
}
