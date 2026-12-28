package kotlin.random;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class b extends kotlin.random.a {

    /* renamed from: c, reason: collision with root package name */
    private final kotlin.random.b.a f27372c = new kotlin.random.b.a();

    public static final class a extends java.lang.ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.util.Random initialValue() {
            return new java.util.Random();
        }
    }

    @Override // kotlin.random.a
    public java.util.Random f() {
        java.lang.Object obj = this.f27372c.get();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (java.util.Random) obj;
    }
}
