package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class g implements com.google.android.gms.tasks.f {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f19889a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private final int f19890b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.tasks.C f19891c;

    /* renamed from: d, reason: collision with root package name */
    private int f19892d;

    /* renamed from: e, reason: collision with root package name */
    private int f19893e;

    /* renamed from: f, reason: collision with root package name */
    private int f19894f;

    /* renamed from: g, reason: collision with root package name */
    private java.lang.Exception f19895g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f19896h;

    public g(int i9, com.google.android.gms.tasks.C c9) {
        this.f19890b = i9;
        this.f19891c = c9;
    }

    private final void a() {
        if (this.f19892d + this.f19893e + this.f19894f == this.f19890b) {
            if (this.f19895g == null) {
                if (this.f19896h) {
                    this.f19891c.c();
                    return;
                } else {
                    this.f19891c.b(null);
                    return;
                }
            }
            this.f19891c.a(new java.util.concurrent.ExecutionException(this.f19893e + " out of " + this.f19890b + " underlying tasks failed", this.f19895g));
        }
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        synchronized (this.f19889a) {
            this.f19894f++;
            this.f19896h = true;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(java.lang.Exception exc) {
        synchronized (this.f19889a) {
            this.f19893e++;
            this.f19895g = exc;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(java.lang.Object obj) {
        synchronized (this.f19889a) {
            this.f19892d++;
            a();
        }
    }
}
