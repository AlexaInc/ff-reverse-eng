package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private static final long f30762a = java.lang.Runtime.getRuntime().maxMemory();

    static int a(int i9) {
        int i10 = 1;
        if (i9 > 127) {
            int i11 = 1;
            while (true) {
                i9 >>>= 8;
                if (i9 == 0) {
                    break;
                }
                i11++;
            }
            for (int i12 = (i11 - 1) * 8; i12 >= 0; i12 -= 8) {
                i10++;
            }
        }
        return i10;
    }
}
