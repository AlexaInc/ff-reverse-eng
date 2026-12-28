package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class V extends k4.H {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f26892a;

    /* renamed from: b, reason: collision with root package name */
    private int f26893b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ k4.X f26894c;

    V(k4.X x9, int i9) {
        this.f26894c = x9;
        this.f26892a = k4.X.l(x9, i9);
        this.f26893b = i9;
    }

    private final void a() {
        int B9;
        int i9 = this.f26893b;
        if (i9 == -1 || i9 >= this.f26894c.size() || !k4.AbstractC2554p.a(this.f26892a, k4.X.l(this.f26894c, this.f26893b))) {
            B9 = this.f26894c.B(this.f26892a);
            this.f26893b = B9;
        }
    }

    @Override // k4.H, java.util.Map.Entry
    public final java.lang.Object getKey() {
        return this.f26892a;
    }

    @Override // k4.H, java.util.Map.Entry
    public final java.lang.Object getValue() {
        java.util.Map q9 = this.f26894c.q();
        if (q9 != null) {
            return q9.get(this.f26892a);
        }
        a();
        int i9 = this.f26893b;
        if (i9 == -1) {
            return null;
        }
        return k4.X.o(this.f26894c, i9);
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object obj) {
        java.util.Map q9 = this.f26894c.q();
        if (q9 != null) {
            return q9.put(this.f26892a, obj);
        }
        a();
        int i9 = this.f26893b;
        if (i9 == -1) {
            this.f26894c.put(this.f26892a, obj);
            return null;
        }
        k4.X x9 = this.f26894c;
        java.lang.Object o9 = k4.X.o(x9, i9);
        k4.X.s(x9, this.f26893b, obj);
        return o9;
    }
}
