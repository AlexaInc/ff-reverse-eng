package k4;

import com.appff.haptic.base.Utils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum X6 implements L0 {
    FORMAT_UNKNOWN(0),
    FORMAT_CODE_128(1),
    FORMAT_CODE_39(2),
    FORMAT_CODE_93(4),
    FORMAT_CODABAR(8),
    FORMAT_DATA_MATRIX(16),
    FORMAT_EAN_13(32),
    FORMAT_EAN_8(64),
    FORMAT_ITF(128),
    FORMAT_QR_CODE(256),
    FORMAT_UPC_A(512),
    FORMAT_UPC_E(1024),
    FORMAT_PDF417(2048),
    FORMAT_AZTEC(Utils.CONTINUOUS_EVENT);


    /* renamed from: a, reason: collision with root package name */
    private final int f20302a;

    X6(int i5) {
        this.f20302a = i5;
    }

    @Override // k4.L0
    public final int zza() {
        return this.f20302a;
    }
}
