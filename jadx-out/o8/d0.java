package o8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class d0 {
    public static final byte[] a(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final java.util.concurrent.locks.ReentrantLock b() {
        return new java.util.concurrent.locks.ReentrantLock();
    }

    public static final java.lang.String c(byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new java.lang.String(bArr, kotlin.text.Charsets.UTF_8);
    }
}
