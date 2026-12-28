package V7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class k extends V7.h {

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.Runnable f5157c;

    public k(java.lang.Runnable runnable, long j9, V7.i iVar) {
        super(j9, iVar);
        this.f5157c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f5157c.run();
        } finally {
            this.f5155b.a();
        }
    }

    public java.lang.String toString() {
        return "Task[" + O7.L.a(this.f5157c) + '@' + O7.L.b(this.f5157c) + ", " + this.f5154a + ", " + this.f5155b + ']';
    }
}
