package C7;

/* loaded from: /home/user/ff_apk/classes3.dex */
class i extends C7.h {
    public static final C7.e h(java.io.File file, kotlin.io.FileWalkDirection direction) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(direction, "direction");
        return new C7.e(file, direction);
    }

    public static final C7.e i(java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "<this>");
        return h(file, kotlin.io.FileWalkDirection.f27369b);
    }
}
