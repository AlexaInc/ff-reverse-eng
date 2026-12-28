package n2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class O {

    /* renamed from: b, reason: collision with root package name */
    public static final n2.O.a f29447b;

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.EnumSet f29448c;

    /* renamed from: d, reason: collision with root package name */
    public static final n2.O f29449d = new n2.O("None", 0, 0);

    /* renamed from: e, reason: collision with root package name */
    public static final n2.O f29450e = new n2.O(org.webrtc.PeerConnectionFactory.TRIAL_ENABLED, 1, 1);

    /* renamed from: f, reason: collision with root package name */
    public static final n2.O f29451f = new n2.O("RequireConfirm", 2, 2);

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ n2.O[] f29452g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f29453h;

    /* renamed from: a, reason: collision with root package name */
    private final long f29454a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final java.util.EnumSet a(long j9) {
            java.util.EnumSet noneOf = java.util.EnumSet.noneOf(n2.O.class);
            java.util.Iterator it = n2.O.f29448c.iterator();
            while (it.hasNext()) {
                n2.O o9 = (n2.O) it.next();
                if ((o9.c() & j9) != 0) {
                    noneOf.add(o9);
                }
            }
            kotlin.jvm.internal.Intrinsics.c(noneOf);
            return noneOf;
        }

        private a() {
        }
    }

    static {
        n2.O[] a9 = a();
        f29452g = a9;
        f29453h = y7.AbstractC3489b.a(a9);
        f29447b = new n2.O.a(null);
        java.util.EnumSet allOf = java.util.EnumSet.allOf(n2.O.class);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(allOf, "allOf(...)");
        f29448c = allOf;
    }

    private O(java.lang.String str, int i9, long j9) {
        this.f29454a = j9;
    }

    private static final /* synthetic */ n2.O[] a() {
        return new n2.O[]{f29449d, f29450e, f29451f};
    }

    public static n2.O valueOf(java.lang.String str) {
        return (n2.O) java.lang.Enum.valueOf(n2.O.class, str);
    }

    public static n2.O[] values() {
        return (n2.O[]) f29452g.clone();
    }

    public final long c() {
        return this.f29454a;
    }
}
