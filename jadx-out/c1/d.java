package c1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final c1.f f12264a;

    d(c1.f fVar) {
        this.f12264a = fVar;
    }

    public boolean a() {
        return this.f12264a.d();
    }

    public c1.e b(java.lang.Runnable runnable) {
        return this.f12264a.f(runnable);
    }

    public java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.US, "%s@%s[cancellationRequested=%s]", getClass().getName(), java.lang.Integer.toHexString(hashCode()), java.lang.Boolean.toString(this.f12264a.d()));
    }
}
