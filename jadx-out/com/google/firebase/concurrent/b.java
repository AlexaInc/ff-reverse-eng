package com.google.firebase.concurrent;

/* loaded from: /home/user/ff_apk/classes3.dex */
class b implements java.util.concurrent.ThreadFactory {

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.concurrent.ThreadFactory f21892e = java.util.concurrent.Executors.defaultThreadFactory();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicLong f21893a = new java.util.concurrent.atomic.AtomicLong();

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f21894b;

    /* renamed from: c, reason: collision with root package name */
    private final int f21895c;

    /* renamed from: d, reason: collision with root package name */
    private final android.os.StrictMode.ThreadPolicy f21896d;

    b(java.lang.String str, int i9, android.os.StrictMode.ThreadPolicy threadPolicy) {
        this.f21894b = str;
        this.f21895c = i9;
        this.f21896d = threadPolicy;
    }

    public static /* synthetic */ void a(com.google.firebase.concurrent.b bVar, java.lang.Runnable runnable) {
        android.os.Process.setThreadPriority(bVar.f21895c);
        android.os.StrictMode.ThreadPolicy threadPolicy = bVar.f21896d;
        if (threadPolicy != null) {
            android.os.StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public java.lang.Thread newThread(final java.lang.Runnable runnable) {
        java.lang.Thread newThread = f21892e.newThread(new java.lang.Runnable() { // from class: com.google.firebase.concurrent.a
            @Override // java.lang.Runnable
            public final void run() {
                com.google.firebase.concurrent.b.a(com.google.firebase.concurrent.b.this, runnable);
            }
        });
        newThread.setName(java.lang.String.format(java.util.Locale.ROOT, "%s Thread #%d", this.f21894b, java.lang.Long.valueOf(this.f21893a.getAndIncrement())));
        return newThread;
    }
}
