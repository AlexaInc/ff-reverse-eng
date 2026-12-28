package L8;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class q extends L8.h.a {

    /* renamed from: a, reason: collision with root package name */
    static final L8.h.a f2192a = new L8.q();

    static final class a implements L8.h {

        /* renamed from: a, reason: collision with root package name */
        final L8.h f2193a;

        a(L8.h hVar) {
            this.f2193a = hVar;
        }

        @Override // L8.h
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public j$.util.Optional convert(Z7.E e9) {
            return j$.util.Optional.ofNullable(this.f2193a.convert(e9));
        }
    }

    q() {
    }

    @Override // L8.h.a
    public L8.h d(java.lang.reflect.Type type, java.lang.annotation.Annotation[] annotationArr, L8.y yVar) {
        if (L8.h.a.b(type) != j$.util.Optional.class) {
            return null;
        }
        return new L8.q.a(yVar.h(L8.h.a.a(0, (java.lang.reflect.ParameterizedType) type), annotationArr));
    }
}
