package H3;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a implements java.util.concurrent.ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f1380a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.ThreadFactory f1381b = java.util.concurrent.Executors.defaultThreadFactory();

    public a(java.lang.String str) {
        z3.AbstractC3519k.m(str, "Name must not be null");
        this.f1380a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable runnable) {
        java.lang.Thread newThread = this.f1381b.newThread(new H3.b(runnable, 0));
        newThread.setName(this.f1380a);
        return newThread;
    }
}
