package x3;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.tasks.TaskCompletionSource;
import x3.AbstractC2489p;

/* renamed from: x3.U, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2473U extends AbstractC2489p {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ AbstractC2489p.a f23926d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2473U(AbstractC2489p.a aVar, Feature[] featureArr, boolean z5, int i5) {
        super(featureArr, z5, i5);
        this.f23926d = aVar;
    }

    @Override // x3.AbstractC2489p
    protected final void b(a.b bVar, TaskCompletionSource taskCompletionSource) {
        InterfaceC2485l interfaceC2485l;
        interfaceC2485l = this.f23926d.f23993a;
        interfaceC2485l.a(bVar, taskCompletionSource);
    }
}
