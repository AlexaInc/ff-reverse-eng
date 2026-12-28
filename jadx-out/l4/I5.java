package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class I5 {
    public static void a(l4.C2884x5 c2884x5, int i9, int i10, long j9, int i11, int i12, int i13, int i14) {
        c2884x5.c(b(i9, i10, j9, i11, i12, i13, i14), l4.F3.INPUT_IMAGE_CONSTRUCTION);
    }

    private static l4.H5 b(int i9, int i10, long j9, int i11, int i12, int i13, int i14) {
        return new l4.H5(i9, i10, i13, i11, i12, android.os.SystemClock.elapsedRealtime() - j9, i14);
    }
}
