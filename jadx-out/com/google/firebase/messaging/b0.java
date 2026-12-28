package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class b0 {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.SharedPreferences f22391a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22392b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f22393c;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.concurrent.Executor f22395e;

    /* renamed from: d, reason: collision with root package name */
    final java.util.ArrayDeque f22394d = new java.util.ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    private boolean f22396f = false;

    private b0(android.content.SharedPreferences sharedPreferences, java.lang.String str, java.lang.String str2, java.util.concurrent.Executor executor) {
        this.f22391a = sharedPreferences;
        this.f22392b = str;
        this.f22393c = str2;
        this.f22395e = executor;
    }

    private boolean c(boolean z9) {
        if (z9 && !this.f22396f) {
            j();
        }
        return z9;
    }

    static com.google.firebase.messaging.b0 d(android.content.SharedPreferences sharedPreferences, java.lang.String str, java.lang.String str2, java.util.concurrent.Executor executor) {
        com.google.firebase.messaging.b0 b0Var = new com.google.firebase.messaging.b0(sharedPreferences, str, str2, executor);
        b0Var.e();
        return b0Var;
    }

    private void e() {
        synchronized (this.f22394d) {
            try {
                this.f22394d.clear();
                java.lang.String string = this.f22391a.getString(this.f22392b, "");
                if (!android.text.TextUtils.isEmpty(string) && string.contains(this.f22393c)) {
                    java.lang.String[] split = string.split(this.f22393c, -1);
                    if (split.length == 0) {
                        android.util.Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (java.lang.String str : split) {
                        if (!android.text.TextUtils.isEmpty(str)) {
                            this.f22394d.add(str);
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (this.f22394d) {
            this.f22391a.edit().putString(this.f22392b, h()).commit();
        }
    }

    private void j() {
        this.f22395e.execute(new java.lang.Runnable() { // from class: com.google.firebase.messaging.a0
            @Override // java.lang.Runnable
            public final void run() {
                com.google.firebase.messaging.b0.this.i();
            }
        });
    }

    public boolean b(java.lang.String str) {
        boolean c9;
        if (android.text.TextUtils.isEmpty(str) || str.contains(this.f22393c)) {
            return false;
        }
        synchronized (this.f22394d) {
            c9 = c(this.f22394d.add(str));
        }
        return c9;
    }

    public java.lang.String f() {
        java.lang.String str;
        synchronized (this.f22394d) {
            str = (java.lang.String) this.f22394d.peek();
        }
        return str;
    }

    public boolean g(java.lang.Object obj) {
        boolean c9;
        synchronized (this.f22394d) {
            c9 = c(this.f22394d.remove(obj));
        }
        return c9;
    }

    public java.lang.String h() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.util.Iterator it = this.f22394d.iterator();
        while (it.hasNext()) {
            sb.append((java.lang.String) it.next());
            sb.append(this.f22393c);
        }
        return sb.toString();
    }
}
