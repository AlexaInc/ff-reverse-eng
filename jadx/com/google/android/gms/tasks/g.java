package com.google.android.gms.tasks;

import java.util.concurrent.ExecutionException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class g implements f {

    /* renamed from: a, reason: collision with root package name */
    private final Object f16806a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final int f16807b;

    /* renamed from: c, reason: collision with root package name */
    private final C f16808c;

    /* renamed from: d, reason: collision with root package name */
    private int f16809d;

    /* renamed from: e, reason: collision with root package name */
    private int f16810e;

    /* renamed from: f, reason: collision with root package name */
    private int f16811f;

    /* renamed from: g, reason: collision with root package name */
    private Exception f16812g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f16813h;

    public g(int i5, C c5) {
        this.f16807b = i5;
        this.f16808c = c5;
    }

    private final void a() {
        if (this.f16809d + this.f16810e + this.f16811f == this.f16807b) {
            if (this.f16812g == null) {
                if (this.f16813h) {
                    this.f16808c.c();
                    return;
                } else {
                    this.f16808c.b(null);
                    return;
                }
            }
            this.f16808c.a(new ExecutionException(this.f16810e + " out of " + this.f16807b + " underlying tasks failed", this.f16812g));
        }
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        synchronized (this.f16806a) {
            this.f16811f++;
            this.f16813h = true;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        synchronized (this.f16806a) {
            this.f16810e++;
            this.f16812g = exc;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        synchronized (this.f16806a) {
            this.f16809d++;
            a();
        }
    }
}
