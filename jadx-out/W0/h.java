package W0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private final a1.c f5352a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.Context f5353b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f5354c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.LinkedHashSet f5355d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.Object f5356e;

    protected h(android.content.Context context, a1.c taskExecutor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        this.f5352a = taskExecutor;
        android.content.Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f5353b = applicationContext;
        this.f5354c = new java.lang.Object();
        this.f5355d = new java.util.LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(java.util.List list, W0.h hVar) {
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            ((U0.a) it.next()).a(hVar.f5356e);
        }
    }

    public final void c(U0.a listener) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.f5354c) {
            try {
                if (this.f5355d.add(listener)) {
                    if (this.f5355d.size() == 1) {
                        this.f5356e = e();
                        P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
                        str = W0.i.f5357a;
                        e9.a(str, getClass().getSimpleName() + ": initial state = " + this.f5356e);
                        h();
                    }
                    listener.a(this.f5356e);
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    protected final android.content.Context d() {
        return this.f5353b;
    }

    public abstract java.lang.Object e();

    public final void f(U0.a listener) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.f5354c) {
            try {
                if (this.f5355d.remove(listener) && this.f5355d.isEmpty()) {
                    i();
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final void g(java.lang.Object obj) {
        synchronized (this.f5354c) {
            java.lang.Object obj2 = this.f5356e;
            if (obj2 == null || !kotlin.jvm.internal.Intrinsics.a(obj2, obj)) {
                this.f5356e = obj;
                final java.util.List m02 = kotlin.collections.CollectionsKt.m0(this.f5355d);
                this.f5352a.b().execute(new java.lang.Runnable() { // from class: W0.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        W0.h.b(m02, this);
                    }
                });
                kotlin.Unit unit = kotlin.Unit.f27331a;
            }
        }
    }

    public abstract void h();

    public abstract void i();
}
