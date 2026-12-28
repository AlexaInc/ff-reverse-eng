package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C0922b7;
import com.google.android.gms.internal.measurement.C1101w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import z3.AbstractC2546k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.measurement.internal.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1371s extends I5 {

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f16574f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: g, reason: collision with root package name */
    static final String[] f16575g = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};

    /* renamed from: h, reason: collision with root package name */
    private static final String[] f16576h = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: i, reason: collision with root package name */
    private static final String[] f16577i = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;"};

    /* renamed from: j, reason: collision with root package name */
    private static final String[] f16578j = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: k, reason: collision with root package name */
    private static final String[] f16579k = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: l, reason: collision with root package name */
    private static final String[] f16580l = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: m, reason: collision with root package name */
    private static final String[] f16581m = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: n, reason: collision with root package name */
    private static final String[] f16582n = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* renamed from: o, reason: collision with root package name */
    private static final String[] f16583o = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* renamed from: p, reason: collision with root package name */
    private static final String[] f16584p = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    /* renamed from: d, reason: collision with root package name */
    private final r f16585d;

    /* renamed from: e, reason: collision with root package name */
    private final C1426z5 f16586e;

    C1371s(W5 w5) {
        super(w5);
        this.f16586e = new C1426z5(this.f16617a.d());
        this.f16617a.B();
        this.f16585d = new r(this, this.f16617a.c(), "google_app_measurement.db");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.android.gms.measurement.internal.A N(java.lang.String r30, java.lang.String r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.N(java.lang.String, java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.A");
    }

    private final Z5 O(String str, long j5, byte[] bArr, String str2, String str3, int i5, int i6, long j6, long j7, long j8) {
        if (TextUtils.isEmpty(str2)) {
            this.f16617a.b().q().a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            com.google.android.gms.internal.measurement.S2 s22 = (com.google.android.gms.internal.measurement.S2) b6.M(com.google.android.gms.internal.measurement.U2.G(), bArr);
            r4.a0 b5 = r4.a0.b(i5);
            if (b5 != r4.a0.GOOGLE_SIGNAL && b5 != r4.a0.GOOGLE_SIGNAL_PENDING && i6 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = s22.J().iterator();
                while (it.hasNext()) {
                    com.google.android.gms.internal.measurement.V2 v22 = (com.google.android.gms.internal.measurement.V2) ((com.google.android.gms.internal.measurement.W2) it.next()).l();
                    v22.L0(i6);
                    arrayList.add((com.google.android.gms.internal.measurement.W2) v22.t());
                }
                s22.B();
                s22.y(arrayList);
            }
            HashMap hashMap = new HashMap();
            if (str3 != null) {
                String[] split = str3.split("\r\n");
                int length = split.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        break;
                    }
                    String str4 = split[i7];
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] split2 = str4.split("=", 2);
                    if (split2.length != 2) {
                        this.f16617a.b().r().b("Invalid upload header: ", str4);
                        break;
                    }
                    hashMap.put(split2[0], split2[1]);
                    i7++;
                }
            }
            Y5 y5 = new Y5();
            y5.f(j5);
            y5.d((com.google.android.gms.internal.measurement.U2) s22.t());
            y5.i(str2);
            y5.g(hashMap);
            y5.h(b5);
            y5.b(j6);
            y5.a(j7);
            y5.c(j8);
            y5.e(i6);
            return y5.j();
        } catch (IOException e5) {
            this.f16617a.b().r().c("Failed to queued MeasurementBatch from upload_queue. appId", str, e5);
            return null;
        }
    }

    private final String P() {
        X2 x22 = this.f16617a;
        long a5 = x22.d().a();
        Locale locale = Locale.US;
        r4.a0 a0Var = r4.a0.GOOGLE_SIGNAL;
        Integer valueOf = Integer.valueOf(a0Var.a());
        Long valueOf2 = Long.valueOf(a5);
        x22.B();
        Long l5 = (Long) AbstractC1298h2.f16237S.a(null);
        l5.longValue();
        String format = String.format(locale, "(upload_type = %d AND ABS(creation_timestamp - %d) > %d)", valueOf, valueOf2, l5);
        Integer valueOf3 = Integer.valueOf(a0Var.a());
        x22.B();
        return "(" + format + " OR " + String.format(locale, "(upload_type != %d AND ABS(creation_timestamp - %d) > %d)", valueOf3, valueOf2, Long.valueOf(C1316k.q())) + ")";
    }

    private final String Q(String str, String[] strArr, String str2) {
        Cursor cursor = null;
        try {
            try {
                cursor = y0().rawQuery(str, strArr);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return "";
                }
                String string = cursor.getString(0);
                cursor.close();
                return string;
            } catch (SQLiteException e5) {
                this.f16617a.b().r().c("Database error", str, e5);
                throw e5;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    private final void R(String str, String str2) {
        AbstractC2546k.f(str2);
        h();
        i();
        try {
            y0().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e5) {
            this.f16617a.b().r().c("Error deleting snapshot. appId", C1381t2.z(str2), e5);
        }
    }

    private final void S(String str, A a5) {
        AbstractC2546k.l(a5);
        h();
        i();
        ContentValues contentValues = new ContentValues();
        String str2 = a5.f15702a;
        contentValues.put("app_id", str2);
        contentValues.put("name", a5.f15703b);
        contentValues.put("lifetime_count", Long.valueOf(a5.f15704c));
        contentValues.put("current_bundle_count", Long.valueOf(a5.f15705d));
        contentValues.put("last_fire_timestamp", Long.valueOf(a5.f15707f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(a5.f15708g));
        contentValues.put("last_bundled_day", a5.f15709h);
        contentValues.put("last_sampled_complex_event_id", a5.f15710i);
        contentValues.put("last_sampling_rate", a5.f15711j);
        contentValues.put("current_session_count", Long.valueOf(a5.f15706e));
        Boolean bool = a5.f15712k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (y0().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                this.f16617a.b().r().b("Failed to insert/update event aggregates (got -1). appId", C1381t2.z(str2));
            }
        } catch (SQLiteException e5) {
            this.f16617a.b().r().c("Error storing event aggregates. appId", C1381t2.z(a5.f15702a), e5);
        }
    }

    private final void T(String str, String str2, ContentValues contentValues) {
        try {
            SQLiteDatabase y02 = y0();
            if (contentValues.getAsString("app_id") == null) {
                this.f16617a.b().s().b("Value of the primary key is not set.", C1381t2.z("app_id"));
                return;
            }
            if (y02.update("consent_settings", contentValues, "app_id = ?", new String[]{r1}) == 0 && y02.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                this.f16617a.b().r().c("Failed to insert/update table (got -1). key", C1381t2.z("consent_settings"), C1381t2.z("app_id"));
            }
        } catch (SQLiteException e5) {
            this.f16617a.b().r().d("Error storing into table. key", C1381t2.z("consent_settings"), C1381t2.z("app_id"), e5);
        }
    }

    private static final String U(List list) {
        return list.isEmpty() ? "" : String.format(" AND (upload_type IN (%s))", TextUtils.join(", ", list));
    }

    static final void p0(ContentValues contentValues, String str, Object obj) {
        AbstractC2546k.f("value");
        AbstractC2546k.l(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    private final long q0(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = y0().rawQuery(str, strArr);
                if (!rawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j5 = rawQuery.getLong(0);
                rawQuery.close();
                return j5;
            } catch (SQLiteException e5) {
                this.f16617a.b().r().c("Database error", str, e5);
                throw e5;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long r0(String str, String[] strArr, long j5) {
        Cursor cursor = null;
        try {
            try {
                cursor = y0().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    j5 = cursor.getLong(0);
                }
                cursor.close();
                return j5;
            } catch (SQLiteException e5) {
                this.f16617a.b().r().c("Database error", str, e5);
                throw e5;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    final void A() {
        h();
        i();
        if (Z()) {
            W5 w5 = this.f15773b;
            long a5 = w5.P0().f16386e.a();
            X2 x22 = this.f16617a;
            long c5 = x22.d().c();
            long abs = Math.abs(c5 - a5);
            x22.B();
            if (abs > C1316k.r()) {
                w5.P0().f16386e.b(c5);
                h();
                i();
                if (Z()) {
                    SQLiteDatabase y02 = y0();
                    String valueOf = String.valueOf(x22.d().a());
                    x22.B();
                    int delete = y02.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{valueOf, String.valueOf(C1316k.q())});
                    if (delete > 0) {
                        x22.b().v().b("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0315  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.C1347o2 A0(java.lang.String r52) {
        /*
            Method dump skipped, instructions count: 799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.A0(java.lang.String):com.google.android.gms.measurement.internal.o2");
    }

    public final void B(String str, String str2) {
        AbstractC2546k.f(str);
        AbstractC2546k.f(str2);
        h();
        i();
        try {
            y0().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e5) {
            X2 x22 = this.f16617a;
            x22.b().r().d("Error deleting user property. appId", C1381t2.z(str), x22.F().f(str2), e5);
        }
    }

    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00f6: MOVE (r8 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:247), block:B:37:0x00f6 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzai B0(java.lang.String r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.B0(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.zzai");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0059, code lost:
    
        if (r8 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005b, code lost:
    
        S("events", r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c0, code lost:
    
        if (r8 != null) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.C(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.C1337n C0(java.lang.String r11) {
        /*
            r10 = this;
            z3.AbstractC2546k.f(r11)
            r10.h()
            r10.i()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r10.y0()     // Catch: java.lang.Throwable -> L6a android.database.sqlite.SQLiteException -> L6d
            java.lang.String r3 = "apps"
            java.lang.String r0 = "remote_config"
            java.lang.String r4 = "config_last_modified_time"
            java.lang.String r5 = "e_tag"
            java.lang.String[] r4 = new java.lang.String[]{r0, r4, r5}     // Catch: java.lang.Throwable -> L6a android.database.sqlite.SQLiteException -> L6d
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L6a android.database.sqlite.SQLiteException -> L6d
            r8 = 0
            r9 = 0
            r7 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6a android.database.sqlite.SQLiteException -> L6d
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            if (r0 != 0) goto L2e
            goto L82
        L2e:
            r0 = 0
            byte[] r0 = r2.getBlob(r0)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            r3 = 1
            java.lang.String r3 = r2.getString(r3)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            r4 = 2
            java.lang.String r4 = r2.getString(r4)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            boolean r5 = r2.moveToNext()     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            if (r5 == 0) goto L5c
            com.google.android.gms.measurement.internal.X2 r5 = r10.f16617a     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            com.google.android.gms.measurement.internal.t2 r5 = r5.b()     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            com.google.android.gms.measurement.internal.r2 r5 = r5.r()     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            java.lang.String r6 = "Got multiple records for app config, expected one. appId"
            java.lang.Object r7 = com.google.android.gms.measurement.internal.C1381t2.z(r11)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            r5.b(r6, r7)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            goto L5c
        L57:
            r0 = move-exception
            r11 = r0
            goto L68
        L5a:
            r0 = move-exception
            goto L6f
        L5c:
            if (r0 != 0) goto L5f
            goto L82
        L5f:
            com.google.android.gms.measurement.internal.n r5 = new com.google.android.gms.measurement.internal.n     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            r5.<init>(r0, r3, r4)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            r2.close()
            return r5
        L68:
            r1 = r2
            goto L88
        L6a:
            r0 = move-exception
            r11 = r0
            goto L88
        L6d:
            r0 = move-exception
            r2 = r1
        L6f:
            com.google.android.gms.measurement.internal.X2 r3 = r10.f16617a     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.measurement.internal.t2 r3 = r3.b()     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.measurement.internal.r2 r3 = r3.r()     // Catch: java.lang.Throwable -> L57
            java.lang.String r4 = "Error querying remote config. appId"
            java.lang.Object r11 = com.google.android.gms.measurement.internal.C1381t2.z(r11)     // Catch: java.lang.Throwable -> L57
            r3.c(r4, r11, r0)     // Catch: java.lang.Throwable -> L57
        L82:
            if (r2 == 0) goto L87
            r2.close()
        L87:
            return r1
        L88:
            if (r1 == 0) goto L8d
            r1.close()
        L8d:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.C0(java.lang.String):com.google.android.gms.measurement.internal.n");
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0287, code lost:
    
        r22.f16617a.b().r().c("Error storing event filter. appId", com.google.android.gms.measurement.internal.C1381t2.z(r23), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x037e, code lost:
    
        i();
        h();
        z3.AbstractC2546k.f(r23);
        r0 = y0();
        r0.delete("property_filters", "app_id=? and audience_id=?", new java.lang.String[]{r23, java.lang.String.valueOf(r10)});
        r0.delete("event_filters", "app_id=? and audience_id=?", new java.lang.String[]{r23, java.lang.String.valueOf(r10)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x03a1, code lost:
    
        r7 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0256, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x023a, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0237, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0483, code lost:
    
        r20.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0486, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01e1, code lost:
    
        r0 = r22.f16617a.b().w();
        r11 = com.google.android.gms.measurement.internal.C1381t2.z(r23);
        r13 = java.lang.Integer.valueOf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01f9, code lost:
    
        if (r12.T() == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01fb, code lost:
    
        r16 = java.lang.Integer.valueOf(r12.G());
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0208, code lost:
    
        r0.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r11, r13, java.lang.String.valueOf(r16));
        r20 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0206, code lost:
    
        r16 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x029c, code lost:
    
        r20 = r7;
        r3 = r19.M().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02aa, code lost:
    
        if (r3.hasNext() == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02ac, code lost:
    
        r7 = (com.google.android.gms.internal.measurement.O1) r3.next();
        i();
        h();
        z3.AbstractC2546k.f(r23);
        z3.AbstractC2546k.l(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02c6, code lost:
    
        if (r7.J().isEmpty() == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02f8, code lost:
    
        r11 = r7.g();
        r12 = new android.content.ContentValues();
        r12.put(r0, r23);
        r19 = r0;
        r12.put("audience_id", java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0311, code lost:
    
        if (r7.O() == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0313, code lost:
    
        r0 = java.lang.Integer.valueOf(r7.F());
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x031d, code lost:
    
        r12.put("filter_id", r0);
        r21 = r3;
        r12.put("property_name", r7.J());
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x032f, code lost:
    
        if (r7.P() == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0331, code lost:
    
        r3 = java.lang.Boolean.valueOf(r7.N());
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x033b, code lost:
    
        r12.put("session_scoped", r3);
        r12.put("data", r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x034d, code lost:
    
        if (y0().insertWithOnConflict("property_filters", null, r12, 5) != (-1)) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0365, code lost:
    
        r0 = r19;
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x034f, code lost:
    
        r22.f16617a.b().r().b("Failed to insert property filter (got -1). appId", com.google.android.gms.measurement.internal.C1381t2.z(r23));
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0363, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x036b, code lost:
    
        r22.f16617a.b().r().c("Error storing property filter. appId", com.google.android.gms.measurement.internal.C1381t2.z(r23), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x033a, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x031c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02c8, code lost:
    
        r0 = r22.f16617a.b().w();
        r9 = com.google.android.gms.measurement.internal.C1381t2.z(r23);
        r11 = java.lang.Integer.valueOf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02e0, code lost:
    
        if (r7.O() == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02e2, code lost:
    
        r16 = java.lang.Integer.valueOf(r7.F());
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02ef, code lost:
    
        r0.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r9, r11, java.lang.String.valueOf(r16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02ed, code lost:
    
        r16 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0176, code lost:
    
        r11 = r0.M().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0182, code lost:
    
        if (r11.hasNext() == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x018e, code lost:
    
        if (((com.google.android.gms.internal.measurement.O1) r11.next()).O() != false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0190, code lost:
    
        r22.f16617a.b().w().c("Property filter with no ID. Audience definition ignored. appId, audienceId", com.google.android.gms.measurement.internal.C1381t2.z(r23), java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a9, code lost:
    
        r11 = r0.L().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01b5, code lost:
    
        r19 = r0;
        r0 = "app_id";
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01c3, code lost:
    
        if (r11.hasNext() == false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01c5, code lost:
    
        r12 = (com.google.android.gms.internal.measurement.G1) r11.next();
        i();
        h();
        z3.AbstractC2546k.f(r23);
        z3.AbstractC2546k.l(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01df, code lost:
    
        if (r12.L().isEmpty() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0213, code lost:
    
        r3 = r12.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0217, code lost:
    
        r20 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0219, code lost:
    
        r7 = new android.content.ContentValues();
        r7.put("app_id", r23);
        r7.put("audience_id", java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x022c, code lost:
    
        if (r12.T() == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x022e, code lost:
    
        r0 = java.lang.Integer.valueOf(r12.G());
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x023b, code lost:
    
        r7.put("filter_id", r0);
        r7.put("event_name", r12.L());
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x024b, code lost:
    
        if (r12.U() == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x024d, code lost:
    
        r0 = java.lang.Boolean.valueOf(r12.R());
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0257, code lost:
    
        r7.put("session_scoped", r0);
        r7.put("data", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0269, code lost:
    
        if (y0().insertWithOnConflict("event_filters", null, r7, 5) != (-1)) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x026b, code lost:
    
        r22.f16617a.b().r().b("Failed to insert event filter (got -1). appId", com.google.android.gms.measurement.internal.C1381t2.z(r23));
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x027e, code lost:
    
        r0 = r19;
        r7 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0286, code lost:
    
        r0 = move-exception;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void D(java.lang.String r23, java.util.List r24) {
        /*
            Method dump skipped, instructions count: 1159
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.D(java.lang.String, java.util.List):void");
    }

    public final C1344o D0(long j5, String str, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        return E0(j5, str, 1L, false, false, z7, false, z9, z10, z11);
    }

    public final void E() {
        i();
        y0().setTransactionSuccessful();
    }

    public final C1344o E0(long j5, String str, long j6, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        AbstractC2546k.f(str);
        h();
        i();
        String[] strArr = {str};
        C1344o c1344o = new C1344o();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase y02 = y0();
                cursor = y02.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (cursor.moveToFirst()) {
                    if (cursor.getLong(0) == j5) {
                        c1344o.f16467b = cursor.getLong(1);
                        c1344o.f16466a = cursor.getLong(2);
                        c1344o.f16468c = cursor.getLong(3);
                        c1344o.f16469d = cursor.getLong(4);
                        c1344o.f16470e = cursor.getLong(5);
                        c1344o.f16471f = cursor.getLong(6);
                        c1344o.f16472g = cursor.getLong(7);
                    }
                    if (z5) {
                        c1344o.f16467b += j6;
                    }
                    if (z6) {
                        c1344o.f16466a += j6;
                    }
                    if (z7) {
                        c1344o.f16468c += j6;
                    }
                    if (z8) {
                        c1344o.f16469d += j6;
                    }
                    if (z9) {
                        c1344o.f16470e += j6;
                    }
                    if (z10) {
                        c1344o.f16471f += j6;
                    }
                    if (z11) {
                        c1344o.f16472g += j6;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("day", Long.valueOf(j5));
                    contentValues.put("daily_public_events_count", Long.valueOf(c1344o.f16466a));
                    contentValues.put("daily_events_count", Long.valueOf(c1344o.f16467b));
                    contentValues.put("daily_conversions_count", Long.valueOf(c1344o.f16468c));
                    contentValues.put("daily_error_events_count", Long.valueOf(c1344o.f16469d));
                    contentValues.put("daily_realtime_events_count", Long.valueOf(c1344o.f16470e));
                    contentValues.put("daily_realtime_dcu_count", Long.valueOf(c1344o.f16471f));
                    contentValues.put("daily_registered_triggers_count", Long.valueOf(c1344o.f16472g));
                    y02.update("apps", contentValues, "app_id=?", strArr);
                } else {
                    this.f16617a.b().w().b("Not updating daily counts, app is not known. appId", C1381t2.z(str));
                }
            } catch (SQLiteException e5) {
                this.f16617a.b().r().c("Error updating daily counts. appId", C1381t2.z(str), e5);
            }
            if (cursor != null) {
                cursor.close();
            }
            return c1344o;
        } finally {
        }
    }

    public final void F(C1347o2 c1347o2, boolean z5, boolean z6) {
        AbstractC2546k.l(c1347o2);
        h();
        i();
        String c5 = c1347o2.c();
        AbstractC2546k.l(c5);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", c5);
        if (z5) {
            contentValues.put("app_instance_id", (String) null);
        } else if (this.f15773b.N0(c5).r(r4.I.ANALYTICS_STORAGE)) {
            contentValues.put("app_instance_id", c1347o2.d());
        }
        contentValues.put("gmp_app_id", c1347o2.h());
        W5 w5 = this.f15773b;
        if (w5.N0(c5).r(r4.I.AD_STORAGE)) {
            contentValues.put("resettable_device_id_hash", c1347o2.j());
        }
        contentValues.put("last_bundle_index", Long.valueOf(c1347o2.H0()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(c1347o2.I0()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(c1347o2.G0()));
        contentValues.put("app_version", c1347o2.f());
        contentValues.put("app_store", c1347o2.e());
        contentValues.put("gmp_version", Long.valueOf(c1347o2.E0()));
        contentValues.put("dev_cert_hash", Long.valueOf(c1347o2.B0()));
        contentValues.put("measurement_enabled", Boolean.valueOf(c1347o2.K()));
        contentValues.put("day", Long.valueOf(c1347o2.A0()));
        contentValues.put("daily_public_events_count", Long.valueOf(c1347o2.y0()));
        contentValues.put("daily_events_count", Long.valueOf(c1347o2.x0()));
        contentValues.put("daily_conversions_count", Long.valueOf(c1347o2.v0()));
        contentValues.put("config_fetched_time", Long.valueOf(c1347o2.u0()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(c1347o2.D0()));
        contentValues.put("app_version_int", Long.valueOf(c1347o2.s0()));
        contentValues.put("firebase_instance_id", c1347o2.g());
        contentValues.put("daily_error_events_count", Long.valueOf(c1347o2.w0()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(c1347o2.z0()));
        contentValues.put("health_monitor_sample", c1347o2.i());
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(c1347o2.J()));
        contentValues.put("admob_app_id", c1347o2.a());
        contentValues.put("dynamite_version", Long.valueOf(c1347o2.C0()));
        if (w5.N0(c5).r(r4.I.ANALYTICS_STORAGE)) {
            contentValues.put("session_stitching_token", c1347o2.l());
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(c1347o2.M()));
        contentValues.put("target_os_version", Long.valueOf(c1347o2.K0()));
        contentValues.put("session_stitching_token_hash", Long.valueOf(c1347o2.J0()));
        C0922b7.b();
        X2 x22 = this.f16617a;
        if (x22.B().P(c5, AbstractC1298h2.f16246W0)) {
            contentValues.put("ad_services_version", Integer.valueOf(c1347o2.A()));
            contentValues.put("attribution_eligibility_status", Long.valueOf(c1347o2.t0()));
        }
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(c1347o2.N()));
        contentValues.put("npa_metadata_value", c1347o2.L0());
        contentValues.put("bundle_delivery_index", Long.valueOf(c1347o2.F0()));
        contentValues.put("sgtm_preview_key", c1347o2.m());
        contentValues.put("dma_consent_state", Integer.valueOf(c1347o2.r0()));
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(c1347o2.q0()));
        contentValues.put("serialized_npa_metadata", c1347o2.k());
        if (x22.B().P(c5, AbstractC1298h2.f16234Q0)) {
            contentValues.put("client_upload_eligibility", Integer.valueOf(c1347o2.p0()));
        }
        List n5 = c1347o2.n();
        if (n5 != null) {
            if (n5.isEmpty()) {
                x22.b().w().b("Safelisted events should not be an empty list. appId", c5);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", n5));
            }
        }
        C1101w6.b();
        if (x22.B().P(null, AbstractC1298h2.f16222K0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        contentValues.put("unmatched_pfo", c1347o2.M0());
        contentValues.put("unmatched_uwa", c1347o2.N0());
        contentValues.put("ad_campaign_info", c1347o2.O());
        try {
            SQLiteDatabase y02 = y0();
            if (y02.update("apps", contentValues, "app_id = ?", new String[]{c5}) == 0 && y02.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                x22.b().r().b("Failed to insert/update app (got -1). appId", C1381t2.z(c5));
            }
        } catch (SQLiteException e5) {
            this.f16617a.b().r().c("Error storing app. appId", C1381t2.z(c5), e5);
        }
    }

    public final C1406x F0(String str) {
        AbstractC2546k.l(str);
        h();
        i();
        return C1406x.e(Q("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}, ""));
    }

    public final void G(String str, C1406x c1406x) {
        AbstractC2546k.l(str);
        AbstractC2546k.l(c1406x);
        h();
        i();
        C1417y3 J02 = J0(str);
        C1417y3 c1417y3 = C1417y3.f16682c;
        if (J02 == c1417y3) {
            J(str, c1417y3);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", c1406x.j());
        T("consent_settings", "app_id", contentValues);
    }

    final A G0(String str, com.google.android.gms.internal.measurement.L2 l22, String str2) {
        A N5 = N("events", str, l22.M());
        if (N5 == null) {
            X2 x22 = this.f16617a;
            x22.b().w().c("Event aggregate wasn't created during raw event logging. appId, event", C1381t2.z(str), x22.F().d(str2));
            return new A(str, l22.M(), 1L, 1L, 1L, l22.I(), 0L, null, null, null, null);
        }
        long j5 = N5.f15706e + 1;
        long j6 = N5.f15705d + 1;
        return new A(N5.f15702a, N5.f15703b, N5.f15704c + 1, j6, j5, N5.f15707f, N5.f15708g, N5.f15709h, N5.f15710i, N5.f15711j, N5.f15712k);
    }

    public final void H(A a5) {
        S("events", a5);
    }

    public final A H0(String str, String str2) {
        return N("events", str, str2);
    }

    public final void I(String str, C1417y3 c1417y3) {
        AbstractC2546k.l(str);
        AbstractC2546k.l(c1417y3);
        h();
        i();
        J(str, J0(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", c1417y3.q());
        T("consent_settings", "app_id", contentValues);
    }

    public final C1417y3 I0(String str) {
        AbstractC2546k.l(str);
        h();
        i();
        return C1417y3.k(Q("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}, ""), 100);
    }

    public final void J(String str, C1417y3 c1417y3) {
        AbstractC2546k.l(str);
        AbstractC2546k.l(c1417y3);
        h();
        i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", c1417y3.q());
        contentValues.put("consent_source", Integer.valueOf(c1417y3.b()));
        T("consent_settings", "app_id", contentValues);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (r5 == 0) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.C1417y3 J0(java.lang.String r5) {
        /*
            r4 = this;
            z3.AbstractC2546k.l(r5)
            r4.h()
            r4.i()
            java.lang.String[] r5 = new java.lang.String[]{r5}
            java.lang.String r0 = "select consent_state, consent_source from consent_settings where app_id=? limit 1;"
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r4.y0()     // Catch: java.lang.Throwable -> L46 android.database.sqlite.SQLiteException -> L49
            android.database.Cursor r5 = r2.rawQuery(r0, r5)     // Catch: java.lang.Throwable -> L46 android.database.sqlite.SQLiteException -> L49
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            if (r0 != 0) goto L35
            com.google.android.gms.measurement.internal.X2 r0 = r4.f16617a     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            com.google.android.gms.measurement.internal.t2 r0 = r0.b()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            com.google.android.gms.measurement.internal.r2 r0 = r0.v()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            java.lang.String r2 = "No data found"
            r0.a(r2)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
        L2d:
            r5.close()
            goto L5e
        L31:
            r0 = move-exception
            goto L44
        L33:
            r0 = move-exception
            goto L4c
        L35:
            r0 = 0
            java.lang.String r0 = r5.getString(r0)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            r2 = 1
            int r2 = r5.getInt(r2)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            com.google.android.gms.measurement.internal.y3 r1 = com.google.android.gms.measurement.internal.C1417y3.k(r0, r2)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            goto L2d
        L44:
            r1 = r5
            goto L64
        L46:
            r5 = move-exception
            r0 = r5
            goto L64
        L49:
            r5 = move-exception
            r0 = r5
            r5 = r1
        L4c:
            com.google.android.gms.measurement.internal.X2 r2 = r4.f16617a     // Catch: java.lang.Throwable -> L31
            com.google.android.gms.measurement.internal.t2 r2 = r2.b()     // Catch: java.lang.Throwable -> L31
            com.google.android.gms.measurement.internal.r2 r2 = r2.r()     // Catch: java.lang.Throwable -> L31
            java.lang.String r3 = "Error querying database."
            r2.b(r3, r0)     // Catch: java.lang.Throwable -> L31
            if (r5 == 0) goto L5e
            goto L2d
        L5e:
            if (r1 != 0) goto L63
            com.google.android.gms.measurement.internal.y3 r5 = com.google.android.gms.measurement.internal.C1417y3.f16682c
            return r5
        L63:
            return r1
        L64:
            if (r1 == 0) goto L69
            r1.close()
        L69:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.J0(java.lang.String):com.google.android.gms.measurement.internal.y3");
    }

    public final boolean K(String str) {
        X2 x22 = this.f16617a;
        if (x22.B().P(null, AbstractC1298h2.f16228N0)) {
            if (x22.B().P(null, AbstractC1298h2.f16234Q0)) {
                r4.a0[] a0VarArr = {r4.a0.GOOGLE_SIGNAL};
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(Integer.valueOf(a0VarArr[0].a()));
                String U5 = U(arrayList);
                String P5 = P();
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
                sb.append(U5);
                sb.append(" AND NOT ");
                sb.append(P5);
                return q0(sb.toString(), new String[]{str}) != 0;
            }
            if (q0("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=? AND NOT ".concat(P()), new String[]{str}) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean L(String str, String str2) {
        return q0("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.Z5 L0(java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.L0(java.lang.String):com.google.android.gms.measurement.internal.Z5");
    }

    public final int M(String str, String str2) {
        AbstractC2546k.f(str);
        AbstractC2546k.f(str2);
        h();
        i();
        try {
            return y0().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e5) {
            X2 x22 = this.f16617a;
            x22.b().r().d("Error deleting conditional property", C1381t2.z(str), x22.F().f(str2), e5);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.Z5 M0(long r19) {
        /*
            r18 = this;
            r1 = r18
            com.google.android.gms.measurement.internal.X2 r0 = r1.f16617a
            com.google.android.gms.measurement.internal.k r0 = r0.B()
            com.google.android.gms.measurement.internal.g2 r2 = com.google.android.gms.measurement.internal.AbstractC1298h2.f16234Q0
            r3 = 0
            boolean r0 = r0.P(r3, r2)
            if (r0 != 0) goto L12
            return r3
        L12:
            r1.h()
            r1.i()
            android.database.sqlite.SQLiteDatabase r4 = r1.y0()     // Catch: java.lang.Throwable -> Lab android.database.sqlite.SQLiteException -> Laf
            java.lang.String r5 = "upload_queue"
            java.lang.String r6 = "rowId"
            java.lang.String r7 = "app_id"
            java.lang.String r8 = "measurement_batch"
            java.lang.String r9 = "upload_uri"
            java.lang.String r10 = "upload_headers"
            java.lang.String r11 = "upload_type"
            java.lang.String r12 = "retry_count"
            java.lang.String r13 = "creation_timestamp"
            java.lang.String r14 = "associated_row_id"
            java.lang.String r15 = "last_upload_timestamp"
            java.lang.String[] r6 = new java.lang.String[]{r6, r7, r8, r9, r10, r11, r12, r13, r14, r15}     // Catch: java.lang.Throwable -> Lab android.database.sqlite.SQLiteException -> Laf
            java.lang.String r7 = "rowId=?"
            java.lang.String r0 = java.lang.String.valueOf(r19)     // Catch: java.lang.Throwable -> Lab android.database.sqlite.SQLiteException -> Laf
            java.lang.String[] r8 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> Lab android.database.sqlite.SQLiteException -> Laf
            java.lang.String r12 = "1"
            r9 = 0
            r10 = 0
            r11 = 0
            android.database.Cursor r2 = r4.query(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Lab android.database.sqlite.SQLiteException -> Laf
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L9b android.database.sqlite.SQLiteException -> L9f
            if (r0 != 0) goto L53
            r16 = r3
            goto Lcc
        L53:
            r0 = 1
            java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L9b android.database.sqlite.SQLiteException -> L9f
            java.lang.Object r0 = z3.AbstractC2546k.l(r0)     // Catch: java.lang.Throwable -> L9b android.database.sqlite.SQLiteException -> L9f
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L9b android.database.sqlite.SQLiteException -> L9f
            r4 = 2
            byte[] r5 = r2.getBlob(r4)     // Catch: java.lang.Throwable -> L9b android.database.sqlite.SQLiteException -> L9f
            r4 = 3
            java.lang.String r6 = r2.getString(r4)     // Catch: java.lang.Throwable -> L9b android.database.sqlite.SQLiteException -> L9f
            r4 = 4
            java.lang.String r7 = r2.getString(r4)     // Catch: java.lang.Throwable -> L9b android.database.sqlite.SQLiteException -> L9f
            r4 = 5
            int r8 = r2.getInt(r4)     // Catch: java.lang.Throwable -> L9b android.database.sqlite.SQLiteException -> L9f
            r4 = 6
            int r9 = r2.getInt(r4)     // Catch: java.lang.Throwable -> L9b android.database.sqlite.SQLiteException -> L9f
            r4 = 7
            long r10 = r2.getLong(r4)     // Catch: java.lang.Throwable -> L9b android.database.sqlite.SQLiteException -> L9f
            r4 = 8
            long r12 = r2.getLong(r4)     // Catch: java.lang.Throwable -> L9b android.database.sqlite.SQLiteException -> L9f
            r4 = 9
            long r14 = r2.getLong(r4)     // Catch: java.lang.Throwable -> L9b android.database.sqlite.SQLiteException -> L9f
            r17 = r2
            r16 = r3
            r3 = r19
            r2 = r0
            com.google.android.gms.measurement.internal.Z5 r0 = r1.O(r2, r3, r5, r6, r7, r8, r9, r10, r12, r14)     // Catch: java.lang.Throwable -> L97 android.database.sqlite.SQLiteException -> L99
            r17.close()
            return r0
        L97:
            r0 = move-exception
            goto La5
        L99:
            r0 = move-exception
            goto La8
        L9b:
            r0 = move-exception
            r17 = r2
            goto La5
        L9f:
            r0 = move-exception
            r17 = r2
            r16 = r3
            goto La8
        La5:
            r3 = r17
            goto Ld3
        La8:
            r3 = r17
            goto Lb8
        Lab:
            r0 = move-exception
            r16 = r3
            goto Lb3
        Laf:
            r0 = move-exception
            r16 = r3
            goto Lb6
        Lb3:
            r3 = r16
            goto Ld3
        Lb6:
            r3 = r16
        Lb8:
            com.google.android.gms.measurement.internal.X2 r2 = r1.f16617a     // Catch: java.lang.Throwable -> Ld2
            com.google.android.gms.measurement.internal.t2 r2 = r2.b()     // Catch: java.lang.Throwable -> Ld2
            com.google.android.gms.measurement.internal.r2 r2 = r2.r()     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r4 = "Error to querying MeasurementBatch from upload_queue. rowId"
            java.lang.Long r5 = java.lang.Long.valueOf(r19)     // Catch: java.lang.Throwable -> Ld2
            r2.c(r4, r5, r0)     // Catch: java.lang.Throwable -> Ld2
            r2 = r3
        Lcc:
            if (r2 == 0) goto Ld1
            r2.close()
        Ld1:
            return r16
        Ld2:
            r0 = move-exception
        Ld3:
            if (r3 == 0) goto Ld8
            r3.close()
        Ld8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.M0(long):com.google.android.gms.measurement.internal.Z5");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.d6 N0(java.lang.String r11, java.lang.String r12) {
        /*
            r10 = this;
            z3.AbstractC2546k.f(r11)
            z3.AbstractC2546k.f(r12)
            r10.h()
            r10.i()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r10.y0()     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L79
            java.lang.String r3 = "user_attributes"
            java.lang.String r0 = "set_timestamp"
            java.lang.String r4 = "value"
            java.lang.String r5 = "origin"
            java.lang.String[] r4 = new java.lang.String[]{r0, r4, r5}     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L79
            java.lang.String r5 = "app_id=? and name=?"
            java.lang.String[] r6 = new java.lang.String[]{r11, r12}     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L79
            r8 = 0
            r9 = 0
            r7 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L79
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L70
            if (r0 != 0) goto L32
            goto L99
        L32:
            r0 = 0
            long r7 = r2.getLong(r0)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L70
            r0 = 1
            java.lang.Object r9 = r10.O0(r2, r0)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L70
            if (r9 != 0) goto L40
            goto L99
        L40:
            r0 = 2
            java.lang.String r5 = r2.getString(r0)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L70
            com.google.android.gms.measurement.internal.d6 r3 = new com.google.android.gms.measurement.internal.d6     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L70
            r4 = r11
            r6 = r12
            r3.<init>(r4, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            boolean r11 = r2.moveToNext()     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            if (r11 == 0) goto L6c
            com.google.android.gms.measurement.internal.X2 r11 = r10.f16617a     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            com.google.android.gms.measurement.internal.t2 r11 = r11.b()     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            com.google.android.gms.measurement.internal.r2 r11 = r11.r()     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            java.lang.String r12 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r0 = com.google.android.gms.measurement.internal.C1381t2.z(r4)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            r11.b(r12, r0)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            goto L6c
        L66:
            r0 = move-exception
            r11 = r0
            goto L74
        L69:
            r0 = move-exception
        L6a:
            r11 = r0
            goto L7e
        L6c:
            r2.close()
            return r3
        L70:
            r0 = move-exception
            r4 = r11
            r6 = r12
            goto L6a
        L74:
            r1 = r2
            goto L9f
        L76:
            r0 = move-exception
            r11 = r0
            goto L9f
        L79:
            r0 = move-exception
            r4 = r11
            r6 = r12
            r11 = r0
            r2 = r1
        L7e:
            com.google.android.gms.measurement.internal.X2 r12 = r10.f16617a     // Catch: java.lang.Throwable -> L66
            com.google.android.gms.measurement.internal.t2 r0 = r12.b()     // Catch: java.lang.Throwable -> L66
            com.google.android.gms.measurement.internal.r2 r0 = r0.r()     // Catch: java.lang.Throwable -> L66
            java.lang.String r3 = "Error querying user property. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.C1381t2.z(r4)     // Catch: java.lang.Throwable -> L66
            com.google.android.gms.measurement.internal.m2 r12 = r12.F()     // Catch: java.lang.Throwable -> L66
            java.lang.String r12 = r12.f(r6)     // Catch: java.lang.Throwable -> L66
            r0.d(r3, r4, r12, r11)     // Catch: java.lang.Throwable -> L66
        L99:
            if (r2 == 0) goto L9e
            r2.close()
        L9e:
            return r1
        L9f:
            if (r1 == 0) goto La4
            r1.close()
        La4:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.N0(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.d6");
    }

    final Object O0(Cursor cursor, int i5) {
        int type = cursor.getType(i5);
        if (type == 0) {
            this.f16617a.b().r().a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i5));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i5));
        }
        if (type == 3) {
            return cursor.getString(i5);
        }
        if (type != 4) {
            this.f16617a.b().r().b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        this.f16617a.b().r().a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    public final boolean V() {
        return q0("select count(1) > 0 from raw_events", null) != 0;
    }

    public final boolean W() {
        return q0("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    public final boolean X() {
        return q0("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    public final boolean Y(String str, zzov zzovVar) {
        h();
        i();
        AbstractC2546k.l(zzovVar);
        AbstractC2546k.f(str);
        X2 x22 = this.f16617a;
        long a5 = x22.d().a();
        C1291g2 c1291g2 = AbstractC1298h2.f16315v0;
        long longValue = a5 - ((Long) c1291g2.a(null)).longValue();
        long j5 = zzovVar.f16724b;
        if (j5 < longValue || j5 > ((Long) c1291g2.a(null)).longValue() + a5) {
            x22.b().w().d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", C1381t2.z(str), Long.valueOf(a5), Long.valueOf(j5));
        }
        x22.b().v().a("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", zzovVar.f16723a);
        contentValues.put("source", Integer.valueOf(zzovVar.f16725c));
        contentValues.put("timestamp_millis", Long.valueOf(j5));
        try {
            if (y0().insert("trigger_uris", null, contentValues) != -1) {
                return true;
            }
            x22.b().r().b("Failed to insert trigger URI (got -1). appId", C1381t2.z(str));
            return false;
        } catch (SQLiteException e5) {
            this.f16617a.b().r().c("Error storing trigger URI. appId", C1381t2.z(str), e5);
            return false;
        }
    }

    protected final boolean Z() {
        X2 x22 = this.f16617a;
        Context c5 = x22.c();
        x22.B();
        return c5.getDatabasePath("google_app_measurement.db").exists();
    }

    public final boolean a0(String str, Long l5, long j5, com.google.android.gms.internal.measurement.L2 l22) {
        h();
        i();
        AbstractC2546k.l(l22);
        AbstractC2546k.f(str);
        AbstractC2546k.l(l5);
        X2 x22 = this.f16617a;
        byte[] g5 = l22.g();
        x22.b().v().c("Saving complex main event, appId, data size", x22.F().d(str), Integer.valueOf(g5.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l5);
        contentValues.put("children_to_process", Long.valueOf(j5));
        contentValues.put("main_event", g5);
        try {
            if (y0().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            x22.b().r().b("Failed to insert complex main event (got -1). appId", C1381t2.z(str));
            return false;
        } catch (SQLiteException e5) {
            this.f16617a.b().r().c("Error storing complex main event. appId", C1381t2.z(str), e5);
            return false;
        }
    }

    final boolean b0(String str, long j5) {
        X2 x22 = this.f16617a;
        if (!x22.B().P(null, AbstractC1298h2.f16270f1) && x22.d().a() > 15000 + j5) {
            return false;
        }
        try {
            if (r0("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j5)}, 0L) > 0) {
                return false;
            }
            return r0("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j5)}, 0L) > 0;
        } catch (SQLiteException e5) {
            this.f16617a.b().r().b("Error checking backfill conditions", e5);
            return false;
        }
    }

    public final boolean c0(zzai zzaiVar) {
        AbstractC2546k.l(zzaiVar);
        h();
        i();
        String str = zzaiVar.f16706a;
        AbstractC2546k.l(str);
        if (N0(str, zzaiVar.f16708c.f16736b) == null) {
            long q02 = q0("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.f16617a.B();
            if (q02 >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", zzaiVar.f16707b);
        contentValues.put("name", zzaiVar.f16708c.f16736b);
        p0(contentValues, "value", AbstractC2546k.l(zzaiVar.f16708c.I2()));
        contentValues.put("active", Boolean.valueOf(zzaiVar.f16710e));
        contentValues.put("trigger_event_name", zzaiVar.f16711f);
        contentValues.put("trigger_timeout", Long.valueOf(zzaiVar.f16713h));
        X2 x22 = this.f16617a;
        contentValues.put("timed_out_event", x22.Q().q0(zzaiVar.f16712g));
        contentValues.put("creation_timestamp", Long.valueOf(zzaiVar.f16709d));
        contentValues.put("triggered_event", x22.Q().q0(zzaiVar.f16714i));
        contentValues.put("triggered_timestamp", Long.valueOf(zzaiVar.f16708c.f16737c));
        contentValues.put("time_to_live", Long.valueOf(zzaiVar.f16715j));
        contentValues.put("expired_event", x22.Q().q0(zzaiVar.f16716k));
        try {
            if (y0().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            x22.b().r().b("Failed to insert/update conditional user property (got -1)", C1381t2.z(str));
            return true;
        } catch (SQLiteException e5) {
            this.f16617a.b().r().c("Error storing conditional user property", C1381t2.z(str), e5);
            return true;
        }
    }

    public final boolean d0(d6 d6Var) {
        AbstractC2546k.l(d6Var);
        h();
        i();
        String str = d6Var.f16152a;
        String str2 = d6Var.f16154c;
        if (N0(str, str2) == null) {
            if (f6.i0(str2)) {
                if (q0("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= this.f16617a.B().A(str, AbstractC1298h2.f16243V, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(str2)) {
                long q02 = q0("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, d6Var.f16153b});
                this.f16617a.B();
                if (q02 >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", d6Var.f16153b);
        contentValues.put("name", str2);
        contentValues.put("set_timestamp", Long.valueOf(d6Var.f16155d));
        p0(contentValues, "value", d6Var.f16156e);
        try {
            if (y0().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            this.f16617a.b().r().b("Failed to insert/update user property (got -1). appId", C1381t2.z(str));
            return true;
        } catch (SQLiteException e5) {
            this.f16617a.b().r().c("Error storing user property. appId", C1381t2.z(d6Var.f16152a), e5);
            return true;
        }
    }

    @Override // com.google.android.gms.measurement.internal.I5
    protected final boolean l() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.y0()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L22 android.database.sqlite.SQLiteException -> L24
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            if (r2 == 0) goto L36
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            r0.close()
            return r1
        L1a:
            r1 = move-exception
            goto L1e
        L1c:
            r2 = move-exception
            goto L27
        L1e:
            r5 = r1
            r1 = r0
            r0 = r5
            goto L3c
        L22:
            r0 = move-exception
            goto L3c
        L24:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L27:
            com.google.android.gms.measurement.internal.X2 r3 = r6.f16617a     // Catch: java.lang.Throwable -> L1a
            com.google.android.gms.measurement.internal.t2 r3 = r3.b()     // Catch: java.lang.Throwable -> L1a
            com.google.android.gms.measurement.internal.r2 r3 = r3.r()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.b(r4, r2)     // Catch: java.lang.Throwable -> L1a
        L36:
            if (r0 == 0) goto L3b
            r0.close()
        L3b:
            return r1
        L3c:
            if (r1 == 0) goto L41
            r1.close()
        L41:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.m():java.lang.String");
    }

    public final List n(String str, String str2, String str3) {
        AbstractC2546k.f(str);
        h();
        i();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return o(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
    
        r2 = r12.b().r();
        r12.B();
        r2.b("Read more than the max allowed conditional properties, ignoring extra", java.lang.Integer.valueOf(com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List o(java.lang.String r29, java.lang.String[] r30) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.o(java.lang.String, java.lang.String[]):java.util.List");
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x01ed: MOVE (r3 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:494), block:B:110:0x01ed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00eb A[Catch: all -> 0x0100, SQLiteException -> 0x0103, TryCatch #0 {all -> 0x0100, blocks: (B:29:0x00e5, B:31:0x00eb, B:33:0x0106, B:35:0x010a, B:36:0x011a, B:38:0x0120, B:39:0x0133, B:41:0x013f, B:43:0x0153, B:67:0x01fc, B:74:0x014c, B:77:0x01d8), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0106 A[Catch: all -> 0x0100, SQLiteException -> 0x0103, TRY_LEAVE, TryCatch #0 {all -> 0x0100, blocks: (B:29:0x00e5, B:31:0x00eb, B:33:0x0106, B:35:0x010a, B:36:0x011a, B:38:0x0120, B:39:0x0133, B:41:0x013f, B:43:0x0153, B:67:0x01fc, B:74:0x014c, B:77:0x01d8), top: B:2:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o0(java.lang.String r21, long r22, long r24, com.google.android.gms.measurement.internal.T5 r26) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.o0(java.lang.String, long, long, com.google.android.gms.measurement.internal.T5):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List p(java.lang.String r18, com.google.android.gms.measurement.internal.zzpc r19, int r20) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.p(java.lang.String, com.google.android.gms.measurement.internal.zzpc, int):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List q(java.lang.String r13) {
        /*
            r12 = this;
            z3.AbstractC2546k.f(r13)
            r12.h()
            r12.i()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r9 = "1000"
            r10 = 0
            android.database.sqlite.SQLiteDatabase r1 = r12.y0()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L85
            java.lang.String r2 = "user_attributes"
            java.lang.String r3 = "name"
            java.lang.String r4 = "origin"
            java.lang.String r5 = "set_timestamp"
            java.lang.String r6 = "value"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r5, r6}     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L85
            java.lang.String r4 = "app_id=?"
            java.lang.String[] r5 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L85
            java.lang.String r8 = "rowid"
            com.google.android.gms.measurement.internal.X2 r11 = r12.f16617a     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L85
            r11.B()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L85
            r6 = 0
            r7 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L85
            boolean r1 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            if (r1 == 0) goto L9d
        L3c:
            r1 = 0
            java.lang.String r5 = r10.getString(r1)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            r1 = 1
            java.lang.String r1 = r10.getString(r1)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            if (r1 != 0) goto L4a
            java.lang.String r1 = ""
        L4a:
            r4 = r1
            goto L52
        L4c:
            r0 = move-exception
            r13 = r0
            goto La3
        L4f:
            r0 = move-exception
            r3 = r13
            goto L88
        L52:
            r1 = 2
            long r6 = r10.getLong(r1)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            r1 = 3
            java.lang.Object r8 = r12.O0(r10, r1)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            if (r8 != 0) goto L71
            com.google.android.gms.measurement.internal.t2 r1 = r11.b()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            com.google.android.gms.measurement.internal.r2 r1 = r1.r()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            java.lang.String r2 = "Read invalid user property value, ignoring it. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.C1381t2.z(r13)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            r1.b(r2, r3)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            r3 = r13
            goto L7a
        L71:
            com.google.android.gms.measurement.internal.d6 r2 = new com.google.android.gms.measurement.internal.d6     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            r3 = r13
            r2.<init>(r3, r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L83
            r0.add(r2)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L83
        L7a:
            boolean r13 = r10.moveToNext()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L83
            if (r13 != 0) goto L81
            goto L9d
        L81:
            r13 = r3
            goto L3c
        L83:
            r0 = move-exception
            goto L88
        L85:
            r0 = move-exception
            r3 = r13
            r13 = r0
        L88:
            com.google.android.gms.measurement.internal.X2 r13 = r12.f16617a     // Catch: java.lang.Throwable -> L4c
            com.google.android.gms.measurement.internal.t2 r13 = r13.b()     // Catch: java.lang.Throwable -> L4c
            com.google.android.gms.measurement.internal.r2 r13 = r13.r()     // Catch: java.lang.Throwable -> L4c
            java.lang.String r1 = "Error querying user properties. appId"
            java.lang.Object r2 = com.google.android.gms.measurement.internal.C1381t2.z(r3)     // Catch: java.lang.Throwable -> L4c
            r13.c(r1, r2, r0)     // Catch: java.lang.Throwable -> L4c
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L4c
        L9d:
            if (r10 == 0) goto La2
            r10.close()
        La2:
            return r0
        La3:
            if (r10 == 0) goto La8
            r10.close()
        La8:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.q(java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a5, code lost:
    
        r0 = r8.b().r();
        r8.B();
        r0.b("Read more than the max allowed user properties, ignoring excess", java.lang.Integer.valueOf(com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF));
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0117 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List r(java.lang.String r19, java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.r(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x00ff, code lost:
    
        if (r3 == null) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0126 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(java.lang.String r27, java.lang.Long r28, java.lang.String r29, android.os.Bundle r30) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.s(java.lang.String, java.lang.Long, java.lang.String, android.os.Bundle):void");
    }

    public final void t() {
        i();
        y0().beginTransaction();
    }

    public final long t0(String str, com.google.android.gms.internal.measurement.U2 u22, String str2, Map map, r4.a0 a0Var, Long l5) {
        int delete;
        h();
        i();
        AbstractC2546k.l(u22);
        AbstractC2546k.f(str);
        X2 x22 = this.f16617a;
        if (x22.B().P(null, AbstractC1298h2.f16228N0)) {
            h();
            i();
            if (Z()) {
                W5 w5 = this.f15773b;
                long a5 = w5.P0().f16387f.a();
                long c5 = x22.d().c();
                long abs = Math.abs(c5 - a5);
                x22.B();
                if (abs > C1316k.r()) {
                    w5.P0().f16387f.b(c5);
                    h();
                    i();
                    if (Z() && (delete = y0().delete("upload_queue", P(), new String[0])) > 0) {
                        x22.b().v().b("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(delete));
                    }
                    if (x22.B().P(null, AbstractC1298h2.f16234Q0)) {
                        AbstractC2546k.f(str);
                        h();
                        i();
                        try {
                            int z5 = x22.B().z(str, AbstractC1298h2.f16201A);
                            if (z5 > 0) {
                                y0().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(z5)});
                            }
                        } catch (SQLiteException e5) {
                            this.f16617a.b().r().c("Error deleting over the limit queued batches. appId", C1381t2.z(str), e5);
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
            }
            byte[] g5 = u22.g();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("measurement_batch", g5);
            contentValues.put("upload_uri", str2);
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                while (true) {
                    sb.append((CharSequence) it.next());
                    if (!it.hasNext()) {
                        break;
                    }
                    sb.append((CharSequence) "\r\n");
                }
            }
            contentValues.put("upload_headers", sb.toString());
            contentValues.put("upload_type", Integer.valueOf(a0Var.a()));
            X2 x23 = this.f16617a;
            contentValues.put("creation_timestamp", Long.valueOf(x23.d().a()));
            contentValues.put("retry_count", (Integer) 0);
            if (l5 != null) {
                contentValues.put("associated_row_id", l5);
            }
            try {
                long insert = y0().insert("upload_queue", null, contentValues);
                if (insert != -1) {
                    return insert;
                }
                x23.b().r().b("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
                return -1L;
            } catch (SQLiteException e6) {
                this.f16617a.b().r().c("Error storing MeasurementBatch to upload_queue. appId", str, e6);
            }
        }
        return -1L;
    }

    public final void u(String str) {
        A N5;
        R("events_snapshot", str);
        Cursor cursor = null;
        try {
            try {
                cursor = y0().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursor.moveToFirst()) {
                    do {
                        String string = cursor.getString(0);
                        if (string != null && (N5 = N("events", str, string)) != null) {
                            S("events_snapshot", N5);
                        }
                    } while (cursor.moveToNext());
                }
            } catch (SQLiteException e5) {
                this.f16617a.b().r().c("Error creating snapshot. appId", C1381t2.z(str), e5);
            }
            if (cursor != null) {
                cursor.close();
            }
        } finally {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|2|3|4|(2:6|(3:8|10|11)(1:14))|15|16|(1:18)(2:21|22)|19|10|11|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ad, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b4, code lost:
    
        r3 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b5, code lost:
    
        r13.f16617a.b().r().d("Error inserting column. appId", com.google.android.gms.measurement.internal.C1381t2.z(r14), "first_open_count", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c8, code lost:
    
        r6 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final long u0(java.lang.String r14, java.lang.String r15) {
        /*
            r13 = this;
            z3.AbstractC2546k.f(r14)
            java.lang.String r1 = "first_open_count"
            z3.AbstractC2546k.f(r1)
            r13.h()
            r13.i()
            android.database.sqlite.SQLiteDatabase r2 = r13.y0()
            r2.beginTransaction()
            r3 = 0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            r0.<init>()     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            java.lang.String r5 = "select "
            r0.append(r5)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            r0.append(r1)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            java.lang.String r5 = " from app2 where app_id=?"
            r0.append(r5)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            java.lang.String[] r5 = new java.lang.String[]{r14}     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            r6 = -1
            long r8 = r13.r0(r0, r5, r6)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            java.lang.String r0 = "app2"
            java.lang.String r5 = "app_id"
            int r10 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r10 != 0) goto L78
            android.content.ContentValues r8 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            r8.<init>()     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            r8.put(r5, r14)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            r9 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            r8.put(r1, r9)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            java.lang.String r10 = "previous_install_count"
            r8.put(r10, r9)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            r9 = 0
            r10 = 5
            long r8 = r2.insertWithOnConflict(r0, r9, r8, r10)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            int r10 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r10 != 0) goto L77
            com.google.android.gms.measurement.internal.X2 r0 = r13.f16617a     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            com.google.android.gms.measurement.internal.t2 r0 = r0.b()     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            com.google.android.gms.measurement.internal.r2 r0 = r0.r()     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            java.lang.String r5 = "Failed to insert column (got -1). appId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.C1381t2.z(r14)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            r0.c(r5, r8, r1)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> L75
            goto Lc9
        L72:
            r0 = move-exception
            r14 = r0
            goto Lcd
        L75:
            r0 = move-exception
            goto Lb5
        L77:
            r8 = r3
        L78:
            android.content.ContentValues r10 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            r10.<init>()     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            r10.put(r5, r14)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            r11 = 1
            long r11 = r11 + r8
            java.lang.Long r5 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            r10.put(r1, r5)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            java.lang.String r5 = "app_id = ?"
            java.lang.String[] r11 = new java.lang.String[]{r14}     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            int r0 = r2.update(r0, r10, r5, r11)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            long r10 = (long) r0     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            int r0 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r0 != 0) goto Laf
            com.google.android.gms.measurement.internal.X2 r0 = r13.f16617a     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            com.google.android.gms.measurement.internal.t2 r0 = r0.b()     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            com.google.android.gms.measurement.internal.r2 r0 = r0.r()     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            java.lang.String r3 = "Failed to update column (got 0). appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.C1381t2.z(r14)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            r0.c(r3, r4, r1)     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            goto Lc9
        Lad:
            r0 = move-exception
            goto Lb4
        Laf:
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L72 android.database.sqlite.SQLiteException -> Lad
            r6 = r8
            goto Lc9
        Lb4:
            r3 = r8
        Lb5:
            com.google.android.gms.measurement.internal.X2 r5 = r13.f16617a     // Catch: java.lang.Throwable -> L72
            com.google.android.gms.measurement.internal.t2 r5 = r5.b()     // Catch: java.lang.Throwable -> L72
            com.google.android.gms.measurement.internal.r2 r5 = r5.r()     // Catch: java.lang.Throwable -> L72
            java.lang.String r6 = "Error inserting column. appId"
            java.lang.Object r14 = com.google.android.gms.measurement.internal.C1381t2.z(r14)     // Catch: java.lang.Throwable -> L72
            r5.d(r6, r14, r1, r0)     // Catch: java.lang.Throwable -> L72
            r6 = r3
        Lc9:
            r2.endTransaction()
            return r6
        Lcd:
            r2.endTransaction()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.u0(java.lang.String, java.lang.String):long");
    }

    public final void v(List list) {
        AbstractC2546k.l(list);
        h();
        i();
        StringBuilder sb = new StringBuilder("rowid in (");
        for (int i5 = 0; i5 < list.size(); i5++) {
            if (i5 != 0) {
                sb.append(",");
            }
            sb.append(((Long) list.get(i5)).longValue());
        }
        sb.append(")");
        int delete = y0().delete("raw_events", sb.toString(), null);
        if (delete != list.size()) {
            this.f16617a.b().r().c("Deleted fewer rows from raw events table than expected", Integer.valueOf(delete), Integer.valueOf(list.size()));
        }
    }

    public final long v0() {
        return r0("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    public final void w(Long l5) {
        h();
        i();
        AbstractC2546k.l(l5);
        X2 x22 = this.f16617a;
        if (x22.B().P(null, AbstractC1298h2.f16228N0)) {
            try {
                if (y0().delete("upload_queue", "rowid=?", new String[]{l5.toString()}) != 1) {
                    x22.b().w().a("Deleted fewer rows from upload_queue than expected");
                }
            } catch (SQLiteException e5) {
                this.f16617a.b().r().b("Failed to delete a MeasurementBatch in a upload_queue table", e5);
                throw e5;
            }
        }
    }

    public final long w0() {
        return r0("select max(timestamp) from raw_events", null, 0L);
    }

    public final void x() {
        i();
        y0().endTransaction();
    }

    public final long x0(String str) {
        AbstractC2546k.f(str);
        return r0("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    final void y(List list) {
        h();
        i();
        AbstractC2546k.l(list);
        AbstractC2546k.n(list.size());
        if (Z()) {
            String str = "(" + TextUtils.join(",", list) + ")";
            if (q0("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                this.f16617a.b().w().a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                y0().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e5) {
                this.f16617a.b().r().b("Error incrementing retry count. error", e5);
            }
        }
    }

    final SQLiteDatabase y0() {
        h();
        try {
            return this.f16585d.getWritableDatabase();
        } catch (SQLiteException e5) {
            this.f16617a.b().w().b("Error opening database", e5);
            throw e5;
        }
    }

    final void z(Long l5) {
        String str;
        h();
        i();
        AbstractC2546k.l(l5);
        X2 x22 = this.f16617a;
        if (x22.B().P(null, AbstractC1298h2.f16228N0) && Z()) {
            if (q0("SELECT COUNT(1) FROM upload_queue WHERE rowid = " + l5 + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                x22.b().w().a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase y02 = y0();
                if (x22.B().P(null, AbstractC1298h2.f16234Q0)) {
                    str = " SET retry_count = retry_count + 1, last_upload_timestamp = " + x22.d().a();
                } else {
                    str = " SET retry_count = retry_count + 1 ";
                }
                y02.execSQL("UPDATE upload_queue" + str + " WHERE rowid = " + l5 + " AND retry_count < 2147483647");
            } catch (SQLiteException e5) {
                this.f16617a.b().r().b("Error incrementing retry count. error", e5);
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x006a: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:107), block:B:27:0x006a */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle z0(java.lang.String r6) {
        /*
            r5 = this;
            r5.h()
            r5.i()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r5.y0()     // Catch: java.lang.Throwable -> L6c android.database.sqlite.SQLiteException -> L6e
            java.lang.String r2 = "select parameters from default_event_params where app_id=?"
            java.lang.String[] r3 = new java.lang.String[]{r6}     // Catch: java.lang.Throwable -> L6c android.database.sqlite.SQLiteException -> L6e
            android.database.Cursor r1 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L6c android.database.sqlite.SQLiteException -> L6e
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            if (r2 != 0) goto L2f
            com.google.android.gms.measurement.internal.X2 r6 = r5.f16617a     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            com.google.android.gms.measurement.internal.t2 r6 = r6.b()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            com.google.android.gms.measurement.internal.r2 r6 = r6.v()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            java.lang.String r2 = "Default event parameters not found"
            r6.a(r2)     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            goto L7f
        L2b:
            r6 = move-exception
            goto L6a
        L2d:
            r6 = move-exception
            goto L70
        L2f:
            r2 = 0
            byte[] r2 = r1.getBlob(r2)     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            com.google.android.gms.internal.measurement.K2 r3 = com.google.android.gms.internal.measurement.L2.J()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d java.io.IOException -> L55
            com.google.android.gms.internal.measurement.w5 r2 = com.google.android.gms.measurement.internal.b6.M(r3, r2)     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d java.io.IOException -> L55
            com.google.android.gms.internal.measurement.K2 r2 = (com.google.android.gms.internal.measurement.K2) r2     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d java.io.IOException -> L55
            com.google.android.gms.internal.measurement.Z4 r2 = r2.t()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d java.io.IOException -> L55
            com.google.android.gms.internal.measurement.L2 r2 = (com.google.android.gms.internal.measurement.L2) r2     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d java.io.IOException -> L55
            com.google.android.gms.measurement.internal.W5 r6 = r5.f15773b     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            r6.e()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            java.util.List r6 = r2.N()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            android.os.Bundle r6 = com.google.android.gms.measurement.internal.b6.r(r6)     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            r1.close()
            return r6
        L55:
            r2 = move-exception
            com.google.android.gms.measurement.internal.X2 r3 = r5.f16617a     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            com.google.android.gms.measurement.internal.t2 r3 = r3.b()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            com.google.android.gms.measurement.internal.r2 r3 = r3.r()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            java.lang.String r4 = "Failed to retrieve default event parameters. appId"
            java.lang.Object r6 = com.google.android.gms.measurement.internal.C1381t2.z(r6)     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            r3.c(r4, r6, r2)     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            goto L7f
        L6a:
            r0 = r1
            goto L85
        L6c:
            r6 = move-exception
            goto L85
        L6e:
            r6 = move-exception
            r1 = r0
        L70:
            com.google.android.gms.measurement.internal.X2 r2 = r5.f16617a     // Catch: java.lang.Throwable -> L2b
            com.google.android.gms.measurement.internal.t2 r2 = r2.b()     // Catch: java.lang.Throwable -> L2b
            com.google.android.gms.measurement.internal.r2 r2 = r2.r()     // Catch: java.lang.Throwable -> L2b
            java.lang.String r3 = "Error selecting default event parameters"
            r2.b(r3, r6)     // Catch: java.lang.Throwable -> L2b
        L7f:
            if (r1 == 0) goto L84
            r1.close()
        L84:
            return r0
        L85:
            if (r0 == 0) goto L8a
            r0.close()
        L8a:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1371s.z0(java.lang.String):android.os.Bundle");
    }
}
