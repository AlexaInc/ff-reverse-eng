package o8;

/* renamed from: o8.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3068h implements java.io.Serializable, java.lang.Comparable {

    /* renamed from: d, reason: collision with root package name */
    public static final o8.C3068h.a f29968d = new o8.C3068h.a(null);

    /* renamed from: e, reason: collision with root package name */
    public static final o8.C3068h f29969e = new o8.C3068h(new byte[0]);
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f29970a;

    /* renamed from: b, reason: collision with root package name */
    private transient int f29971b;

    /* renamed from: c, reason: collision with root package name */
    private transient java.lang.String f29972c;

    /* renamed from: o8.h$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ o8.C3068h f(o8.C3068h.a aVar, byte[] bArr, int i9, int i10, int i11, java.lang.Object obj) {
            if ((i11 & 1) != 0) {
                i9 = 0;
            }
            if ((i11 & 2) != 0) {
                i10 = o8.AbstractC3062b.c();
            }
            return aVar.e(bArr, i9, i10);
        }

        public final o8.C3068h a(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            byte[] a9 = o8.AbstractC3061a.a(str);
            if (a9 != null) {
                return new o8.C3068h(a9);
            }
            return null;
        }

        public final o8.C3068h b(java.lang.String str) {
            int e9;
            int e10;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new java.lang.IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i9 = 0; i9 < length; i9++) {
                int i10 = i9 * 2;
                e9 = p8.b.e(str.charAt(i10));
                e10 = p8.b.e(str.charAt(i10 + 1));
                bArr[i9] = (byte) ((e9 << 4) + e10);
            }
            return new o8.C3068h(bArr);
        }

        public final o8.C3068h c(java.lang.String str, java.nio.charset.Charset charset) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return new o8.C3068h(bytes);
        }

        public final o8.C3068h d(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            o8.C3068h c3068h = new o8.C3068h(o8.d0.a(str));
            c3068h.B(str);
            return c3068h;
        }

        public final o8.C3068h e(byte[] bArr, int i9, int i10) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<this>");
            int e9 = o8.AbstractC3062b.e(bArr, i10);
            o8.AbstractC3062b.b(bArr.length, i9, e9);
            return new o8.C3068h(kotlin.collections.AbstractC2701j.m(bArr, i9, e9 + i9));
        }

        public final o8.C3068h g(java.io.InputStream inputStream, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputStream, "<this>");
            if (i9 < 0) {
                throw new java.lang.IllegalArgumentException(("byteCount < 0: " + i9).toString());
            }
            byte[] bArr = new byte[i9];
            int i10 = 0;
            while (i10 < i9) {
                int read = inputStream.read(bArr, i10, i9 - i10);
                if (read == -1) {
                    throw new java.io.EOFException();
                }
                i10 += read;
            }
            return new o8.C3068h(bArr);
        }

        private a() {
        }
    }

    public C3068h(byte[] data) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        this.f29970a = data;
    }

    public static /* synthetic */ o8.C3068h G(o8.C3068h c3068h, int i9, int i10, int i11, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i11 & 1) != 0) {
            i9 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = o8.AbstractC3062b.c();
        }
        return c3068h.F(i9, i10);
    }

    public static /* synthetic */ int q(o8.C3068h c3068h, o8.C3068h c3068h2, int i9, int i10, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        return c3068h.l(c3068h2, i9);
    }

    private final void readObject(java.io.ObjectInputStream objectInputStream) throws java.io.IOException {
        o8.C3068h g9 = f29968d.g(objectInputStream, objectInputStream.readInt());
        java.lang.reflect.Field declaredField = o8.C3068h.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        declaredField.set(this, g9.f29970a);
    }

    public static /* synthetic */ int v(o8.C3068h c3068h, o8.C3068h c3068h2, int i9, int i10, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i10 & 2) != 0) {
            i9 = o8.AbstractC3062b.c();
        }
        return c3068h.t(c3068h2, i9);
    }

    private final void writeObject(java.io.ObjectOutputStream objectOutputStream) throws java.io.IOException {
        objectOutputStream.writeInt(this.f29970a.length);
        objectOutputStream.write(this.f29970a);
    }

    public static final o8.C3068h x(byte[] bArr, int i9, int i10) {
        return f29968d.e(bArr, i9, i10);
    }

    public final void A(int i9) {
        this.f29971b = i9;
    }

    public final void B(java.lang.String str) {
        this.f29972c = str;
    }

    public final o8.C3068h C() {
        return c("SHA-256");
    }

    public final int D() {
        return h();
    }

    public final boolean E(o8.C3068h prefix) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prefix, "prefix");
        return y(0, prefix, 0, prefix.D());
    }

    public o8.C3068h F(int i9, int i10) {
        int d9 = o8.AbstractC3062b.d(this, i10);
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException("beginIndex < 0");
        }
        if (d9 <= f().length) {
            if (d9 - i9 >= 0) {
                return (i9 == 0 && d9 == f().length) ? this : new o8.C3068h(kotlin.collections.AbstractC2701j.m(f(), i9, d9));
            }
            throw new java.lang.IllegalArgumentException("endIndex < beginIndex");
        }
        throw new java.lang.IllegalArgumentException(("endIndex > length(" + f().length + ')').toString());
    }

    public o8.C3068h H() {
        for (int i9 = 0; i9 < f().length; i9++) {
            byte b9 = f()[i9];
            if (b9 >= 65 && b9 <= 90) {
                byte[] f9 = f();
                byte[] copyOf = java.util.Arrays.copyOf(f9, f9.length);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, size)");
                copyOf[i9] = (byte) (b9 + 32);
                for (int i10 = i9 + 1; i10 < copyOf.length; i10++) {
                    byte b10 = copyOf[i10];
                    if (b10 >= 65 && b10 <= 90) {
                        copyOf[i10] = (byte) (b10 + 32);
                    }
                }
                return new o8.C3068h(copyOf);
            }
        }
        return this;
    }

    public java.lang.String I() {
        java.lang.String j9 = j();
        if (j9 != null) {
            return j9;
        }
        java.lang.String c9 = o8.d0.c(r());
        B(c9);
        return c9;
    }

    public void J(o8.C3065e buffer, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        p8.b.d(this, buffer, i9, i10);
    }

    public java.lang.String a() {
        return o8.AbstractC3061a.c(f(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(o8.C3068h other) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        int D9 = D();
        int D10 = other.D();
        int min = java.lang.Math.min(D9, D10);
        for (int i9 = 0; i9 < min; i9++) {
            int e9 = e(i9) & 255;
            int e10 = other.e(i9) & 255;
            if (e9 != e10) {
                return e9 < e10 ? -1 : 1;
            }
        }
        if (D9 == D10) {
            return 0;
        }
        return D9 < D10 ? -1 : 1;
    }

    public o8.C3068h c(java.lang.String algorithm) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance(algorithm);
        messageDigest.update(this.f29970a, 0, D());
        byte[] digest = messageDigest.digest();
        kotlin.jvm.internal.Intrinsics.c(digest);
        return new o8.C3068h(digest);
    }

    public final boolean d(o8.C3068h suffix) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(suffix, "suffix");
        return y(D() - suffix.D(), suffix, 0, suffix.D());
    }

    public final byte e(int i9) {
        return s(i9);
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o8.C3068h) {
            o8.C3068h c3068h = (o8.C3068h) obj;
            if (c3068h.D() == f().length && c3068h.z(0, f(), 0, f().length)) {
                return true;
            }
        }
        return false;
    }

    public final byte[] f() {
        return this.f29970a;
    }

    public final int g() {
        return this.f29971b;
    }

    public int h() {
        return f().length;
    }

    public int hashCode() {
        int g9 = g();
        if (g9 != 0) {
            return g9;
        }
        int hashCode = java.util.Arrays.hashCode(f());
        A(hashCode);
        return hashCode;
    }

    public final java.lang.String j() {
        return this.f29972c;
    }

    public java.lang.String k() {
        char[] cArr = new char[f().length * 2];
        int i9 = 0;
        for (byte b9 : f()) {
            int i10 = i9 + 1;
            cArr[i9] = p8.b.f()[(b9 >> 4) & 15];
            i9 += 2;
            cArr[i10] = p8.b.f()[b9 & 15];
        }
        return kotlin.text.StringsKt.t(cArr);
    }

    public final int l(o8.C3068h other, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        return m(other.r(), i9);
    }

    public int m(byte[] other, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        int length = f().length - other.length;
        int max = java.lang.Math.max(i9, 0);
        if (max > length) {
            return -1;
        }
        while (!o8.AbstractC3062b.a(f(), max, other, 0, other.length)) {
            if (max == length) {
                return -1;
            }
            max++;
        }
        return max;
    }

    public byte[] r() {
        return f();
    }

    public byte s(int i9) {
        return f()[i9];
    }

    public final int t(o8.C3068h other, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        return u(other.r(), i9);
    }

    public java.lang.String toString() {
        int c9;
        if (f().length == 0) {
            return "[size=0]";
        }
        c9 = p8.b.c(f(), 64);
        if (c9 != -1) {
            java.lang.String I9 = I();
            java.lang.String substring = I9.substring(0, c9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            java.lang.String F9 = kotlin.text.StringsKt.F(kotlin.text.StringsKt.F(kotlin.text.StringsKt.F(substring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (c9 >= I9.length()) {
                return "[text=" + F9 + ']';
            }
            return "[size=" + f().length + " text=" + F9 + "…]";
        }
        if (f().length <= 64) {
            return "[hex=" + k() + ']';
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("[size=");
        sb.append(f().length);
        sb.append(" hex=");
        int d9 = o8.AbstractC3062b.d(this, 64);
        if (d9 <= f().length) {
            if (d9 < 0) {
                throw new java.lang.IllegalArgumentException("endIndex < beginIndex");
            }
            sb.append((d9 == f().length ? this : new o8.C3068h(kotlin.collections.AbstractC2701j.m(f(), 0, d9))).k());
            sb.append("…]");
            return sb.toString();
        }
        throw new java.lang.IllegalArgumentException(("endIndex > length(" + f().length + ')').toString());
    }

    public int u(byte[] other, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        for (int min = java.lang.Math.min(o8.AbstractC3062b.d(this, i9), f().length - other.length); -1 < min; min--) {
            if (o8.AbstractC3062b.a(f(), min, other, 0, other.length)) {
                return min;
            }
        }
        return -1;
    }

    public final o8.C3068h w() {
        return c("MD5");
    }

    public boolean y(int i9, o8.C3068h other, int i10, int i11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        return other.z(i10, f(), i9, i11);
    }

    public boolean z(int i9, byte[] other, int i10, int i11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        return i9 >= 0 && i9 <= f().length - i11 && i10 >= 0 && i10 <= other.length - i11 && o8.AbstractC3062b.a(f(), i9, other, i10, i11);
    }
}
