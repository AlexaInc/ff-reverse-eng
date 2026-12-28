package B3;

import android.content.Context;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import x3.AbstractC2489p;
import x3.InterfaceC2485l;
import z3.o;
import z3.p;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d extends GoogleApi implements o {

    /* renamed from: l, reason: collision with root package name */
    private static final a.g f112l;

    /* renamed from: m, reason: collision with root package name */
    private static final a.AbstractC0184a f113m;

    /* renamed from: n, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f114n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f115o = 0;

    static {
        a.g gVar = new a.g();
        f112l = gVar;
        c cVar = new c();
        f113m = cVar;
        f114n = new com.google.android.gms.common.api.a("ClientTelemetry.API", cVar, gVar);
    }

    public d(Context context, p pVar) {
        super(context, f114n, pVar, GoogleApi.a.f12710c);
    }

    @Override // z3.o
    public final Task b(final TelemetryData telemetryData) {
        AbstractC2489p.a a5 = AbstractC2489p.a();
        a5.d(d4.d.f18373a);
        a5.c(false);
        a5.b(new InterfaceC2485l() { // from class: B3.b
            @Override // x3.InterfaceC2485l
            public final void a(Object obj, Object obj2) {
                int i5 = d.f115o;
                ((a) ((e) obj).D()).M1(TelemetryData.this);
                ((TaskCompletionSource) obj2).c(null);
            }
        });
        return i(a5.a());
    }
}
