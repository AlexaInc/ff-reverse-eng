package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.SystemClock;

/* renamed from: com.google.android.gms.measurement.internal.l2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1326l2 extends Z1 {

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f16412e = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};

    /* renamed from: c, reason: collision with root package name */
    private final C1319k2 f16413c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f16414d;

    C1326l2(X2 x22) {
        super(x22);
        Context c5 = this.f16617a.c();
        this.f16617a.B();
        this.f16413c = new C1319k2(this, c5, "google_app_measurement_local.db");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x018a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x018a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0133 A[Catch: all -> 0x0098, TRY_ENTER, TryCatch #12 {all -> 0x0098, blocks: (B:93:0x008d, B:95:0x0093, B:65:0x00b6, B:67:0x00da, B:70:0x00e4, B:73:0x00ec, B:74:0x010b, B:42:0x0133, B:44:0x0139, B:45:0x013c, B:33:0x0170, B:21:0x015b), top: B:92:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean z(int r19, byte[] r20) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1326l2.z(int, byte[]):boolean");
    }

    @Override // com.google.android.gms.measurement.internal.Z1
    protected final boolean n() {
        return false;
    }

    final SQLiteDatabase o() {
        if (this.f16414d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f16413c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f16414d = true;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01cb A[Catch: SQLiteDatabaseLockedException -> 0x0118, all -> 0x017d, SQLiteException -> 0x01a8, SQLiteFullException -> 0x01ab, TryCatch #28 {all -> 0x017d, blocks: (B:193:0x0185, B:194:0x0188, B:183:0x0176, B:19:0x0336, B:47:0x030c, B:49:0x0312, B:50:0x0315, B:38:0x034f, B:90:0x018e, B:98:0x01a4, B:104:0x01cb, B:115:0x01d4, B:116:0x01d7, B:113:0x01c5, B:123:0x01dd, B:126:0x01f1, B:128:0x020c, B:133:0x0216, B:134:0x0219, B:131:0x0206, B:137:0x021d, B:145:0x0231, B:147:0x0256, B:154:0x0260, B:155:0x0263, B:158:0x0250, B:165:0x0268, B:167:0x0278, B:215:0x02a7, B:217:0x02c3, B:218:0x02d2), top: B:18:0x0336 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0256 A[Catch: all -> 0x017d, SQLiteException -> 0x0235, SQLiteFullException -> 0x0238, SQLiteDatabaseLockedException -> 0x0335, TryCatch #28 {all -> 0x017d, blocks: (B:193:0x0185, B:194:0x0188, B:183:0x0176, B:19:0x0336, B:47:0x030c, B:49:0x0312, B:50:0x0315, B:38:0x034f, B:90:0x018e, B:98:0x01a4, B:104:0x01cb, B:115:0x01d4, B:116:0x01d7, B:113:0x01c5, B:123:0x01dd, B:126:0x01f1, B:128:0x020c, B:133:0x0216, B:134:0x0219, B:131:0x0206, B:137:0x021d, B:145:0x0231, B:147:0x0256, B:154:0x0260, B:155:0x0263, B:158:0x0250, B:165:0x0268, B:167:0x0278, B:215:0x02a7, B:217:0x02c3, B:218:0x02d2), top: B:18:0x0336 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x030c A[Catch: all -> 0x017d, TRY_ENTER, TryCatch #28 {all -> 0x017d, blocks: (B:193:0x0185, B:194:0x0188, B:183:0x0176, B:19:0x0336, B:47:0x030c, B:49:0x0312, B:50:0x0315, B:38:0x034f, B:90:0x018e, B:98:0x01a4, B:104:0x01cb, B:115:0x01d4, B:116:0x01d7, B:113:0x01c5, B:123:0x01dd, B:126:0x01f1, B:128:0x020c, B:133:0x0216, B:134:0x0219, B:131:0x0206, B:137:0x021d, B:145:0x0231, B:147:0x0256, B:154:0x0260, B:155:0x0263, B:158:0x0250, B:165:0x0268, B:167:0x0278, B:215:0x02a7, B:217:0x02c3, B:218:0x02d2), top: B:18:0x0336 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List p(int r27) {
        /*
            Method dump skipped, instructions count: 915
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1326l2.p(int):java.util.List");
    }

    public final void q() {
        int delete;
        h();
        try {
            SQLiteDatabase o5 = o();
            if (o5 == null || (delete = o5.delete("messages", null, null)) <= 0) {
                return;
            }
            this.f16617a.b().v().b("Reset local analytics data. records", Integer.valueOf(delete));
        } catch (SQLiteException e5) {
            this.f16617a.b().r().b("Error resetting local analytics data. error", e5);
        }
    }

    public final boolean r() {
        return z(3, new byte[0]);
    }

    final boolean s() {
        X2 x22 = this.f16617a;
        Context c5 = x22.c();
        x22.B();
        return c5.getDatabasePath("google_app_measurement_local.db").exists();
    }

    public final boolean t() {
        h();
        if (!this.f16414d && s()) {
            int i5 = 0;
            int i6 = 5;
            while (true) {
                if (i5 >= 5) {
                    this.f16617a.b().w().a("Error deleting app launch break from local database in reasonable time");
                    break;
                }
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        try {
                            SQLiteDatabase o5 = o();
                            if (o5 != null) {
                                o5.beginTransaction();
                                o5.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                                o5.setTransactionSuccessful();
                                o5.endTransaction();
                                o5.close();
                                return true;
                            }
                            this.f16414d = true;
                        } catch (SQLiteException e5) {
                            if (0 != 0) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th) {
                                    if (0 != 0) {
                                        sQLiteDatabase.close();
                                    }
                                    throw th;
                                }
                            }
                            this.f16617a.b().r().b("Error deleting app launch break from local database", e5);
                            this.f16414d = true;
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                        }
                    } catch (SQLiteDatabaseLockedException unused) {
                        SystemClock.sleep(i6);
                        i6 += 20;
                        if (0 == 0) {
                        }
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteFullException e6) {
                    this.f16617a.b().r().b("Error deleting app launch break from local database", e6);
                    this.f16414d = true;
                    if (0 == 0) {
                    }
                    sQLiteDatabase.close();
                }
                i5++;
            }
        }
        return false;
    }

    public final boolean u(zzai zzaiVar) {
        X2 x22 = this.f16617a;
        byte[] q02 = x22.Q().q0(zzaiVar);
        if (q02.length <= 131072) {
            return z(2, q02);
        }
        x22.b().t().a("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    public final boolean v(zzbf zzbfVar) {
        X2 x22 = this.f16617a;
        byte[] q02 = x22.Q().q0(zzbfVar);
        if (q02 == null) {
            x22.b().t().a("Null default event parameters; not writing to database");
            return false;
        }
        if (q02.length <= 131072) {
            return z(4, q02);
        }
        x22.b().t().a("Default event parameters too long for local database. Sending directly to service");
        return false;
    }

    public final boolean w(zzbh zzbhVar) {
        Parcel obtain = Parcel.obtain();
        D.a(zzbhVar, obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length <= 131072) {
            return z(0, marshall);
        }
        this.f16617a.b().t().a("Event is too long for local database. Sending event directly to service");
        return false;
    }

    public final boolean x(zzqb zzqbVar) {
        Parcel obtain = Parcel.obtain();
        c6.a(zzqbVar, obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length <= 131072) {
            return z(1, marshall);
        }
        this.f16617a.b().t().a("User property too long for local database. Sending directly to service");
        return false;
    }
}
