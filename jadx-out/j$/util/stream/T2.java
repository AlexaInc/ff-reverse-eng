package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class T2 {
    public static final j$.util.stream.T2 OP;
    public static final j$.util.stream.T2 SPLITERATOR;
    public static final j$.util.stream.T2 STREAM;
    public static final j$.util.stream.T2 TERMINAL_OP;
    public static final j$.util.stream.T2 UPSTREAM_TERMINAL_OP;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ j$.util.stream.T2[] f25632a;

    public static j$.util.stream.T2 valueOf(java.lang.String str) {
        return (j$.util.stream.T2) java.lang.Enum.valueOf(j$.util.stream.T2.class, str);
    }

    public static j$.util.stream.T2[] values() {
        return (j$.util.stream.T2[]) f25632a.clone();
    }

    static {
        j$.util.stream.T2 t22 = new j$.util.stream.T2("SPLITERATOR", 0);
        SPLITERATOR = t22;
        j$.util.stream.T2 t23 = new j$.util.stream.T2("STREAM", 1);
        STREAM = t23;
        j$.util.stream.T2 t24 = new j$.util.stream.T2("OP", 2);
        OP = t24;
        j$.util.stream.T2 t25 = new j$.util.stream.T2("TERMINAL_OP", 3);
        TERMINAL_OP = t25;
        j$.util.stream.T2 t26 = new j$.util.stream.T2("UPSTREAM_TERMINAL_OP", 4);
        UPSTREAM_TERMINAL_OP = t26;
        f25632a = new j$.util.stream.T2[]{t22, t23, t24, t25, t26};
    }
}
