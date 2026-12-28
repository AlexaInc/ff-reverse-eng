package com.google.android.gms.common.internal;

import android.util.Log;
import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private Object f12916a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f12917b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0816b f12918c;

    public s(AbstractC0816b abstractC0816b, Object obj) {
        Objects.requireNonNull(abstractC0816b);
        this.f12918c = abstractC0816b;
        this.f12916a = obj;
        this.f12917b = false;
    }

    protected abstract void a(Object obj);

    public final void b() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f12916a;
                if (this.f12917b) {
                    String obj2 = toString();
                    StringBuilder sb = new StringBuilder(obj2.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(obj2);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            a(obj);
        }
        synchronized (this) {
            this.f12917b = true;
        }
        c();
    }

    public final void c() {
        d();
        AbstractC0816b abstractC0816b = this.f12918c;
        synchronized (abstractC0816b.d0()) {
            abstractC0816b.d0().remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.f12916a = null;
        }
    }
}
