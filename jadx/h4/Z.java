package h4;

import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import x3.AbstractC2489p;
import x3.InterfaceC2485l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final /* synthetic */ class Z implements InterfaceC1563n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f19168a;

    @Override // h4.InterfaceC1563n
    public final Task a(GoogleApi googleApi) {
        AbstractC2489p.a a5 = AbstractC2489p.a();
        final String str = this.f19168a;
        return googleApi.l(a5.b(new InterfaceC2485l() { // from class: h4.c0
            @Override // x3.InterfaceC2485l
            public final void a(Object obj, Object obj2) {
                ((U3.c) obj).p0((TaskCompletionSource) obj2, str);
            }
        }).e(6694).a());
    }
}
