package androidx.compose.runtime;

import C.h;
import C.k;
import C.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c extends k {

    /* renamed from: b, reason: collision with root package name */
    private a f5432b;

    private static final class a extends l {

        /* renamed from: c, reason: collision with root package name */
        private int f5433c;

        public a(int i5) {
            this.f5433c = i5;
        }

        public final int e() {
            return this.f5433c;
        }
    }

    public c(int i5) {
        a aVar = new a(i5);
        if (C.d.f127d.b()) {
            a aVar2 = new a(i5);
            aVar2.d(1);
            aVar.c(aVar2);
        }
        this.f5432b = aVar;
    }

    @Override // C.j
    public l i() {
        return this.f5432b;
    }

    public int l() {
        return ((a) h.h(this.f5432b, this)).e();
    }

    public String toString() {
        return "MutableIntState(value=" + ((a) h.c(this.f5432b)).e() + ")@" + hashCode();
    }
}
