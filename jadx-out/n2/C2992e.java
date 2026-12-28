package n2;

/* renamed from: n2.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2992e implements R1.InterfaceC0612e {

    /* renamed from: b, reason: collision with root package name */
    public static final n2.C2992e.b f29526b = new n2.C2992e.b(null);

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.Map f29527c = new java.util.HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f29528a = new java.util.HashMap();

    /* renamed from: n2.e$a */
    public interface a {
        boolean a(int i9, android.content.Intent intent);
    }

    /* renamed from: n2.e$b */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final synchronized n2.C2992e.a b(int i9) {
            return (n2.C2992e.a) n2.C2992e.f29527c.get(java.lang.Integer.valueOf(i9));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(int i9, int i10, android.content.Intent intent) {
            n2.C2992e.a b9 = b(i9);
            if (b9 != null) {
                return b9.a(i10, intent);
            }
            return false;
        }

        public final synchronized void c(int i9, n2.C2992e.a callback) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
            if (n2.C2992e.f29527c.containsKey(java.lang.Integer.valueOf(i9))) {
                return;
            }
            n2.C2992e.f29527c.put(java.lang.Integer.valueOf(i9), callback);
        }

        private b() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: n2.e$c */
    public static final class c {

        /* renamed from: W0, reason: collision with root package name */
        private static final /* synthetic */ y7.InterfaceC3488a f29529W0;

        /* renamed from: Z, reason: collision with root package name */
        private static final /* synthetic */ n2.C2992e.c[] f29532Z;

        /* renamed from: a, reason: collision with root package name */
        private final int f29548a;

        /* renamed from: b, reason: collision with root package name */
        public static final n2.C2992e.c f29533b = new n2.C2992e.c("Login", 0, 0);

        /* renamed from: c, reason: collision with root package name */
        public static final n2.C2992e.c f29534c = new n2.C2992e.c("Share", 1, 1);

        /* renamed from: d, reason: collision with root package name */
        public static final n2.C2992e.c f29535d = new n2.C2992e.c("Message", 2, 2);

        /* renamed from: e, reason: collision with root package name */
        public static final n2.C2992e.c f29536e = new n2.C2992e.c("Like", 3, 3);

        /* renamed from: f, reason: collision with root package name */
        public static final n2.C2992e.c f29537f = new n2.C2992e.c("GameRequest", 4, 4);

        /* renamed from: g, reason: collision with root package name */
        public static final n2.C2992e.c f29538g = new n2.C2992e.c("AppGroupCreate", 5, 5);

        /* renamed from: h, reason: collision with root package name */
        public static final n2.C2992e.c f29539h = new n2.C2992e.c("AppGroupJoin", 6, 6);

        /* renamed from: i, reason: collision with root package name */
        public static final n2.C2992e.c f29540i = new n2.C2992e.c("AppInvite", 7, 7);

        /* renamed from: j, reason: collision with root package name */
        public static final n2.C2992e.c f29541j = new n2.C2992e.c("DeviceShare", 8, 8);

        /* renamed from: k, reason: collision with root package name */
        public static final n2.C2992e.c f29542k = new n2.C2992e.c("GamingFriendFinder", 9, 9);

        /* renamed from: l, reason: collision with root package name */
        public static final n2.C2992e.c f29543l = new n2.C2992e.c("GamingGroupIntegration", 10, 10);

        /* renamed from: v, reason: collision with root package name */
        public static final n2.C2992e.c f29544v = new n2.C2992e.c("Referral", 11, 11);

        /* renamed from: w, reason: collision with root package name */
        public static final n2.C2992e.c f29545w = new n2.C2992e.c("GamingContextCreate", 12, 12);

        /* renamed from: x, reason: collision with root package name */
        public static final n2.C2992e.c f29546x = new n2.C2992e.c("GamingContextSwitch", 13, 13);

        /* renamed from: y, reason: collision with root package name */
        public static final n2.C2992e.c f29547y = new n2.C2992e.c("GamingContextChoose", 14, 14);

        /* renamed from: X, reason: collision with root package name */
        public static final n2.C2992e.c f29530X = new n2.C2992e.c("TournamentShareDialog", 15, 15);

        /* renamed from: Y, reason: collision with root package name */
        public static final n2.C2992e.c f29531Y = new n2.C2992e.c("TournamentJoinDialog", 16, 16);

        static {
            n2.C2992e.c[] a9 = a();
            f29532Z = a9;
            f29529W0 = y7.AbstractC3489b.a(a9);
        }

        private c(java.lang.String str, int i9, int i10) {
            this.f29548a = i10;
        }

        private static final /* synthetic */ n2.C2992e.c[] a() {
            return new n2.C2992e.c[]{f29533b, f29534c, f29535d, f29536e, f29537f, f29538g, f29539h, f29540i, f29541j, f29542k, f29543l, f29544v, f29545w, f29546x, f29547y, f29530X, f29531Y};
        }

        public static n2.C2992e.c valueOf(java.lang.String str) {
            return (n2.C2992e.c) java.lang.Enum.valueOf(n2.C2992e.c.class, str);
        }

        public static n2.C2992e.c[] values() {
            return (n2.C2992e.c[]) f29532Z.clone();
        }

        public final int b() {
            return com.facebook.e.q() + this.f29548a;
        }
    }

    @Override // R1.InterfaceC0612e
    public boolean a(int i9, int i10, android.content.Intent intent) {
        n2.C2992e.a aVar = (n2.C2992e.a) this.f29528a.get(java.lang.Integer.valueOf(i9));
        return aVar != null ? aVar.a(i10, intent) : f29526b.d(i9, i10, intent);
    }

    public final void c(int i9, n2.C2992e.a callback) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
        this.f29528a.put(java.lang.Integer.valueOf(i9), callback);
    }
}
