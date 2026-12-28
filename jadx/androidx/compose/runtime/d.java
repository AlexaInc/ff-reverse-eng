package androidx.compose.runtime;

import C.h;
import C.k;
import C.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d extends k {

    /* renamed from: b, reason: collision with root package name */
    private a f5434b;

    private static final class a extends l {

        /* renamed from: c, reason: collision with root package name */
        private long f5435c;

        public a(long j5) {
            this.f5435c = j5;
        }

        public final long e() {
            return this.f5435c;
        }
    }

    public d(long j5) {
        a aVar = new a(j5);
        if (C.d.f127d.b()) {
            a aVar2 = new a(j5);
            aVar2.d(1);
            aVar.c(aVar2);
        }
        this.f5434b = aVar;
    }

    @Override // C.j
    public l i() {
        return this.f5434b;
    }

    public long l() {
        return ((a) h.h(this.f5434b, this)).e();
    }

    public String toString() {
        return "MutableLongState(value=" + ((a) h.c(this.f5434b)).e() + ")@" + hashCode();
    }
}
