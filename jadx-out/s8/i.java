package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class i extends java.lang.IllegalStateException {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.Throwable f30757a;

    public i(java.lang.String str, java.lang.Throwable th) {
        super(str);
        this.f30757a = th;
    }

    @Override // java.lang.Throwable
    public java.lang.Throwable getCause() {
        return this.f30757a;
    }
}
