package U3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class A extends U3.AbstractBinderC0651a {

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.tasks.TaskCompletionSource f4920g;

    A(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f4920g = taskCompletionSource;
    }

    @Override // U3.AbstractBinderC0651a, U3.e
    public final void H1(com.google.android.gms.common.data.DataHolder dataHolder) {
        int M22 = dataHolder.M2();
        if (M22 == 0 || M22 == 3) {
            this.f4920g.c(new T3.b(new com.google.android.gms.games.achievement.a(dataHolder), M22 == 3));
        } else {
            T3.g.a(this.f4920g, M22);
            dataHolder.close();
        }
    }
}
