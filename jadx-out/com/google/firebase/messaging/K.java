package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class K implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final java.net.URL f22299a;

    /* renamed from: b, reason: collision with root package name */
    private volatile java.util.concurrent.Future f22300b;

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.gms.tasks.Task f22301c;

    private K(java.net.URL url) {
        this.f22299a = url;
    }

    public static /* synthetic */ void a(com.google.firebase.messaging.K k9, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        k9.getClass();
        try {
            taskCompletionSource.c(k9.b());
        } catch (java.lang.Exception e9) {
            taskCompletionSource.b(e9);
        }
    }

    private byte[] c() {
        java.net.URLConnection openConnection = this.f22299a.openConnection();
        if (openConnection.getContentLength() > 1048576) {
            throw new java.io.IOException("Content-Length exceeds max size of 1048576");
        }
        java.io.InputStream inputStream = openConnection.getInputStream();
        try {
            byte[] d9 = com.google.firebase.messaging.AbstractC1862b.d(com.google.firebase.messaging.AbstractC1862b.b(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (android.util.Log.isLoggable("FirebaseMessaging", 2)) {
                android.util.Log.v("FirebaseMessaging", "Downloaded " + d9.length + " bytes from " + this.f22299a);
            }
            if (d9.length <= 1048576) {
                return d9;
            }
            throw new java.io.IOException("Image exceeds max size of 1048576");
        } catch (java.lang.Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static com.google.firebase.messaging.K d(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new com.google.firebase.messaging.K(new java.net.URL(str));
        } catch (java.net.MalformedURLException unused) {
            android.util.Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    public android.graphics.Bitmap b() {
        if (android.util.Log.isLoggable("FirebaseMessaging", 4)) {
            android.util.Log.i("FirebaseMessaging", "Starting download of: " + this.f22299a);
        }
        byte[] c9 = c();
        android.graphics.Bitmap decodeByteArray = android.graphics.BitmapFactory.decodeByteArray(c9, 0, c9.length);
        if (decodeByteArray == null) {
            throw new java.io.IOException("Failed to decode image: " + this.f22299a);
        }
        if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            android.util.Log.d("FirebaseMessaging", "Successfully downloaded image: " + this.f22299a);
        }
        return decodeByteArray;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f22300b.cancel(true);
    }

    public com.google.android.gms.tasks.Task e() {
        return (com.google.android.gms.tasks.Task) z3.AbstractC3519k.l(this.f22301c);
    }

    public void f(java.util.concurrent.ExecutorService executorService) {
        final com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
        this.f22300b = executorService.submit(new java.lang.Runnable() { // from class: com.google.firebase.messaging.J
            @Override // java.lang.Runnable
            public final void run() {
                com.google.firebase.messaging.K.a(com.google.firebase.messaging.K.this, taskCompletionSource);
            }
        });
        this.f22301c = taskCompletionSource.a();
    }
}
