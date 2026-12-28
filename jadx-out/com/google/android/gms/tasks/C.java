package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class C extends com.google.android.gms.tasks.Task {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f19875a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.tasks.x f19876b = new com.google.android.gms.tasks.x();

    /* renamed from: c, reason: collision with root package name */
    private boolean f19877c;

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f19878d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.Object f19879e;

    /* renamed from: f, reason: collision with root package name */
    private java.lang.Exception f19880f;

    C() {
    }

    private final void f() {
        z3.AbstractC3519k.q(this.f19877c, "Task is not yet complete");
    }

    private final void g() {
        if (this.f19878d) {
            throw new java.util.concurrent.CancellationException("Task is already canceled.");
        }
    }

    private final void h() {
        if (this.f19877c) {
            throw v4.C3340b.a(this);
        }
    }

    private final void i() {
        synchronized (this.f19875a) {
            try {
                if (this.f19877c) {
                    this.f19876b.b(this);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final void a(java.lang.Exception exc) {
        z3.AbstractC3519k.m(exc, "Exception must not be null");
        synchronized (this.f19875a) {
            h();
            this.f19877c = true;
            this.f19880f = exc;
        }
        this.f19876b.b(this);
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task addOnCanceledListener(android.app.Activity activity, com.google.android.gms.tasks.OnCanceledListener onCanceledListener) {
        com.google.android.gms.tasks.n nVar = new com.google.android.gms.tasks.n(com.google.android.gms.tasks.AbstractC1788b.f19885a, onCanceledListener);
        this.f19876b.a(nVar);
        com.google.android.gms.tasks.B.l(activity).m(nVar);
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task addOnCompleteListener(android.app.Activity activity, com.google.android.gms.tasks.OnCompleteListener onCompleteListener) {
        com.google.android.gms.tasks.p pVar = new com.google.android.gms.tasks.p(com.google.android.gms.tasks.AbstractC1788b.f19885a, onCompleteListener);
        this.f19876b.a(pVar);
        com.google.android.gms.tasks.B.l(activity).m(pVar);
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task addOnFailureListener(android.app.Activity activity, com.google.android.gms.tasks.OnFailureListener onFailureListener) {
        com.google.android.gms.tasks.r rVar = new com.google.android.gms.tasks.r(com.google.android.gms.tasks.AbstractC1788b.f19885a, onFailureListener);
        this.f19876b.a(rVar);
        com.google.android.gms.tasks.B.l(activity).m(rVar);
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task addOnSuccessListener(android.app.Activity activity, com.google.android.gms.tasks.OnSuccessListener onSuccessListener) {
        com.google.android.gms.tasks.t tVar = new com.google.android.gms.tasks.t(com.google.android.gms.tasks.AbstractC1788b.f19885a, onSuccessListener);
        this.f19876b.a(tVar);
        com.google.android.gms.tasks.B.l(activity).m(tVar);
        i();
        return this;
    }

    public final void b(java.lang.Object obj) {
        synchronized (this.f19875a) {
            h();
            this.f19877c = true;
            this.f19879e = obj;
        }
        this.f19876b.b(this);
    }

    public final boolean c() {
        synchronized (this.f19875a) {
            try {
                if (this.f19877c) {
                    return false;
                }
                this.f19877c = true;
                this.f19878d = true;
                this.f19876b.b(this);
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task continueWith(com.google.android.gms.tasks.Continuation continuation) {
        return continueWith(com.google.android.gms.tasks.AbstractC1788b.f19885a, continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task continueWithTask(com.google.android.gms.tasks.Continuation continuation) {
        return continueWithTask(com.google.android.gms.tasks.AbstractC1788b.f19885a, continuation);
    }

    public final boolean d(java.lang.Exception exc) {
        z3.AbstractC3519k.m(exc, "Exception must not be null");
        synchronized (this.f19875a) {
            try {
                if (this.f19877c) {
                    return false;
                }
                this.f19877c = true;
                this.f19880f = exc;
                this.f19876b.b(this);
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e(java.lang.Object obj) {
        synchronized (this.f19875a) {
            try {
                if (this.f19877c) {
                    return false;
                }
                this.f19877c = true;
                this.f19879e = obj;
                this.f19876b.b(this);
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final java.lang.Exception getException() {
        java.lang.Exception exc;
        synchronized (this.f19875a) {
            exc = this.f19880f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public final java.lang.Object getResult() {
        java.lang.Object obj;
        synchronized (this.f19875a) {
            try {
                f();
                g();
                java.lang.Exception exc = this.f19880f;
                if (exc != null) {
                    throw new v4.C3342d(exc);
                }
                obj = this.f19879e;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isCanceled() {
        return this.f19878d;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isComplete() {
        boolean z9;
        synchronized (this.f19875a) {
            z9 = this.f19877c;
        }
        return z9;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isSuccessful() {
        boolean z9;
        synchronized (this.f19875a) {
            try {
                z9 = false;
                if (this.f19877c && !this.f19878d && this.f19880f == null) {
                    z9 = true;
                }
            } finally {
            }
        }
        return z9;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task onSuccessTask(com.google.android.gms.tasks.SuccessContinuation successContinuation) {
        java.util.concurrent.Executor executor = com.google.android.gms.tasks.AbstractC1788b.f19885a;
        com.google.android.gms.tasks.C c9 = new com.google.android.gms.tasks.C();
        this.f19876b.a(new com.google.android.gms.tasks.v(executor, successContinuation, c9));
        i();
        return c9;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task continueWith(java.util.concurrent.Executor executor, com.google.android.gms.tasks.Continuation continuation) {
        com.google.android.gms.tasks.C c9 = new com.google.android.gms.tasks.C();
        this.f19876b.a(new com.google.android.gms.tasks.j(executor, continuation, c9));
        i();
        return c9;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task continueWithTask(java.util.concurrent.Executor executor, com.google.android.gms.tasks.Continuation continuation) {
        com.google.android.gms.tasks.C c9 = new com.google.android.gms.tasks.C();
        this.f19876b.a(new com.google.android.gms.tasks.l(executor, continuation, c9));
        i();
        return c9;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task addOnCanceledListener(com.google.android.gms.tasks.OnCanceledListener onCanceledListener) {
        addOnCanceledListener(com.google.android.gms.tasks.AbstractC1788b.f19885a, onCanceledListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task addOnCompleteListener(com.google.android.gms.tasks.OnCompleteListener onCompleteListener) {
        this.f19876b.a(new com.google.android.gms.tasks.p(com.google.android.gms.tasks.AbstractC1788b.f19885a, onCompleteListener));
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task addOnFailureListener(com.google.android.gms.tasks.OnFailureListener onFailureListener) {
        addOnFailureListener(com.google.android.gms.tasks.AbstractC1788b.f19885a, onFailureListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task addOnSuccessListener(com.google.android.gms.tasks.OnSuccessListener onSuccessListener) {
        addOnSuccessListener(com.google.android.gms.tasks.AbstractC1788b.f19885a, onSuccessListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task onSuccessTask(java.util.concurrent.Executor executor, com.google.android.gms.tasks.SuccessContinuation successContinuation) {
        com.google.android.gms.tasks.C c9 = new com.google.android.gms.tasks.C();
        this.f19876b.a(new com.google.android.gms.tasks.v(executor, successContinuation, c9));
        i();
        return c9;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task addOnCanceledListener(java.util.concurrent.Executor executor, com.google.android.gms.tasks.OnCanceledListener onCanceledListener) {
        this.f19876b.a(new com.google.android.gms.tasks.n(executor, onCanceledListener));
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task addOnFailureListener(java.util.concurrent.Executor executor, com.google.android.gms.tasks.OnFailureListener onFailureListener) {
        this.f19876b.a(new com.google.android.gms.tasks.r(executor, onFailureListener));
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task addOnSuccessListener(java.util.concurrent.Executor executor, com.google.android.gms.tasks.OnSuccessListener onSuccessListener) {
        this.f19876b.a(new com.google.android.gms.tasks.t(executor, onSuccessListener));
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final com.google.android.gms.tasks.Task addOnCompleteListener(java.util.concurrent.Executor executor, com.google.android.gms.tasks.OnCompleteListener onCompleteListener) {
        this.f19876b.a(new com.google.android.gms.tasks.p(executor, onCompleteListener));
        i();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final java.lang.Object getResult(java.lang.Class cls) {
        java.lang.Object obj;
        synchronized (this.f19875a) {
            try {
                f();
                g();
                if (!cls.isInstance(this.f19880f)) {
                    java.lang.Exception exc = this.f19880f;
                    if (exc == null) {
                        obj = this.f19879e;
                    } else {
                        throw new v4.C3342d(exc);
                    }
                } else {
                    throw ((java.lang.Throwable) cls.cast(this.f19880f));
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
