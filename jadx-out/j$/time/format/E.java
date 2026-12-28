package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class E {
    public static final j$.time.format.E LENIENT;
    public static final j$.time.format.E SMART;
    public static final j$.time.format.E STRICT;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ j$.time.format.E[] f25074a;

    public static j$.time.format.E valueOf(java.lang.String str) {
        return (j$.time.format.E) java.lang.Enum.valueOf(j$.time.format.E.class, str);
    }

    public static j$.time.format.E[] values() {
        return (j$.time.format.E[]) f25074a.clone();
    }

    static {
        j$.time.format.E e9 = new j$.time.format.E("STRICT", 0);
        STRICT = e9;
        j$.time.format.E e10 = new j$.time.format.E("SMART", 1);
        SMART = e10;
        j$.time.format.E e11 = new j$.time.format.E("LENIENT", 2);
        LENIENT = e11;
        f25074a = new j$.time.format.E[]{e9, e10, e11};
    }
}
