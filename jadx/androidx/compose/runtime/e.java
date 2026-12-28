package androidx.compose.runtime;

import A.i;
import C.h;
import C.k;
import C.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e extends k {

    /* renamed from: b, reason: collision with root package name */
    private final i f5436b;

    /* renamed from: c, reason: collision with root package name */
    private a f5437c;

    private static final class a extends l {

        /* renamed from: c, reason: collision with root package name */
        private Object f5438c;

        public a(Object obj) {
            this.f5438c = obj;
        }

        public final Object e() {
            return this.f5438c;
        }
    }

    public e(Object obj, i iVar) {
        this.f5436b = iVar;
        a aVar = new a(obj);
        if (C.d.f127d.b()) {
            a aVar2 = new a(obj);
            aVar2.d(1);
            aVar.c(aVar2);
        }
        this.f5437c = aVar;
    }

    @Override // C.j
    public l i() {
        return this.f5437c;
    }

    public i l() {
        return this.f5436b;
    }

    public Object m() {
        return ((a) h.h(this.f5437c, this)).e();
    }

    public String toString() {
        return "MutableState(value=" + ((a) h.c(this.f5437c)).e() + ")@" + hashCode();
    }
}
