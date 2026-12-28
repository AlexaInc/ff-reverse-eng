package com.garena.pay.android.view;

import android.app.Activity;
import android.view.View;
import com.garena.pay.android.q;
import com.garena.pay.android.view.c;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public static b f12197a;

    /* renamed from: b, reason: collision with root package name */
    private static c f12198b;

    class a implements c.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f12199a;

        a(HashMap hashMap) {
            this.f12199a = hashMap;
        }

        @Override // com.garena.pay.android.view.c.b
        public void a() {
            h.f12197a.a();
        }

        @Override // com.garena.pay.android.view.c.b
        public void b(Object obj) {
            b bVar;
            String str = (String) obj;
            if (str == null || (bVar = h.f12197a) == null) {
                return;
            }
            bVar.b((q) this.f12199a.get(str));
        }
    }

    public interface b {
        void a();

        void b(q qVar);
    }

    public static void a(boolean z5) {
        c cVar = f12198b;
        if (cVar != null) {
            cVar.g(z5);
        }
    }

    public static void b(Activity activity, HashMap hashMap) {
        c cVar = f12198b;
        if (cVar != null) {
            cVar.g(false);
        }
        c cVar2 = new c(activity);
        f12198b = cVar2;
        cVar2.k(com.garena.pay.android.helper.d.c(activity, Q2.f.f2144j));
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            q qVar = (q) entry.getValue();
            String j5 = qVar.j();
            int c5 = qVar.l().c();
            String c6 = (c5 & 1) == 1 ? com.garena.pay.android.helper.d.c(activity, Q2.f.f2138d) : (c5 & 2) == 2 ? com.garena.pay.android.helper.d.c(activity, Q2.f.f2137c) : (c5 & 4) == 4 ? com.garena.pay.android.helper.d.c(activity, Q2.f.f2139e) : "";
            String i5 = qVar.i(activity);
            if (com.garena.pay.android.helper.d.e(j5)) {
                f12198b.c(i5, qVar.k(), com.garena.pay.android.helper.d.c(activity, Q2.f.f2142h), c6, str);
            } else {
                f12198b.d(i5, qVar.j(), com.garena.pay.android.helper.d.c(activity, Q2.f.f2142h), c6, str);
            }
        }
        f12198b.i(new a(hashMap));
    }

    public static void c(b bVar) {
        f12197a = bVar;
    }

    public static void d(View view) {
        f12198b.j(8);
        f12198b.e();
        f12198b.l(view);
    }
}
