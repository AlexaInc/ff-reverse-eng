package S1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class G implements java.io.Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final S1.G.a f4046b = new S1.G.a(null);
    private static final long serialVersionUID = 20160629001L;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.HashMap f4047a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements java.io.Serializable {

        /* renamed from: b, reason: collision with root package name */
        public static final S1.G.b.a f4048b = new S1.G.b.a(null);
        private static final long serialVersionUID = 20160629001L;

        /* renamed from: a, reason: collision with root package name */
        private final java.util.HashMap f4049a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(java.util.HashMap proxyEvents) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(proxyEvents, "proxyEvents");
            this.f4049a = proxyEvents;
        }

        private final java.lang.Object readResolve() throws java.io.ObjectStreamException {
            return new S1.G(this.f4049a);
        }
    }

    public G() {
        this.f4047a = new java.util.HashMap();
    }

    private final java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        return new S1.G.b(this.f4047a);
    }

    public final void a(S1.C0614a accessTokenAppIdPair, java.util.List appEvents) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appEvents, "appEvents");
        if (!this.f4047a.containsKey(accessTokenAppIdPair)) {
            this.f4047a.put(accessTokenAppIdPair, kotlin.collections.CollectionsKt.o0(appEvents));
            return;
        }
        java.util.List list = (java.util.List) this.f4047a.get(accessTokenAppIdPair);
        if (list != null) {
            list.addAll(appEvents);
        }
    }

    public final java.util.Set b() {
        java.util.Set entrySet = this.f4047a.entrySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
        return entrySet;
    }

    public G(java.util.HashMap appEventMap) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appEventMap, "appEventMap");
        java.util.HashMap hashMap = new java.util.HashMap();
        this.f4047a = hashMap;
        hashMap.putAll(appEventMap);
    }
}
