package M5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static final byte f2628a = java.lang.Byte.parseByte("01110000", 2);

    /* renamed from: b, reason: collision with root package name */
    private static final byte f2629b = java.lang.Byte.parseByte("00001111", 2);

    private static java.lang.String b(byte[] bArr) {
        return new java.lang.String(android.util.Base64.encode(bArr, 11), java.nio.charset.Charset.defaultCharset()).substring(0, 22);
    }

    private static byte[] c(java.util.UUID uuid, byte[] bArr) {
        java.nio.ByteBuffer wrap = java.nio.ByteBuffer.wrap(bArr);
        wrap.putLong(uuid.getMostSignificantBits());
        wrap.putLong(uuid.getLeastSignificantBits());
        return wrap.array();
    }

    public java.lang.String a() {
        byte[] c9 = c(java.util.UUID.randomUUID(), new byte[17]);
        byte b9 = c9[0];
        c9[16] = b9;
        c9[0] = (byte) ((b9 & f2629b) | f2628a);
        return b(c9);
    }
}
