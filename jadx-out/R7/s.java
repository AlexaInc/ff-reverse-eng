package R7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class s extends R7.a {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.jvm.functions.Function2 f3955a;

    public s(kotlin.jvm.functions.Function2 function2) {
        this.f3955a = function2;
    }

    @Override // R7.a
    public java.lang.Object d(R7.f fVar, v7.InterfaceC3351c interfaceC3351c) {
        java.lang.Object invoke = this.f3955a.invoke(fVar, interfaceC3351c);
        return invoke == w7.b.e() ? invoke : kotlin.Unit.f27331a;
    }
}
