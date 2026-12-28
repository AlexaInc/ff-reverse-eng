package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f21332a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReference f21333b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.ScheduledExecutorService f21334c;

    /* renamed from: d, reason: collision with root package name */
    private java.util.concurrent.ScheduledFuture f21335d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.String f21336e;

    /* renamed from: f, reason: collision with root package name */
    private long f21337f;

    /* renamed from: g, reason: collision with root package name */
    private java.lang.String f21338g;

    /* renamed from: h, reason: collision with root package name */
    private java.lang.String f21339h;

    public o(android.content.Context context) {
        java.util.concurrent.ScheduledExecutorService newSingleThreadScheduledExecutor = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        this.f21333b = new java.util.concurrent.atomic.AtomicReference();
        this.f21337f = 0L;
        this.f21338g = "";
        this.f21339h = "/sidekick/current_game_state.json";
        this.f21332a = context;
        this.f21334c = newSingleThreadScheduledExecutor;
    }

    private final synchronized void e() {
        try {
            java.util.concurrent.ScheduledFuture scheduledFuture = this.f21335d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.f21335d = null;
            }
            this.f21333b.set(null);
            this.f21338g = "";
            this.f21336e = null;
            this.f21339h = "/sidekick/current_game_state.json";
            this.f21337f = 0L;
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    private final void f(com.google.android.play.deku.w wVar, java.lang.String str) {
        try {
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putString("deku_game_state_text", str);
            wVar.k(this.f21338g, bundle);
        } catch (android.os.DeadObjectException e9) {
            java.lang.String str2 = this.f21338g;
            java.lang.String message = e9.getMessage();
            java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(str2).length() + 39 + java.lang.String.valueOf(message).length());
            sb.append("Failed to send game state to session ");
            sb.append(str2);
            sb.append(": ");
            sb.append(message);
            android.util.Log.e("GameStateManager", sb.toString());
            e();
        } catch (android.os.RemoteException e10) {
            java.lang.String str3 = this.f21338g;
            java.lang.String message2 = e10.getMessage();
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(java.lang.String.valueOf(str3).length() + 39 + java.lang.String.valueOf(message2).length());
            sb2.append("Failed to send game state to session ");
            sb2.append(str3);
            sb2.append(": ");
            sb2.append(message2);
            android.util.Log.e("GameStateManager", sb2.toString());
        }
    }

    public final synchronized void a() {
        e();
    }

    final /* synthetic */ void b() {
        java.io.File file;
        com.google.android.play.deku.w wVar = (com.google.android.play.deku.w) this.f21333b.get();
        java.lang.String str = null;
        if (wVar == null) {
            android.util.Log.w("GameStateManager", "GameStateListener is null, stopping polling.");
            java.util.concurrent.ScheduledFuture scheduledFuture = this.f21335d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.f21335d = null;
                return;
            }
            return;
        }
        try {
            file = new java.io.File(java.lang.String.valueOf(this.f21332a.getApplicationInfo().dataDir).concat(java.lang.String.valueOf(this.f21339h)));
        } catch (java.io.IOException e9) {
            e = e9;
        } catch (java.lang.RuntimeException e10) {
            e = e10;
        }
        if (!file.exists()) {
            android.util.Log.w("GameStateManager", "Game state file does not exist.");
            return;
        }
        if (file.length() > 51200) {
            long length = file.length();
            java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(length).length() + 73);
            sb.append("Game state file size (");
            sb.append(length);
            sb.append(" bytes) exceeds limit (51200 bytes), skipping read.");
            android.util.Log.w("GameStateManager", sb.toString());
            return;
        }
        long lastModified = file.lastModified();
        if (lastModified != this.f21337f) {
            byte[] bArr = new byte[(int) file.length()];
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
            try {
                fileInputStream.read(bArr);
                fileInputStream.close();
                java.lang.String str2 = new java.lang.String(bArr, java.nio.charset.StandardCharsets.UTF_8);
                try {
                    this.f21337f = lastModified;
                } catch (java.io.IOException | java.lang.RuntimeException e11) {
                    e = e11;
                    str = str2;
                    android.util.Log.e("GameStateManager", "Failed to read game state file: ".concat(java.lang.String.valueOf(e.getMessage())));
                    str2 = str;
                    if (str2 != null) {
                        return;
                    } else {
                        return;
                    }
                }
                if (str2 != null || str2.equals(this.f21336e)) {
                    return;
                }
                this.f21336e = str2;
                f(wVar, str2);
            } catch (java.lang.Throwable th) {
                try {
                    fileInputStream.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public final synchronized void c(com.google.android.play.deku.w wVar, java.lang.String str, android.os.Bundle bundle) {
        try {
            java.util.concurrent.ScheduledFuture scheduledFuture = this.f21335d;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                e();
            }
            this.f21333b.set(wVar);
            this.f21338g = str;
            this.f21339h = bundle.getString("deku_game_state_file_path", "/sidekick/current_game_state.json");
            long j9 = bundle.getLong("deku_game_state_polling_interval_ms", 5000L);
            java.lang.String str2 = this.f21338g;
            java.lang.String str3 = this.f21339h;
            int length = java.lang.String.valueOf(str2).length();
            java.lang.StringBuilder sb = new java.lang.StringBuilder(length + 57 + java.lang.String.valueOf(j9).length() + 18 + java.lang.String.valueOf(str3).length());
            sb.append("Starting game state polling for session: ");
            sb.append(str2);
            sb.append(" with interval: ");
            sb.append(j9);
            sb.append("ms and file path: ");
            sb.append(str3);
            android.util.Log.i("GameStateManager", sb.toString());
            this.f21335d = this.f21334c.scheduleWithFixedDelay(new java.lang.Runnable() { // from class: com.google.android.play.deku.n
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    com.google.android.play.deku.o.this.b();
                }
            }, 1000L, j9, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(com.google.android.play.deku.w wVar, java.lang.String str, android.os.Bundle bundle) {
        java.lang.String valueOf = java.lang.String.valueOf(wVar);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 48 + java.lang.String.valueOf(str).length());
        sb.append("Unregistering game state listener ");
        sb.append(valueOf);
        sb.append(" for session: ");
        sb.append(str);
        android.util.Log.i("GameStateManager", sb.toString());
        e();
    }
}
