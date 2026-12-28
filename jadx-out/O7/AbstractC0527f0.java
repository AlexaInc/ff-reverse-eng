package O7;

/* renamed from: O7.f0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0527f0 {

    /* renamed from: a, reason: collision with root package name */
    private static final T7.G f3135a = new T7.G("REMOVED_TASK");

    /* renamed from: b, reason: collision with root package name */
    private static final T7.G f3136b = new T7.G("CLOSED_EMPTY");

    public static final long c(long j9) {
        if (j9 <= 0) {
            return 0L;
        }
        if (j9 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return j9 * 1000000;
    }
}
