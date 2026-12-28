package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0829u {

    /* renamed from: a, reason: collision with root package name */
    static final java.nio.charset.Charset f9679a = java.nio.charset.Charset.forName("US-ASCII");

    /* renamed from: b, reason: collision with root package name */
    static final java.nio.charset.Charset f9680b = java.nio.charset.Charset.forName("UTF-8");

    /* renamed from: c, reason: collision with root package name */
    static final java.nio.charset.Charset f9681c = java.nio.charset.Charset.forName("ISO-8859-1");

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f9682d;

    /* renamed from: e, reason: collision with root package name */
    public static final java.nio.ByteBuffer f9683e;

    /* renamed from: f, reason: collision with root package name */
    public static final androidx.datastore.preferences.protobuf.AbstractC0816g f9684f;

    /* renamed from: androidx.datastore.preferences.protobuf.u$a */
    public interface a {
        boolean isInRange(int i9);
    }

    /* renamed from: androidx.datastore.preferences.protobuf.u$b */
    public interface b extends java.util.List, java.util.RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        androidx.datastore.preferences.protobuf.AbstractC0829u.b mutableCopyWithCapacity(int i9);
    }

    static {
        byte[] bArr = new byte[0];
        f9682d = bArr;
        f9683e = java.nio.ByteBuffer.wrap(bArr);
        f9684f = androidx.datastore.preferences.protobuf.AbstractC0816g.i(bArr);
    }

    static java.lang.Object a(java.lang.Object obj) {
        obj.getClass();
        return obj;
    }

    static java.lang.Object b(java.lang.Object obj, java.lang.String str) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.NullPointerException(str);
    }

    public static int c(boolean z9) {
        return z9 ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i9, int i10) {
        int g9 = g(i10, bArr, i9, i10);
        if (g9 == 0) {
            return 1;
        }
        return g9;
    }

    public static int f(long j9) {
        return (int) (j9 ^ (j9 >>> 32));
    }

    static int g(int i9, byte[] bArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i9 = (i9 * 31) + bArr[i12];
        }
        return i9;
    }
}
