package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class Spliterators {

    /* renamed from: a, reason: collision with root package name */
    public static final j$.util.n0 f25315a = new j$.util.n0();

    /* renamed from: b, reason: collision with root package name */
    public static final j$.util.l0 f25316b = new j$.util.l0();

    /* renamed from: c, reason: collision with root package name */
    public static final j$.util.m0 f25317c = new j$.util.m0();

    /* renamed from: d, reason: collision with root package name */
    public static final j$.util.k0 f25318d = new j$.util.k0();

    public static void a(int i9, int i10, int i11) {
        if (i10 <= i11) {
            if (i10 < 0) {
                throw new java.lang.ArrayIndexOutOfBoundsException(i10);
            }
            if (i11 > i9) {
                throw new java.lang.ArrayIndexOutOfBoundsException(i11);
            }
            return;
        }
        throw new java.lang.ArrayIndexOutOfBoundsException("origin(" + i10 + ") > fence(" + i11 + ")");
    }

    public static <T> j$.util.Spliterator<T> spliterator(java.util.Collection<? extends T> collection, int i9) {
        return new j$.util.p0((java.util.Collection) j$.util.Objects.requireNonNull(collection), i9);
    }
}
