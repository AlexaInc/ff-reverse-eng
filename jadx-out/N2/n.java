package N2;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 N2.n, still in use, count: 1, list:
  (r1v1 N2.n) from 0x004c: INVOKE (r1v1 N2.n) STATIC call: java.util.EnumSet.of(java.lang.Enum):java.util.EnumSet A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>):java.util.EnumSet<E extends java.lang.Enum<E>> (c), WRAPPED] (LINE:77)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class n {
    DISCONNECTED,
    CONNECTING,
    AUTHENTICATING,
    READY,
    JOINING,
    JOINED,
    CLOSED;


    /* renamed from: h, reason: collision with root package name */
    private static final java.util.Set f2783h;

    /* renamed from: i, reason: collision with root package name */
    private static final java.util.Set f2784i;

    /* renamed from: j, reason: collision with root package name */
    private static final java.util.Set f2785j;

    /* renamed from: k, reason: collision with root package name */
    private static final java.util.Set f2786k;

    /* renamed from: l, reason: collision with root package name */
    private static final java.util.Set f2787l;

    /* renamed from: v, reason: collision with root package name */
    private static final java.util.Set f2788v;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2790a;

        static {
            int[] iArr = new int[N2.n.values().length];
            f2790a = iArr;
            try {
                iArr[N2.n.DISCONNECTED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f2790a[N2.n.CONNECTING.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f2790a[N2.n.AUTHENTICATING.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f2790a[N2.n.READY.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f2790a[N2.n.JOINING.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f2790a[N2.n.JOINED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f2790a[N2.n.CLOSED.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
        }
    }

    static {
        N2.n nVar = DISCONNECTED;
        N2.n nVar2 = CLOSED;
        f2783h = java.util.EnumSet.of(r1);
        f2784i = java.util.EnumSet.of(r2, nVar, nVar2);
        f2785j = java.util.EnumSet.of(r3, nVar, nVar2);
        f2786k = java.util.EnumSet.of(r4, nVar, nVar2);
        f2787l = java.util.EnumSet.of(r5, nVar, nVar2);
        f2788v = java.util.EnumSet.of(nVar, nVar2);
    }

    private n() {
    }

    public static N2.n g(N2.n nVar, N2.n nVar2) {
        if (nVar.b(nVar2)) {
            O8.a.f("SignalingState").a("State transition: %s -> %s", nVar, nVar2);
            return nVar2;
        }
        O8.a.f("SignalingState").o("Invalid state transition: %s -> %s, staying in %s", nVar, nVar2, nVar);
        return nVar;
    }

    public static N2.n valueOf(java.lang.String str) {
        return (N2.n) java.lang.Enum.valueOf(N2.n.class, str);
    }

    public static N2.n[] values() {
        return (N2.n[]) f2789w.clone();
    }

    public boolean b(N2.n nVar) {
        switch (N2.n.a.f2790a[ordinal()]) {
            case 1:
                return f2783h.contains(nVar);
            case 2:
                return f2784i.contains(nVar);
            case 3:
                return f2785j.contains(nVar);
            case 4:
                return f2786k.contains(nVar);
            case 5:
                return f2787l.contains(nVar);
            case 6:
                return f2788v.contains(nVar);
            default:
                return false;
        }
    }

    public boolean c() {
        return this == JOINING || this == JOINED;
    }

    public boolean d() {
        return ordinal() >= JOINED.ordinal();
    }

    public boolean e() {
        return (this == DISCONNECTED || this == CLOSED) ? false : true;
    }

    public boolean f() {
        return ordinal() >= READY.ordinal();
    }
}
