package l4;

import android.os.SystemClock;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class I5 {
    public static void a(C2151x5 c2151x5, int i5, int i6, long j5, int i7, int i8, int i9, int i10) {
        c2151x5.c(b(i5, i6, j5, i7, i8, i9, i10), F3.INPUT_IMAGE_CONSTRUCTION);
    }

    private static H5 b(int i5, int i6, long j5, int i7, int i8, int i9, int i10) {
        return new H5(i5, i6, i9, i7, i8, SystemClock.elapsedRealtime() - j5, i10);
    }
}
