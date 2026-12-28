package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class B implements java.lang.Iterable {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.ArrayList f9052a = new java.util.ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final android.content.Context f9053b;

    public interface a {
        android.content.Intent j();
    }

    private B(android.content.Context context) {
        this.f9053b = context;
    }

    public static androidx.core.app.B e(android.content.Context context) {
        return new androidx.core.app.B(context);
    }

    public androidx.core.app.B b(android.content.Intent intent) {
        this.f9052a.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public androidx.core.app.B c(android.app.Activity activity) {
        android.content.Intent j9 = activity instanceof androidx.core.app.B.a ? ((androidx.core.app.B.a) activity).j() : null;
        if (j9 == null) {
            j9 = androidx.core.app.o.a(activity);
        }
        if (j9 != null) {
            android.content.ComponentName component = j9.getComponent();
            if (component == null) {
                component = j9.resolveActivity(this.f9053b.getPackageManager());
            }
            d(component);
            b(j9);
        }
        return this;
    }

    public androidx.core.app.B d(android.content.ComponentName componentName) {
        int size = this.f9052a.size();
        try {
            android.content.Intent b9 = androidx.core.app.o.b(this.f9053b, componentName);
            while (b9 != null) {
                this.f9052a.add(size, b9);
                b9 = androidx.core.app.o.b(this.f9053b, b9.getComponent());
            }
            return this;
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            android.util.Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public void f() {
        g(null);
    }

    public void g(android.os.Bundle bundle) {
        if (this.f9052a.isEmpty()) {
            throw new java.lang.IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        android.content.Intent[] intentArr = (android.content.Intent[]) this.f9052a.toArray(new android.content.Intent[0]);
        intentArr[0] = new android.content.Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.b.p(this.f9053b, intentArr, bundle)) {
            return;
        }
        android.content.Intent intent = new android.content.Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f9053b.startActivity(intent);
    }

    @Override // java.lang.Iterable
    public java.util.Iterator iterator() {
        return this.f9052a.iterator();
    }
}
