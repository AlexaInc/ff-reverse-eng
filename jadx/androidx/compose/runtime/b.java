package androidx.compose.runtime;

import C.h;
import C.k;
import C.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b extends k {

    /* renamed from: b, reason: collision with root package name */
    private a f5430b;

    private static final class a extends l {

        /* renamed from: c, reason: collision with root package name */
        private float f5431c;

        public a(float f5) {
            this.f5431c = f5;
        }

        public final float e() {
            return this.f5431c;
        }
    }

    public b(float f5) {
        a aVar = new a(f5);
        if (C.d.f127d.b()) {
            a aVar2 = new a(f5);
            aVar2.d(1);
            aVar.c(aVar2);
        }
        this.f5430b = aVar;
    }

    @Override // C.j
    public l i() {
        return this.f5430b;
    }

    public float l() {
        return ((a) h.h(this.f5430b, this)).e();
    }

    public String toString() {
        return "MutableFloatState(value=" + ((a) h.c(this.f5430b)).e() + ")@" + hashCode();
    }
}
