package C0;

import G0.h;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt;
import kotlin.collections.F;
import kotlin.collections.L;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class r {

    /* renamed from: o, reason: collision with root package name */
    public static final c f240o = new c(null);

    /* renamed from: a, reason: collision with root package name */
    protected volatile G0.g f241a;

    /* renamed from: b, reason: collision with root package name */
    private Executor f242b;

    /* renamed from: c, reason: collision with root package name */
    private Executor f243c;

    /* renamed from: d, reason: collision with root package name */
    private G0.h f244d;

    /* renamed from: f, reason: collision with root package name */
    private boolean f246f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f247g;

    /* renamed from: h, reason: collision with root package name */
    protected List f248h;

    /* renamed from: k, reason: collision with root package name */
    private C0.c f251k;

    /* renamed from: m, reason: collision with root package name */
    private final Map f253m;

    /* renamed from: n, reason: collision with root package name */
    private final Map f254n;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.room.d f245e = g();

    /* renamed from: i, reason: collision with root package name */
    private Map f249i = new LinkedHashMap();

    /* renamed from: j, reason: collision with root package name */
    private final ReentrantReadWriteLock f250j = new ReentrantReadWriteLock();

    /* renamed from: l, reason: collision with root package name */
    private final ThreadLocal f252l = new ThreadLocal();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Context f255a;

        /* renamed from: b, reason: collision with root package name */
        private final Class f256b;

        /* renamed from: c, reason: collision with root package name */
        private final String f257c;

        /* renamed from: d, reason: collision with root package name */
        private final List f258d;

        /* renamed from: e, reason: collision with root package name */
        private final List f259e;

        /* renamed from: f, reason: collision with root package name */
        private List f260f;

        /* renamed from: g, reason: collision with root package name */
        private Executor f261g;

        /* renamed from: h, reason: collision with root package name */
        private Executor f262h;

        /* renamed from: i, reason: collision with root package name */
        private h.c f263i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f264j;

        /* renamed from: k, reason: collision with root package name */
        private d f265k;

        /* renamed from: l, reason: collision with root package name */
        private Intent f266l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f267m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f268n;

        /* renamed from: o, reason: collision with root package name */
        private long f269o;

        /* renamed from: p, reason: collision with root package name */
        private TimeUnit f270p;

        /* renamed from: q, reason: collision with root package name */
        private final e f271q;

        /* renamed from: r, reason: collision with root package name */
        private Set f272r;

        /* renamed from: s, reason: collision with root package name */
        private Set f273s;

        /* renamed from: t, reason: collision with root package name */
        private String f274t;

        /* renamed from: u, reason: collision with root package name */
        private File f275u;

        /* renamed from: v, reason: collision with root package name */
        private Callable f276v;

        public a(Context context, Class cls, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cls, "klass");
            this.f255a = context;
            this.f256b = cls;
            this.f257c = str;
            this.f258d = new ArrayList();
            this.f259e = new ArrayList();
            this.f260f = new ArrayList();
            this.f265k = d.AUTOMATIC;
            this.f267m = true;
            this.f269o = -1L;
            this.f271q = new e();
            this.f272r = new LinkedHashSet();
        }

        public a a(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "callback");
            this.f258d.add(bVar);
            return this;
        }

        public a b(D0.b... bVarArr) {
            Intrinsics.checkNotNullParameter(bVarArr, "migrations");
            if (this.f273s == null) {
                this.f273s = new HashSet();
            }
            for (D0.b bVar : bVarArr) {
                Set set = this.f273s;
                Intrinsics.c(set);
                set.add(Integer.valueOf(bVar.f334a));
                Set set2 = this.f273s;
                Intrinsics.c(set2);
                set2.add(Integer.valueOf(bVar.f335b));
            }
            this.f271q.b((D0.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
            return this;
        }

        public a c() {
            this.f264j = true;
            return this;
        }

        public r d() {
            Executor executor = this.f261g;
            if (executor == null && this.f262h == null) {
                Executor f5 = t.c.f();
                this.f262h = f5;
                this.f261g = f5;
            } else if (executor != null && this.f262h == null) {
                this.f262h = executor;
            } else if (executor == null) {
                this.f261g = this.f262h;
            }
            Set set = this.f273s;
            if (set != null) {
                Intrinsics.c(set);
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    int intValue = ((Number) it.next()).intValue();
                    if (this.f272r.contains(Integer.valueOf(intValue))) {
                        throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + intValue).toString());
                    }
                }
            }
            h.c cVar = this.f263i;
            if (cVar == null) {
                cVar = new H0.f();
            }
            if (cVar != null) {
                if (this.f269o > 0) {
                    if (this.f257c == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j5 = this.f269o;
                    TimeUnit timeUnit = this.f270p;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    Executor executor2 = this.f261g;
                    if (executor2 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    cVar = new C0.e(cVar, new C0.c(j5, timeUnit, executor2));
                }
                String str = this.f274t;
                if (str != null || this.f275u != null || this.f276v != null) {
                    if (this.f257c == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    int i5 = str == null ? 0 : 1;
                    File file = this.f275u;
                    int i6 = file == null ? 0 : 1;
                    Callable callable = this.f276v;
                    if (i5 + i6 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    cVar = new w(str, file, callable, cVar);
                }
            } else {
                cVar = null;
            }
            h.c cVar2 = cVar;
            if (cVar2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Context context = this.f255a;
            String str2 = this.f257c;
            e eVar = this.f271q;
            List list = this.f258d;
            boolean z5 = this.f264j;
            d c5 = this.f265k.c(context);
            Executor executor3 = this.f261g;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor4 = this.f262h;
            if (executor4 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C0.g gVar = new C0.g(context, str2, cVar2, eVar, list, z5, c5, executor3, executor4, this.f266l, this.f267m, this.f268n, this.f272r, this.f274t, this.f275u, this.f276v, null, this.f259e, this.f260f);
            r rVar = (r) q.b(this.f256b, "_Impl");
            rVar.t(gVar);
            return rVar;
        }

        public a e() {
            this.f267m = false;
            this.f268n = true;
            return this;
        }

        public a f(h.c cVar) {
            this.f263i = cVar;
            return this;
        }

        public a g(Executor executor) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            this.f261g = executor;
            return this;
        }
    }

    public static abstract class b {
        public void a(G0.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "db");
        }

        public void b(G0.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "db");
        }

        public void c(G0.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "db");
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public enum d {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private final boolean b(ActivityManager activityManager) {
            return G0.c.b(activityManager);
        }

        public final d c(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || b(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        private final Map f281a = new LinkedHashMap();

        private final void a(D0.b bVar) {
            int i5 = bVar.f334a;
            int i6 = bVar.f335b;
            Map map = this.f281a;
            Integer valueOf = Integer.valueOf(i5);
            Object obj = map.get(valueOf);
            if (obj == null) {
                obj = new TreeMap();
                map.put(valueOf, obj);
            }
            TreeMap treeMap = (TreeMap) obj;
            if (treeMap.containsKey(Integer.valueOf(i6))) {
                Log.w("ROOM", "Overriding migration " + treeMap.get(Integer.valueOf(i6)) + " with " + bVar);
            }
            treeMap.put(Integer.valueOf(i6), bVar);
        }

        private final List e(List list, boolean z5, int i5, int i6) {
            boolean z6;
            do {
                if (z5) {
                    if (i5 >= i6) {
                        return list;
                    }
                } else if (i5 <= i6) {
                    return list;
                }
                TreeMap treeMap = (TreeMap) this.f281a.get(Integer.valueOf(i5));
                if (treeMap == null) {
                    return null;
                }
                for (Integer num : z5 ? treeMap.descendingKeySet() : treeMap.keySet()) {
                    if (z5) {
                        int i7 = i5 + 1;
                        Intrinsics.checkNotNullExpressionValue(num, "targetVersion");
                        int intValue = num.intValue();
                        if (i7 <= intValue && intValue <= i6) {
                            Object obj = treeMap.get(num);
                            Intrinsics.c(obj);
                            list.add(obj);
                            i5 = num.intValue();
                            z6 = true;
                            break;
                        }
                    } else {
                        Intrinsics.checkNotNullExpressionValue(num, "targetVersion");
                        int intValue2 = num.intValue();
                        if (i6 <= intValue2 && intValue2 < i5) {
                            Object obj2 = treeMap.get(num);
                            Intrinsics.c(obj2);
                            list.add(obj2);
                            i5 = num.intValue();
                            z6 = true;
                            break;
                            break;
                        }
                    }
                }
                z6 = false;
            } while (z6);
            return null;
        }

        public void b(D0.b... bVarArr) {
            Intrinsics.checkNotNullParameter(bVarArr, "migrations");
            for (D0.b bVar : bVarArr) {
                a(bVar);
            }
        }

        public final boolean c(int i5, int i6) {
            Map f5 = f();
            if (!f5.containsKey(Integer.valueOf(i5))) {
                return false;
            }
            Map map = (Map) f5.get(Integer.valueOf(i5));
            if (map == null) {
                map = F.i();
            }
            return map.containsKey(Integer.valueOf(i6));
        }

        public List d(int i5, int i6) {
            if (i5 == i6) {
                return CollectionsKt.k();
            }
            return e(new ArrayList(), i6 > i5, i5, i6);
        }

        public Map f() {
            return this.f281a;
        }
    }

    public static abstract class f {
    }

    static final class g extends G7.n implements Function1 {
        g() {
            super(1);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(G0.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "it");
            r.this.u();
            return null;
        }
    }

    static final class h extends G7.n implements Function1 {
        h() {
            super(1);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(G0.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "it");
            r.this.v();
            return null;
        }
    }

    public r() {
        Map synchronizedMap = DesugarCollections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap, "synchronizedMap(mutableMapOf())");
        this.f253m = synchronizedMap;
        this.f254n = new LinkedHashMap();
    }

    public static /* synthetic */ Cursor A(r rVar, G0.j jVar, CancellationSignal cancellationSignal, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i5 & 2) != 0) {
            cancellationSignal = null;
        }
        return rVar.z(jVar, cancellationSignal);
    }

    private final Object E(Class cls, G0.h hVar) {
        if (cls.isInstance(hVar)) {
            return hVar;
        }
        if (hVar instanceof C0.h) {
            return E(cls, ((C0.h) hVar).a());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        c();
        G0.g R02 = n().R0();
        m().u(R02);
        if (R02.a2()) {
            R02.I0();
        } else {
            R02.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v() {
        n().R0().b1();
        if (s()) {
            return;
        }
        m().m();
    }

    public Object B(Callable callable) {
        Intrinsics.checkNotNullParameter(callable, "body");
        e();
        try {
            Object call = callable.call();
            D();
            return call;
        } finally {
            i();
        }
    }

    public void C(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "body");
        e();
        try {
            runnable.run();
            D();
        } finally {
            i();
        }
    }

    public void D() {
        n().R0().F0();
    }

    public void c() {
        if (!this.f246f && x()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void d() {
        if (!s() && this.f252l.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void e() {
        c();
        C0.c cVar = this.f251k;
        if (cVar == null) {
            u();
        } else {
            cVar.g(new g());
        }
    }

    public G0.k f(String str) {
        Intrinsics.checkNotNullParameter(str, "sql");
        c();
        d();
        return n().R0().T(str);
    }

    protected abstract androidx.room.d g();

    protected abstract G0.h h(C0.g gVar);

    public void i() {
        C0.c cVar = this.f251k;
        if (cVar == null) {
            v();
        } else {
            cVar.g(new h());
        }
    }

    public List j(Map map) {
        Intrinsics.checkNotNullParameter(map, "autoMigrationSpecs");
        return CollectionsKt.k();
    }

    public final Map k() {
        return this.f253m;
    }

    public final Lock l() {
        ReentrantReadWriteLock.ReadLock readLock = this.f250j.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readWriteLock.readLock()");
        return readLock;
    }

    public androidx.room.d m() {
        return this.f245e;
    }

    public G0.h n() {
        G0.h hVar = this.f244d;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.q("internalOpenHelper");
        return null;
    }

    public Executor o() {
        Executor executor = this.f242b;
        if (executor != null) {
            return executor;
        }
        Intrinsics.q("internalQueryExecutor");
        return null;
    }

    public Set p() {
        return L.e();
    }

    protected Map q() {
        return F.i();
    }

    public Executor r() {
        Executor executor = this.f243c;
        if (executor != null) {
            return executor;
        }
        Intrinsics.q("internalTransactionExecutor");
        return null;
    }

    public boolean s() {
        return n().R0().I1();
    }

    public void t(C0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "configuration");
        this.f244d = h(gVar);
        Set<Class> p5 = p();
        BitSet bitSet = new BitSet();
        for (Class cls : p5) {
            int size = gVar.f227r.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i5 = size - 1;
                    if (cls.isAssignableFrom(gVar.f227r.get(size).getClass())) {
                        bitSet.set(size);
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        size = i5;
                    }
                }
            }
            size = -1;
            if (size < 0) {
                throw new IllegalArgumentException(("A required auto migration spec (" + cls.getCanonicalName() + ") is missing in the database configuration.").toString());
            }
            this.f249i.put(cls, gVar.f227r.get(size));
        }
        int size2 = gVar.f227r.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i6 = size2 - 1;
                if (!bitSet.get(size2)) {
                    throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                }
                if (i6 < 0) {
                    break;
                } else {
                    size2 = i6;
                }
            }
        }
        for (D0.b bVar : j(this.f249i)) {
            if (!gVar.f213d.c(bVar.f334a, bVar.f335b)) {
                gVar.f213d.b(bVar);
            }
        }
        v vVar = (v) E(v.class, n());
        if (vVar != null) {
            vVar.d(gVar);
        }
        C0.d dVar = (C0.d) E(C0.d.class, n());
        if (dVar != null) {
            this.f251k = dVar.f183b;
            m().p(dVar.f183b);
        }
        boolean z5 = gVar.f216g == d.WRITE_AHEAD_LOGGING;
        n().setWriteAheadLoggingEnabled(z5);
        this.f248h = gVar.f214e;
        this.f242b = gVar.f217h;
        this.f243c = new z(gVar.f218i);
        this.f246f = gVar.f215f;
        this.f247g = z5;
        if (gVar.f219j != null) {
            if (gVar.f211b == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            m().q(gVar.f210a, gVar.f211b, gVar.f219j);
        }
        Map q5 = q();
        BitSet bitSet2 = new BitSet();
        for (Map.Entry entry : q5.entrySet()) {
            Class cls2 = (Class) entry.getKey();
            for (Class cls3 : (List) entry.getValue()) {
                int size3 = gVar.f226q.size() - 1;
                if (size3 >= 0) {
                    while (true) {
                        int i7 = size3 - 1;
                        if (cls3.isAssignableFrom(gVar.f226q.get(size3).getClass())) {
                            bitSet2.set(size3);
                            break;
                        } else if (i7 < 0) {
                            break;
                        } else {
                            size3 = i7;
                        }
                    }
                }
                size3 = -1;
                if (size3 < 0) {
                    throw new IllegalArgumentException(("A required type converter (" + cls3 + ") for " + cls2.getCanonicalName() + " is missing in the database configuration.").toString());
                }
                this.f254n.put(cls3, gVar.f226q.get(size3));
            }
        }
        int size4 = gVar.f226q.size() - 1;
        if (size4 < 0) {
            return;
        }
        while (true) {
            int i8 = size4 - 1;
            if (!bitSet2.get(size4)) {
                throw new IllegalArgumentException("Unexpected type converter " + gVar.f226q.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
            if (i8 < 0) {
                return;
            } else {
                size4 = i8;
            }
        }
    }

    protected void w(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        m().j(gVar);
    }

    public final boolean x() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public final boolean y() {
        G0.g gVar = this.f241a;
        return gVar != null && gVar.isOpen();
    }

    public Cursor z(G0.j jVar, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(jVar, "query");
        c();
        d();
        return cancellationSignal != null ? n().R0().f2(jVar, cancellationSignal) : n().R0().j0(jVar);
    }
}
