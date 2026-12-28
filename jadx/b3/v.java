package b3;

import android.content.Context;
import j3.InterfaceC1619d;
import java.io.Closeable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class v implements Closeable, AutoCloseable {

    interface a {
        a a(Context context);

        v build();
    }

    v() {
    }

    abstract InterfaceC1619d a();

    abstract u b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }
}
