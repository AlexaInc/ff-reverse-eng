package R4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a implements com.google.android.play.agesignals.d {

    /* renamed from: a, reason: collision with root package name */
    private com.google.android.play.agesignals.c f3818a;

    /* renamed from: b, reason: collision with root package name */
    private com.google.android.play.agesignals.g f3819b;

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.play.agesignals.c f3820c;

    /* renamed from: d, reason: collision with root package name */
    private com.google.android.play.agesignals.b f3821d;

    @Override // com.google.android.play.agesignals.d
    public com.google.android.gms.tasks.Task a(com.google.android.play.agesignals.a aVar) {
        com.google.android.play.agesignals.c cVar = this.f3820c;
        if (cVar != null) {
            return com.google.android.gms.tasks.AbstractC1789c.e(cVar);
        }
        com.google.android.play.agesignals.b bVar = this.f3821d;
        return bVar != null ? com.google.android.gms.tasks.AbstractC1789c.f(bVar) : com.google.android.gms.tasks.AbstractC1789c.e(new java.lang.IllegalStateException("FakeAgeSignalsManager not configured with an age signals access response or exception."));
    }

    @Override // com.google.android.play.agesignals.d
    public com.google.android.gms.tasks.Task b(com.google.android.play.agesignals.f fVar) {
        com.google.android.play.agesignals.c cVar = this.f3818a;
        if (cVar != null) {
            return com.google.android.gms.tasks.AbstractC1789c.e(cVar);
        }
        com.google.android.play.agesignals.g gVar = this.f3819b;
        return gVar != null ? com.google.android.gms.tasks.AbstractC1789c.f(gVar) : com.google.android.gms.tasks.AbstractC1789c.e(new java.lang.IllegalStateException("FakeAgeSignalsManager not configured with a response or exception."));
    }

    public void c(com.google.android.play.agesignals.b bVar) {
        this.f3820c = null;
        this.f3821d = bVar;
    }

    public void d(com.google.android.play.agesignals.c cVar) {
        this.f3818a = cVar;
        this.f3819b = null;
    }

    public void e(com.google.android.play.agesignals.g gVar) {
        this.f3818a = null;
        this.f3819b = gVar;
    }

    public void f(com.google.android.play.agesignals.c cVar) {
        this.f3820c = cVar;
        this.f3821d = null;
    }
}
