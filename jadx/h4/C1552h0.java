package h4;

import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import x3.AbstractC2489p;
import x3.InterfaceC2485l;

/* renamed from: h4.h0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1552h0 implements T3.f {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1574t f19194a;

    /* renamed from: b, reason: collision with root package name */
    private final C1565o f19195b;

    public C1552h0(InterfaceC1574t interfaceC1574t, C1565o c1565o) {
        this.f19194a = interfaceC1574t;
        this.f19195b = c1565o;
    }

    @Override // T3.f
    public final Task a(final String str, final boolean z5) {
        return this.f19195b.b(new InterfaceC1563n() { // from class: h4.g0
            @Override // h4.InterfaceC1563n
            public final Task a(GoogleApi googleApi) {
                AbstractC2489p.a a5 = AbstractC2489p.a();
                final String str2 = str;
                final boolean z6 = z5;
                return googleApi.l(a5.b(new InterfaceC2485l() { // from class: h4.f0
                    @Override // x3.InterfaceC2485l
                    public final void a(Object obj, Object obj2) {
                        ((U3.c) obj).o0((TaskCompletionSource) obj2, str2, z6);
                    }
                }).e(6699).a());
            }
        });
    }

    @Override // T3.f
    public final Task b() {
        return this.f19194a.a();
    }

    @Override // T3.f
    public final Task c() {
        return this.f19194a.zzb();
    }
}
