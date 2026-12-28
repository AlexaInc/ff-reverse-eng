package k4;

import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class V extends H {

    /* renamed from: a, reason: collision with root package name */
    private final Object f20254a;

    /* renamed from: b, reason: collision with root package name */
    private int f20255b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ X f20256c;

    V(X x5, int i5) {
        this.f20256c = x5;
        this.f20254a = X.l(x5, i5);
        this.f20255b = i5;
    }

    private final void a() {
        int B5;
        int i5 = this.f20255b;
        if (i5 == -1 || i5 >= this.f20256c.size() || !AbstractC1854p.a(this.f20254a, X.l(this.f20256c, this.f20255b))) {
            B5 = this.f20256c.B(this.f20254a);
            this.f20255b = B5;
        }
    }

    @Override // k4.H, java.util.Map.Entry
    public final Object getKey() {
        return this.f20254a;
    }

    @Override // k4.H, java.util.Map.Entry
    public final Object getValue() {
        Map q5 = this.f20256c.q();
        if (q5 != null) {
            return q5.get(this.f20254a);
        }
        a();
        int i5 = this.f20255b;
        if (i5 == -1) {
            return null;
        }
        return X.o(this.f20256c, i5);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map q5 = this.f20256c.q();
        if (q5 != null) {
            return q5.put(this.f20254a, obj);
        }
        a();
        int i5 = this.f20255b;
        if (i5 == -1) {
            this.f20256c.put(this.f20254a, obj);
            return null;
        }
        X x5 = this.f20256c;
        Object o5 = X.o(x5, i5);
        X.s(x5, this.f20255b, obj);
        return o5;
    }
}
