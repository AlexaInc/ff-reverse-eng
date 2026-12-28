package L6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {
    public static final java.lang.String a(java.io.InputStream inputStream, java.nio.charset.Charset charset) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputStream, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charset, "charset");
        try {
            o8.InterfaceC3067g d9 = o8.K.d(o8.K.k(inputStream));
            try {
                java.lang.String Y02 = d9.Y0(charset);
                C7.b.a(d9, null);
                C7.b.a(inputStream, null);
                return Y02;
            } finally {
            }
        } finally {
        }
    }

    public static /* synthetic */ java.lang.String b(java.io.InputStream inputStream, java.nio.charset.Charset charset, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            charset = kotlin.text.Charsets.UTF_8;
        }
        return a(inputStream, charset);
    }
}
