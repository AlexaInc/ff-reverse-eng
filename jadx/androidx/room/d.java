package androidx.room;

import C0.l;
import C0.r;
import G0.g;
import G0.k;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.F;
import kotlin.collections.L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import u.C2403b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d {

    /* renamed from: q, reason: collision with root package name */
    public static final a f8217q = new a(null);

    /* renamed from: r, reason: collision with root package name */
    private static final String[] f8218r = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: a, reason: collision with root package name */
    private final r f8219a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f8220b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f8221c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f8222d;

    /* renamed from: e, reason: collision with root package name */
    private final String[] f8223e;

    /* renamed from: f, reason: collision with root package name */
    private C0.c f8224f;

    /* renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f8225g;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f8226h;

    /* renamed from: i, reason: collision with root package name */
    private volatile k f8227i;

    /* renamed from: j, reason: collision with root package name */
    private final b f8228j;

    /* renamed from: k, reason: collision with root package name */
    private final l f8229k;

    /* renamed from: l, reason: collision with root package name */
    private final C2403b f8230l;

    /* renamed from: m, reason: collision with root package name */
    private androidx.room.e f8231m;

    /* renamed from: n, reason: collision with root package name */
    private final Object f8232n;

    /* renamed from: o, reason: collision with root package name */
    private final Object f8233o;

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f8234p;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "database");
            if (gVar.a2()) {
                gVar.I0();
            } else {
                gVar.v();
            }
        }

        public final String b(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "tableName");
            Intrinsics.checkNotNullParameter(str2, "triggerType");
            return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
        }

        private a() {
        }
    }

    public static final class b {

        /* renamed from: e, reason: collision with root package name */
        public static final a f8235e = new a(null);

        /* renamed from: a, reason: collision with root package name */
        private final long[] f8236a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean[] f8237b;

        /* renamed from: c, reason: collision with root package name */
        private final int[] f8238c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f8239d;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(int i5) {
            this.f8236a = new long[i5];
            this.f8237b = new boolean[i5];
            this.f8238c = new int[i5];
        }

        public final int[] a() {
            synchronized (this) {
                try {
                    if (!this.f8239d) {
                        return null;
                    }
                    long[] jArr = this.f8236a;
                    int length = jArr.length;
                    int i5 = 0;
                    int i6 = 0;
                    while (i5 < length) {
                        int i7 = i6 + 1;
                        int i8 = 1;
                        boolean z5 = jArr[i5] > 0;
                        boolean[] zArr = this.f8237b;
                        if (z5 != zArr[i6]) {
                            int[] iArr = this.f8238c;
                            if (!z5) {
                                i8 = 2;
                            }
                            iArr[i6] = i8;
                        } else {
                            this.f8238c[i6] = 0;
                        }
                        zArr[i6] = z5;
                        i5++;
                        i6 = i7;
                    }
                    this.f8239d = false;
                    return (int[]) this.f8238c.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean b(int... iArr) {
            boolean z5;
            Intrinsics.checkNotNullParameter(iArr, "tableIds");
            synchronized (this) {
                try {
                    z5 = false;
                    for (int i5 : iArr) {
                        long[] jArr = this.f8236a;
                        long j5 = jArr[i5];
                        jArr[i5] = 1 + j5;
                        if (j5 == 0) {
                            this.f8239d = true;
                            z5 = true;
                        }
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z5;
        }

        public final boolean c(int... iArr) {
            boolean z5;
            Intrinsics.checkNotNullParameter(iArr, "tableIds");
            synchronized (this) {
                try {
                    z5 = false;
                    for (int i5 : iArr) {
                        long[] jArr = this.f8236a;
                        long j5 = jArr[i5];
                        jArr[i5] = j5 - 1;
                        if (j5 == 1) {
                            this.f8239d = true;
                            z5 = true;
                        }
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z5;
        }

        public final void d() {
            synchronized (this) {
                Arrays.fill(this.f8237b, false);
                this.f8239d = true;
                Unit unit = Unit.a;
            }
        }
    }

    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        private final String[] f8240a;

        public c(String[] strArr) {
            Intrinsics.checkNotNullParameter(strArr, "tables");
            this.f8240a = strArr;
        }

        public final String[] a() {
            return this.f8240a;
        }

        public boolean b() {
            return false;
        }

        public abstract void c(Set set);
    }

    /* renamed from: androidx.room.d$d, reason: collision with other inner class name */
    public static final class C0124d {

        /* renamed from: a, reason: collision with root package name */
        private final c f8241a;

        /* renamed from: b, reason: collision with root package name */
        private final int[] f8242b;

        /* renamed from: c, reason: collision with root package name */
        private final String[] f8243c;

        /* renamed from: d, reason: collision with root package name */
        private final Set f8244d;

        public C0124d(c cVar, int[] iArr, String[] strArr) {
            Intrinsics.checkNotNullParameter(cVar, "observer");
            Intrinsics.checkNotNullParameter(iArr, "tableIds");
            Intrinsics.checkNotNullParameter(strArr, "tableNames");
            this.f8241a = cVar;
            this.f8242b = iArr;
            this.f8243c = strArr;
            this.f8244d = !(strArr.length == 0) ? L.d(strArr[0]) : L.e();
            if (iArr.length != strArr.length) {
                throw new IllegalStateException("Check failed.");
            }
        }

        public final int[] a() {
            return this.f8242b;
        }

        public final void b(Set set) {
            Set e5;
            Intrinsics.checkNotNullParameter(set, "invalidatedTablesIds");
            int[] iArr = this.f8242b;
            int length = iArr.length;
            if (length != 0) {
                int i5 = 0;
                if (length != 1) {
                    Set b5 = L.b();
                    int[] iArr2 = this.f8242b;
                    int length2 = iArr2.length;
                    int i6 = 0;
                    while (i5 < length2) {
                        int i7 = i6 + 1;
                        if (set.contains(Integer.valueOf(iArr2[i5]))) {
                            b5.add(this.f8243c[i6]);
                        }
                        i5++;
                        i6 = i7;
                    }
                    e5 = L.a(b5);
                } else {
                    e5 = set.contains(Integer.valueOf(iArr[0])) ? this.f8244d : L.e();
                }
            } else {
                e5 = L.e();
            }
            if (e5.isEmpty()) {
                return;
            }
            this.f8241a.c(e5);
        }

        public final void c(String[] strArr) {
            Set e5;
            Intrinsics.checkNotNullParameter(strArr, "tables");
            int length = this.f8243c.length;
            if (length == 0) {
                e5 = L.e();
            } else if (length == 1) {
                int length2 = strArr.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length2) {
                        e5 = L.e();
                        break;
                    } else {
                        if (StringsKt.y(strArr[i5], this.f8243c[0], true)) {
                            e5 = this.f8244d;
                            break;
                        }
                        i5++;
                    }
                }
            } else {
                Set b5 = L.b();
                for (String str : strArr) {
                    for (String str2 : this.f8243c) {
                        if (StringsKt.y(str2, str, true)) {
                            b5.add(str2);
                        }
                    }
                }
                e5 = L.a(b5);
            }
            if (e5.isEmpty()) {
                return;
            }
            this.f8241a.c(e5);
        }
    }

    public static final class e implements Runnable {
        e() {
        }

        private final Set a() {
            d dVar = d.this;
            Set b5 = L.b();
            Cursor A5 = r.A(dVar.f(), new G0.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
            while (A5.moveToNext()) {
                try {
                    b5.add(Integer.valueOf(A5.getInt(0)));
                } finally {
                }
            }
            Unit unit = Unit.a;
            C7.b.a(A5, (Throwable) null);
            Set a5 = L.a(b5);
            if (a5.isEmpty()) {
                return a5;
            }
            if (d.this.e() == null) {
                throw new IllegalStateException("Required value was null.");
            }
            k e5 = d.this.e();
            if (e5 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            e5.R();
            return a5;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
        
            if (r0 != null) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
        
            r0.e();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00c4, code lost:
        
            if (r2.isEmpty() != false) goto L72;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00c6, code lost:
        
            r0 = r4.f8245a.g();
            r1 = r4.f8245a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00ce, code lost:
        
            monitor-enter(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00cf, code lost:
        
            r1 = r1.g().iterator();
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00db, code lost:
        
            if (r1.hasNext() == false) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00dd, code lost:
        
            ((androidx.room.d.C0124d) ((java.util.Map.Entry) r1.next()).getValue()).b(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ef, code lost:
        
            r1 = kotlin.Unit.a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00f1, code lost:
        
            monitor-exit(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00ed, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00f4, code lost:
        
            throw r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00a6, code lost:
        
            if (r0 == null) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00bd, code lost:
        
            if (r0 == null) goto L44;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 261
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.d.e.run():void");
        }
    }

    public d(r rVar, Map map, Map map2, String... strArr) {
        String str;
        Intrinsics.checkNotNullParameter(rVar, "database");
        Intrinsics.checkNotNullParameter(map, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(map2, "viewTables");
        Intrinsics.checkNotNullParameter(strArr, "tableNames");
        this.f8219a = rVar;
        this.f8220b = map;
        this.f8221c = map2;
        this.f8225g = new AtomicBoolean(false);
        this.f8228j = new b(strArr.length);
        this.f8229k = new l(rVar);
        this.f8230l = new C2403b();
        this.f8232n = new Object();
        this.f8233o = new Object();
        this.f8222d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i5 = 0; i5 < length; i5++) {
            String str2 = strArr[i5];
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            String lowerCase = str2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            this.f8222d.put(lowerCase, Integer.valueOf(i5));
            String str3 = (String) this.f8220b.get(strArr[i5]);
            if (str3 != null) {
                Intrinsics.checkNotNullExpressionValue(locale, "US");
                str = str3.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i5] = lowerCase;
        }
        this.f8223e = strArr2;
        for (Map.Entry entry : this.f8220b.entrySet()) {
            String str4 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale2, "US");
            String lowerCase2 = str4.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (this.f8222d.containsKey(lowerCase2)) {
                String str5 = (String) entry.getKey();
                Intrinsics.checkNotNullExpressionValue(locale2, "US");
                String lowerCase3 = str5.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                Map map3 = this.f8222d;
                map3.put(lowerCase3, F.j(map3, lowerCase2));
            }
        }
        this.f8234p = new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        synchronized (this.f8233o) {
            this.f8226h = false;
            this.f8228j.d();
            k kVar = this.f8227i;
            if (kVar != null) {
                kVar.close();
                Unit unit = Unit.a;
            }
        }
    }

    private final String[] o(String[] strArr) {
        Set b5 = L.b();
        for (String str : strArr) {
            Map map = this.f8221c;
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                Map map2 = this.f8221c;
                Intrinsics.checkNotNullExpressionValue(locale, "US");
                String lowerCase2 = str.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Object obj = map2.get(lowerCase2);
                Intrinsics.c(obj);
                b5.addAll((Collection) obj);
            } else {
                b5.add(str);
            }
        }
        return (String[]) L.a(b5).toArray(new String[0]);
    }

    private final void r(g gVar, int i5) {
        gVar.J("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i5 + ", 0)");
        String str = this.f8223e[i5];
        for (String str2 : f8218r) {
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + f8217q.b(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i5 + " AND invalidated = 0; END";
            Intrinsics.checkNotNullExpressionValue(str3, "StringBuilder().apply(builderAction).toString()");
            gVar.J(str3);
        }
    }

    private final void s(g gVar, int i5) {
        String str = this.f8223e[i5];
        for (String str2 : f8218r) {
            String str3 = "DROP TRIGGER IF EXISTS " + f8217q.b(str, str2);
            Intrinsics.checkNotNullExpressionValue(str3, "StringBuilder().apply(builderAction).toString()");
            gVar.J(str3);
        }
    }

    public void c(c cVar) {
        C0124d c0124d;
        Intrinsics.checkNotNullParameter(cVar, "observer");
        String[] o5 = o(cVar.a());
        ArrayList arrayList = new ArrayList(o5.length);
        for (String str : o5) {
            Map map = this.f8222d;
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            Integer num = (Integer) map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            arrayList.add(num);
        }
        int[] l02 = CollectionsKt.l0(arrayList);
        C0124d c0124d2 = new C0124d(cVar, l02, o5);
        synchronized (this.f8230l) {
            c0124d = (C0124d) this.f8230l.h(cVar, c0124d2);
        }
        if (c0124d == null && this.f8228j.b(Arrays.copyOf(l02, l02.length))) {
            t();
        }
    }

    public final boolean d() {
        if (!this.f8219a.y()) {
            return false;
        }
        if (!this.f8226h) {
            this.f8219a.n().R0();
        }
        if (this.f8226h) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final k e() {
        return this.f8227i;
    }

    public final r f() {
        return this.f8219a;
    }

    public final C2403b g() {
        return this.f8230l;
    }

    public final AtomicBoolean h() {
        return this.f8225g;
    }

    public final Map i() {
        return this.f8222d;
    }

    public final void j(g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "database");
        synchronized (this.f8233o) {
            if (this.f8226h) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            gVar.J("PRAGMA temp_store = MEMORY;");
            gVar.J("PRAGMA recursive_triggers='ON';");
            gVar.J("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            u(gVar);
            this.f8227i = gVar.T("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            this.f8226h = true;
            Unit unit = Unit.a;
        }
    }

    public final void k(String... strArr) {
        Intrinsics.checkNotNullParameter(strArr, "tables");
        synchronized (this.f8230l) {
            try {
                for (Map.Entry entry : this.f8230l) {
                    Intrinsics.checkNotNullExpressionValue(entry, "(observer, wrapper)");
                    c cVar = (c) entry.getKey();
                    C0124d c0124d = (C0124d) entry.getValue();
                    if (!cVar.b()) {
                        c0124d.c(strArr);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m() {
        if (this.f8225g.compareAndSet(false, true)) {
            C0.c cVar = this.f8224f;
            if (cVar != null) {
                cVar.j();
            }
            this.f8219a.o().execute(this.f8234p);
        }
    }

    public void n(c cVar) {
        C0124d c0124d;
        Intrinsics.checkNotNullParameter(cVar, "observer");
        synchronized (this.f8230l) {
            c0124d = (C0124d) this.f8230l.j(cVar);
        }
        if (c0124d != null) {
            b bVar = this.f8228j;
            int[] a5 = c0124d.a();
            if (bVar.c(Arrays.copyOf(a5, a5.length))) {
                t();
            }
        }
    }

    public final void p(C0.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "autoCloser");
        this.f8224f = cVar;
        cVar.l(new Runnable() { // from class: C0.m
            @Override // java.lang.Runnable
            public final void run() {
                androidx.room.d.this.l();
            }
        });
    }

    public final void q(Context context, String str, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(intent, "serviceIntent");
        this.f8231m = new androidx.room.e(context, str, intent, this, this.f8219a.o());
    }

    public final void t() {
        if (this.f8219a.y()) {
            u(this.f8219a.n().R0());
        }
    }

    public final void u(g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "database");
        if (gVar.I1()) {
            return;
        }
        try {
            Lock l5 = this.f8219a.l();
            l5.lock();
            try {
                synchronized (this.f8232n) {
                    int[] a5 = this.f8228j.a();
                    if (a5 != null) {
                        f8217q.a(gVar);
                        try {
                            int length = a5.length;
                            int i5 = 0;
                            int i6 = 0;
                            while (i5 < length) {
                                int i7 = a5[i5];
                                int i8 = i6 + 1;
                                if (i7 == 1) {
                                    r(gVar, i6);
                                } else if (i7 == 2) {
                                    s(gVar, i6);
                                }
                                i5++;
                                i6 = i8;
                            }
                            gVar.F0();
                            gVar.b1();
                            Unit unit = Unit.a;
                        } catch (Throwable th) {
                            gVar.b1();
                            throw th;
                        }
                    }
                }
            } finally {
                l5.unlock();
            }
        } catch (SQLiteException e5) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e5);
        } catch (IllegalStateException e6) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e6);
        }
    }
}
