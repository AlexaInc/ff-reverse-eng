package C7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a extends C7.d {
    public /* synthetic */ a(java.io.File file, java.io.File file2, java.lang.String str, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i9 & 2) != 0 ? null : file2, (i9 & 4) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(java.io.File file, java.io.File file2, java.lang.String str) {
        super(file, file2, str);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
    }
}
