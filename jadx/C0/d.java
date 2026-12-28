package C0;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d implements h, G0.h, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final G0.h f182a;

    /* renamed from: b, reason: collision with root package name */
    public final C0.c f183b;

    /* renamed from: c, reason: collision with root package name */
    private final a f184c;

    public static final class a implements G0.g, AutoCloseable {

        /* renamed from: a, reason: collision with root package name */
        private final C0.c f185a;

        /* renamed from: C0.d$a$a, reason: collision with other inner class name */
        static final class C0009a extends G7.n implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final C0009a f186b = new C0009a();

            C0009a() {
                super(1);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List invoke(G0.g gVar) {
                Intrinsics.checkNotNullParameter(gVar, "obj");
                return gVar.D();
            }
        }

        static final class b extends G7.n implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f187b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str) {
                super(1);
                this.f187b = str;
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(G0.g gVar) {
                Intrinsics.checkNotNullParameter(gVar, "db");
                gVar.J(this.f187b);
                return null;
            }
        }

        static final class c extends G7.n implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f188b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object[] f189c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(String str, Object[] objArr) {
                super(1);
                this.f188b = str;
                this.f189c = objArr;
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(G0.g gVar) {
                Intrinsics.checkNotNullParameter(gVar, "db");
                gVar.H0(this.f188b, this.f189c);
                return null;
            }
        }

        /* renamed from: C0.d$a$d, reason: collision with other inner class name */
        /* synthetic */ class C0010d extends G7.k implements Function1 {

            /* renamed from: a, reason: collision with root package name */
            public static final C0010d f190a = new C0010d();

            C0010d() {
                super(1, G0.g.class, "inTransaction", "inTransaction()Z", 0);
            }

            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(G0.g gVar) {
                Intrinsics.checkNotNullParameter(gVar, "p0");
                return Boolean.valueOf(gVar.I1());
            }
        }

        static final class e extends G7.n implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final e f191b = new e();

            e() {
                super(1);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(G0.g gVar) {
                Intrinsics.checkNotNullParameter(gVar, "db");
                return Boolean.valueOf(gVar.a2());
            }
        }

        static final class f extends G7.n implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final f f192b = new f();

            f() {
                super(1);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(G0.g gVar) {
                Intrinsics.checkNotNullParameter(gVar, "obj");
                return gVar.getPath();
            }
        }

        static final class g extends G7.n implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final g f193b = new g();

            g() {
                super(1);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(G0.g gVar) {
                Intrinsics.checkNotNullParameter(gVar, "it");
                return null;
            }
        }

        static final class h extends G7.n implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f194b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f195c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ ContentValues f196d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f197e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ Object[] f198f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            h(String str, int i5, ContentValues contentValues, String str2, Object[] objArr) {
                super(1);
                this.f194b = str;
                this.f195c = i5;
                this.f196d = contentValues;
                this.f197e = str2;
                this.f198f = objArr;
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(G0.g gVar) {
                Intrinsics.checkNotNullParameter(gVar, "db");
                return Integer.valueOf(gVar.J0(this.f194b, this.f195c, this.f196d, this.f197e, this.f198f));
            }
        }

        public a(C0.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "autoCloser");
            this.f185a = cVar;
        }

        @Override // G0.g
        public List D() {
            return (List) this.f185a.g(C0009a.f186b);
        }

        @Override // G0.g
        public void F0() {
            Unit unit;
            G0.g h5 = this.f185a.h();
            if (h5 != null) {
                h5.F0();
                unit = Unit.a;
            } else {
                unit = null;
            }
            if (unit == null) {
                throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
            }
        }

        @Override // G0.g
        public void H0(String str, Object[] objArr) {
            Intrinsics.checkNotNullParameter(str, "sql");
            Intrinsics.checkNotNullParameter(objArr, "bindArgs");
            this.f185a.g(new c(str, objArr));
        }

        @Override // G0.g
        public void I0() {
            try {
                this.f185a.j().I0();
            } catch (Throwable th) {
                this.f185a.e();
                throw th;
            }
        }

        @Override // G0.g
        public boolean I1() {
            if (this.f185a.h() == null) {
                return false;
            }
            return ((Boolean) this.f185a.g(C0010d.f190a)).booleanValue();
        }

        @Override // G0.g
        public void J(String str) {
            Intrinsics.checkNotNullParameter(str, "sql");
            this.f185a.g(new b(str));
        }

        @Override // G0.g
        public int J0(String str, int i5, ContentValues contentValues, String str2, Object[] objArr) {
            Intrinsics.checkNotNullParameter(str, "table");
            Intrinsics.checkNotNullParameter(contentValues, "values");
            return ((Number) this.f185a.g(new h(str, i5, contentValues, str2, objArr))).intValue();
        }

        @Override // G0.g
        public G0.k T(String str) {
            Intrinsics.checkNotNullParameter(str, "sql");
            return new b(str, this.f185a);
        }

        @Override // G0.g
        public Cursor U0(String str) {
            Intrinsics.checkNotNullParameter(str, "query");
            try {
                return new c(this.f185a.j().U0(str), this.f185a);
            } catch (Throwable th) {
                this.f185a.e();
                throw th;
            }
        }

        public final void a() {
            this.f185a.g(g.f193b);
        }

        @Override // G0.g
        public boolean a2() {
            return ((Boolean) this.f185a.g(e.f191b)).booleanValue();
        }

        @Override // G0.g
        public void b1() {
            if (this.f185a.h() == null) {
                throw new IllegalStateException("End transaction called but delegateDb is null");
            }
            try {
                G0.g h5 = this.f185a.h();
                Intrinsics.c(h5);
                h5.b1();
            } finally {
                this.f185a.e();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f185a.d();
        }

        @Override // G0.g
        public Cursor f2(G0.j jVar, CancellationSignal cancellationSignal) {
            Intrinsics.checkNotNullParameter(jVar, "query");
            try {
                return new c(this.f185a.j().f2(jVar, cancellationSignal), this.f185a);
            } catch (Throwable th) {
                this.f185a.e();
                throw th;
            }
        }

        @Override // G0.g
        public String getPath() {
            return (String) this.f185a.g(f.f192b);
        }

        @Override // G0.g
        public boolean isOpen() {
            G0.g h5 = this.f185a.h();
            if (h5 == null) {
                return false;
            }
            return h5.isOpen();
        }

        @Override // G0.g
        public Cursor j0(G0.j jVar) {
            Intrinsics.checkNotNullParameter(jVar, "query");
            try {
                return new c(this.f185a.j().j0(jVar), this.f185a);
            } catch (Throwable th) {
                this.f185a.e();
                throw th;
            }
        }

        @Override // G0.g
        public void v() {
            try {
                this.f185a.j().v();
            } catch (Throwable th) {
                this.f185a.e();
                throw th;
            }
        }
    }

    private static final class c implements Cursor, AutoCloseable {

        /* renamed from: a, reason: collision with root package name */
        private final Cursor f206a;

        /* renamed from: b, reason: collision with root package name */
        private final C0.c f207b;

        public c(Cursor cursor, C0.c cVar) {
            Intrinsics.checkNotNullParameter(cursor, "delegate");
            Intrinsics.checkNotNullParameter(cVar, "autoCloser");
            this.f206a = cursor;
            this.f207b = cVar;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f206a.close();
            this.f207b.e();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i5, CharArrayBuffer charArrayBuffer) {
            this.f206a.copyStringToBuffer(i5, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.f206a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i5) {
            return this.f206a.getBlob(i5);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.f206a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.f206a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.f206a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i5) {
            return this.f206a.getColumnName(i5);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.f206a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.f206a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i5) {
            return this.f206a.getDouble(i5);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.f206a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i5) {
            return this.f206a.getFloat(i5);
        }

        @Override // android.database.Cursor
        public int getInt(int i5) {
            return this.f206a.getInt(i5);
        }

        @Override // android.database.Cursor
        public long getLong(int i5) {
            return this.f206a.getLong(i5);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return G0.c.a(this.f206a);
        }

        @Override // android.database.Cursor
        public List getNotificationUris() {
            return G0.f.a(this.f206a);
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.f206a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i5) {
            return this.f206a.getShort(i5);
        }

        @Override // android.database.Cursor
        public String getString(int i5) {
            return this.f206a.getString(i5);
        }

        @Override // android.database.Cursor
        public int getType(int i5) {
            return this.f206a.getType(i5);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.f206a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.f206a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.f206a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.f206a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.f206a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.f206a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i5) {
            return this.f206a.isNull(i5);
        }

        @Override // android.database.Cursor
        public boolean move(int i5) {
            return this.f206a.move(i5);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.f206a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.f206a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.f206a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i5) {
            return this.f206a.moveToPosition(i5);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.f206a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.f206a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f206a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.f206a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.f206a.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "extras");
            G0.e.a(this.f206a, bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f206a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void setNotificationUris(ContentResolver contentResolver, List list) {
            Intrinsics.checkNotNullParameter(contentResolver, "cr");
            Intrinsics.checkNotNullParameter(list, "uris");
            G0.f.b(this.f206a, contentResolver, list);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f206a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f206a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public d(G0.h hVar, C0.c cVar) {
        Intrinsics.checkNotNullParameter(hVar, "delegate");
        Intrinsics.checkNotNullParameter(cVar, "autoCloser");
        this.f182a = hVar;
        this.f183b = cVar;
        cVar.k(a());
        this.f184c = new a(cVar);
    }

    @Override // G0.h
    public G0.g R0() {
        this.f184c.a();
        return this.f184c;
    }

    @Override // C0.h
    public G0.h a() {
        return this.f182a;
    }

    @Override // G0.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f184c.close();
    }

    @Override // G0.h
    public String getDatabaseName() {
        return this.f182a.getDatabaseName();
    }

    @Override // G0.h
    public void setWriteAheadLoggingEnabled(boolean z5) {
        this.f182a.setWriteAheadLoggingEnabled(z5);
    }

    private static final class b implements G0.k, AutoCloseable {

        /* renamed from: a, reason: collision with root package name */
        private final String f199a;

        /* renamed from: b, reason: collision with root package name */
        private final C0.c f200b;

        /* renamed from: c, reason: collision with root package name */
        private final ArrayList f201c;

        static final class a extends G7.n implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final a f202b = new a();

            a() {
                super(1);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Long invoke(G0.k kVar) {
                Intrinsics.checkNotNullParameter(kVar, "obj");
                return Long.valueOf(kVar.x2());
            }
        }

        /* renamed from: C0.d$b$b, reason: collision with other inner class name */
        static final class C0011b extends G7.n implements Function1 {

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1 f204c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0011b(Function1 function1) {
                super(1);
                this.f204c = function1;
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(G0.g gVar) {
                Intrinsics.checkNotNullParameter(gVar, "db");
                G0.k T5 = gVar.T(b.this.f199a);
                b.this.c(T5);
                return this.f204c.invoke(T5);
            }
        }

        static final class c extends G7.n implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final c f205b = new c();

            c() {
                super(1);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(G0.k kVar) {
                Intrinsics.checkNotNullParameter(kVar, "obj");
                return Integer.valueOf(kVar.R());
            }
        }

        public b(String str, C0.c cVar) {
            Intrinsics.checkNotNullParameter(str, "sql");
            Intrinsics.checkNotNullParameter(cVar, "autoCloser");
            this.f199a = str;
            this.f200b = cVar;
            this.f201c = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(G0.k kVar) {
            ArrayList arrayList = this.f201c;
            int size = arrayList.size();
            int i5 = 0;
            int i6 = 0;
            while (i6 < size) {
                arrayList.get(i6);
                i6++;
                int i7 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.u();
                }
                Object obj = this.f201c.get(i5);
                if (obj == null) {
                    kVar.y1(i7);
                } else if (obj instanceof Long) {
                    kVar.D0(i7, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    kVar.g0(i7, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    kVar.K(i7, (String) obj);
                } else if (obj instanceof byte[]) {
                    kVar.K0(i7, (byte[]) obj);
                }
                i5 = i7;
            }
        }

        private final Object d(Function1 function1) {
            return this.f200b.g(new C0011b(function1));
        }

        private final void e(int i5, Object obj) {
            int size;
            int i6 = i5 - 1;
            if (i6 >= this.f201c.size() && (size = this.f201c.size()) <= i6) {
                while (true) {
                    this.f201c.add(null);
                    if (size == i6) {
                        break;
                    } else {
                        size++;
                    }
                }
            }
            this.f201c.set(i6, obj);
        }

        @Override // G0.i
        public void D0(int i5, long j5) {
            e(i5, Long.valueOf(j5));
        }

        @Override // G0.i
        public void K(int i5, String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            e(i5, str);
        }

        @Override // G0.i
        public void K0(int i5, byte[] bArr) {
            Intrinsics.checkNotNullParameter(bArr, "value");
            e(i5, bArr);
        }

        @Override // G0.k
        public int R() {
            return ((Number) d(c.f205b)).intValue();
        }

        @Override // G0.i
        public void g0(int i5, double d5) {
            e(i5, Double.valueOf(d5));
        }

        @Override // G0.k
        public long x2() {
            return ((Number) d(a.f202b)).longValue();
        }

        @Override // G0.i
        public void y1(int i5) {
            e(i5, null);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
