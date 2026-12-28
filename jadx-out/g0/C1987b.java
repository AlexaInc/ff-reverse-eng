package g0;

/* renamed from: g0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1987b implements f0.InterfaceC1947d {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.jvm.functions.Function1 f24045a;

    public C1987b(kotlin.jvm.functions.Function1 produceNewData) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(produceNewData, "produceNewData");
        this.f24045a = produceNewData;
    }

    @Override // f0.InterfaceC1947d
    public java.lang.Object a(f0.C1946c c1946c, v7.InterfaceC3351c interfaceC3351c) {
        return this.f24045a.invoke(c1946c);
    }
}
