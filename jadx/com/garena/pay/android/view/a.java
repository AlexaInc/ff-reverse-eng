package com.garena.pay.android.view;

import android.content.Context;
import android.view.View;
import com.garena.pay.android.data.GGPayment;
import com.garena.pay.android.view.c;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static b f12169a;

    /* renamed from: b, reason: collision with root package name */
    private static c f12170b;

    /* renamed from: com.garena.pay.android.view.a$a, reason: collision with other inner class name */
    class C0181a implements c.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f12171a;

        C0181a(List list) {
            this.f12171a = list;
        }

        @Override // com.garena.pay.android.view.c.b
        public void a() {
            a.f12169a.a();
        }

        @Override // com.garena.pay.android.view.c.b
        public void b(Object obj) {
            b bVar;
            Integer num = (Integer) obj;
            if (num.intValue() > this.f12171a.size() || (bVar = a.f12169a) == null) {
                return;
            }
            bVar.b((GGPayment.Denomination) this.f12171a.get(num.intValue()));
        }
    }

    public interface b {
        void a();

        void b(GGPayment.Denomination denomination);
    }

    public static void a(boolean z5) {
        c cVar = f12170b;
        if (cVar != null) {
            cVar.g(z5);
            f12170b = null;
        }
    }

    public static void b(Context context, List list, String str) {
        c cVar = new c(context.getApplicationContext());
        f12170b = cVar;
        cVar.k(String.format(com.garena.pay.android.helper.d.c(context, Q2.f.f2140f), str));
        Iterator it = list.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            GGPayment.Denomination denomination = (GGPayment.Denomination) it.next();
            d dVar = new d();
            dVar.f12188c = denomination.b();
            dVar.f12186a = denomination.d();
            dVar.f12190e = Integer.valueOf(i5);
            dVar.f12189d = denomination.e();
            dVar.f12185g = denomination.h();
            if (denomination.f() > 0) {
                dVar.f12191f = context.getString(Q2.f.f2143i, "" + denomination.f());
            }
            f12170b.b(dVar);
            i5++;
        }
        f12170b.i(new C0181a(list));
    }

    public static void c(b bVar) {
        f12169a = bVar;
    }

    public static void d(View view) {
        c cVar = f12170b;
        if (cVar == null) {
            return;
        }
        cVar.j(8);
        f12170b.e();
        f12170b.l(view);
    }
}
