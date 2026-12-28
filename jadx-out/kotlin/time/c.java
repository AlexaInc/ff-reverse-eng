package kotlin.time;

/* loaded from: /home/user/ff_apk/classes3.dex */
class c {
    public static final long a(long j9, N7.b sourceUnit, N7.b targetUnit) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        return targetUnit.b().convert(j9, sourceUnit.b());
    }

    public static final long b(long j9, N7.b sourceUnit, N7.b targetUnit) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        return targetUnit.b().convert(j9, sourceUnit.b());
    }
}
