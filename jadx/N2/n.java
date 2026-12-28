package N2;

import java.util.EnumSet;
import java.util.Set;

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
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class n {
    DISCONNECTED,
    CONNECTING,
    AUTHENTICATING,
    READY,
    JOINING,
    JOINED,
    CLOSED;


    /* renamed from: h, reason: collision with root package name */
    private static final Set f1680h;

    /* renamed from: i, reason: collision with root package name */
    private static final Set f1681i;

    /* renamed from: j, reason: collision with root package name */
    private static final Set f1682j;

    /* renamed from: k, reason: collision with root package name */
    private static final Set f1683k;

    /* renamed from: l, reason: collision with root package name */
    private static final Set f1684l;

    /* renamed from: v, reason: collision with root package name */
    private static final Set f1685v;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1687a;

        static {
            int[] iArr = new int[n.values().length];
            f1687a = iArr;
            try {
                iArr[n.DISCONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1687a[n.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1687a[n.AUTHENTICATING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1687a[n.READY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1687a[n.JOINING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1687a[n.JOINED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1687a[n.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        n nVar = DISCONNECTED;
        n nVar2 = CLOSED;
        f1680h = EnumSet.of(r1);
        f1681i = EnumSet.of(r2, nVar, nVar2);
        f1682j = EnumSet.of(r3, nVar, nVar2);
        f1683k = EnumSet.of(r4, nVar, nVar2);
        f1684l = EnumSet.of(r5, nVar, nVar2);
        f1685v = EnumSet.of(nVar, nVar2);
    }

    private n() {
    }

    public static n g(n nVar, n nVar2) {
        if (nVar.b(nVar2)) {
            O8.a.f("SignalingState").a("State transition: %s -> %s", new Object[]{nVar, nVar2});
            return nVar2;
        }
        O8.a.f("SignalingState").o("Invalid state transition: %s -> %s, staying in %s", new Object[]{nVar, nVar2, nVar});
        return nVar;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f1686w.clone();
    }

    public boolean b(n nVar) {
        switch (a.f1687a[ordinal()]) {
            case 1:
                return f1680h.contains(nVar);
            case 2:
                return f1681i.contains(nVar);
            case 3:
                return f1682j.contains(nVar);
            case 4:
                return f1683k.contains(nVar);
            case 5:
                return f1684l.contains(nVar);
            case 6:
                return f1685v.contains(nVar);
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
