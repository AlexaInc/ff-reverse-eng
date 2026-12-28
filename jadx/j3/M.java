package j3;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import b3.i;
import e3.C1464a;
import e3.C1465b;
import e3.C1466c;
import e3.C1467d;
import e3.C1468e;
import e3.C1469f;
import f3.AbstractC1483a;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import k3.C1685a;
import k3.InterfaceC1686b;
import l3.InterfaceC1979a;
import m3.AbstractC2171a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class M implements InterfaceC1618c, InterfaceC1619d, AutoCloseable, InterfaceC1686b {

    /* renamed from: f, reason: collision with root package name */
    private static final Z2.c f19422f = Z2.c.b("proto");

    /* renamed from: a, reason: collision with root package name */
    private final W f19423a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1979a f19424b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1979a f19425c;

    /* renamed from: d, reason: collision with root package name */
    private final AbstractC1620e f19426d;

    /* renamed from: e, reason: collision with root package name */
    private final r7.a f19427e;

    interface b {
        Object apply(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c {

        /* renamed from: a, reason: collision with root package name */
        final String f19428a;

        /* renamed from: b, reason: collision with root package name */
        final String f19429b;

        private c(String str, String str2) {
            this.f19428a = str;
            this.f19429b = str2;
        }
    }

    interface d {
        Object a();
    }

    M(InterfaceC1979a interfaceC1979a, InterfaceC1979a interfaceC1979a2, AbstractC1620e abstractC1620e, W w5, r7.a aVar) {
        this.f19423a = w5;
        this.f19424b = interfaceC1979a;
        this.f19425c = interfaceC1979a2;
        this.f19426d = abstractC1620e;
        this.f19427e = aVar;
    }

    public static /* synthetic */ Object A(String str, C1466c.b bVar, long j5, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) A0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())}), new b() { // from class: j3.y
            @Override // j3.M.b
            public final Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(r0.getCount() > 0);
                return valueOf;
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j5 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(bVar.getNumber()));
        contentValues.put("events_dropped_count", Long.valueOf(j5));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    static Object A0(Cursor cursor, b bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ Object C(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j5 = cursor.getLong(0);
            Set set = (Set) map.get(Long.valueOf(j5));
            if (set == null) {
                set = new HashSet();
                map.put(Long.valueOf(j5), set);
            }
            set.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ Integer E(final M m5, long j5, SQLiteDatabase sQLiteDatabase) {
        m5.getClass();
        String[] strArr = {String.valueOf(j5)};
        A0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: j3.s
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.j(M.this, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ Object G(M m5, List list, b3.p pVar, Cursor cursor) {
        m5.getClass();
        while (cursor.moveToNext()) {
            long j5 = cursor.getLong(0);
            boolean z5 = cursor.getInt(7) != 0;
            i.a o5 = b3.i.a().n(cursor.getString(1)).i(cursor.getLong(2)).o(cursor.getLong(3));
            if (z5) {
                o5.h(new b3.h(v0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                o5.h(new b3.h(v0(cursor.getString(4)), m5.t0(j5)));
            }
            if (!cursor.isNull(6)) {
                o5.g(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                o5.l(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                o5.m(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                o5.j(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                o5.k(cursor.getBlob(11));
            }
            list.add(AbstractC1626k.a(j5, pVar, o5.d()));
        }
        return null;
    }

    public static /* synthetic */ Object H(M m5, SQLiteDatabase sQLiteDatabase) {
        m5.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + m5.f19424b.a()).execute();
        return null;
    }

    public static /* synthetic */ C1464a L(final M m5, String str, final Map map, final C1464a.C0202a c0202a, SQLiteDatabase sQLiteDatabase) {
        m5.getClass();
        return (C1464a) A0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: j3.A
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.r(M.this, map, c0202a, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Long M(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ C1469f O(final long j5, SQLiteDatabase sQLiteDatabase) {
        return (C1469f) A0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: j3.D
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.e(j5, (Cursor) obj);
            }
        });
    }

    private C1466c.b P(int i5) {
        C1466c.b bVar = C1466c.b.REASON_UNKNOWN;
        if (i5 == bVar.getNumber()) {
            return bVar;
        }
        C1466c.b bVar2 = C1466c.b.MESSAGE_TOO_OLD;
        if (i5 == bVar2.getNumber()) {
            return bVar2;
        }
        C1466c.b bVar3 = C1466c.b.CACHE_FULL;
        if (i5 == bVar3.getNumber()) {
            return bVar3;
        }
        C1466c.b bVar4 = C1466c.b.PAYLOAD_TOO_BIG;
        if (i5 == bVar4.getNumber()) {
            return bVar4;
        }
        C1466c.b bVar5 = C1466c.b.MAX_RETRIES_REACHED;
        if (i5 == bVar5.getNumber()) {
            return bVar5;
        }
        C1466c.b bVar6 = C1466c.b.INVALID_PAYLOD;
        if (i5 == bVar6.getNumber()) {
            return bVar6;
        }
        C1466c.b bVar7 = C1466c.b.SERVER_ERROR;
        if (i5 == bVar7.getNumber()) {
            return bVar7;
        }
        AbstractC1483a.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i5));
        return bVar;
    }

    private void Q(final SQLiteDatabase sQLiteDatabase) {
        u0(new d() { // from class: j3.l
            @Override // j3.M.d
            public final Object a() {
                return M.u(sQLiteDatabase);
            }
        }, new b() { // from class: j3.w
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.z((Throwable) obj);
            }
        });
    }

    private long S(SQLiteDatabase sQLiteDatabase, b3.p pVar) {
        Long c02 = c0(sQLiteDatabase, pVar);
        if (c02 != null) {
            return c02.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", pVar.b());
        contentValues.put("priority", Integer.valueOf(AbstractC2171a.a(pVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (pVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(pVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private C1465b Y() {
        return C1465b.b().b(C1468e.c().b(V()).c(AbstractC1620e.f19463a.f()).a()).a();
    }

    private long Z() {
        return X().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long a0() {
        return X().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private C1469f b0() {
        final long a5 = this.f19424b.a();
        return (C1469f) e0(new b() { // from class: j3.C
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.O(a5, (SQLiteDatabase) obj);
            }
        });
    }

    private Long c0(SQLiteDatabase sQLiteDatabase, b3.p pVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(pVar.b(), String.valueOf(AbstractC2171a.a(pVar.d()))));
        if (pVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(pVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) A0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: j3.n
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.x((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ C1469f e(long j5, Cursor cursor) {
        cursor.moveToNext();
        return C1469f.c().c(cursor.getLong(0)).b(j5).a();
    }

    public static /* synthetic */ List f(M m5, b3.p pVar, SQLiteDatabase sQLiteDatabase) {
        List k02 = m5.k0(sQLiteDatabase, pVar, m5.f19426d.d());
        for (Z2.f fVar : Z2.f.values()) {
            if (fVar != pVar.d()) {
                int d5 = m5.f19426d.d() - k02.size();
                if (d5 <= 0) {
                    break;
                }
                k02.addAll(m5.k0(sQLiteDatabase, pVar.f(fVar), d5));
            }
        }
        return m5.i0(k02, m5.o0(sQLiteDatabase, k02));
    }

    private boolean f0() {
        return Z() * a0() >= this.f19426d.f();
    }

    public static /* synthetic */ List g(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(b3.p.a().b(cursor.getString(1)).d(AbstractC2171a.b(cursor.getInt(2))).c(r0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ Object h(M m5, Cursor cursor) {
        m5.getClass();
        while (cursor.moveToNext()) {
            m5.b(cursor.getInt(0), C1466c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ SQLiteDatabase i(Throwable th) {
        throw new C1685a("Timed out while trying to open db.", th);
    }

    private List i0(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC1626k abstractC1626k = (AbstractC1626k) listIterator.next();
            if (map.containsKey(Long.valueOf(abstractC1626k.c()))) {
                i.a p5 = abstractC1626k.b().p();
                for (c cVar : (Set) map.get(Long.valueOf(abstractC1626k.c()))) {
                    p5.c(cVar.f19428a, cVar.f19429b);
                }
                listIterator.set(AbstractC1626k.a(abstractC1626k.c(), abstractC1626k.d(), p5.d()));
            }
        }
        return list;
    }

    public static /* synthetic */ Object j(M m5, Cursor cursor) {
        m5.getClass();
        while (cursor.moveToNext()) {
            m5.b(cursor.getInt(0), C1466c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Object k(final M m5, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        m5.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        A0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: j3.v
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.h(M.this, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    private List k0(SQLiteDatabase sQLiteDatabase, final b3.p pVar, int i5) {
        final ArrayList arrayList = new ArrayList();
        Long c02 = c0(sQLiteDatabase, pVar);
        if (c02 == null) {
            return arrayList;
        }
        A0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{c02.toString()}, null, null, null, String.valueOf(i5)), new b() { // from class: j3.x
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.G(M.this, arrayList, pVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    public static /* synthetic */ Boolean l(M m5, b3.p pVar, SQLiteDatabase sQLiteDatabase) {
        Long c02 = m5.c0(sQLiteDatabase, pVar);
        return c02 == null ? Boolean.FALSE : (Boolean) A0(m5.X().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{c02.toString()}), new b() { // from class: j3.u
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    public static /* synthetic */ Object m(long j5, b3.p pVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j5));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(AbstractC2171a.a(pVar.d()))}) < 1) {
            contentValues.put("backend_name", pVar.b());
            contentValues.put("priority", Integer.valueOf(AbstractC2171a.a(pVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static /* synthetic */ byte[] n(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            i5 += blob.length;
        }
        byte[] bArr = new byte[i5];
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            byte[] bArr2 = (byte[]) arrayList.get(i7);
            System.arraycopy(bArr2, 0, bArr, i6, bArr2.length);
            i6 += bArr2.length;
        }
        return bArr;
    }

    public static /* synthetic */ List o(SQLiteDatabase sQLiteDatabase) {
        return (List) A0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: j3.K
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.g((Cursor) obj);
            }
        });
    }

    private Map o0(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i5 = 0; i5 < list.size(); i5++) {
            sb.append(((AbstractC1626k) list.get(i5)).c());
            if (i5 < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        A0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: j3.z
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.C(hashMap, (Cursor) obj);
            }
        });
        return hashMap;
    }

    public static /* synthetic */ C1464a r(M m5, Map map, C1464a.C0202a c0202a, Cursor cursor) {
        m5.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            C1466c.b P5 = m5.P(cursor.getInt(1));
            long j5 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(C1466c.c().c(P5).b(j5).a());
        }
        m5.s0(c0202a, map);
        return c0202a.e(m5.b0()).d(m5.Y()).c((String) m5.f19427e.get()).b();
    }

    private static byte[] r0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void s0(C1464a.C0202a c0202a, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c0202a.a(C1467d.c().c((String) entry.getKey()).b((List) entry.getValue()).a());
        }
    }

    public static /* synthetic */ Long t(M m5, b3.i iVar, b3.p pVar, SQLiteDatabase sQLiteDatabase) {
        if (m5.f0()) {
            m5.b(1L, C1466c.b.CACHE_FULL, iVar.n());
            return -1L;
        }
        long S5 = m5.S(sQLiteDatabase, pVar);
        int e5 = m5.f19426d.e();
        byte[] a5 = iVar.e().a();
        boolean z5 = a5.length <= e5;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(S5));
        contentValues.put("transport_name", iVar.n());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.o()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z5));
        contentValues.put("payload", z5 ? a5 : new byte[0]);
        contentValues.put("product_id", iVar.l());
        contentValues.put("pseudonymous_id", iVar.m());
        contentValues.put("experiment_ids_clear_blob", iVar.g());
        contentValues.put("experiment_ids_encrypted_blob", iVar.h());
        long insert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z5) {
            int ceil = (int) Math.ceil(a5.length / e5);
            for (int i5 = 1; i5 <= ceil; i5++) {
                byte[] copyOfRange = Arrays.copyOfRange(a5, (i5 - 1) * e5, Math.min(i5 * e5, a5.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(insert));
                contentValues2.put("sequence_num", Integer.valueOf(i5));
                contentValues2.put("bytes", copyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : iVar.k().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(insert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(insert);
    }

    private byte[] t0(long j5) {
        return (byte[]) A0(X().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j5)}, null, null, "sequence_num"), new b() { // from class: j3.B
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.n((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Object u(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    private Object u0(d dVar, b bVar) {
        long a5 = this.f19425c.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e5) {
                if (this.f19425c.a() >= this.f19426d.b() + a5) {
                    return bVar.apply(e5);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static Z2.c v0(String str) {
        return str == null ? f19422f : Z2.c.b(str);
    }

    public static /* synthetic */ Long x(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    private static String x0(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((AbstractC1626k) it.next()).c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static /* synthetic */ Object z(Throwable th) {
        throw new C1685a("Timed out while trying to acquire the lock.", th);
    }

    @Override // j3.InterfaceC1619d
    public void B(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            X().compileStatement("DELETE FROM events WHERE _id in " + x0(iterable)).execute();
        }
    }

    @Override // j3.InterfaceC1619d
    public AbstractC1626k P0(final b3.p pVar, final b3.i iVar) {
        AbstractC1483a.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", pVar.d(), iVar.n(), pVar.b());
        long longValue = ((Long) e0(new b() { // from class: j3.I
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.t(M.this, iVar, pVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (longValue < 1) {
            return null;
        }
        return AbstractC1626k.a(longValue, pVar, iVar);
    }

    @Override // j3.InterfaceC1619d
    public Iterable T1(final b3.p pVar) {
        return (Iterable) e0(new b() { // from class: j3.m
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.f(M.this, pVar, (SQLiteDatabase) obj);
            }
        });
    }

    long V() {
        return Z() * a0();
    }

    SQLiteDatabase X() {
        final W w5 = this.f19423a;
        Objects.requireNonNull(w5);
        return (SQLiteDatabase) u0(new d() { // from class: j3.E
            @Override // j3.M.d
            public final Object a() {
                return W.this.getWritableDatabase();
            }
        }, new b() { // from class: j3.F
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.i((Throwable) obj);
            }
        });
    }

    @Override // j3.InterfaceC1618c
    public void a() {
        e0(new b() { // from class: j3.q
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.H(M.this, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // j3.InterfaceC1618c
    public void b(final long j5, final C1466c.b bVar, final String str) {
        e0(new b() { // from class: j3.r
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.A(str, bVar, j5, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // j3.InterfaceC1618c
    public C1464a c() {
        final C1464a.C0202a e5 = C1464a.e();
        final HashMap hashMap = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (C1464a) e0(new b() { // from class: j3.t
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.L(M.this, str, hashMap, e5, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f19423a.close();
    }

    @Override // k3.InterfaceC1686b
    public Object d(InterfaceC1686b.a aVar) {
        SQLiteDatabase X5 = X();
        Q(X5);
        try {
            Object i5 = aVar.i();
            X5.setTransactionSuccessful();
            return i5;
        } finally {
            X5.endTransaction();
        }
    }

    @Override // j3.InterfaceC1619d
    public long d0(b3.p pVar) {
        return ((Long) A0(X().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(AbstractC2171a.a(pVar.d()))}), new b() { // from class: j3.H
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.M((Cursor) obj);
            }
        })).longValue();
    }

    Object e0(b bVar) {
        SQLiteDatabase X5 = X();
        X5.beginTransaction();
        try {
            Object apply = bVar.apply(X5);
            X5.setTransactionSuccessful();
            return apply;
        } finally {
            X5.endTransaction();
        }
    }

    @Override // j3.InterfaceC1619d
    public boolean h2(final b3.p pVar) {
        return ((Boolean) e0(new b() { // from class: j3.o
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.l(M.this, pVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // j3.InterfaceC1619d
    public void m2(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + x0(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            e0(new b() { // from class: j3.L
                @Override // j3.M.b
                public final Object apply(Object obj) {
                    return M.k(M.this, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // j3.InterfaceC1619d
    public Iterable p0() {
        return (Iterable) e0(new b() { // from class: j3.G
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.o((SQLiteDatabase) obj);
            }
        });
    }

    @Override // j3.InterfaceC1619d
    public int w() {
        final long a5 = this.f19424b.a() - this.f19426d.c();
        return ((Integer) e0(new b() { // from class: j3.J
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.E(M.this, a5, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // j3.InterfaceC1619d
    public void y0(final b3.p pVar, final long j5) {
        e0(new b() { // from class: j3.p
            @Override // j3.M.b
            public final Object apply(Object obj) {
                return M.m(j5, pVar, (SQLiteDatabase) obj);
            }
        });
    }
}
