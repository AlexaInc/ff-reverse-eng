package M3;

import com.google.android.gms.internal.drive.AbstractC0829a0;
import com.google.android.gms.internal.drive.AbstractC0853i0;
import com.google.android.gms.internal.drive.L;
import com.google.android.gms.internal.drive.Y;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static final Map f1444a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f1445b = new HashMap();

    static {
        b(L.f13781a);
        b(L.f13770G);
        b(L.f13804x);
        b(L.f13768E);
        b(L.f13771H);
        b(L.f13794n);
        b(L.f13793m);
        b(L.f13795o);
        b(L.f13796p);
        b(L.f13797q);
        b(L.f13791k);
        b(L.f13799s);
        b(L.f13800t);
        b(L.f13801u);
        b(L.f13766C);
        b(L.f13782b);
        b(L.f13806z);
        b(L.f13784d);
        b(L.f13792l);
        b(L.f13785e);
        b(L.f13786f);
        b(L.f13787g);
        b(L.f13788h);
        b(L.f13803w);
        b(L.f13798r);
        b(L.f13805y);
        b(L.f13764A);
        b(L.f13765B);
        b(L.f13767D);
        b(L.f13772I);
        b(L.f13773J);
        b(L.f13790j);
        b(L.f13789i);
        b(L.f13769F);
        b(L.f13802v);
        b(L.f13783c);
        b(L.f13774K);
        b(L.f13775L);
        b(L.f13776M);
        b(L.f13777N);
        b(L.f13778O);
        b(L.f13779P);
        b(L.f13780Q);
        b(AbstractC0829a0.f13945a);
        b(AbstractC0829a0.f13947c);
        b(AbstractC0829a0.f13948d);
        b(AbstractC0829a0.f13949e);
        b(AbstractC0829a0.f13946b);
        b(AbstractC0829a0.f13950f);
        b(AbstractC0853i0.f13987a);
        b(AbstractC0853i0.f13988b);
        a(j.f1446e);
        a(Y.f13924e);
    }

    private static void a(e eVar) {
        if (f1445b.put(eVar.a(), eVar) == null) {
            return;
        }
        String a5 = eVar.a();
        StringBuilder sb = new StringBuilder(String.valueOf(a5).length() + 46);
        sb.append("A cleaner for key ");
        sb.append(a5);
        sb.append(" has already been registered");
        throw new IllegalStateException(sb.toString());
    }

    private static void b(L3.a aVar) {
        Map map = f1444a;
        if (map.containsKey(aVar.getName())) {
            String valueOf = String.valueOf(aVar.getName());
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Duplicate field name registered: ".concat(valueOf) : new String("Duplicate field name registered: "));
        }
        map.put(aVar.getName(), aVar);
    }

    public static L3.a c(String str) {
        return (L3.a) f1444a.get(str);
    }
}
