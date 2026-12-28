package k4;

/* renamed from: k4.d9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum EnumC1732d9 implements L0 {
    UNRECOGNIZED(0),
    CODE_128(1),
    CODE_39(2),
    CODE_93(3),
    CODABAR(4),
    DATA_MATRIX(5),
    EAN_13(6),
    EAN_8(7),
    ITF(8),
    QR_CODE(9),
    UPC_A(10),
    UPC_E(11),
    PDF417(12),
    AZTEC(13),
    DATABAR(14),
    TEZ_CODE(16);


    /* renamed from: a, reason: collision with root package name */
    private final int f20393a;

    EnumC1732d9(int i5) {
        this.f20393a = i5;
    }

    @Override // k4.L0
    public final int zza() {
        return this.f20393a;
    }
}
