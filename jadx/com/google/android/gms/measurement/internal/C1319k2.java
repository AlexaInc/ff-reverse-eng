package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.internal.measurement.AbstractC0942e0;

/* renamed from: com.google.android.gms.measurement.internal.k2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1319k2 extends AbstractC0942e0 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1326l2 f16378a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1319k2(C1326l2 c1326l2, Context context, String str) {
        super(context, "google_app_measurement_local.db", null, 1);
        this.f16378a = c1326l2;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (SQLiteDatabaseLockedException e5) {
            throw e5;
        } catch (SQLiteException unused) {
            X2 x22 = this.f16378a.f16617a;
            x22.b().r().a("Opening the local database failed, dropping and recreating it");
            x22.B();
            if (!x22.c().getDatabasePath("google_app_measurement_local.db").delete()) {
                x22.b().r().b("Failed to delete corrupted local db file", "google_app_measurement_local.db");
            }
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e6) {
                this.f16378a.f16617a.b().r().b("Failed to open local database. Events will bypass local storage", e6);
                return null;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        AbstractC1378t.b(this.f16378a.f16617a.b(), sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        String[] strArr;
        C1381t2 b5 = this.f16378a.f16617a.b();
        strArr = C1326l2.f16412e;
        AbstractC1378t.a(b5, sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", strArr);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
    }
}
