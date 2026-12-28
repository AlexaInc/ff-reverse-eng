package j$.time.chrono;

/* renamed from: j$.time.chrono.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract /* synthetic */ class AbstractC2125i {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f25011a;

    static {
        int[] iArr = new int[j$.time.temporal.a.values().length];
        f25011a = iArr;
        try {
            iArr[j$.time.temporal.a.INSTANT_SECONDS.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            f25011a[j$.time.temporal.a.OFFSET_SECONDS.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
    }
}
