package C0;

import G0.h;
import android.database.Cursor;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class t extends h.a {

    /* renamed from: g, reason: collision with root package name */
    public static final a f285g = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private g f286c;

    /* renamed from: d, reason: collision with root package name */
    private final b f287d;

    /* renamed from: e, reason: collision with root package name */
    private final String f288e;

    /* renamed from: f, reason: collision with root package name */
    private final String f289f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(G0.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "db");
            Cursor U02 = gVar.U0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z5 = false;
                if (U02.moveToFirst()) {
                    if (U02.getInt(0) == 0) {
                        z5 = true;
                    }
                }
                C7.b.a(U02, (Throwable) null);
                return z5;
            } finally {
            }
        }

        public final boolean b(G0.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "db");
            Cursor U02 = gVar.U0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z5 = false;
                if (U02.moveToFirst()) {
                    if (U02.getInt(0) != 0) {
                        z5 = true;
                    }
                }
                C7.b.a(U02, (Throwable) null);
                return z5;
            } finally {
            }
        }

        private a() {
        }
    }

    public static abstract class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f290a;

        public b(int i5) {
            this.f290a = i5;
        }

        public abstract void a(G0.g gVar);

        public abstract void b(G0.g gVar);

        public abstract void c(G0.g gVar);

        public abstract void d(G0.g gVar);

        public abstract void e(G0.g gVar);

        public abstract void f(G0.g gVar);

        public abstract c g(G0.g gVar);
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f291a;

        /* renamed from: b, reason: collision with root package name */
        public final String f292b;

        public c(boolean z5, String str) {
            this.f291a = z5;
            this.f292b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(g gVar, b bVar, String str, String str2) {
        super(bVar.f290a);
        Intrinsics.checkNotNullParameter(gVar, "configuration");
        Intrinsics.checkNotNullParameter(bVar, "delegate");
        Intrinsics.checkNotNullParameter(str, "identityHash");
        Intrinsics.checkNotNullParameter(str2, "legacyHash");
        this.f286c = gVar;
        this.f287d = bVar;
        this.f288e = str;
        this.f289f = str2;
    }

    private final void h(G0.g gVar) {
        if (!f285g.b(gVar)) {
            c g5 = this.f287d.g(gVar);
            if (g5.f291a) {
                this.f287d.e(gVar);
                j(gVar);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g5.f292b);
            }
        }
        Cursor j02 = gVar.j0(new G0.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = j02.moveToFirst() ? j02.getString(0) : null;
            C7.b.a(j02, (Throwable) null);
            if (Intrinsics.a(this.f288e, string) || Intrinsics.a(this.f289f, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.f288e + ", found: " + string);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C7.b.a(j02, th);
                throw th2;
            }
        }
    }

    private final void i(G0.g gVar) {
        gVar.J("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private final void j(G0.g gVar) {
        i(gVar);
        gVar.J(s.a(this.f288e));
    }

    @Override // G0.h.a
    public void b(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        super.b(gVar);
    }

    @Override // G0.h.a
    public void d(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        boolean a5 = f285g.a(gVar);
        this.f287d.a(gVar);
        if (!a5) {
            c g5 = this.f287d.g(gVar);
            if (!g5.f291a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g5.f292b);
            }
        }
        j(gVar);
        this.f287d.c(gVar);
    }

    @Override // G0.h.a
    public void e(G0.g gVar, int i5, int i6) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        g(gVar, i5, i6);
    }

    @Override // G0.h.a
    public void f(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        super.f(gVar);
        h(gVar);
        this.f287d.d(gVar);
        this.f286c = null;
    }

    @Override // G0.h.a
    public void g(G0.g gVar, int i5, int i6) {
        List d5;
        Intrinsics.checkNotNullParameter(gVar, "db");
        g gVar2 = this.f286c;
        if (gVar2 == null || (d5 = gVar2.f213d.d(i5, i6)) == null) {
            g gVar3 = this.f286c;
            if (gVar3 != null && !gVar3.a(i5, i6)) {
                this.f287d.b(gVar);
                this.f287d.a(gVar);
                return;
            }
            throw new IllegalStateException("A migration from " + i5 + " to " + i6 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.f287d.f(gVar);
        Iterator it = d5.iterator();
        while (it.hasNext()) {
            ((D0.b) it.next()).a(gVar);
        }
        c g5 = this.f287d.g(gVar);
        if (g5.f291a) {
            this.f287d.e(gVar);
            j(gVar);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + g5.f292b);
        }
    }
}
