package K8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c extends java.lang.IllegalStateException {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.Throwable f2006a;

    c(java.lang.String str, java.lang.Throwable th) {
        super(str);
        this.f2006a = th;
    }

    @Override // java.lang.Throwable
    public java.lang.Throwable getCause() {
        return this.f2006a;
    }
}
