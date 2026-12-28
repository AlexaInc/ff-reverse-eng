package androidx.fragment.app;

/* loaded from: /home/user/ff_apk/classes.dex */
final class E extends java.io.Writer implements java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f9853a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.StringBuilder f9854b = new java.lang.StringBuilder(128);

    E(java.lang.String str) {
        this.f9853a = str;
    }

    private void a() {
        if (this.f9854b.length() > 0) {
            android.util.Log.d(this.f9853a, this.f9854b.toString());
            java.lang.StringBuilder sb = this.f9854b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            char c9 = cArr[i9 + i11];
            if (c9 == '\n') {
                a();
            } else {
                this.f9854b.append(c9);
            }
        }
    }
}
