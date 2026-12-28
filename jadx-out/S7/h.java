package S7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class h extends S7.g {
    public /* synthetic */ h(R7.e eVar, kotlin.coroutines.CoroutineContext coroutineContext, int i9, Q7.a aVar, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, (i10 & 2) != 0 ? kotlin.coroutines.e.f27367a : coroutineContext, (i10 & 4) != 0 ? -3 : i9, (i10 & 8) != 0 ? Q7.a.f3600a : aVar);
    }

    @Override // S7.e
    protected S7.e g(kotlin.coroutines.CoroutineContext coroutineContext, int i9, Q7.a aVar) {
        return new S7.h(this.f4219d, coroutineContext, i9, aVar);
    }

    @Override // S7.g
    protected java.lang.Object n(R7.f fVar, v7.InterfaceC3351c interfaceC3351c) {
        java.lang.Object b9 = this.f4219d.b(fVar, interfaceC3351c);
        return b9 == w7.b.e() ? b9 : kotlin.Unit.f27331a;
    }

    public h(R7.e eVar, kotlin.coroutines.CoroutineContext coroutineContext, int i9, Q7.a aVar) {
        super(eVar, coroutineContext, i9, aVar);
    }
}
