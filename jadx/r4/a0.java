package r4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum a0 {
    GOOGLE_ANALYTICS(0),
    GOOGLE_SIGNAL(1),
    SGTM(2),
    SGTM_CLIENT(3),
    GOOGLE_SIGNAL_PENDING(4),
    UNKNOWN(99);


    /* renamed from: a, reason: collision with root package name */
    private final int f22961a;

    a0(int i5) {
        this.f22961a = i5;
    }

    public static a0 b(int i5) {
        for (a0 a0Var : values()) {
            if (a0Var.f22961a == i5) {
                return a0Var;
            }
        }
        return UNKNOWN;
    }

    public final int a() {
        return this.f22961a;
    }
}
