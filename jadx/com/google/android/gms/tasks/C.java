package com.google.android.gms.tasks;

import android.app.Activity;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import v4.C2428b;
import v4.C2430d;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C extends Task {

    /* renamed from: a, reason: collision with root package name */
    private final Object f16792a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final x f16793b = new x();

    /* renamed from: c, reason: collision with root package name */
    private boolean f16794c;

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f16795d;

    /* renamed from: e, reason: collision with root package name */
    private Object f16796e;

    /* renamed from: f, reason: collision with root package name */
    private Exception f16797f;

    C() {
    }

    private final void f() {
        AbstractC2546k.q(this.f16794c, "Task is not yet complete");
    }

    private final void g() {
        if (this.f16795d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void h() {
        if (this.f16794c) {
            throw C2428b.a(this);
        }
    }

    private final void i() {
        synchronized (this.f16792a) {
            try {
                if (this.f16794c) {
                    this.f16793b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Exception exc) {
        AbstractC2546k.m(exc, "Exception must not be null");
        synchronized (this.f16792a) {
            h();
            this.f16794c = true;
            this.f16797f = exc;
        }
        this.f16793b.b(this);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(Activity activity, OnCanceledListener onCanceledListener) {
        n nVar = new n(AbstractC1428b.f16802a, onCanceledListener);
        this.f16793b.a(nVar);
        B.l(activity).m(nVar);
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(Activity activity, OnCompleteListener onCompleteListener) {
        p pVar = new p(AbstractC1428b.f16802a, onCompleteListener);
        this.f16793b.a(pVar);
        B.l(activity).m(pVar);
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(Activity activity, OnFailureListener onFailureListener) {
        r rVar = new r(AbstractC1428b.f16802a, onFailureListener);
        this.f16793b.a(rVar);
        B.l(activity).m(rVar);
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(Activity activity, OnSuccessListener onSuccessListener) {
        t tVar = new t(AbstractC1428b.f16802a, onSuccessListener);
        this.f16793b.a(tVar);
        B.l(activity).m(tVar);
        i();
        return this;
    }

    public final void b(Object obj) {
        synchronized (this.f16792a) {
            h();
            this.f16794c = true;
            this.f16796e = obj;
        }
        this.f16793b.b(this);
    }

    public final boolean c() {
        synchronized (this.f16792a) {
            try {
                if (this.f16794c) {
                    return false;
                }
                this.f16794c = true;
                this.f16795d = true;
                this.f16793b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWith(Continuation continuation) {
        return continueWith(AbstractC1428b.f16802a, continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWithTask(Continuation continuation) {
        return continueWithTask(AbstractC1428b.f16802a, continuation);
    }

    public final boolean d(Exception exc) {
        AbstractC2546k.m(exc, "Exception must not be null");
        synchronized (this.f16792a) {
            try {
                if (this.f16794c) {
                    return false;
                }
                this.f16794c = true;
                this.f16797f = exc;
                this.f16793b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e(Object obj) {
        synchronized (this.f16792a) {
            try {
                if (this.f16794c) {
                    return false;
                }
                this.f16794c = true;
                this.f16796e = obj;
                this.f16793b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception getException() {
        Exception exc;
        synchronized (this.f16792a) {
            exc = this.f16797f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object getResult() {
        Object obj;
        synchronized (this.f16792a) {
            try {
                f();
                g();
                Exception exc = this.f16797f;
                if (exc != null) {
                    throw new C2430d(exc);
                }
                obj = this.f16796e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isCanceled() {
        return this.f16795d;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isComplete() {
        boolean z5;
        synchronized (this.f16792a) {
            z5 = this.f16794c;
        }
        return z5;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isSuccessful() {
        boolean z5;
        synchronized (this.f16792a) {
            try {
                z5 = false;
                if (this.f16794c && !this.f16795d && this.f16797f == null) {
                    z5 = true;
                }
            } finally {
            }
        }
        return z5;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task onSuccessTask(SuccessContinuation successContinuation) {
        Executor executor = AbstractC1428b.f16802a;
        C c5 = new C();
        this.f16793b.a(new v(executor, successContinuation, c5));
        i();
        return c5;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWith(Executor executor, Continuation continuation) {
        C c5 = new C();
        this.f16793b.a(new j(executor, continuation, c5));
        i();
        return c5;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWithTask(Executor executor, Continuation continuation) {
        C c5 = new C();
        this.f16793b.a(new l(executor, continuation, c5));
        i();
        return c5;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(OnCanceledListener onCanceledListener) {
        addOnCanceledListener(AbstractC1428b.f16802a, onCanceledListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(OnCompleteListener onCompleteListener) {
        this.f16793b.a(new p(AbstractC1428b.f16802a, onCompleteListener));
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(OnFailureListener onFailureListener) {
        addOnFailureListener(AbstractC1428b.f16802a, onFailureListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(OnSuccessListener onSuccessListener) {
        addOnSuccessListener(AbstractC1428b.f16802a, onSuccessListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task onSuccessTask(Executor executor, SuccessContinuation successContinuation) {
        C c5 = new C();
        this.f16793b.a(new v(executor, successContinuation, c5));
        i();
        return c5;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(Executor executor, OnCanceledListener onCanceledListener) {
        this.f16793b.a(new n(executor, onCanceledListener));
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(Executor executor, OnFailureListener onFailureListener) {
        this.f16793b.a(new r(executor, onFailureListener));
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(Executor executor, OnSuccessListener onSuccessListener) {
        this.f16793b.a(new t(executor, onSuccessListener));
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(Executor executor, OnCompleteListener onCompleteListener) {
        this.f16793b.a(new p(executor, onCompleteListener));
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object getResult(Class cls) {
        Object obj;
        synchronized (this.f16792a) {
            try {
                f();
                g();
                if (!cls.isInstance(this.f16797f)) {
                    Exception exc = this.f16797f;
                    if (exc == null) {
                        obj = this.f16796e;
                    } else {
                        throw new C2430d(exc);
                    }
                } else {
                    throw ((Throwable) cls.cast(this.f16797f));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
