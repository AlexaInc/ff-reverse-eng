package D6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final D6.a f564a;

    /* renamed from: b, reason: collision with root package name */
    private final D6.d f565b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f566c;

    public c(D6.a aVar, D6.d dVar, java.lang.String str) {
        this.f564a = aVar;
        this.f565b = dVar;
        this.f566c = str;
    }

    public void a() {
        this.f564a.edit().remove(this.f566c).commit();
    }

    public java.lang.Object b() {
        return this.f565b.a(this.f564a.get().getString(this.f566c, null));
    }

    public void c(java.lang.Object obj) {
        D6.a aVar = this.f564a;
        aVar.a(aVar.edit().putString(this.f566c, this.f565b.serialize(obj)));
    }
}
