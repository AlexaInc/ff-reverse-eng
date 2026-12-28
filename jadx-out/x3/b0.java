package x3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b0 {

    /* renamed from: d, reason: collision with root package name */
    private int f32206d;

    /* renamed from: b, reason: collision with root package name */
    private final y.C3465a f32204b = new y.C3465a();

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.tasks.TaskCompletionSource f32205c = new com.google.android.gms.tasks.TaskCompletionSource();

    /* renamed from: e, reason: collision with root package name */
    private boolean f32207e = false;

    /* renamed from: a, reason: collision with root package name */
    private final y.C3465a f32203a = new y.C3465a();

    public b0(java.lang.Iterable iterable) {
        java.util.Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f32203a.put(((com.google.android.gms.common.api.HasApiKey) it.next()).f(), null);
        }
        this.f32206d = this.f32203a.keySet().size();
    }

    public final com.google.android.gms.tasks.Task a() {
        return this.f32205c.a();
    }

    public final java.util.Set b() {
        return this.f32203a.keySet();
    }

    public final void c(x3.C3419b c3419b, com.google.android.gms.common.ConnectionResult connectionResult, java.lang.String str) {
        this.f32203a.put(c3419b, connectionResult);
        this.f32204b.put(c3419b, str);
        this.f32206d--;
        if (!connectionResult.N2()) {
            this.f32207e = true;
        }
        if (this.f32206d == 0) {
            if (!this.f32207e) {
                this.f32205c.c(this.f32204b);
            } else {
                this.f32205c.b(new com.google.android.gms.common.api.b(this.f32203a));
            }
        }
    }
}
