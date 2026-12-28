package m2;

import java.util.Arrays;

/* renamed from: m2.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum EnumC2170c {
    LowerIsBetter("LOWER_IS_BETTER"),
    HigherIsBetter("HIGHER_IS_BETTER");


    /* renamed from: a, reason: collision with root package name */
    private final String f21873a;

    EnumC2170c(String str) {
        this.f21873a = str;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC2170c[] valuesCustom() {
        EnumC2170c[] valuesCustom = values();
        return (EnumC2170c[]) Arrays.copyOf(valuesCustom, valuesCustom.length);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f21873a;
    }
}
