package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class V2 {
    public static final j$.util.stream.V2 DOUBLE_VALUE;
    public static final j$.util.stream.V2 INT_VALUE;
    public static final j$.util.stream.V2 LONG_VALUE;
    public static final j$.util.stream.V2 REFERENCE;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ j$.util.stream.V2[] f25668a;

    public static j$.util.stream.V2 valueOf(java.lang.String str) {
        return (j$.util.stream.V2) java.lang.Enum.valueOf(j$.util.stream.V2.class, str);
    }

    public static j$.util.stream.V2[] values() {
        return (j$.util.stream.V2[]) f25668a.clone();
    }

    static {
        j$.util.stream.V2 v22 = new j$.util.stream.V2("REFERENCE", 0);
        REFERENCE = v22;
        j$.util.stream.V2 v23 = new j$.util.stream.V2("INT_VALUE", 1);
        INT_VALUE = v23;
        j$.util.stream.V2 v24 = new j$.util.stream.V2("LONG_VALUE", 2);
        LONG_VALUE = v24;
        j$.util.stream.V2 v25 = new j$.util.stream.V2("DOUBLE_VALUE", 3);
        DOUBLE_VALUE = v25;
        f25668a = new j$.util.stream.V2[]{v22, v23, v24, v25};
    }
}
