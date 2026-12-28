package U3;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class y extends AbstractBinderC0343a {

    /* renamed from: g, reason: collision with root package name */
    private final TaskCompletionSource f2899g;

    y(TaskCompletionSource taskCompletionSource) {
        this.f2899g = taskCompletionSource;
    }

    @Override // U3.AbstractBinderC0343a, U3.e
    public final void p0(int i5, String str) {
        if (i5 == 0 || i5 == 3003) {
            this.f2899g.c(Boolean.valueOf(i5 == 3003));
        } else {
            T3.g.a(this.f2899g, i5);
        }
    }
}
