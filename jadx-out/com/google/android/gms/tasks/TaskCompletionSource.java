package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TaskCompletionSource {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.tasks.C f19883a = new com.google.android.gms.tasks.C();

    public TaskCompletionSource() {
    }

    public com.google.android.gms.tasks.Task a() {
        return this.f19883a;
    }

    public void b(java.lang.Exception exc) {
        this.f19883a.a(exc);
    }

    public void c(java.lang.Object obj) {
        this.f19883a.b(obj);
    }

    public boolean d(java.lang.Exception exc) {
        return this.f19883a.d(exc);
    }

    public boolean e(java.lang.Object obj) {
        return this.f19883a.e(obj);
    }

    public TaskCompletionSource(v4.AbstractC3339a abstractC3339a) {
        abstractC3339a.b(new com.google.android.gms.tasks.y(this));
    }
}
