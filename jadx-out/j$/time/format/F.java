package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class F {
    public static final j$.time.format.F ALWAYS;
    public static final j$.time.format.F EXCEEDS_PAD;
    public static final j$.time.format.F NEVER;
    public static final j$.time.format.F NORMAL;
    public static final j$.time.format.F NOT_NEGATIVE;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ j$.time.format.F[] f25075a;

    public static j$.time.format.F valueOf(java.lang.String str) {
        return (j$.time.format.F) java.lang.Enum.valueOf(j$.time.format.F.class, str);
    }

    public static j$.time.format.F[] values() {
        return (j$.time.format.F[]) f25075a.clone();
    }

    static {
        j$.time.format.F f9 = new j$.time.format.F("NORMAL", 0);
        NORMAL = f9;
        j$.time.format.F f10 = new j$.time.format.F("ALWAYS", 1);
        ALWAYS = f10;
        j$.time.format.F f11 = new j$.time.format.F("NEVER", 2);
        NEVER = f11;
        j$.time.format.F f12 = new j$.time.format.F("NOT_NEGATIVE", 3);
        NOT_NEGATIVE = f12;
        j$.time.format.F f13 = new j$.time.format.F("EXCEEDS_PAD", 4);
        EXCEEDS_PAD = f13;
        f25075a = new j$.time.format.F[]{f9, f10, f11, f12, f13};
    }
}
