package com.google.android.play.deku;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    private final Context f18249a;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicReference f18250b;

    /* renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f18251c;

    /* renamed from: d, reason: collision with root package name */
    private ScheduledFuture f18252d;

    /* renamed from: e, reason: collision with root package name */
    private String f18253e;

    /* renamed from: f, reason: collision with root package name */
    private long f18254f;

    /* renamed from: g, reason: collision with root package name */
    private String f18255g;

    /* renamed from: h, reason: collision with root package name */
    private String f18256h;

    public o(Context context) {
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f18250b = new AtomicReference();
        this.f18254f = 0L;
        this.f18255g = "";
        this.f18256h = "/sidekick/current_game_state.json";
        this.f18249a = context;
        this.f18251c = newSingleThreadScheduledExecutor;
    }

    private final synchronized void e() {
        try {
            ScheduledFuture scheduledFuture = this.f18252d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.f18252d = null;
            }
            this.f18250b.set(null);
            this.f18255g = "";
            this.f18253e = null;
            this.f18256h = "/sidekick/current_game_state.json";
            this.f18254f = 0L;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void f(w wVar, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("deku_game_state_text", str);
            wVar.k(this.f18255g, bundle);
        } catch (DeadObjectException e5) {
            String str2 = this.f18255g;
            String message = e5.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 39 + String.valueOf(message).length());
            sb.append("Failed to send game state to session ");
            sb.append(str2);
            sb.append(": ");
            sb.append(message);
            Log.e("GameStateManager", sb.toString());
            e();
        } catch (RemoteException e6) {
            String str3 = this.f18255g;
            String message2 = e6.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 39 + String.valueOf(message2).length());
            sb2.append("Failed to send game state to session ");
            sb2.append(str3);
            sb2.append(": ");
            sb2.append(message2);
            Log.e("GameStateManager", sb2.toString());
        }
    }

    public final synchronized void a() {
        e();
    }

    final /* synthetic */ void b() {
        File file;
        w wVar = (w) this.f18250b.get();
        String str = null;
        if (wVar == null) {
            Log.w("GameStateManager", "GameStateListener is null, stopping polling.");
            ScheduledFuture scheduledFuture = this.f18252d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.f18252d = null;
                return;
            }
            return;
        }
        try {
            file = new File(String.valueOf(this.f18249a.getApplicationInfo().dataDir).concat(String.valueOf(this.f18256h)));
        } catch (IOException e5) {
            e = e5;
        } catch (RuntimeException e6) {
            e = e6;
        }
        if (!file.exists()) {
            Log.w("GameStateManager", "Game state file does not exist.");
            return;
        }
        if (file.length() > 51200) {
            long length = file.length();
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 73);
            sb.append("Game state file size (");
            sb.append(length);
            sb.append(" bytes) exceeds limit (51200 bytes), skipping read.");
            Log.w("GameStateManager", sb.toString());
            return;
        }
        long lastModified = file.lastModified();
        if (lastModified != this.f18254f) {
            byte[] bArr = new byte[(int) file.length()];
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                fileInputStream.read(bArr);
                fileInputStream.close();
                String str2 = new String(bArr, StandardCharsets.UTF_8);
                try {
                    this.f18254f = lastModified;
                } catch (IOException | RuntimeException e7) {
                    e = e7;
                    str = str2;
                    Log.e("GameStateManager", "Failed to read game state file: ".concat(String.valueOf(e.getMessage())));
                    str2 = str;
                    if (str2 != null) {
                        return;
                    } else {
                        return;
                    }
                }
                if (str2 != null || str2.equals(this.f18253e)) {
                    return;
                }
                this.f18253e = str2;
                f(wVar, str2);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public final synchronized void c(w wVar, String str, Bundle bundle) {
        try {
            ScheduledFuture scheduledFuture = this.f18252d;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                e();
            }
            this.f18250b.set(wVar);
            this.f18255g = str;
            this.f18256h = bundle.getString("deku_game_state_file_path", "/sidekick/current_game_state.json");
            long j5 = bundle.getLong("deku_game_state_polling_interval_ms", 5000L);
            String str2 = this.f18255g;
            String str3 = this.f18256h;
            int length = String.valueOf(str2).length();
            StringBuilder sb = new StringBuilder(length + 57 + String.valueOf(j5).length() + 18 + String.valueOf(str3).length());
            sb.append("Starting game state polling for session: ");
            sb.append(str2);
            sb.append(" with interval: ");
            sb.append(j5);
            sb.append("ms and file path: ");
            sb.append(str3);
            Log.i("GameStateManager", sb.toString());
            this.f18252d = this.f18251c.scheduleWithFixedDelay(new Runnable() { // from class: com.google.android.play.deku.n
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    o.this.b();
                }
            }, 1000L, j5, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(w wVar, String str, Bundle bundle) {
        String valueOf = String.valueOf(wVar);
        StringBuilder sb = new StringBuilder(valueOf.length() + 48 + String.valueOf(str).length());
        sb.append("Unregistering game state listener ");
        sb.append(valueOf);
        sb.append(" for session: ");
        sb.append(str);
        Log.i("GameStateManager", sb.toString());
        e();
    }
}
