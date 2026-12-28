package o8;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract /* synthetic */ class L {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.logging.Logger f29897a = java.util.logging.Logger.getLogger("okio.Okio");

    public static final o8.X b(java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "<this>");
        return o8.K.g(new java.io.FileOutputStream(file, true));
    }

    public static final boolean c(java.lang.AssertionError assertionError) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(assertionError, "<this>");
        if (assertionError.getCause() != null) {
            java.lang.String message = assertionError.getMessage();
            if (message != null ? kotlin.text.StringsKt.P(message, "getsockname failed", false, 2, null) : false) {
                return true;
            }
        }
        return false;
    }

    public static final o8.X d(java.io.File file, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "<this>");
        return o8.K.g(new java.io.FileOutputStream(file, z9));
    }

    public static final o8.X e(java.io.OutputStream outputStream) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outputStream, "<this>");
        return new o8.O(outputStream, new o8.a0());
    }

    public static final o8.X f(java.net.Socket socket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(socket, "<this>");
        o8.Y y9 = new o8.Y(socket);
        java.io.OutputStream outputStream = socket.getOutputStream();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
        return y9.z(new o8.O(outputStream, y9));
    }

    public static /* synthetic */ o8.X g(java.io.File file, boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            z9 = false;
        }
        return o8.K.f(file, z9);
    }

    public static final o8.Z h(java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "<this>");
        return new o8.C3077q(new java.io.FileInputStream(file), o8.a0.f29933e);
    }

    public static final o8.Z i(java.io.InputStream inputStream) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputStream, "<this>");
        return new o8.C3077q(inputStream, new o8.a0());
    }

    public static final o8.Z j(java.net.Socket socket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(socket, "<this>");
        o8.Y y9 = new o8.Y(socket);
        java.io.InputStream inputStream = socket.getInputStream();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return y9.A(new o8.C3077q(inputStream, y9));
    }
}
