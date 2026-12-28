package k4;

/* renamed from: k4.s6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public enum EnumC2593s6 implements k4.L0 {
    UNKNOWN_FORMAT(0),
    NV16(1),
    NV21(2),
    YV12(3),
    YUV_420_888(7),
    JPEG(8),
    BITMAP(4),
    CM_SAMPLE_BUFFER_REF(5),
    UI_IMAGE(6),
    CV_PIXEL_BUFFER_REF(9);


    /* renamed from: a, reason: collision with root package name */
    private final int f27170a;

    EnumC2593s6(int i9) {
        this.f27170a = i9;
    }

    @Override // k4.L0
    public final int zza() {
        return this.f27170a;
    }
}
