package S6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class g implements S6.f {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.jvm.functions.Function0 f4181a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.ThreadLocal f4182b;

    public static final class a extends java.lang.ThreadLocal {
        a() {
        }

        @Override // java.lang.ThreadLocal
        protected java.lang.Object initialValue() {
            return S6.g.this.b().invoke();
        }
    }

    public g(kotlin.jvm.functions.Function0 factory) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(factory, "factory");
        this.f4181a = factory;
        this.f4182b = new S6.g.a();
    }

    @Override // S6.f
    public java.lang.Object a(java.lang.Object obj, L7.i iVar) {
        return S6.f.a.a(this, obj, iVar);
    }

    public final kotlin.jvm.functions.Function0 b() {
        return this.f4181a;
    }

    @Override // S6.f
    public java.lang.Object get() {
        java.lang.Object obj = this.f4182b.get();
        kotlin.jvm.internal.Intrinsics.c(obj);
        return obj;
    }
}
