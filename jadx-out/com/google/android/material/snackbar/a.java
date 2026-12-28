package com.google.android.material.snackbar;

/* loaded from: /home/user/ff_apk/classes.dex */
class a {

    /* renamed from: c, reason: collision with root package name */
    private static com.google.android.material.snackbar.a f20842c;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f20843a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private final android.os.Handler f20844b = new android.os.Handler(android.os.Looper.getMainLooper(), new com.google.android.material.snackbar.a.C0259a());

    /* renamed from: com.google.android.material.snackbar.a$a, reason: collision with other inner class name */
    class C0259a implements android.os.Handler.Callback {
        C0259a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(android.os.Message message) {
            if (message.what != 0) {
                return false;
            }
            com.google.android.material.snackbar.a aVar = com.google.android.material.snackbar.a.this;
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

    private boolean a(com.google.android.material.snackbar.a.c cVar, int i9) {
        throw null;
    }

    static com.google.android.material.snackbar.a b() {
        if (f20842c == null) {
            f20842c = new com.google.android.material.snackbar.a();
        }
        return f20842c;
    }

    private boolean d(com.google.android.material.snackbar.a.b bVar) {
        return false;
    }

    void c(com.google.android.material.snackbar.a.c cVar) {
        synchronized (this.f20843a) {
            a(cVar, 2);
        }
    }

    public void e(com.google.android.material.snackbar.a.b bVar) {
        synchronized (this.f20843a) {
            try {
                if (d(bVar)) {
                    throw null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void f(com.google.android.material.snackbar.a.b bVar) {
        synchronized (this.f20843a) {
            try {
                if (d(bVar)) {
                    throw null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
