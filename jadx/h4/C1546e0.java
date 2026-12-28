package h4;

import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import x3.AbstractC2489p;
import x3.InterfaceC2485l;

/* renamed from: h4.e0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1546e0 implements T3.a {

    /* renamed from: a, reason: collision with root package name */
    private final C1565o f19179a;

    public C1546e0(C1565o c1565o) {
        this.f19179a = c1565o;
    }

    @Override // T3.a
    public final Task a(String str, int i5) {
        return this.f19179a.b(new C1544d0(str, i5));
    }

    @Override // T3.a
    public final Task b(final boolean z5) {
        return this.f19179a.b(new InterfaceC1563n() { // from class: h4.Y
            @Override // h4.InterfaceC1563n
            public final Task a(GoogleApi googleApi) {
                AbstractC2489p.a a5 = AbstractC2489p.a();
                final boolean z6 = z5;
                return googleApi.j(a5.b(new InterfaceC2485l() { // from class: h4.V
                    @Override // x3.InterfaceC2485l
                    public final void a(Object obj, Object obj2) {
                        ((U3.c) obj).x0((TaskCompletionSource) obj2, z6);
                    }
                }).e(6693).a());
            }
        });
    }

    @Override // T3.a
    public final Task c() {
        return this.f19179a.b(new InterfaceC1563n() { // from class: h4.a0
            @Override // h4.InterfaceC1563n
            public final Task a(GoogleApi googleApi) {
                return googleApi.j(AbstractC2489p.a().b(new InterfaceC2485l() { // from class: h4.W
                    @Override // x3.InterfaceC2485l
                    public final void a(Object obj, Object obj2) {
                        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                        try {
                            taskCompletionSource.c(((U3.h) ((U3.c) obj).D()).T1());
                        } catch (SecurityException e5) {
                            T3.g.b(taskCompletionSource, e5);
                        }
                    }
                }).e(6692).a());
            }
        });
    }

    @Override // T3.a
    public final void d(String str) {
        this.f19179a.b(new Z(str));
    }

    @Override // T3.a
    public final Task e(String str) {
        return this.f19179a.b(new X(str));
    }

    @Override // T3.a
    public final Task f(String str) {
        return this.f19179a.b(new Z(str));
    }

    @Override // T3.a
    public final void g(String str, int i5) {
        this.f19179a.b(new T(str, i5));
    }

    @Override // T3.a
    public final void h(String str, int i5) {
        this.f19179a.b(new C1544d0(str, i5));
    }

    @Override // T3.a
    public final void i(String str) {
        this.f19179a.b(new X(str));
    }

    @Override // T3.a
    public final Task j(String str, int i5) {
        return this.f19179a.b(new T(str, i5));
    }
}
