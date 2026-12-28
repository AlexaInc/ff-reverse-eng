package G0;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface h extends Closeable {

    public static abstract class a {

        /* renamed from: b, reason: collision with root package name */
        public static final C0019a f753b = new C0019a(null);

        /* renamed from: a, reason: collision with root package name */
        public final int f754a;

        /* renamed from: G0.h$a$a, reason: collision with other inner class name */
        public static final class C0019a {
            public /* synthetic */ C0019a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0019a() {
            }
        }

        public a(int i5) {
            this.f754a = i5;
        }

        private final void a(String str) {
            if (StringsKt.y(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i5 = 0;
            boolean z5 = false;
            while (i5 <= length) {
                boolean z6 = Intrinsics.f(str.charAt(!z5 ? i5 : length), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z6) {
                    i5++;
                } else {
                    z5 = true;
                }
            }
            if (str.subSequence(i5, length + 1).toString().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                G0.b.a(new File(str));
            } catch (Exception e5) {
                Log.w("SupportSQLite", "delete failed: ", e5);
            }
        }

        public void b(g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "db");
        }

        public void c(g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "db");
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + gVar + ".path");
            if (!gVar.isOpen()) {
                String path = gVar.getPath();
                if (path != null) {
                    a(path);
                    return;
                }
                return;
            }
            List list = null;
            try {
                try {
                    list = gVar.D();
                } catch (SQLiteException unused) {
                }
                try {
                    gVar.close();
                } catch (IOException unused2) {
                }
                if (list != null) {
                    return;
                }
            } finally {
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Object obj = ((Pair) it.next()).second;
                        Intrinsics.checkNotNullExpressionValue(obj, "p.second");
                        a((String) obj);
                    }
                } else {
                    String path2 = gVar.getPath();
                    if (path2 != null) {
                        a(path2);
                    }
                }
            }
        }

        public abstract void d(g gVar);

        public abstract void e(g gVar, int i5, int i6);

        public void f(g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "db");
        }

        public abstract void g(g gVar, int i5, int i6);
    }

    public static final class b {

        /* renamed from: f, reason: collision with root package name */
        public static final C0020b f755f = new C0020b(null);

        /* renamed from: a, reason: collision with root package name */
        public final Context f756a;

        /* renamed from: b, reason: collision with root package name */
        public final String f757b;

        /* renamed from: c, reason: collision with root package name */
        public final a f758c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f759d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f760e;

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private final Context f761a;

            /* renamed from: b, reason: collision with root package name */
            private String f762b;

            /* renamed from: c, reason: collision with root package name */
            private a f763c;

            /* renamed from: d, reason: collision with root package name */
            private boolean f764d;

            /* renamed from: e, reason: collision with root package name */
            private boolean f765e;

            public a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.f761a = context;
            }

            public a a(boolean z5) {
                this.f765e = z5;
                return this;
            }

            public b b() {
                String str;
                a aVar = this.f763c;
                if (aVar == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f764d && ((str = this.f762b) == null || str.length() == 0)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f761a, this.f762b, aVar, this.f764d, this.f765e);
            }

            public a c(a aVar) {
                Intrinsics.checkNotNullParameter(aVar, "callback");
                this.f763c = aVar;
                return this;
            }

            public a d(String str) {
                this.f762b = str;
                return this;
            }

            public a e(boolean z5) {
                this.f764d = z5;
                return this;
            }
        }

        /* renamed from: G0.h$b$b, reason: collision with other inner class name */
        public static final class C0020b {
            public /* synthetic */ C0020b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new a(context);
            }

            private C0020b() {
            }
        }

        public b(Context context, String str, a aVar, boolean z5, boolean z6) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(aVar, "callback");
            this.f756a = context;
            this.f757b = str;
            this.f758c = aVar;
            this.f759d = z5;
            this.f760e = z6;
        }

        public static final a a(Context context) {
            return f755f.a(context);
        }
    }

    public interface c {
        h a(b bVar);
    }

    g R0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z5);
}
