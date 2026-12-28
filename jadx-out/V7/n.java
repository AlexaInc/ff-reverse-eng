package V7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class n {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f5167b = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(V7.n.class, java.lang.Object.class, "lastScheduledTask$volatile");

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f5168c = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(V7.n.class, "producerIndex$volatile");

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f5169d = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(V7.n.class, "consumerIndex$volatile");

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f5170e = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(V7.n.class, "blockingTasksInBuffer$volatile");

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReferenceArray f5171a = new java.util.concurrent.atomic.AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ java.lang.Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    private final V7.h b(V7.h hVar) {
        if (e() == 127) {
            return hVar;
        }
        if (hVar.f5155b.b() == 1) {
            f5170e.incrementAndGet(this);
        }
        int i9 = f5168c.get(this) & 127;
        while (this.f5171a.get(i9) != null) {
            java.lang.Thread.yield();
        }
        this.f5171a.lazySet(i9, hVar);
        f5168c.incrementAndGet(this);
        return null;
    }

    private final void c(V7.h hVar) {
        if (hVar == null || hVar.f5155b.b() != 1) {
            return;
        }
        f5170e.decrementAndGet(this);
    }

    private final int e() {
        return f5168c.get(this) - f5169d.get(this);
    }

    private final V7.h m() {
        V7.h hVar;
        while (true) {
            int i9 = f5169d.get(this);
            if (i9 - f5168c.get(this) == 0) {
                return null;
            }
            int i10 = i9 & 127;
            if (f5169d.compareAndSet(this, i9, i9 + 1) && (hVar = (V7.h) this.f5171a.getAndSet(i10, null)) != null) {
                c(hVar);
                return hVar;
            }
        }
    }

    private final boolean n(V7.d dVar) {
        V7.h m9 = m();
        if (m9 == null) {
            return false;
        }
        dVar.a(m9);
        return true;
    }

    private final V7.h o(boolean z9) {
        V7.h hVar;
        do {
            hVar = (V7.h) f5167b.get(this);
            if (hVar != null) {
                if ((hVar.f5155b.b() == 1) == z9) {
                }
            }
            int i9 = f5169d.get(this);
            int i10 = f5168c.get(this);
            while (i9 != i10) {
                if (z9 && f5170e.get(this) == 0) {
                    return null;
                }
                i10--;
                V7.h q9 = q(i10, z9);
                if (q9 != null) {
                    return q9;
                }
            }
            return null;
        } while (!androidx.concurrent.futures.b.a(f5167b, this, hVar, null));
        return hVar;
    }

    private final V7.h p(int i9) {
        int i10 = f5169d.get(this);
        int i11 = f5168c.get(this);
        boolean z9 = i9 == 1;
        while (i10 != i11) {
            if (z9 && f5170e.get(this) == 0) {
                return null;
            }
            int i12 = i10 + 1;
            V7.h q9 = q(i10, z9);
            if (q9 != null) {
                return q9;
            }
            i10 = i12;
        }
        return null;
    }

    private final V7.h q(int i9, boolean z9) {
        int i10 = i9 & 127;
        V7.h hVar = (V7.h) this.f5171a.get(i10);
        if (hVar != null) {
            if ((hVar.f5155b.b() == 1) == z9 && Q7.i.a(this.f5171a, i10, hVar, null)) {
                if (z9) {
                    f5170e.decrementAndGet(this);
                }
                return hVar;
            }
        }
        return null;
    }

    private final long s(int i9, G7.C c9) {
        V7.h hVar;
        do {
            hVar = (V7.h) f5167b.get(this);
            if (hVar == null) {
                return -2L;
            }
            if (((hVar.f5155b.b() != 1 ? 2 : 1) & i9) == 0) {
                return -2L;
            }
            long a9 = V7.l.f5163f.a() - hVar.f5154a;
            long j9 = V7.l.f5159b;
            if (a9 < j9) {
                return j9 - a9;
            }
        } while (!androidx.concurrent.futures.b.a(f5167b, this, hVar, null));
        c9.f1230a = hVar;
        return -1L;
    }

    public final V7.h a(V7.h hVar, boolean z9) {
        if (z9) {
            return b(hVar);
        }
        V7.h hVar2 = (V7.h) f5167b.getAndSet(this, hVar);
        if (hVar2 == null) {
            return null;
        }
        return b(hVar2);
    }

    public final int i() {
        return f5167b.get(this) != null ? e() + 1 : e();
    }

    public final void j(V7.d dVar) {
        V7.h hVar = (V7.h) f5167b.getAndSet(this, null);
        if (hVar != null) {
            dVar.a(hVar);
        }
        while (n(dVar)) {
        }
    }

    public final V7.h k() {
        V7.h hVar = (V7.h) f5167b.getAndSet(this, null);
        return hVar == null ? m() : hVar;
    }

    public final V7.h l() {
        return o(true);
    }

    public final long r(int i9, G7.C c9) {
        V7.h m9 = i9 == 3 ? m() : p(i9);
        if (m9 == null) {
            return s(i9, c9);
        }
        c9.f1230a = m9;
        return -1L;
    }
}
