package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.AbstractC1429c;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e4.AbstractC1470a;
import j$.util.Objects;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import v3.w;
import v3.x;
import y.i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a {

    /* renamed from: h, reason: collision with root package name */
    private static int f12616h;

    /* renamed from: i, reason: collision with root package name */
    private static PendingIntent f12617i;

    /* renamed from: j, reason: collision with root package name */
    private static final Executor f12618j = new Executor() { // from class: v3.y
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private static final Pattern f12619k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* renamed from: b, reason: collision with root package name */
    private final Context f12621b;

    /* renamed from: c, reason: collision with root package name */
    private final x f12622c;

    /* renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f12623d;

    /* renamed from: f, reason: collision with root package name */
    private Messenger f12625f;

    /* renamed from: g, reason: collision with root package name */
    private zzd f12626g;

    /* renamed from: a, reason: collision with root package name */
    private final i f12620a = new i();

    /* renamed from: e, reason: collision with root package name */
    private final Messenger f12624e = new Messenger(new c(this, Looper.getMainLooper()));

    public a(Context context) {
        this.f12621b = context;
        this.f12622c = new x(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f12623d = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ Task e(Bundle bundle) {
        return m(bundle) ? AbstractC1429c.f(null) : AbstractC1429c.f(bundle);
    }

    static /* bridge */ /* synthetic */ void g(a aVar, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new v3.f());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof zzd) {
                        aVar.f12626g = (zzd) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        aVar.f12625f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    if (Log.isLoggable("Rpc", 3)) {
                        Log.d("Rpc", "Unexpected response action: ".concat(String.valueOf(action)));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = f12619k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            Log.d("Rpc", "Unexpected response string: ".concat(stringExtra));
                            return;
                        }
                        return;
                    }
                    String group = matcher.group(1);
                    String group2 = matcher.group(2);
                    if (group != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", group2);
                        aVar.l(group, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    Log.w("Rpc", "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras())));
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Received InstanceID error ".concat(stringExtra2));
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (aVar.f12620a) {
                        for (int i5 = 0; i5 < aVar.f12620a.size(); i5++) {
                            try {
                                aVar.l((String) aVar.f12620a.h(i5), intent2.getExtras());
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                }
                String[] split = stringExtra2.split("\\|");
                if (split.length <= 2 || !Objects.equals(split[1], "ID")) {
                    Log.w("Rpc", "Unexpected structured response ".concat(stringExtra2));
                    return;
                }
                String str = split[2];
                String str2 = split[3];
                if (str2.startsWith(":")) {
                    str2 = str2.substring(1);
                }
                aVar.l(str, intent2.putExtra("error", str2).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    private final Task i(Bundle bundle) {
        final String j5 = j();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        synchronized (this.f12620a) {
            this.f12620a.put(j5, taskCompletionSource);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f12622c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        k(this.f12621b, intent);
        intent.putExtra("kid", "|ID|" + j5 + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f12624e);
        if (this.f12625f != null || this.f12626g != null) {
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                Messenger messenger = this.f12625f;
                if (messenger != null) {
                    messenger.send(obtain);
                } else {
                    this.f12626g.l(obtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
            }
            final ScheduledFuture<?> schedule = this.f12623d.schedule(new Runnable() { // from class: v3.e
                @Override // java.lang.Runnable
                public final void run() {
                    if (TaskCompletionSource.this.d(new IOException("TIMEOUT"))) {
                        Log.w("Rpc", "No response");
                    }
                }
            }, 30L, TimeUnit.SECONDS);
            taskCompletionSource.a().addOnCompleteListener(f12618j, new OnCompleteListener() { // from class: com.google.android.gms.cloudmessaging.b
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    a.this.h(j5, schedule, task);
                }
            });
            return taskCompletionSource.a();
        }
        if (this.f12622c.b() == 2) {
            this.f12621b.sendBroadcast(intent);
        } else {
            this.f12621b.startService(intent);
        }
        final ScheduledFuture schedule2 = this.f12623d.schedule(new Runnable() { // from class: v3.e
            @Override // java.lang.Runnable
            public final void run() {
                if (TaskCompletionSource.this.d(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        taskCompletionSource.a().addOnCompleteListener(f12618j, new OnCompleteListener() { // from class: com.google.android.gms.cloudmessaging.b
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                a.this.h(j5, schedule2, task);
            }
        });
        return taskCompletionSource.a();
    }

    private static synchronized String j() {
        String num;
        synchronized (a.class) {
            int i5 = f12616h;
            f12616h = i5 + 1;
            num = Integer.toString(i5);
        }
        return num;
    }

    private static synchronized void k(Context context, Intent intent) {
        synchronized (a.class) {
            try {
                if (f12617i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f12617i = PendingIntent.getBroadcast(context, 0, intent2, AbstractC1470a.f18490a);
                }
                intent.putExtra("app", f12617i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void l(String str, Bundle bundle) {
        synchronized (this.f12620a) {
            try {
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f12620a.remove(str);
                if (taskCompletionSource != null) {
                    taskCompletionSource.c(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean m(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    public Task a() {
        return this.f12622c.a() >= 241100000 ? w.b(this.f12621b).d(5, Bundle.EMPTY).continueWith(f12618j, new Continuation() { // from class: v3.d
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
                if (intent != null) {
                    return new CloudMessage(intent);
                }
                return null;
            }
        }) : AbstractC1429c.e(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    public Task b(CloudMessage cloudMessage) {
        if (this.f12622c.a() < 233700000) {
            return AbstractC1429c.e(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString("google.message_id", cloudMessage.J2());
        Integer K22 = cloudMessage.K2();
        if (K22 != null) {
            bundle.putInt("google.product_id", K22.intValue());
        }
        return w.b(this.f12621b).c(3, bundle);
    }

    public Task c(final Bundle bundle) {
        return this.f12622c.a() < 12000000 ? this.f12622c.b() != 0 ? i(bundle).continueWithTask(f12618j, new Continuation() { // from class: com.google.android.gms.cloudmessaging.g
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return a.this.f(bundle, task);
            }
        }) : AbstractC1429c.e(new IOException("MISSING_INSTANCEID_SERVICE")) : w.b(this.f12621b).d(1, bundle).continueWith(f12618j, new Continuation() { // from class: v3.c
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                if (task.isSuccessful()) {
                    return (Bundle) task.getResult();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(task.getException())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", task.getException());
            }
        });
    }

    public Task d(boolean z5) {
        if (this.f12622c.a() < 241100000) {
            return AbstractC1429c.e(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z5);
        return w.b(this.f12621b).c(4, bundle);
    }

    final /* synthetic */ Task f(Bundle bundle, Task task) {
        return (task.isSuccessful() && m((Bundle) task.getResult())) ? i(bundle).onSuccessTask(f12618j, new SuccessContinuation() { // from class: com.google.android.gms.cloudmessaging.f
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task a(Object obj) {
                return a.e((Bundle) obj);
            }
        }) : task;
    }

    final /* synthetic */ void h(String str, ScheduledFuture scheduledFuture, Task task) {
        synchronized (this.f12620a) {
            this.f12620a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
