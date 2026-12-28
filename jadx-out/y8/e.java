package y8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private y8.d f32916a;

    protected abstract y8.d a();

    public synchronized y8.d b() {
        try {
            if (this.f32916a == null) {
                this.f32916a = a();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.f32916a;
    }
}
