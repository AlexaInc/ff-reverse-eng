package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.AbstractC0542k;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class v extends AbstractC0542k {

    /* renamed from: r1, reason: collision with root package name */
    int f8459r1;

    /* renamed from: p1, reason: collision with root package name */
    ArrayList f8457p1 = new ArrayList();

    /* renamed from: q1, reason: collision with root package name */
    private boolean f8458q1 = true;

    /* renamed from: s1, reason: collision with root package name */
    boolean f8460s1 = false;

    /* renamed from: t1, reason: collision with root package name */
    private int f8461t1 = 0;

    class a extends s {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC0542k f8462a;

        a(AbstractC0542k abstractC0542k) {
            this.f8462a = abstractC0542k;
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void d(AbstractC0542k abstractC0542k) {
            this.f8462a.f0();
            abstractC0542k.b0(this);
        }
    }

    static class b extends s {

        /* renamed from: a, reason: collision with root package name */
        v f8464a;

        b(v vVar) {
            this.f8464a = vVar;
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC0542k.f
        public void a(AbstractC0542k abstractC0542k) {
            v vVar = this.f8464a;
            if (vVar.f8460s1) {
                return;
            }
            vVar.m0();
            this.f8464a.f8460s1 = true;
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void d(AbstractC0542k abstractC0542k) {
            v vVar = this.f8464a;
            int i5 = vVar.f8459r1 - 1;
            vVar.f8459r1 = i5;
            if (i5 == 0) {
                vVar.f8460s1 = false;
                vVar.v();
            }
            abstractC0542k.b0(this);
        }
    }

    private void A0() {
        b bVar = new b(this);
        ArrayList arrayList = this.f8457p1;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            ((AbstractC0542k) obj).a(bVar);
        }
        this.f8459r1 = this.f8457p1.size();
    }

    private void r0(AbstractC0542k abstractC0542k) {
        this.f8457p1.add(abstractC0542k);
        abstractC0542k.f8405Y = this;
    }

    @Override // androidx.transition.AbstractC0542k
    public void Z(View view) {
        super.Z(view);
        int size = this.f8457p1.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((AbstractC0542k) this.f8457p1.get(i5)).Z(view);
        }
    }

    @Override // androidx.transition.AbstractC0542k
    protected void cancel() {
        super.cancel();
        int size = this.f8457p1.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((AbstractC0542k) this.f8457p1.get(i5)).cancel();
        }
    }

    @Override // androidx.transition.AbstractC0542k
    public void d0(View view) {
        super.d0(view);
        int size = this.f8457p1.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((AbstractC0542k) this.f8457p1.get(i5)).d0(view);
        }
    }

    @Override // androidx.transition.AbstractC0542k
    protected void f0() {
        if (this.f8457p1.isEmpty()) {
            m0();
            v();
            return;
        }
        A0();
        int i5 = 0;
        if (this.f8458q1) {
            ArrayList arrayList = this.f8457p1;
            int size = arrayList.size();
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                ((AbstractC0542k) obj).f0();
            }
            return;
        }
        for (int i6 = 1; i6 < this.f8457p1.size(); i6++) {
            ((AbstractC0542k) this.f8457p1.get(i6 - 1)).a(new a((AbstractC0542k) this.f8457p1.get(i6)));
        }
        AbstractC0542k abstractC0542k = (AbstractC0542k) this.f8457p1.get(0);
        if (abstractC0542k != null) {
            abstractC0542k.f0();
        }
    }

    @Override // androidx.transition.AbstractC0542k
    public void g(x xVar) {
        if (Q(xVar.f8467b)) {
            ArrayList arrayList = this.f8457p1;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                AbstractC0542k abstractC0542k = (AbstractC0542k) obj;
                if (abstractC0542k.Q(xVar.f8467b)) {
                    abstractC0542k.g(xVar);
                    xVar.f8468c.add(abstractC0542k);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC0542k
    public void h0(AbstractC0542k.e eVar) {
        super.h0(eVar);
        this.f8461t1 |= 8;
        int size = this.f8457p1.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((AbstractC0542k) this.f8457p1.get(i5)).h0(eVar);
        }
    }

    @Override // androidx.transition.AbstractC0542k
    void j(x xVar) {
        super.j(xVar);
        int size = this.f8457p1.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((AbstractC0542k) this.f8457p1.get(i5)).j(xVar);
        }
    }

    @Override // androidx.transition.AbstractC0542k
    public void j0(AbstractC0538g abstractC0538g) {
        super.j0(abstractC0538g);
        this.f8461t1 |= 4;
        if (this.f8457p1 != null) {
            for (int i5 = 0; i5 < this.f8457p1.size(); i5++) {
                ((AbstractC0542k) this.f8457p1.get(i5)).j0(abstractC0538g);
            }
        }
    }

    @Override // androidx.transition.AbstractC0542k
    public void k(x xVar) {
        if (Q(xVar.f8467b)) {
            ArrayList arrayList = this.f8457p1;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                AbstractC0542k abstractC0542k = (AbstractC0542k) obj;
                if (abstractC0542k.Q(xVar.f8467b)) {
                    abstractC0542k.k(xVar);
                    xVar.f8468c.add(abstractC0542k);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC0542k
    public void k0(u uVar) {
        super.k0(uVar);
        this.f8461t1 |= 2;
        int size = this.f8457p1.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((AbstractC0542k) this.f8457p1.get(i5)).k0(uVar);
        }
    }

    @Override // androidx.transition.AbstractC0542k
    String n0(String str) {
        String n02 = super.n0(str);
        for (int i5 = 0; i5 < this.f8457p1.size(); i5++) {
            StringBuilder sb = new StringBuilder();
            sb.append(n02);
            sb.append("\n");
            sb.append(((AbstractC0542k) this.f8457p1.get(i5)).n0(str + "  "));
            n02 = sb.toString();
        }
        return n02;
    }

    @Override // androidx.transition.AbstractC0542k
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public v a(AbstractC0542k.f fVar) {
        return (v) super.a(fVar);
    }

    @Override // androidx.transition.AbstractC0542k
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public v b(View view) {
        for (int i5 = 0; i5 < this.f8457p1.size(); i5++) {
            ((AbstractC0542k) this.f8457p1.get(i5)).b(view);
        }
        return (v) super.b(view);
    }

    public v q0(AbstractC0542k abstractC0542k) {
        r0(abstractC0542k);
        long j5 = this.f8413c;
        if (j5 >= 0) {
            abstractC0542k.g0(j5);
        }
        if ((this.f8461t1 & 1) != 0) {
            abstractC0542k.i0(y());
        }
        if ((this.f8461t1 & 2) != 0) {
            F();
            abstractC0542k.k0(null);
        }
        if ((this.f8461t1 & 4) != 0) {
            abstractC0542k.j0(D());
        }
        if ((this.f8461t1 & 8) != 0) {
            abstractC0542k.h0(x());
        }
        return this;
    }

    @Override // androidx.transition.AbstractC0542k
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public AbstractC0542k clone() {
        v vVar = (v) super.clone();
        vVar.f8457p1 = new ArrayList();
        int size = this.f8457p1.size();
        for (int i5 = 0; i5 < size; i5++) {
            vVar.r0(((AbstractC0542k) this.f8457p1.get(i5)).clone());
        }
        return vVar;
    }

    public AbstractC0542k s0(int i5) {
        if (i5 < 0 || i5 >= this.f8457p1.size()) {
            return null;
        }
        return (AbstractC0542k) this.f8457p1.get(i5);
    }

    public int t0() {
        return this.f8457p1.size();
    }

    @Override // androidx.transition.AbstractC0542k
    void u(ViewGroup viewGroup, y yVar, y yVar2, ArrayList arrayList, ArrayList arrayList2) {
        long I5 = I();
        int size = this.f8457p1.size();
        for (int i5 = 0; i5 < size; i5++) {
            AbstractC0542k abstractC0542k = (AbstractC0542k) this.f8457p1.get(i5);
            if (I5 > 0 && (this.f8458q1 || i5 == 0)) {
                long I6 = abstractC0542k.I();
                if (I6 > 0) {
                    abstractC0542k.l0(I6 + I5);
                } else {
                    abstractC0542k.l0(I5);
                }
            }
            abstractC0542k.u(viewGroup, yVar, yVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.AbstractC0542k
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public v b0(AbstractC0542k.f fVar) {
        return (v) super.b0(fVar);
    }

    @Override // androidx.transition.AbstractC0542k
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public v c0(View view) {
        for (int i5 = 0; i5 < this.f8457p1.size(); i5++) {
            ((AbstractC0542k) this.f8457p1.get(i5)).c0(view);
        }
        return (v) super.c0(view);
    }

    @Override // androidx.transition.AbstractC0542k
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public v g0(long j5) {
        ArrayList arrayList;
        super.g0(j5);
        if (this.f8413c >= 0 && (arrayList = this.f8457p1) != null) {
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((AbstractC0542k) this.f8457p1.get(i5)).g0(j5);
            }
        }
        return this;
    }

    @Override // androidx.transition.AbstractC0542k
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public v i0(TimeInterpolator timeInterpolator) {
        this.f8461t1 |= 1;
        ArrayList arrayList = this.f8457p1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((AbstractC0542k) this.f8457p1.get(i5)).i0(timeInterpolator);
            }
        }
        return (v) super.i0(timeInterpolator);
    }

    public v y0(int i5) {
        if (i5 == 0) {
            this.f8458q1 = true;
            return this;
        }
        if (i5 == 1) {
            this.f8458q1 = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i5);
    }

    @Override // androidx.transition.AbstractC0542k
    /* renamed from: z0, reason: merged with bridge method [inline-methods] */
    public v l0(long j5) {
        return (v) super.l0(j5);
    }
}
