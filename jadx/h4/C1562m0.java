package h4;

import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import x3.AbstractC2489p;
import x3.InterfaceC2485l;

/* renamed from: h4.m0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1562m0 implements T3.j {

    /* renamed from: a, reason: collision with root package name */
    private final C1565o f19205a;

    public C1562m0(C1565o c1565o) {
        this.f19205a = c1565o;
    }

    @Override // T3.j
    public final Task a() {
        return this.f19205a.b(new InterfaceC1563n() { // from class: h4.k0
            @Override // h4.InterfaceC1563n
            public final Task a(GoogleApi googleApi) {
                return googleApi.j(AbstractC2489p.a().b(new InterfaceC2485l() { // from class: h4.l0
                    @Override // x3.InterfaceC2485l
                    public final void a(Object obj, Object obj2) {
                        ((TaskCompletionSource) obj2).c(((U3.h) ((U3.c) obj).D()).U1());
                    }
                }).e(6709).a());
            }
        });
    }
}
