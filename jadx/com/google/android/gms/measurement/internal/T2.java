package com.google.android.gms.measurement.internal;

import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class T2 extends Thread {

    /* renamed from: a, reason: collision with root package name */
    private final Object f15939a;

    /* renamed from: b, reason: collision with root package name */
    private final BlockingQueue f15940b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f15941c = false;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ U2 f15942d;

    public T2(U2 u22, String str, BlockingQueue blockingQueue) {
        this.f15942d = u22;
        AbstractC2546k.l(str);
        AbstractC2546k.l(blockingQueue);
        this.f15939a = new Object();
        this.f15940b = blockingQueue;
        setName(str);
    }

    private final void b() {
        Object obj;
        Semaphore semaphore;
        Object obj2;
        T2 t22;
        T2 t23;
        U2 u22 = this.f15942d;
        obj = u22.f15962i;
        synchronized (obj) {
            try {
                if (!this.f15941c) {
                    semaphore = u22.f15963j;
                    semaphore.release();
                    obj2 = u22.f15962i;
                    obj2.notifyAll();
                    t22 = u22.f15956c;
                    if (this == t22) {
                        u22.f15956c = null;
                    } else {
                        t23 = u22.f15957d;
                        if (this == t23) {
                            u22.f15957d = null;
                        } else {
                            u22.f16617a.b().r().a("Current scheduler thread is neither worker nor network");
                        }
                    }
                    this.f15941c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c(InterruptedException interruptedException) {
        this.f15942d.f16617a.b().w().b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    public final void a() {
        Object obj = this.f15939a;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Semaphore semaphore;
        Object obj;
        boolean z5 = false;
        while (!z5) {
            try {
                semaphore = this.f15942d.f15963j;
                semaphore.acquire();
                z5 = true;
            } catch (InterruptedException e5) {
                c(e5);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.f15940b;
                S2 s22 = (S2) blockingQueue.poll();
                if (s22 != null) {
                    Process.setThreadPriority(true != s22.f15928b ? 10 : threadPriority);
                    s22.run();
                } else {
                    Object obj2 = this.f15939a;
                    synchronized (obj2) {
                        if (blockingQueue.peek() == null) {
                            U2.C(this.f15942d);
                            try {
                                obj2.wait(30000L);
                            } catch (InterruptedException e6) {
                                c(e6);
                            }
                        }
                    }
                    obj = this.f15942d.f15962i;
                    synchronized (obj) {
                        if (this.f15940b.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
