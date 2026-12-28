package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class EnumC2189h {
    public static final j$.util.stream.EnumC2189h CONCURRENT;
    public static final j$.util.stream.EnumC2189h IDENTITY_FINISH;
    public static final j$.util.stream.EnumC2189h UNORDERED;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ j$.util.stream.EnumC2189h[] f25751a;

    public static j$.util.stream.EnumC2189h valueOf(java.lang.String str) {
        return (j$.util.stream.EnumC2189h) java.lang.Enum.valueOf(j$.util.stream.EnumC2189h.class, str);
    }

    public static j$.util.stream.EnumC2189h[] values() {
        return (j$.util.stream.EnumC2189h[]) f25751a.clone();
    }

    static {
        j$.util.stream.EnumC2189h enumC2189h = new j$.util.stream.EnumC2189h("CONCURRENT", 0);
        CONCURRENT = enumC2189h;
        j$.util.stream.EnumC2189h enumC2189h2 = new j$.util.stream.EnumC2189h("UNORDERED", 1);
        UNORDERED = enumC2189h2;
        j$.util.stream.EnumC2189h enumC2189h3 = new j$.util.stream.EnumC2189h("IDENTITY_FINISH", 2);
        IDENTITY_FINISH = enumC2189h3;
        f25751a = new j$.util.stream.EnumC2189h[]{enumC2189h, enumC2189h2, enumC2189h3};
    }
}
