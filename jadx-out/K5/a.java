package K5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Class f1973a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f1974b;

    public a(java.lang.Class cls, java.lang.Object obj) {
        this.f1973a = (java.lang.Class) q5.s.b(cls);
        this.f1974b = q5.s.b(obj);
    }

    public java.lang.Object a() {
        return this.f1974b;
    }

    public java.lang.Class b() {
        return this.f1973a;
    }

    public java.lang.String toString() {
        return java.lang.String.format("Event{type: %s, payload: %s}", this.f1973a, this.f1974b);
    }
}
