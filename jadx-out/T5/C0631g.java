package T5;

/* renamed from: T5.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0631g implements T5.InterfaceC0632h {

    /* renamed from: b, reason: collision with root package name */
    public static final T5.C0631g.a f4521b = new T5.C0631g.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.inject.Provider f4522a;

    /* renamed from: T5.g$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C0631g(com.google.firebase.inject.Provider transportFactoryProvider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transportFactoryProvider, "transportFactoryProvider");
        this.f4522a = transportFactoryProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] c(T5.y yVar) {
        java.lang.String encode = T5.z.f4600a.c().encode(yVar);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encode, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
        android.util.Log.d("EventGDTLogger", "Session Event Type: " + yVar.b().name());
        byte[] bytes = encode.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // T5.InterfaceC0632h
    public void a(T5.y sessionEvent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        ((com.google.android.datatransport.TransportFactory) this.f4522a.get()).a("FIREBASE_APPQUALITY_SESSION", T5.y.class, Z2.c.b("json"), new Z2.h() { // from class: T5.f
            @Override // Z2.h
            public final java.lang.Object apply(java.lang.Object obj) {
                byte[] c9;
                c9 = T5.C0631g.this.c((T5.y) obj);
                return c9;
            }
        }).a(Z2.d.f(sessionEvent));
    }
}
