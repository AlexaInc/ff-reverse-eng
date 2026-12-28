package f0;

/* renamed from: f0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1946c extends java.io.IOException {
    public /* synthetic */ C1946c(java.lang.String str, java.lang.Throwable th, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i9 & 2) != 0 ? null : th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1946c(java.lang.String message, java.lang.Throwable th) {
        super(message, th);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
    }
}
