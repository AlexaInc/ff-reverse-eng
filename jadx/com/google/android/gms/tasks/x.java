package com.google.android.gms.tasks;

import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class x {

    /* renamed from: a, reason: collision with root package name */
    private final Object f16849a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private Queue f16850b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f16851c;

    x() {
    }

    public final void a(w wVar) {
        synchronized (this.f16849a) {
            try {
                if (this.f16850b == null) {
                    this.f16850b = new ArrayDeque();
                }
                this.f16850b.add(wVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Task task) {
        w wVar;
        synchronized (this.f16849a) {
            if (this.f16850b != null && !this.f16851c) {
                this.f16851c = true;
                while (true) {
                    synchronized (this.f16849a) {
                        try {
                            wVar = (w) this.f16850b.poll();
                            if (wVar == null) {
                                this.f16851c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    wVar.b(task);
                }
            }
        }
    }
}
