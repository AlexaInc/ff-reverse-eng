package W5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class b implements W5.i {

    /* renamed from: b, reason: collision with root package name */
    private static final W5.b.a f5467b = new W5.b.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Bundle f5468a;

    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.os.Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.f5468a = bundle == null ? android.os.Bundle.EMPTY : bundle;
    }

    @Override // W5.i
    public java.lang.Boolean a() {
        if (this.f5468a.containsKey("firebase_sessions_enabled")) {
            return java.lang.Boolean.valueOf(this.f5468a.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override // W5.i
    public java.lang.Object b(v7.InterfaceC3351c interfaceC3351c) {
        return W5.i.a.a(this, interfaceC3351c);
    }

    @Override // W5.i
    public kotlin.time.a c() {
        if (this.f5468a.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return kotlin.time.a.c(kotlin.time.b.o(this.f5468a.getInt("firebase_sessions_sessions_restart_timeout"), N7.b.f2910e));
        }
        return null;
    }

    @Override // W5.i
    public java.lang.Double d() {
        if (this.f5468a.containsKey("firebase_sessions_sampling_rate")) {
            return java.lang.Double.valueOf(this.f5468a.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }
}
