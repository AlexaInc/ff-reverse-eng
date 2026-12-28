package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class C implements java.util.function.DoubleConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25297a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.function.Consumer f25298b;

    public /* synthetic */ C(java.util.function.Consumer consumer, int i9) {
        this.f25297a = i9;
        this.f25298b = consumer;
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d9) {
        switch (this.f25297a) {
            case 0:
                this.f25298b.accept(java.lang.Double.valueOf(d9));
                break;
            default:
                ((j$.util.stream.InterfaceC2192h2) this.f25298b).accept(d9);
                break;
        }
    }

    public final /* synthetic */ java.util.function.DoubleConsumer andThen(java.util.function.DoubleConsumer doubleConsumer) {
        switch (this.f25297a) {
        }
        return j$.util.function.a.c(this, doubleConsumer);
    }
}
