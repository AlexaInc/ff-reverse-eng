package x3;

/* renamed from: x3.U, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C3417U extends x3.AbstractC3433p {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ x3.AbstractC3433p.a f32191d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C3417U(x3.AbstractC3433p.a aVar, com.google.android.gms.common.Feature[] featureArr, boolean z9, int i9) {
        super(featureArr, z9, i9);
        this.f32191d = aVar;
    }

    @Override // x3.AbstractC3433p
    protected final void b(com.google.android.gms.common.api.a.b bVar, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        x3.InterfaceC3429l interfaceC3429l;
        interfaceC3429l = this.f32191d.f32258a;
        interfaceC3429l.a(bVar, taskCompletionSource);
    }
}
