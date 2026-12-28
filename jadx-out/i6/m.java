package i6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class m implements h6.InterfaceC2084a {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzyb f24944a;

    public m(com.google.android.gms.internal.mlkit_vision_barcode.zzyb zzybVar) {
        this.f24944a = zzybVar;
    }

    @Override // h6.InterfaceC2084a
    public final android.graphics.Rect a() {
        android.graphics.Point[] J22 = this.f24944a.J2();
        if (J22 == null) {
            return null;
        }
        int i9 = Integer.MIN_VALUE;
        int i10 = Integer.MIN_VALUE;
        int i11 = com.google.protobuf.Reader.READ_DONE;
        int i12 = com.google.protobuf.Reader.READ_DONE;
        for (android.graphics.Point point : J22) {
            i11 = java.lang.Math.min(i11, point.x);
            i9 = java.lang.Math.max(i9, point.x);
            i12 = java.lang.Math.min(i12, point.y);
            i10 = java.lang.Math.max(i10, point.y);
        }
        return new android.graphics.Rect(i11, i12, i9, i10);
    }

    @Override // h6.InterfaceC2084a
    public final java.lang.String b() {
        return this.f24944a.I2();
    }

    @Override // h6.InterfaceC2084a
    public final android.graphics.Point[] c() {
        return this.f24944a.J2();
    }

    @Override // h6.InterfaceC2084a
    public final int d() {
        return this.f24944a.zza();
    }

    @Override // h6.InterfaceC2084a
    public final int getValueType() {
        return this.f24944a.zzb();
    }
}
