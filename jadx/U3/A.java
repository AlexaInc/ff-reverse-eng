package U3;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class A extends AbstractBinderC0343a {

    /* renamed from: g, reason: collision with root package name */
    private final TaskCompletionSource f2859g;

    A(TaskCompletionSource taskCompletionSource) {
        this.f2859g = taskCompletionSource;
    }

    @Override // U3.AbstractBinderC0343a, U3.e
    public final void H1(DataHolder dataHolder) {
        int M22 = dataHolder.M2();
        if (M22 == 0 || M22 == 3) {
            this.f2859g.c(new T3.b(new com.google.android.gms.games.achievement.a(dataHolder), M22 == 3));
        } else {
            T3.g.a(this.f2859g, M22);
            dataHolder.close();
        }
    }
}
