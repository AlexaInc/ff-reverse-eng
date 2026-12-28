package p3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    protected java.lang.Boolean f30164a;

    /* renamed from: b, reason: collision with root package name */
    protected java.lang.String f30165b;

    public f() {
        this.f30164a = java.lang.Boolean.FALSE;
    }

    public final p3.f a(java.lang.String str) {
        this.f30165b = str;
        return this;
    }

    public f(p3.g gVar) {
        boolean z9;
        java.lang.String str;
        this.f30164a = java.lang.Boolean.FALSE;
        p3.g.b(gVar);
        z9 = gVar.f30168b;
        this.f30164a = java.lang.Boolean.valueOf(z9);
        str = gVar.f30169c;
        this.f30165b = str;
    }
}
