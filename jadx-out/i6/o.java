package i6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class o implements h6.InterfaceC2084a {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.mlkit_vision_barcode.zzu f24953a;

    public o(com.google.android.gms.internal.mlkit_vision_barcode.zzu zzuVar) {
        this.f24953a = zzuVar;
    }

    @Override // h6.InterfaceC2084a
    public final android.graphics.Rect a() {
        com.google.android.gms.internal.mlkit_vision_barcode.zzu zzuVar = this.f24953a;
        if (zzuVar.f18127e == null) {
            return null;
        }
        int i9 = 0;
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MIN_VALUE;
        int i12 = com.google.protobuf.Reader.READ_DONE;
        int i13 = com.google.protobuf.Reader.READ_DONE;
        while (true) {
            android.graphics.Point[] pointArr = zzuVar.f18127e;
            if (i9 >= pointArr.length) {
                return new android.graphics.Rect(i12, i13, i10, i11);
            }
            android.graphics.Point point = pointArr[i9];
            i12 = java.lang.Math.min(i12, point.x);
            i10 = java.lang.Math.max(i10, point.x);
            i13 = java.lang.Math.min(i13, point.y);
            i11 = java.lang.Math.max(i11, point.y);
            i9++;
        }
    }

    @Override // h6.InterfaceC2084a
    public final java.lang.String b() {
        return this.f24953a.f18124b;
    }

    @Override // h6.InterfaceC2084a
    public final android.graphics.Point[] c() {
        return this.f24953a.f18127e;
    }

    @Override // h6.InterfaceC2084a
    public final int d() {
        return this.f24953a.f18123a;
    }

    @Override // h6.InterfaceC2084a
    public final int getValueType() {
        return this.f24953a.f18126d;
    }
}
