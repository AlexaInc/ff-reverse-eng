package K8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static final K8.b f2007a = new K8.e();

    public static byte[] a(java.lang.String str) {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            f2007a.a(str, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (java.lang.Exception e9) {
            throw new K8.a("exception decoding Hex string: " + e9.getMessage(), e9);
        }
    }

    public static byte[] b(byte[] bArr) {
        return c(bArr, 0, bArr.length);
    }

    public static byte[] c(byte[] bArr, int i9, int i10) {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            f2007a.b(bArr, i9, i10, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (java.lang.Exception e9) {
            throw new K8.c("exception encoding Hex string: " + e9.getMessage(), e9);
        }
    }
}
