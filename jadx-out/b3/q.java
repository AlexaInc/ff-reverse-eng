package b3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class q implements com.google.android.datatransport.TransportFactory {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Set f12013a;

    /* renamed from: b, reason: collision with root package name */
    private final b3.p f12014b;

    /* renamed from: c, reason: collision with root package name */
    private final b3.t f12015c;

    q(java.util.Set set, b3.p pVar, b3.t tVar) {
        this.f12013a = set;
        this.f12014b = pVar;
        this.f12015c = tVar;
    }

    @Override // com.google.android.datatransport.TransportFactory
    public Z2.i a(java.lang.String str, java.lang.Class cls, Z2.c cVar, Z2.h hVar) {
        if (this.f12013a.contains(cVar)) {
            return new b3.s(this.f12014b, str, cVar, hVar, this.f12015c);
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.f12013a));
    }
}
