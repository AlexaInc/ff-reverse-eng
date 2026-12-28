package l4;

/* renamed from: l4.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2809n implements H5.b {

    /* renamed from: d, reason: collision with root package name */
    private static final G5.d f28301d = new G5.d() { // from class: l4.m
        @Override // G5.d
        public final void a(java.lang.Object obj, java.lang.Object obj2) {
            int i9 = l4.C2809n.f28302e;
            throw new G5.b("Couldn't find encoder for type ".concat(java.lang.String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f28302e = 0;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f28303a = new java.util.HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f28304b = new java.util.HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final G5.d f28305c = f28301d;

    @Override // H5.b
    public final /* bridge */ /* synthetic */ H5.b a(java.lang.Class cls, G5.d dVar) {
        this.f28303a.put(cls, dVar);
        this.f28304b.remove(cls);
        return this;
    }

    public final l4.C2816o b() {
        return new l4.C2816o(new java.util.HashMap(this.f28303a), new java.util.HashMap(this.f28304b), this.f28305c);
    }
}
