package m2;

/* renamed from: m2.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public enum EnumC2932c {
    LowerIsBetter("LOWER_IS_BETTER"),
    HigherIsBetter("HIGHER_IS_BETTER");


    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f28791a;

    EnumC2932c(java.lang.String str) {
        this.f28791a = str;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static m2.EnumC2932c[] valuesCustom() {
        m2.EnumC2932c[] valuesCustom = values();
        return (m2.EnumC2932c[]) java.util.Arrays.copyOf(valuesCustom, valuesCustom.length);
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return this.f28791a;
    }
}
