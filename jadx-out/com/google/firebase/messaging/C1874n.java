package com.google.firebase.messaging;

/* renamed from: com.google.firebase.messaging.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C1874n {

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.Object f22456c = new java.lang.Object();

    /* renamed from: d, reason: collision with root package name */
    private static com.google.firebase.messaging.n0 f22457d;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f22458a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.Executor f22459b = new androidx.privacysandbox.ads.adservices.measurement.l();

    public C1874n(android.content.Context context) {
        this.f22458a = context;
    }

    public static /* synthetic */ com.google.android.gms.tasks.Task a(android.content.Context context, android.content.Intent intent, boolean z9, com.google.android.gms.tasks.Task task) {
        return (com.google.android.gms.common.util.o.g() && ((java.lang.Integer) task.getResult()).intValue() == 402) ? e(context, intent, z9).continueWith(new androidx.privacysandbox.ads.adservices.measurement.l(), new com.google.android.gms.tasks.Continuation() { // from class: com.google.firebase.messaging.l
            @Override // com.google.android.gms.tasks.Continuation
            public final java.lang.Object then(com.google.android.gms.tasks.Task task2) {
                return com.google.firebase.messaging.C1874n.d(task2);
            }
        }) : task;
    }

    public static /* synthetic */ java.lang.Integer c(com.google.android.gms.tasks.Task task) {
        return -1;
    }

    public static /* synthetic */ java.lang.Integer d(com.google.android.gms.tasks.Task task) {
        return 403;
    }

    private static com.google.android.gms.tasks.Task e(android.content.Context context, android.content.Intent intent, boolean z9) {
        if (android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            android.util.Log.d("FirebaseMessaging", "Binding to service");
        }
        com.google.firebase.messaging.n0 f9 = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z9) {
            return f9.d(intent).continueWith(new androidx.privacysandbox.ads.adservices.measurement.l(), new com.google.android.gms.tasks.Continuation() { // from class: com.google.firebase.messaging.m
                @Override // com.google.android.gms.tasks.Continuation
                public final java.lang.Object then(com.google.android.gms.tasks.Task task) {
                    return com.google.firebase.messaging.C1874n.c(task);
                }
            });
        }
        if (com.google.firebase.messaging.Z.b().e(context)) {
            com.google.firebase.messaging.i0.e(context, f9, intent);
        } else {
            f9.d(intent);
        }
        return com.google.android.gms.tasks.AbstractC1789c.f(-1);
    }

    private static com.google.firebase.messaging.n0 f(android.content.Context context, java.lang.String str) {
        com.google.firebase.messaging.n0 n0Var;
        synchronized (f22456c) {
            try {
                if (f22457d == null) {
                    f22457d = new com.google.firebase.messaging.n0(context, str);
                }
                n0Var = f22457d;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return n0Var;
    }

    public com.google.android.gms.tasks.Task g(android.content.Intent intent) {
        java.lang.String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", android.util.Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.f22458a, intent);
    }

    public com.google.android.gms.tasks.Task h(final android.content.Context context, final android.content.Intent intent) {
        boolean z9 = com.google.android.gms.common.util.o.g() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z10 = (intent.getFlags() & 268435456) != 0;
        return (!z9 || z10) ? com.google.android.gms.tasks.AbstractC1789c.c(this.f22459b, new java.util.concurrent.Callable() { // from class: com.google.firebase.messaging.j
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                java.lang.Integer valueOf;
                valueOf = java.lang.Integer.valueOf(com.google.firebase.messaging.Z.b().g(context, intent));
                return valueOf;
            }
        }).continueWithTask(this.f22459b, new com.google.android.gms.tasks.Continuation() { // from class: com.google.firebase.messaging.k
            @Override // com.google.android.gms.tasks.Continuation
            public final java.lang.Object then(com.google.android.gms.tasks.Task task) {
                return com.google.firebase.messaging.C1874n.a(context, intent, z10, task);
            }
        }) : e(context, intent, z10);
    }
}
