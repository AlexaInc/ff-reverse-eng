package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class E extends Writer implements AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final String f6887a;

    /* renamed from: b, reason: collision with root package name */
    private StringBuilder f6888b = new StringBuilder(128);

    E(String str) {
        this.f6887a = str;
    }

    private void a() {
        if (this.f6888b.length() > 0) {
            Log.d(this.f6887a, this.f6888b.toString());
            StringBuilder sb = this.f6888b;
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
    public void write(char[] cArr, int i5, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            char c5 = cArr[i5 + i7];
            if (c5 == '\n') {
                a();
            } else {
                this.f6888b.append(c5);
            }
        }
    }
}
