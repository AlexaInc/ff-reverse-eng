package Q0;

import P0.AbstractC0299u;
import P0.EnumC0288i;
import Z0.AbstractC0422e;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class G extends P0.K {

    /* renamed from: j, reason: collision with root package name */
    private static final String f1968j = AbstractC0299u.i("WorkContinuationImpl");

    /* renamed from: a, reason: collision with root package name */
    private final S f1969a;

    /* renamed from: b, reason: collision with root package name */
    private final String f1970b;

    /* renamed from: c, reason: collision with root package name */
    private final EnumC0288i f1971c;

    /* renamed from: d, reason: collision with root package name */
    private final List f1972d;

    /* renamed from: e, reason: collision with root package name */
    private final List f1973e;

    /* renamed from: f, reason: collision with root package name */
    private final List f1974f;

    /* renamed from: g, reason: collision with root package name */
    private final List f1975g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1976h;

    /* renamed from: i, reason: collision with root package name */
    private P0.y f1977i;

    public G(S s5, List list) {
        this(s5, null, EnumC0288i.KEEP, list, null);
    }

    public static /* synthetic */ Unit a(G g5) {
        g5.getClass();
        AbstractC0422e.b(g5);
        return Unit.a;
    }

    private static boolean j(G g5, Set set) {
        set.addAll(g5.d());
        Set m5 = m(g5);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (m5.contains((String) it.next())) {
                return true;
            }
        }
        List f5 = g5.f();
        if (f5 != null && !f5.isEmpty()) {
            Iterator it2 = f5.iterator();
            while (it2.hasNext()) {
                if (j((G) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(g5.d());
        return false;
    }

    public static Set m(G g5) {
        HashSet hashSet = new HashSet();
        List f5 = g5.f();
        if (f5 != null && !f5.isEmpty()) {
            Iterator it = f5.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((G) it.next()).d());
            }
        }
        return hashSet;
    }

    public P0.y b() {
        if (this.f1976h) {
            AbstractC0299u.e().k(f1968j, "Already enqueued work ids (" + TextUtils.join(", ", this.f1973e) + ")");
        } else {
            this.f1977i = P0.C.c(this.f1969a.j().n(), "EnqueueRunnable_" + c().name(), this.f1969a.r().c(), new Function0() { // from class: Q0.F
                public final Object invoke() {
                    return G.a(G.this);
                }
            });
        }
        return this.f1977i;
    }

    public EnumC0288i c() {
        return this.f1971c;
    }

    public List d() {
        return this.f1973e;
    }

    public String e() {
        return this.f1970b;
    }

    public List f() {
        return this.f1975g;
    }

    public List g() {
        return this.f1972d;
    }

    public S h() {
        return this.f1969a;
    }

    public boolean i() {
        return j(this, new HashSet());
    }

    public boolean k() {
        return this.f1976h;
    }

    public void l() {
        this.f1976h = true;
    }

    public G(S s5, String str, EnumC0288i enumC0288i, List list) {
        this(s5, str, enumC0288i, list, null);
    }

    public G(S s5, String str, EnumC0288i enumC0288i, List list, List list2) {
        this.f1969a = s5;
        this.f1970b = str;
        this.f1971c = enumC0288i;
        this.f1972d = list;
        this.f1975g = list2;
        this.f1973e = new ArrayList(list.size());
        this.f1974f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f1974f.addAll(((G) it.next()).f1974f);
            }
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            if (enumC0288i == EnumC0288i.REPLACE && ((P0.N) list.get(i5)).d().g() != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String b5 = ((P0.N) list.get(i5)).b();
            this.f1973e.add(b5);
            this.f1974f.add(b5);
        }
    }
}
