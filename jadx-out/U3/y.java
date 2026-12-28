package U3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class y extends U3.AbstractBinderC0651a {

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.tasks.TaskCompletionSource f4960g;

    y(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f4960g = taskCompletionSource;
    }

    @Override // U3.AbstractBinderC0651a, U3.e
    public final void p0(int i9, java.lang.String str) {
        if (i9 == 0 || i9 == 3003) {
            this.f4960g.c(java.lang.Boolean.valueOf(i9 == 3003));
        } else {
            T3.g.a(this.f4960g, i9);
        }
    }
}
