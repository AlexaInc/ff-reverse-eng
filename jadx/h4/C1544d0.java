package h4;

import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import x3.AbstractC2489p;
import x3.InterfaceC2485l;

/* renamed from: h4.d0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final /* synthetic */ class C1544d0 implements InterfaceC1563n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f19175a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19176b;

    public /* synthetic */ C1544d0(String str, int i5) {
        this.f19175a = str;
        this.f19176b = i5;
    }

    @Override // h4.InterfaceC1563n
    public final Task a(GoogleApi googleApi) {
        AbstractC2489p.a a5 = AbstractC2489p.a();
        final String str = this.f19175a;
        final int i5 = this.f19176b;
        return googleApi.l(a5.b(new InterfaceC2485l() { // from class: h4.b0
            @Override // x3.InterfaceC2485l
            public final void a(Object obj, Object obj2) {
                ((U3.c) obj).w0((TaskCompletionSource) obj2, str, i5);
            }
        }).e(6696).a());
    }
}
