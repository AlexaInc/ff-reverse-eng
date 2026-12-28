package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.v3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class EnumC2262v3 {
    public static final j$.util.stream.EnumC2262v3 MAYBE_MORE;
    public static final j$.util.stream.EnumC2262v3 NO_MORE;
    public static final j$.util.stream.EnumC2262v3 UNLIMITED;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ j$.util.stream.EnumC2262v3[] f25859a;

    static {
        j$.util.stream.EnumC2262v3 enumC2262v3 = new j$.util.stream.EnumC2262v3("NO_MORE", 0);
        NO_MORE = enumC2262v3;
        j$.util.stream.EnumC2262v3 enumC2262v32 = new j$.util.stream.EnumC2262v3("MAYBE_MORE", 1);
        MAYBE_MORE = enumC2262v32;
        j$.util.stream.EnumC2262v3 enumC2262v33 = new j$.util.stream.EnumC2262v3("UNLIMITED", 2);
        UNLIMITED = enumC2262v33;
        f25859a = new j$.util.stream.EnumC2262v3[]{enumC2262v3, enumC2262v32, enumC2262v33};
    }

    public static j$.util.stream.EnumC2262v3 valueOf(java.lang.String str) {
        return (j$.util.stream.EnumC2262v3) java.lang.Enum.valueOf(j$.util.stream.EnumC2262v3.class, str);
    }

    public static j$.util.stream.EnumC2262v3[] values() {
        return (j$.util.stream.EnumC2262v3[]) f25859a.clone();
    }
}
