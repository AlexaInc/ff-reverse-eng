package r4;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum a0 {
    GOOGLE_ANALYTICS(0),
    GOOGLE_SIGNAL(1),
    SGTM(2),
    SGTM_CLIENT(3),
    GOOGLE_SIGNAL_PENDING(4),
    UNKNOWN(99);


    /* renamed from: a, reason: collision with root package name */
    private final int f30509a;

    a0(int i9) {
        this.f30509a = i9;
    }

    public static r4.a0 b(int i9) {
        for (r4.a0 a0Var : values()) {
            if (a0Var.f30509a == i9) {
                return a0Var;
            }
        }
        return UNKNOWN;
    }

    public final int a() {
        return this.f30509a;
    }
}
