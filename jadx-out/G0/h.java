package G0;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface h extends java.io.Closeable {

    public static abstract class a {

        /* renamed from: b, reason: collision with root package name */
        public static final G0.h.a.C0025a f1085b = new G0.h.a.C0025a(null);

        /* renamed from: a, reason: collision with root package name */
        public final int f1086a;

        /* renamed from: G0.h$a$a, reason: collision with other inner class name */
        public static final class C0025a {
            public /* synthetic */ C0025a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0025a() {
            }
        }

        public a(int i9) {
            this.f1086a = i9;
        }

        private final void a(java.lang.String str) {
            if (kotlin.text.StringsKt.y(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i9 = 0;
            boolean z9 = false;
            while (i9 <= length) {
                boolean z10 = kotlin.jvm.internal.Intrinsics.f(str.charAt(!z9 ? i9 : length), 32) <= 0;
                if (z9) {
                    if (!z10) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z10) {
                    i9++;
                } else {
                    z9 = true;
                }
            }
            if (str.subSequence(i9, length + 1).toString().length() == 0) {
                return;
            }
            android.util.Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                G0.b.a(new java.io.File(str));
            } catch (java.lang.Exception e9) {
                android.util.Log.w("SupportSQLite", "delete failed: ", e9);
            }
        }

        public void b(G0.g db) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        }

        public void c(G0.g db) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
            android.util.Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + db + ".path");
            if (!db.isOpen()) {
                java.lang.String path = db.getPath();
                if (path != null) {
                    a(path);
                    return;
                }
                return;
            }
            java.util.List list = null;
            try {
                try {
                    list = db.D();
                } catch (android.database.sqlite.SQLiteException unused) {
                }
                try {
                    db.close();
                } catch (java.io.IOException unused2) {
                }
                if (list != null) {
                    return;
                }
            } finally {
                if (list != null) {
                    java.util.Iterator it = list.iterator();
                    while (it.hasNext()) {
                        java.lang.Object obj = ((android.util.Pair) it.next()).second;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(obj, "p.second");
                        a((java.lang.String) obj);
                    }
                } else {
                    java.lang.String path2 = db.getPath();
                    if (path2 != null) {
                        a(path2);
                    }
                }
            }
        }

        public abstract void d(G0.g gVar);

        public abstract void e(G0.g gVar, int i9, int i10);

        public void f(G0.g db) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        }

        public abstract void g(G0.g gVar, int i9, int i10);
    }

    public static final class b {

        /* renamed from: f, reason: collision with root package name */
        public static final G0.h.b.C0026b f1087f = new G0.h.b.C0026b(null);

        /* renamed from: a, reason: collision with root package name */
        public final android.content.Context f1088a;

        /* renamed from: b, reason: collision with root package name */
        public final java.lang.String f1089b;

        /* renamed from: c, reason: collision with root package name */
        public final G0.h.a f1090c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f1091d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f1092e;

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private final android.content.Context f1093a;

            /* renamed from: b, reason: collision with root package name */
            private java.lang.String f1094b;

            /* renamed from: c, reason: collision with root package name */
            private G0.h.a f1095c;

            /* renamed from: d, reason: collision with root package name */
            private boolean f1096d;

            /* renamed from: e, reason: collision with root package name */
            private boolean f1097e;

            public a(android.content.Context context) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
                this.f1093a = context;
            }

            public G0.h.b.a a(boolean z9) {
                this.f1097e = z9;
                return this;
            }

            public G0.h.b b() {
                java.lang.String str;
                G0.h.a aVar = this.f1095c;
                if (aVar == null) {
                    throw new java.lang.IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f1096d && ((str = this.f1094b) == null || str.length() == 0)) {
                    throw new java.lang.IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new G0.h.b(this.f1093a, this.f1094b, aVar, this.f1096d, this.f1097e);
            }

            public G0.h.b.a c(G0.h.a callback) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
                this.f1095c = callback;
                return this;
            }

            public G0.h.b.a d(java.lang.String str) {
                this.f1094b = str;
                return this;
            }

            public G0.h.b.a e(boolean z9) {
                this.f1096d = z9;
                return this;
            }
        }

        /* renamed from: G0.h$b$b, reason: collision with other inner class name */
        public static final class C0026b {
            public /* synthetic */ C0026b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final G0.h.b.a a(android.content.Context context) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
                return new G0.h.b.a(context);
            }

            private C0026b() {
            }
        }

        public b(android.content.Context context, java.lang.String str, G0.h.a callback, boolean z9, boolean z10) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
            this.f1088a = context;
            this.f1089b = str;
            this.f1090c = callback;
            this.f1091d = z9;
            this.f1092e = z10;
        }

        public static final G0.h.b.a a(android.content.Context context) {
            return f1087f.a(context);
        }
    }

    public interface c {
        G0.h a(G0.h.b bVar);
    }

    G0.g R0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    java.lang.String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z9);
}
