package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class K implements java.util.function.LongConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25305a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.function.Consumer f25306b;

    public /* synthetic */ K(java.util.function.Consumer consumer, int i9) {
        this.f25305a = i9;
        this.f25306b = consumer;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j9) {
        switch (this.f25305a) {
            case 0:
                this.f25306b.accept(java.lang.Long.valueOf(j9));
                break;
            default:
                ((j$.util.stream.InterfaceC2192h2) this.f25306b).accept(j9);
                break;
        }
    }

    public final /* synthetic */ java.util.function.LongConsumer andThen(java.util.function.LongConsumer longConsumer) {
        switch (this.f25305a) {
        }
        return j$.util.function.a.e(this, longConsumer);
    }
}
