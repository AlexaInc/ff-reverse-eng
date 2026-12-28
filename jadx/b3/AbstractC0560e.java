package b3;

import android.content.Context;
import b3.v;
import d3.AbstractC1458d;
import d3.C1455a;
import d3.C1457c;
import d3.InterfaceC1456b;
import j3.C1622g;
import j3.C1623h;
import j3.C1624i;
import j3.C1625j;
import j3.InterfaceC1619d;
import j3.N;
import j3.X;
import l3.C1981c;
import l3.C1982d;

/* renamed from: b3.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC0560e {

    /* renamed from: b3.e$b */
    private static final class b implements v.a {

        /* renamed from: a, reason: collision with root package name */
        private Context f9026a;

        private b() {
        }

        @Override // b3.v.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.f9026a = (Context) AbstractC1458d.b(context);
            return this;
        }

        @Override // b3.v.a
        public v build() {
            AbstractC1458d.a(this.f9026a, Context.class);
            return new c(this.f9026a);
        }
    }

    /* renamed from: b3.e$c */
    private static final class c extends v {

        /* renamed from: a, reason: collision with root package name */
        private final c f9027a;

        /* renamed from: b, reason: collision with root package name */
        private r7.a f9028b;

        /* renamed from: c, reason: collision with root package name */
        private r7.a f9029c;

        /* renamed from: d, reason: collision with root package name */
        private r7.a f9030d;

        /* renamed from: e, reason: collision with root package name */
        private r7.a f9031e;

        /* renamed from: f, reason: collision with root package name */
        private r7.a f9032f;

        /* renamed from: g, reason: collision with root package name */
        private r7.a f9033g;

        /* renamed from: h, reason: collision with root package name */
        private r7.a f9034h;

        /* renamed from: i, reason: collision with root package name */
        private r7.a f9035i;

        /* renamed from: j, reason: collision with root package name */
        private r7.a f9036j;

        /* renamed from: k, reason: collision with root package name */
        private r7.a f9037k;

        /* renamed from: l, reason: collision with root package name */
        private r7.a f9038l;

        /* renamed from: v, reason: collision with root package name */
        private r7.a f9039v;

        /* renamed from: w, reason: collision with root package name */
        private r7.a f9040w;

        private void c(Context context) {
            this.f9028b = C1455a.a(k.a());
            InterfaceC1456b a5 = C1457c.a(context);
            this.f9029c = a5;
            c3.j a6 = c3.j.a(a5, C1981c.a(), C1982d.a());
            this.f9030d = a6;
            this.f9031e = C1455a.a(c3.l.a(this.f9029c, a6));
            this.f9032f = X.a(this.f9029c, C1622g.a(), C1624i.a());
            this.f9033g = C1455a.a(C1623h.a(this.f9029c));
            this.f9034h = C1455a.a(N.a(C1981c.a(), C1982d.a(), C1625j.a(), this.f9032f, this.f9033g));
            h3.g b5 = h3.g.b(C1981c.a());
            this.f9035i = b5;
            h3.i a7 = h3.i.a(this.f9029c, this.f9034h, b5, C1982d.a());
            this.f9036j = a7;
            r7.a aVar = this.f9028b;
            r7.a aVar2 = this.f9031e;
            r7.a aVar3 = this.f9034h;
            this.f9037k = h3.d.a(aVar, aVar2, a7, aVar3, aVar3);
            r7.a aVar4 = this.f9029c;
            r7.a aVar5 = this.f9031e;
            r7.a aVar6 = this.f9034h;
            this.f9038l = i3.s.a(aVar4, aVar5, aVar6, this.f9036j, this.f9028b, aVar6, C1981c.a(), C1982d.a(), this.f9034h);
            r7.a aVar7 = this.f9028b;
            r7.a aVar8 = this.f9034h;
            this.f9039v = i3.w.a(aVar7, aVar8, this.f9036j, aVar8);
            this.f9040w = C1455a.a(w.a(C1981c.a(), C1982d.a(), this.f9037k, this.f9038l, this.f9039v));
        }

        @Override // b3.v
        InterfaceC1619d a() {
            return (InterfaceC1619d) this.f9034h.get();
        }

        @Override // b3.v
        u b() {
            return (u) this.f9040w.get();
        }

        private c(Context context) {
            this.f9027a = this;
            c(context);
        }
    }

    public static v.a a() {
        return new b();
    }
}
