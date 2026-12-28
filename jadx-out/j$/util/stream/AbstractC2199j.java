package j$.util.stream;

/* renamed from: j$.util.stream.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2199j {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f25762a = 0;

    static {
        j$.util.stream.EnumC2189h enumC2189h = j$.util.stream.EnumC2189h.CONCURRENT;
        j$.util.stream.EnumC2189h enumC2189h2 = j$.util.stream.EnumC2189h.UNORDERED;
        j$.util.stream.EnumC2189h enumC2189h3 = j$.util.stream.EnumC2189h.IDENTITY_FINISH;
        java.util.Collections.unmodifiableSet(java.util.EnumSet.of(enumC2189h, enumC2189h2, enumC2189h3));
        java.util.Collections.unmodifiableSet(java.util.EnumSet.of(enumC2189h, enumC2189h2));
        java.util.Collections.unmodifiableSet(java.util.EnumSet.of(enumC2189h3));
        java.util.Collections.unmodifiableSet(java.util.EnumSet.of(enumC2189h2, enumC2189h3));
        java.util.Set set = java.util.Collections.EMPTY_SET;
        java.util.Collections.unmodifiableSet(java.util.EnumSet.of(enumC2189h2));
    }

    public static void a(double[] dArr, double d9) {
        double d10 = d9 - dArr[1];
        double d11 = dArr[0];
        double d12 = d11 + d10;
        dArr[1] = (d12 - d11) - d10;
        dArr[0] = d12;
    }
}
