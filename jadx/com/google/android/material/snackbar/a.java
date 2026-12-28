package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class a {

    /* renamed from: c, reason: collision with root package name */
    private static a f17759c;

    /* renamed from: a, reason: collision with root package name */
    private final Object f17760a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final Handler f17761b = new Handler(Looper.getMainLooper(), new C0191a());

    /* renamed from: com.google.android.material.snackbar.a$a, reason: collision with other inner class name */
    class C0191a implements Handler.Callback {
        C0191a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            a aVar = a.this;
            android.support.v4.media.session.b.a(message.obj);
            aVar.c(null);
            return true;
        }
    }

    interface b {
    }

    private static class c {
    }

    private a() {
    }

    private boolean a(c cVar, int i5) {
        throw null;
    }

    static a b() {
        if (f17759c == null) {
            f17759c = new a();
        }
        return f17759c;
    }

    private boolean d(b bVar) {
        return false;
    }

    void c(c cVar) {
        synchronized (this.f17760a) {
            a(cVar, 2);
        }
    }

    public void e(b bVar) {
        synchronized (this.f17760a) {
            try {
                if (d(bVar)) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(b bVar) {
        synchronized (this.f17760a) {
            try {
                if (d(bVar)) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
