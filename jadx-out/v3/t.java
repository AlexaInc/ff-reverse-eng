package v3;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class t {

    /* renamed from: a, reason: collision with root package name */
    final int f31132a;

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.gms.tasks.TaskCompletionSource f31133b = new com.google.android.gms.tasks.TaskCompletionSource();

    /* renamed from: c, reason: collision with root package name */
    final int f31134c;

    /* renamed from: d, reason: collision with root package name */
    final android.os.Bundle f31135d;

    t(int i9, int i10, android.os.Bundle bundle) {
        this.f31132a = i9;
        this.f31134c = i10;
        this.f31135d = bundle;
    }

    abstract void a(android.os.Bundle bundle);

    abstract boolean b();

    final void c(v3.u uVar) {
        if (android.util.Log.isLoggable("MessengerIpcClient", 3)) {
            android.util.Log.d("MessengerIpcClient", "Failing " + toString() + " with " + uVar.toString());
        }
        this.f31133b.b(uVar);
    }

    final void d(java.lang.Object obj) {
        if (android.util.Log.isLoggable("MessengerIpcClient", 3)) {
            android.util.Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + java.lang.String.valueOf(obj));
        }
        this.f31133b.c(obj);
    }

    public final java.lang.String toString() {
        return "Request { what=" + this.f31134c + " id=" + this.f31132a + " oneWay=" + b() + "}";
    }
}
