package j4;

/* renamed from: j4.I, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2336I {

    /* renamed from: i, reason: collision with root package name */
    private static final j4.AbstractC2346i f26014i = j4.AbstractC2346i.e("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f26015a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f26016b;

    /* renamed from: c, reason: collision with root package name */
    private final j4.InterfaceC2329B f26017c;

    /* renamed from: d, reason: collision with root package name */
    private final d6.m f26018d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.tasks.Task f26019e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.tasks.Task f26020f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f26021g;

    /* renamed from: h, reason: collision with root package name */
    private final int f26022h;

    public C2336I(android.content.Context context, final d6.m mVar, j4.InterfaceC2329B interfaceC2329B, java.lang.String str) {
        new java.util.HashMap();
        new java.util.HashMap();
        this.f26015a = context.getPackageName();
        this.f26016b = d6.AbstractC1908c.a(context);
        this.f26018d = mVar;
        this.f26017c = interfaceC2329B;
        j4.T.a();
        this.f26021g = str;
        this.f26019e = d6.C1912g.a().b(new java.util.concurrent.Callable() { // from class: j4.G
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return j4.C2336I.this.a();
            }
        });
        d6.C1912g a9 = d6.C1912g.a();
        j$.util.Objects.requireNonNull(mVar);
        this.f26020f = a9.b(new java.util.concurrent.Callable() { // from class: j4.H
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return d6.m.this.a();
            }
        });
        j4.AbstractC2346i abstractC2346i = f26014i;
        this.f26022h = abstractC2346i.containsKey(str) ? com.google.android.gms.dynamite.DynamiteModule.b(context, (java.lang.String) abstractC2346i.get(str)) : -1;
    }

    final /* synthetic */ java.lang.String a() {
        return z3.C3516h.a().b(this.f26021g);
    }
}
