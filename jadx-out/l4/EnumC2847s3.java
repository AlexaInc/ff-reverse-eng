package l4;

/* renamed from: l4.s3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public enum EnumC2847s3 implements l4.InterfaceC2767h {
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
    private final int f28411a;

    EnumC2847s3(int i9) {
        this.f28411a = i9;
    }

    @Override // l4.InterfaceC2767h
    public final int zza() {
        return this.f28411a;
    }
}
