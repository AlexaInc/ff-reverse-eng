package j$.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class EnumC2139d implements java.util.Comparator, j$.util.Comparator {
    public static final j$.util.EnumC2139d INSTANCE;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ j$.util.EnumC2139d[] f25408a;

    @Override // java.util.Comparator, j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparing(java.util.Comparator comparator) {
        return j$.util.Comparator.CC.$default$thenComparing(this, comparator);
    }

    @Override // java.util.Comparator, j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparing(java.util.function.Function function) {
        return j$.util.Comparator.CC.$default$thenComparing(this, function);
    }

    @Override // java.util.Comparator, j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparing(java.util.function.Function function, java.util.Comparator comparator) {
        java.util.Comparator f02;
        f02 = j$.com.android.tools.r8.a.f0(this, j$.util.Comparator.CC.comparing(function, comparator));
        return f02;
    }

    @Override // java.util.Comparator, j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparingDouble(java.util.function.ToDoubleFunction toDoubleFunction) {
        return j$.util.Comparator.CC.$default$thenComparingDouble(this, toDoubleFunction);
    }

    @Override // java.util.Comparator, j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparingInt(java.util.function.ToIntFunction toIntFunction) {
        return j$.util.Comparator.CC.$default$thenComparingInt(this, toIntFunction);
    }

    @Override // java.util.Comparator, j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparingLong(java.util.function.ToLongFunction toLongFunction) {
        return j$.util.Comparator.CC.$default$thenComparingLong(this, toLongFunction);
    }

    public static j$.util.EnumC2139d valueOf(java.lang.String str) {
        return (j$.util.EnumC2139d) java.lang.Enum.valueOf(j$.util.EnumC2139d.class, str);
    }

    public static j$.util.EnumC2139d[] values() {
        return (j$.util.EnumC2139d[]) f25408a.clone();
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object obj, java.lang.Object obj2) {
        return ((java.lang.Comparable) obj).compareTo((java.lang.Comparable) obj2);
    }

    static {
        j$.util.EnumC2139d enumC2139d = new j$.util.EnumC2139d("INSTANCE", 0);
        INSTANCE = enumC2139d;
        f25408a = new j$.util.EnumC2139d[]{enumC2139d};
    }

    @Override // java.util.Comparator, j$.util.Comparator
    public final java.util.Comparator reversed() {
        return java.util.Collections.reverseOrder();
    }
}
