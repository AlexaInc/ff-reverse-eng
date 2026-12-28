package com.google.android.gms.tasks;

import v4.AbstractC2427a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TaskCompletionSource {

    /* renamed from: a, reason: collision with root package name */
    private final C f16800a = new C();

    public TaskCompletionSource() {
    }

    public Task a() {
        return this.f16800a;
    }

    public void b(Exception exc) {
        this.f16800a.a(exc);
    }

    public void c(Object obj) {
        this.f16800a.b(obj);
    }

    public boolean d(Exception exc) {
        return this.f16800a.d(exc);
    }

    public boolean e(Object obj) {
        return this.f16800a.e(obj);
    }

    public TaskCompletionSource(AbstractC2427a abstractC2427a) {
        abstractC2427a.b(new y(this));
    }
}
