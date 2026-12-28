package j$.util.stream;

/* renamed from: j$.util.stream.l0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2210l0 extends j$.util.stream.AbstractC2230p0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j$.util.stream.EnumC2235q0 f25776c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.function.Predicate f25777d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2210l0(j$.util.stream.EnumC2235q0 enumC2235q0, java.util.function.Predicate predicate) {
        super(enumC2235q0);
        this.f25776c = enumC2235q0;
        this.f25777d = predicate;
    }

    @Override // java.util.function.Consumer
    public final void accept(java.lang.Object obj) {
        if (this.f25804a) {
            return;
        }
        boolean test = this.f25777d.test(obj);
        j$.util.stream.EnumC2235q0 enumC2235q0 = this.f25776c;
        if (test == enumC2235q0.f25815a) {
            this.f25804a = true;
            this.f25805b = enumC2235q0.f25816b;
        }
    }
}
