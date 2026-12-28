package k4;

/* renamed from: k4.s6, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum EnumC1893s6 implements L0 {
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
    private final int f20532a;

    EnumC1893s6(int i5) {
        this.f20532a = i5;
    }

    @Override // k4.L0
    public final int zza() {
        return this.f20532a;
    }
}
