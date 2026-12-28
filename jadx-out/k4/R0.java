package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class R0 implements H5.b {

    /* renamed from: d, reason: collision with root package name */
    private static final G5.d f26856d = new G5.d() { // from class: k4.Q0
        @Override // G5.d
        public final void a(java.lang.Object obj, java.lang.Object obj2) {
            int i9 = k4.R0.f26857e;
            throw new G5.b("Couldn't find encoder for type ".concat(java.lang.String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f26857e = 0;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f26858a = new java.util.HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f26859b = new java.util.HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final G5.d f26860c = f26856d;

    @Override // H5.b
    public final /* bridge */ /* synthetic */ H5.b a(java.lang.Class cls, G5.d dVar) {
        this.f26858a.put(cls, dVar);
        this.f26859b.remove(cls);
        return this;
    }

    public final k4.S0 b() {
        return new k4.S0(new java.util.HashMap(this.f26858a), new java.util.HashMap(this.f26859b), this.f26860c);
    }
}
