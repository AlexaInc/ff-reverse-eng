package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class G implements java.util.function.IntConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25301a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.function.Consumer f25302b;

    public /* synthetic */ G(java.util.function.Consumer consumer, int i9) {
        this.f25301a = i9;
        this.f25302b = consumer;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i9) {
        switch (this.f25301a) {
            case 0:
                this.f25302b.accept(java.lang.Integer.valueOf(i9));
                break;
            default:
                ((j$.util.stream.InterfaceC2192h2) this.f25302b).accept(i9);
                break;
        }
    }

    public final /* synthetic */ java.util.function.IntConsumer andThen(java.util.function.IntConsumer intConsumer) {
        switch (this.f25301a) {
        }
        return j$.util.function.a.d(this, intConsumer);
    }
}
