package com.garena.opsysext.calendar;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.CalendarContract;
import android.util.Log;
import com.FF.voiceengine.FFVoiceConst;
import com.garena.opsysext.calendar.CalendarMgr;
import com.unity3d.player.UnityPlayer;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class CalendarMgr {
    private static final int DEFAULT_CALENDAR_COLOR_ARGB = -4587265;
    private static final String LOG_TAG = "OpSysExt.CalendarMgr";
    private static ICalendarMgrCallback _Callback;
    private static ThreadPoolExecutor _Executor = new ThreadPoolExecutor(0, 4, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());
    private static volatile String sDefaultCalendarColorArgb = null;
    private static volatile String sAppCalendarAccountName = "";

    private static class a extends Exception {
        private a() {
        }
    }

    private static class b extends Exception {
        b(String str) {
            super("invalid parameter: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        String f11825a;

        /* renamed from: b, reason: collision with root package name */
        long f11826b;

        /* renamed from: c, reason: collision with root package name */
        long f11827c;

        /* renamed from: d, reason: collision with root package name */
        int f11828d;

        /* renamed from: e, reason: collision with root package name */
        String f11829e;

        private c() {
            this.f11828d = 0;
        }
    }

    private static class d extends Exception {
        d(String str) {
            super("set reminders failed: " + str);
        }

        d(String str, Throwable th) {
            super("set reminders failed: " + str + "; " + CalendarMgr.exceptionDetail(th, "error"), th);
        }
    }

    public static /* synthetic */ void a(String str, long j5) {
        String throwableMessage;
        String str2;
        int i5 = 21;
        try {
            if (UnityPlayer.currentActivity == null) {
                str2 = "UnityPlayer.currentActivity is null";
                i5 = FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
            } else if (hasWriteCalendarPermission()) {
                if (str != null && str.length() != 0) {
                    if (UnityPlayer.currentActivity.getContentResolver().delete(ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, parseRequiredPositiveLongId(str, "eventId")), null, null) <= 0) {
                        str2 = null;
                        i5 = 3;
                    } else {
                        str2 = null;
                        i5 = 0;
                    }
                }
                str2 = null;
                i5 = 5;
            } else {
                str2 = null;
                i5 = 2;
            }
        } catch (b e5) {
            String message = e5.getMessage();
            Log.w(LOG_TAG, "deleteCalendarEvent", e5);
            str2 = message;
            i5 = 12;
        } catch (SecurityException e6) {
            throwableMessage = throwableMessage(e6, "SecurityException");
            Log.w(LOG_TAG, "deleteCalendarEvent", e6);
            str2 = throwableMessage;
        } catch (Exception e7) {
            throwableMessage = throwableMessage(e7, "error");
            Log.w(LOG_TAG, "deleteCalendarEvent", e7);
            str2 = throwableMessage;
        }
        sendVoidResult(i5, str2, j5);
    }

    public static void addCalendarEvent(final long j5, final String str) {
        _Executor.execute(new Runnable() { // from class: S2.d
            @Override // java.lang.Runnable
            public final void run() {
                CalendarMgr.c(str, j5);
            }
        });
    }

    private static void applyRecurrenceToEventObject(JSONObject jSONObject, String str) throws Exception {
        jSONObject.put("recurrenceInterval", 0);
        jSONObject.put("recurrencePeriod", 0);
        jSONObject.put("recurrenceUntilEpochSec", 0L);
        jSONObject.put("recurrenceCount", 0);
        if (str == null || str.length() == 0) {
            return;
        }
        for (String str2 : str.split(";")) {
            String[] split = str2.split("=", 2);
            if (split.length == 2) {
                String str3 = split[0];
                String str4 = split[1];
                if ("FREQ".equalsIgnoreCase(str3)) {
                    if ("DAILY".equalsIgnoreCase(str4)) {
                        jSONObject.put("recurrencePeriod", 1);
                    } else if ("WEEKLY".equalsIgnoreCase(str4)) {
                        jSONObject.put("recurrencePeriod", 2);
                    } else if ("MONTHLY".equalsIgnoreCase(str4)) {
                        jSONObject.put("recurrencePeriod", 3);
                    } else if ("YEARLY".equalsIgnoreCase(str4)) {
                        jSONObject.put("recurrencePeriod", 4);
                    }
                } else if ("INTERVAL".equalsIgnoreCase(str3)) {
                    jSONObject.put("recurrenceInterval", parseSafeInt(str4));
                } else if ("COUNT".equalsIgnoreCase(str3)) {
                    jSONObject.put("recurrenceCount", parseSafeInt(str4));
                } else if ("UNTIL".equalsIgnoreCase(str3)) {
                    jSONObject.put("recurrenceUntilEpochSec", parseUtcUntil(str4));
                }
            }
        }
    }

    private static Uri asSyncAdapter(Uri uri, String str, String str2) {
        return uri.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", str).appendQueryParameter("account_type", str2).build();
    }

    public static /* synthetic */ void b(String str, long j5) {
        String throwableMessage;
        String str2;
        String str3 = "";
        int i5 = 21;
        try {
            if (UnityPlayer.currentActivity == null) {
                str2 = "UnityPlayer.currentActivity is null";
                i5 = FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
            } else {
                if (hasWriteCalendarPermission()) {
                    if (str == null) {
                        str = "{}";
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    String optionalString = getOptionalString(jSONObject, "displayName", "");
                    if (optionalString.length() == 0) {
                        i5 = 8;
                    } else {
                        ContentResolver contentResolver = UnityPlayer.currentActivity.getContentResolver();
                        String requiredAppCalendarAccountName = getRequiredAppCalendarAccountName();
                        int parseColorArgb = parseColorArgb(getOptionalString(jSONObject, "colorArgb", ""));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("account_name", requiredAppCalendarAccountName);
                        contentValues.put("account_type", "LOCAL");
                        contentValues.put("name", optionalString);
                        contentValues.put("calendar_displayName", optionalString);
                        contentValues.put("calendar_color", Integer.valueOf(parseColorArgb));
                        contentValues.put("calendar_access_level", (Integer) 700);
                        contentValues.put("ownerAccount", requiredAppCalendarAccountName);
                        contentValues.put("sync_events", (Integer) 1);
                        contentValues.put("visible", (Integer) 1);
                        contentValues.put("calendar_timezone", TimeZone.getDefault().getID());
                        Uri insert = contentResolver.insert(asSyncAdapter(CalendarContract.Calendars.CONTENT_URI, requiredAppCalendarAccountName, "LOCAL"), contentValues);
                        if (insert == null) {
                            str2 = "insert calendar returned null";
                        } else {
                            str3 = String.valueOf(ContentUris.parseId(insert));
                            i5 = 0;
                        }
                    }
                } else {
                    i5 = 2;
                }
                str2 = null;
            }
        } catch (b e5) {
            throwableMessage = e5.getMessage();
            Log.w(LOG_TAG, "createAppCalendar", e5);
            i5 = 12;
            str2 = throwableMessage;
            sendStringResult(i5, str2, j5, str3);
        } catch (SecurityException e6) {
            throwableMessage = throwableMessage(e6, "SecurityException");
            Log.w(LOG_TAG, "createAppCalendar", e6);
            str2 = throwableMessage;
            sendStringResult(i5, str2, j5, str3);
        } catch (JSONException e7) {
            throwableMessage = throwableMessage(e7, "error");
            Log.w(LOG_TAG, "createAppCalendar", e7);
            i5 = 20;
            str2 = throwableMessage;
            sendStringResult(i5, str2, j5, str3);
        } catch (Exception e8) {
            throwableMessage = throwableMessage(e8, "error");
            Log.w(LOG_TAG, "createAppCalendar", e8);
            str2 = throwableMessage;
            sendStringResult(i5, str2, j5, str3);
        }
        sendStringResult(i5, str2, j5, str3);
    }

    private static ContentValues buildEventValues(JSONObject jSONObject, long j5) throws Exception {
        return buildEventValues(jSONObject, j5, true);
    }

    private static String buildRecurrenceRule(JSONObject jSONObject) throws b {
        String str;
        if (jSONObject == null) {
            return "";
        }
        int optionalInt = getOptionalInt(jSONObject, "recurrenceInterval", 0);
        int optionalInt2 = getOptionalInt(jSONObject, "recurrencePeriod", 0);
        int optionalInt3 = getOptionalInt(jSONObject, "recurrenceCount", 0);
        long optionalLong = getOptionalLong(jSONObject, "recurrenceUntilEpochSec", 0L);
        if (optionalInt < 0 || optionalInt2 < 0 || optionalInt3 < 0 || optionalLong < 0) {
            throw new b("recurrence");
        }
        if (optionalInt == 0 && optionalInt2 == 0 && optionalInt3 == 0 && optionalLong == 0) {
            return "";
        }
        if (optionalInt <= 0 || optionalInt2 <= 0 || (optionalInt3 > 0 && optionalLong > 0)) {
            throw new b("recurrence");
        }
        if (optionalInt2 == 1) {
            str = "DAILY";
        } else if (optionalInt2 == 2) {
            str = "WEEKLY";
        } else if (optionalInt2 == 3) {
            str = "MONTHLY";
        } else {
            if (optionalInt2 != 4) {
                throw new b("recurrencePeriod");
            }
            str = "YEARLY";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("FREQ=");
        sb.append(str);
        sb.append(";INTERVAL=");
        sb.append(optionalInt);
        if (optionalInt3 > 0) {
            sb.append(";COUNT=");
            sb.append(optionalInt3);
        } else if (optionalLong > 0) {
            sb.append(";UNTIL=");
            sb.append(formatUtcUntil(optionalLong));
        }
        return sb.toString();
    }

    public static /* synthetic */ void c(String str, long j5) {
        String str2 = "";
        int i5 = 21;
        String str3 = null;
        try {
            try {
                if (UnityPlayer.currentActivity == null) {
                    str3 = "UnityPlayer.currentActivity is null";
                    i5 = FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
                } else if (hasWriteCalendarPermission()) {
                    ContentResolver contentResolver = UnityPlayer.currentActivity.getContentResolver();
                    if (str == null) {
                        str = "{}";
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    long parseOptionalCalendarId = parseOptionalCalendarId(contentResolver, jSONObject);
                    if (parseOptionalCalendarId < 0) {
                        i5 = 10;
                    } else {
                        ContentValues buildEventValues = buildEventValues(jSONObject, parseOptionalCalendarId);
                        if (buildEventValues == null) {
                            str3 = "invalid time range";
                            i5 = 9;
                        } else {
                            TreeSet<Integer> parseNotifyBeforeMins = parseNotifyBeforeMins(jSONObject);
                            Uri insert = contentResolver.insert(CalendarContract.Events.CONTENT_URI, buildEventValues);
                            if (insert == null) {
                                str3 = "insert returned null";
                            } else {
                                long parseId = ContentUris.parseId(insert);
                                try {
                                    syncEventReminders(contentResolver, parseId, parseNotifyBeforeMins);
                                    str2 = String.valueOf(parseId);
                                    i5 = 0;
                                } catch (d e5) {
                                    cleanupCreatedEventAfterReminderFailure(contentResolver, parseId);
                                    throw e5;
                                }
                            }
                        }
                    }
                } else {
                    i5 = 2;
                }
            } catch (d e6) {
                str3 = e6.getMessage();
                Log.w(LOG_TAG, "addCalendarEvent", e6);
            }
        } catch (a e7) {
            Log.w(LOG_TAG, "addCalendarEvent", e7);
            i5 = 4;
        } catch (b e8) {
            str3 = e8.getMessage();
            Log.w(LOG_TAG, "addCalendarEvent", e8);
            i5 = 12;
        } catch (SecurityException e9) {
            str3 = throwableMessage(e9, "SecurityException");
            Log.w(LOG_TAG, "addCalendarEvent", e9);
        } catch (JSONException e10) {
            str3 = throwableMessage(e10, "error");
            Log.w(LOG_TAG, "addCalendarEvent", e10);
            i5 = 20;
        } catch (Exception e11) {
            str3 = throwableMessage(e11, "error");
            Log.w(LOG_TAG, "addCalendarEvent", e11);
        }
        sendStringResult(i5, str3, j5, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean calendarExists(android.content.ContentResolver r7, long r8) {
        /*
            android.net.Uri r0 = android.provider.CalendarContract.Calendars.CONTENT_URI
            android.net.Uri r2 = android.content.ContentUris.withAppendedId(r0, r8)
            r8 = 0
            java.lang.String r9 = "_id"
            java.lang.String[] r3 = new java.lang.String[]{r9}     // Catch: java.lang.Throwable -> L1f
            r5 = 0
            r6 = 0
            r4 = 0
            r1 = r7
            android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L1f
            if (r8 == 0) goto L22
            boolean r7 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L1f
            if (r7 == 0) goto L22
            r7 = 1
            goto L23
        L1f:
            r0 = move-exception
            r7 = r0
            goto L29
        L22:
            r7 = 0
        L23:
            if (r8 == 0) goto L28
            r8.close()
        L28:
            return r7
        L29:
            if (r8 == 0) goto L2e
            r8.close()
        L2e:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.opsysext.calendar.CalendarMgr.calendarExists(android.content.ContentResolver, long):boolean");
    }

    private static void cleanupCreatedEventAfterReminderFailure(ContentResolver contentResolver, long j5) {
        try {
            if (contentResolver.delete(ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, j5), null, null) <= 0) {
                Log.w(LOG_TAG, "cleanupCreatedEventAfterReminderFailure deleted no rows, eventId=" + j5);
            }
        } catch (Exception e5) {
            Log.w(LOG_TAG, "cleanupCreatedEventAfterReminderFailure failed, eventId=" + j5, e5);
        }
    }

    private static String colorToArgbString(int i5) {
        return String.format(Locale.US, "#%08X", Integer.valueOf(i5));
    }

    public static void createAppCalendar(final long j5, final String str) {
        _Executor.execute(new Runnable() { // from class: S2.f
            @Override // java.lang.Runnable
            public final void run() {
                CalendarMgr.b(str, j5);
            }
        });
    }

    private static String cursorRowToEventJson(ContentResolver contentResolver, Cursor cursor) throws Exception {
        return cursorRowToEventObject(contentResolver, cursor).toString();
    }

    private static JSONObject cursorRowToEventObject(ContentResolver contentResolver, Cursor cursor) throws Exception {
        long j5 = cursor.getLong(cursor.getColumnIndexOrThrow("_id"));
        long j6 = cursor.getLong(cursor.getColumnIndexOrThrow("calendar_id"));
        String safeGetString = safeGetString(cursor, "title");
        String safeGetString2 = safeGetString(cursor, "description");
        long j7 = cursor.getLong(cursor.getColumnIndexOrThrow("dtstart"));
        int columnIndex = cursor.getColumnIndex("dtend");
        long j8 = (columnIndex < 0 || cursor.isNull(columnIndex)) ? j7 : cursor.getLong(columnIndex);
        if (j8 == j7) {
            long parseEventDurationSec = parseEventDurationSec(safeGetString(cursor, "duration"));
            if (parseEventDurationSec > 0) {
                j8 = j7 + (parseEventDurationSec * 1000);
            }
        }
        int columnIndex2 = cursor.getColumnIndex("customAppUri");
        String string = (columnIndex2 < 0 || cursor.isNull(columnIndex2)) ? "" : cursor.getString(columnIndex2);
        int columnIndex3 = cursor.getColumnIndex("customAppPackage");
        String string2 = (columnIndex3 < 0 || cursor.isNull(columnIndex3)) ? "" : cursor.getString(columnIndex3);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("title", safeGetString);
        if (safeGetString2 == null) {
            safeGetString2 = "";
        }
        jSONObject.put("content", safeGetString2);
        jSONObject.put("deeplink", string);
        jSONObject.put("deeplinkToApp", string2);
        jSONObject.put("startEpochSec", j7 / 1000);
        jSONObject.put("endEpochSec", j8 / 1000);
        jSONObject.put("notifyBeforeMins", queryNotifyBeforeMins(contentResolver, j5));
        jSONObject.put("calendarId", String.valueOf(j6));
        jSONObject.put("eventId", String.valueOf(j5));
        applyRecurrenceToEventObject(jSONObject, safeGetString(cursor, "rrule"));
        return jSONObject;
    }

    private static JSONObject cursorRowToInstanceObject(Cursor cursor) throws Exception {
        JSONObject jSONObject = new JSONObject();
        long j5 = cursor.getLong(cursor.getColumnIndexOrThrow("event_id"));
        long j6 = cursor.getLong(cursor.getColumnIndexOrThrow("calendar_id"));
        long j7 = cursor.getLong(cursor.getColumnIndexOrThrow("begin")) / 1000;
        long j8 = cursor.getLong(cursor.getColumnIndexOrThrow("end")) / 1000;
        jSONObject.put("eventId", String.valueOf(j5));
        jSONObject.put("instanceId", j5 + ":" + j7);
        jSONObject.put("calendarId", String.valueOf(j6));
        jSONObject.put("instanceStartEpochSec", j7);
        jSONObject.put("instanceEndEpochSec", j8);
        return jSONObject;
    }

    public static /* synthetic */ void d(String str, String str2, long j5) {
        long j6;
        int i5 = 12;
        String str3 = null;
        try {
            if (UnityPlayer.currentActivity == null) {
                str3 = "UnityPlayer.currentActivity is null";
                i5 = FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
            } else if (hasWriteCalendarPermission()) {
                if (str != null && str.length() != 0) {
                    ContentResolver contentResolver = UnityPlayer.currentActivity.getContentResolver();
                    long parseRequiredPositiveLongId = parseRequiredPositiveLongId(str, "eventId");
                    Uri withAppendedId = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, parseRequiredPositiveLongId);
                    JSONObject jSONObject = new JSONObject(str2 == null ? "{}" : str2);
                    String optionalString = getOptionalString(jSONObject, "calendarId", "");
                    boolean z5 = optionalString.length() > 0;
                    ContentValues buildEventValues = buildEventValues(jSONObject, z5 ? parseExistingCalendarId(contentResolver, optionalString) : 0L, z5);
                    if (buildEventValues == null) {
                        str3 = "invalid time range";
                        i5 = 9;
                    } else {
                        TreeSet<Integer> parseNotifyBeforeMins = parseNotifyBeforeMins(jSONObject);
                        if (contentResolver.update(withAppendedId, buildEventValues, null, null) <= 0) {
                            str3 = "invalid parameter: eventId";
                        } else {
                            syncEventReminders(contentResolver, parseRequiredPositiveLongId, parseNotifyBeforeMins);
                            i5 = 0;
                        }
                    }
                }
                i5 = 5;
            } else {
                i5 = 2;
            }
        } catch (a e5) {
            Log.w(LOG_TAG, "updateCalendarEvent", e5);
            i5 = 4;
        } catch (b e6) {
            str3 = e6.getMessage();
            Log.w(LOG_TAG, "updateCalendarEvent", e6);
        } catch (d e7) {
            str3 = e7.getMessage();
            Log.w(LOG_TAG, "updateCalendarEvent", e7);
            j6 = j5;
            i5 = 21;
            sendVoidResult(i5, str3, j6);
        } catch (SecurityException e8) {
            str3 = throwableMessage(e8, "SecurityException");
            Log.w(LOG_TAG, "updateCalendarEvent", e8);
            j6 = j5;
            i5 = 21;
            sendVoidResult(i5, str3, j6);
        } catch (JSONException e9) {
            str3 = throwableMessage(e9, "error");
            Log.w(LOG_TAG, "updateCalendarEvent", e9);
            i5 = 20;
        } catch (Exception e10) {
            str3 = throwableMessage(e10, "error");
            Log.w(LOG_TAG, "updateCalendarEvent", e10);
            j6 = j5;
            i5 = 21;
            sendVoidResult(i5, str3, j6);
        }
        j6 = j5;
        sendVoidResult(i5, str3, j6);
    }

    public static void deleteAppCalendar(final long j5, final String str) {
        _Executor.execute(new Runnable() { // from class: S2.i
            @Override // java.lang.Runnable
            public final void run() {
                CalendarMgr.g(str, j5);
            }
        });
    }

    public static void deleteCalendarEvent(final long j5, final String str) {
        _Executor.execute(new Runnable() { // from class: S2.e
            @Override // java.lang.Runnable
            public final void run() {
                CalendarMgr.a(str, j5);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c1, code lost:
    
        if (r7 == null) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void e(long r15) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.opsysext.calendar.CalendarMgr.e(long):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String exceptionDetail(Throwable th, String str) {
        if (th == null) {
            return str;
        }
        String message = th.getMessage();
        if (message == null || message.length() == 0) {
            return th.getClass().getSimpleName();
        }
        return th.getClass().getSimpleName() + ": " + message;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b3, code lost:
    
        if (r5 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0096, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0094, code lost:
    
        if (r5 == null) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void f(java.lang.String r10, long r11) {
        /*
            java.lang.String r0 = "error"
            java.lang.String r1 = "getAllEventsAndOccurrencesInAppCalendar"
            java.lang.String r2 = "OpSysExt.CalendarMgr"
            java.lang.String r3 = "{\"items\":[]}"
            r4 = 1000(0x3e8, float:1.401E-42)
            r5 = 0
            android.app.Activity r6 = com.unity3d.player.UnityPlayer.currentActivity     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16 org.json.JSONException -> L19 java.lang.SecurityException -> L1c
            if (r6 != 0) goto L1f
            java.lang.String r10 = "UnityPlayer.currentActivity is null"
            goto L87
        L13:
            r10 = move-exception
            goto Lba
        L16:
            r10 = move-exception
            goto L8d
        L19:
            r10 = move-exception
            goto L9b
        L1c:
            r10 = move-exception
            goto Laa
        L1f:
            boolean r6 = hasReadCalendarPermission()     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16 org.json.JSONException -> L19 java.lang.SecurityException -> L1c
            if (r6 != 0) goto L29
            r4 = 1
            r10 = r5
            goto L87
        L29:
            android.app.Activity r6 = com.unity3d.player.UnityPlayer.currentActivity     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16 org.json.JSONException -> L19 java.lang.SecurityException -> L1c
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16 org.json.JSONException -> L19 java.lang.SecurityException -> L1c
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16 org.json.JSONException -> L19 java.lang.SecurityException -> L1c
            if (r10 != 0) goto L35
            java.lang.String r10 = "{}"
        L35:
            r7.<init>(r10)     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16 org.json.JSONException -> L19 java.lang.SecurityException -> L1c
            com.garena.opsysext.calendar.CalendarMgr$c r10 = parseQueryParams(r7)     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16 org.json.JSONException -> L19 java.lang.SecurityException -> L1c
            int r7 = r10.f11828d     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16 org.json.JSONException -> L19 java.lang.SecurityException -> L1c
            if (r7 == 0) goto L44
            java.lang.String r10 = r10.f11829e     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16 org.json.JSONException -> L19 java.lang.SecurityException -> L1c
            r4 = r7
            goto L87
        L44:
            android.database.Cursor r10 = queryInstancesCursor(r6, r10)     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16 org.json.JSONException -> L19 java.lang.SecurityException -> L1c
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5c org.json.JSONException -> L61 java.lang.SecurityException -> L65
            r6.<init>()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5c org.json.JSONException -> L61 java.lang.SecurityException -> L65
            if (r10 != 0) goto L69
            java.lang.String r5 = "query returned null: event occurrences"
            r4 = 21
        L53:
            r9 = r5
            r5 = r10
            r10 = r9
            goto L87
        L57:
            r11 = move-exception
            r5 = r10
            r10 = r11
            goto Lba
        L5c:
            r5 = move-exception
            r9 = r5
            r5 = r10
            r10 = r9
            goto L8d
        L61:
            r4 = move-exception
            r5 = r10
            r10 = r4
            goto L9b
        L65:
            r0 = move-exception
            r5 = r10
            r10 = r0
            goto Laa
        L69:
            boolean r7 = r10.moveToNext()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5c org.json.JSONException -> L61 java.lang.SecurityException -> L65
            if (r7 == 0) goto L77
            org.json.JSONObject r7 = cursorRowToInstanceObject(r10)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5c org.json.JSONException -> L61 java.lang.SecurityException -> L65
            r6.put(r7)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5c org.json.JSONException -> L61 java.lang.SecurityException -> L65
            goto L69
        L77:
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5c org.json.JSONException -> L61 java.lang.SecurityException -> L65
            r7.<init>()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5c org.json.JSONException -> L61 java.lang.SecurityException -> L65
            java.lang.String r8 = "items"
            r7.put(r8, r6)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5c org.json.JSONException -> L61 java.lang.SecurityException -> L65
            java.lang.String r3 = r7.toString()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5c org.json.JSONException -> L61 java.lang.SecurityException -> L65
            r4 = 0
            goto L53
        L87:
            if (r5 == 0) goto Lb6
            r5.close()
            goto Lb6
        L8d:
            java.lang.String r0 = throwableMessage(r10, r0)     // Catch: java.lang.Throwable -> L13
            android.util.Log.w(r2, r1, r10)     // Catch: java.lang.Throwable -> L13
            if (r5 == 0) goto L99
        L96:
            r5.close()
        L99:
            r10 = r0
            goto Lb6
        L9b:
            java.lang.String r0 = throwableMessage(r10, r0)     // Catch: java.lang.Throwable -> L13
            android.util.Log.w(r2, r1, r10)     // Catch: java.lang.Throwable -> L13
            if (r5 == 0) goto La7
            r5.close()
        La7:
            r4 = 20
            goto L99
        Laa:
            java.lang.String r0 = "SecurityException"
            java.lang.String r0 = throwableMessage(r10, r0)     // Catch: java.lang.Throwable -> L13
            android.util.Log.w(r2, r1, r10)     // Catch: java.lang.Throwable -> L13
            if (r5 == 0) goto L99
            goto L96
        Lb6:
            sendStringResult(r4, r10, r11, r3)
            return
        Lba:
            if (r5 == 0) goto Lbf
            r5.close()
        Lbf:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.opsysext.calendar.CalendarMgr.f(java.lang.String, long):void");
    }

    private static String formatEventDuration(long j5) {
        if (j5 <= 0) {
            return "PT0S";
        }
        long j6 = j5 / 86400;
        long j7 = j5 % 86400;
        long j8 = j7 / 3600;
        long j9 = j7 % 3600;
        long j10 = j9 / 60;
        long j11 = j9 % 60;
        StringBuilder sb = new StringBuilder("P");
        if (j6 > 0) {
            sb.append(j6);
            sb.append("D");
        }
        if (j8 > 0 || j10 > 0 || j11 > 0 || j6 == 0) {
            sb.append("T");
            if (j8 > 0) {
                sb.append(j8);
                sb.append("H");
            }
            if (j10 > 0) {
                sb.append(j10);
                sb.append("M");
            }
            if (j11 > 0 || (j8 == 0 && j10 == 0)) {
                sb.append(j11);
                sb.append("S");
            }
        }
        return sb.toString();
    }

    private static String formatUtcUntil(long j5) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(new Date(j5 * 1000));
    }

    public static /* synthetic */ void g(String str, long j5) {
        String throwableMessage;
        String str2;
        int i5 = 21;
        try {
            if (UnityPlayer.currentActivity == null) {
                str2 = "UnityPlayer.currentActivity is null";
                i5 = FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
            } else if (hasWriteCalendarPermission()) {
                if (str != null && str.length() != 0) {
                    if (UnityPlayer.currentActivity.getContentResolver().delete(ContentUris.withAppendedId(CalendarContract.Calendars.CONTENT_URI, parseRequiredPositiveLongId(str, "calendarId")), null, null) <= 0) {
                        str2 = null;
                        i5 = 4;
                    } else {
                        str2 = null;
                        i5 = 0;
                    }
                }
                str2 = null;
                i5 = 6;
            } else {
                str2 = null;
                i5 = 2;
            }
        } catch (b e5) {
            String message = e5.getMessage();
            Log.w(LOG_TAG, "deleteAppCalendar", e5);
            str2 = message;
            i5 = 12;
        } catch (SecurityException e6) {
            throwableMessage = throwableMessage(e6, "SecurityException");
            Log.w(LOG_TAG, "deleteAppCalendar", e6);
            str2 = throwableMessage;
        } catch (Exception e7) {
            throwableMessage = throwableMessage(e7, "error");
            Log.w(LOG_TAG, "deleteAppCalendar", e7);
            str2 = throwableMessage;
        }
        sendVoidResult(i5, str2, j5);
    }

    public static void getAllAppCalendars(final long j5) {
        _Executor.execute(new Runnable() { // from class: S2.c
            @Override // java.lang.Runnable
            public final void run() {
                CalendarMgr.e(j5);
            }
        });
    }

    public static void getAllEventsAndOccurrencesInAppCalendar(final long j5, final String str) {
        _Executor.execute(new Runnable() { // from class: S2.j
            @Override // java.lang.Runnable
            public final void run() {
                CalendarMgr.f(str, j5);
            }
        });
    }

    public static void getCalendarEvent(final long j5, final String str) {
        _Executor.execute(new Runnable() { // from class: S2.h
            @Override // java.lang.Runnable
            public final void run() {
                CalendarMgr.i(str, j5);
            }
        });
    }

    public static String getDefaultCalendarColorArgb() {
        return sDefaultCalendarColorArgb;
    }

    private static boolean getOptionalBoolean(JSONObject jSONObject, String str, boolean z5) throws b {
        if (!hasJsonValue(jSONObject, str)) {
            return z5;
        }
        Object opt = jSONObject.opt(str);
        if (opt instanceof Boolean) {
            return ((Boolean) opt).booleanValue();
        }
        throw new b(str);
    }

    private static int getOptionalInt(JSONObject jSONObject, String str, int i5) throws b {
        if (!hasJsonValue(jSONObject, str)) {
            return i5;
        }
        Object opt = jSONObject.opt(str);
        if (opt instanceof Number) {
            Number number = (Number) opt;
            if (isIntegralNumber(number)) {
                return number.intValue();
            }
        }
        throw new b(str);
    }

    private static long getOptionalLong(JSONObject jSONObject, String str, long j5) throws b {
        if (!hasJsonValue(jSONObject, str)) {
            return j5;
        }
        Object opt = jSONObject.opt(str);
        if (opt instanceof Number) {
            Number number = (Number) opt;
            if (isIntegralNumber(number)) {
                return number.longValue();
            }
        }
        throw new b(str);
    }

    private static String getOptionalString(JSONObject jSONObject, String str, String str2) throws b {
        if (!hasJsonValue(jSONObject, str)) {
            return str2;
        }
        Object opt = jSONObject.opt(str);
        if (opt instanceof String) {
            return (String) opt;
        }
        throw new b(str);
    }

    private static String getRequiredAppCalendarAccountName() throws b {
        String trim = sAppCalendarAccountName == null ? "" : sAppCalendarAccountName.trim();
        if (trim.length() != 0) {
            return trim;
        }
        throw new b("AndroidAppCalendarAccountIdentifier");
    }

    private static long getRequiredLong(JSONObject jSONObject, String str) throws b {
        if (!hasJsonValue(jSONObject, str)) {
            throw new b(str);
        }
        Object opt = jSONObject.opt(str);
        if (opt instanceof Number) {
            Number number = (Number) opt;
            if (isIntegralNumber(number)) {
                return number.longValue();
            }
        }
        throw new b(str);
    }

    public static /* synthetic */ void h(String str, long j5) {
        String throwableMessage;
        String str2;
        int i5 = 21;
        try {
        } catch (b e5) {
            String message = e5.getMessage();
            Log.w(LOG_TAG, "updateAppCalendar", e5);
            str2 = message;
        } catch (SecurityException e6) {
            throwableMessage = throwableMessage(e6, "SecurityException");
            Log.w(LOG_TAG, "updateAppCalendar", e6);
            str2 = throwableMessage;
            sendVoidResult(i5, str2, j5);
        } catch (JSONException e7) {
            throwableMessage = throwableMessage(e7, "error");
            Log.w(LOG_TAG, "updateAppCalendar", e7);
            i5 = 20;
            str2 = throwableMessage;
            sendVoidResult(i5, str2, j5);
        } catch (Exception e8) {
            throwableMessage = throwableMessage(e8, "error");
            Log.w(LOG_TAG, "updateAppCalendar", e8);
            str2 = throwableMessage;
            sendVoidResult(i5, str2, j5);
        }
        if (UnityPlayer.currentActivity == null) {
            str2 = "UnityPlayer.currentActivity is null";
            i5 = FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
        } else if (hasWriteCalendarPermission()) {
            if (str == null) {
                str = "{}";
            }
            JSONObject jSONObject = new JSONObject(str);
            String optionalString = getOptionalString(jSONObject, "calendarId", "");
            if (optionalString.length() == 0) {
                str2 = null;
                i5 = 7;
            } else {
                ContentResolver contentResolver = UnityPlayer.currentActivity.getContentResolver();
                Uri withAppendedId = ContentUris.withAppendedId(CalendarContract.Calendars.CONTENT_URI, parseRequiredPositiveLongId(optionalString, "calendarId"));
                ContentValues contentValues = new ContentValues();
                String optionalString2 = getOptionalString(jSONObject, "displayName", "");
                if (optionalString2.length() > 0) {
                    contentValues.put("calendar_displayName", optionalString2);
                    contentValues.put("name", optionalString2);
                }
                String optionalString3 = getOptionalString(jSONObject, "colorArgb", "");
                if (optionalString3.length() > 0) {
                    contentValues.put("calendar_color", Integer.valueOf(parseColorArgb(optionalString3)));
                }
                if (contentValues.size() == 0) {
                    str2 = "invalid parameter: displayName/colorArgb";
                    i5 = 12;
                } else if (contentResolver.update(withAppendedId, contentValues, null, null) <= 0) {
                    str2 = null;
                    i5 = 4;
                } else {
                    str2 = null;
                    i5 = 0;
                }
            }
        } else {
            str2 = null;
            i5 = 2;
        }
        sendVoidResult(i5, str2, j5);
    }

    private static boolean hasJsonValue(JSONObject jSONObject, String str) {
        return (jSONObject == null || !jSONObject.has(str) || jSONObject.isNull(str)) ? false : true;
    }

    private static boolean hasReadCalendarPermission() {
        int checkSelfPermission;
        if (UnityPlayer.currentActivity == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        checkSelfPermission = UnityPlayer.currentActivity.checkSelfPermission("android.permission.READ_CALENDAR");
        return checkSelfPermission == 0;
    }

    private static boolean hasWriteCalendarPermission() {
        int checkSelfPermission;
        if (UnityPlayer.currentActivity == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        checkSelfPermission = UnityPlayer.currentActivity.checkSelfPermission("android.permission.WRITE_CALENDAR");
        return checkSelfPermission == 0;
    }

    public static /* synthetic */ void i(String str, long j5) {
        String throwableMessage;
        String str2;
        int i5;
        String str3 = "";
        int i6 = FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
        try {
            if (UnityPlayer.currentActivity == null) {
                str2 = "UnityPlayer.currentActivity is null";
            } else {
                String str4 = null;
                if (hasReadCalendarPermission()) {
                    if (str != null && str.length() != 0) {
                        ContentResolver contentResolver = UnityPlayer.currentActivity.getContentResolver();
                        Cursor query = contentResolver.query(ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, parseRequiredPositiveLongId(str, "eventId")), null, null, null, null);
                        if (query == null) {
                            str4 = "query returned null: event";
                            i5 = 21;
                        } else {
                            try {
                                if (query.moveToFirst()) {
                                    str3 = cursorRowToEventJson(contentResolver, query);
                                    i5 = 0;
                                } else {
                                    i5 = 3;
                                }
                            } finally {
                            }
                        }
                        if (query != null) {
                            query.close();
                        }
                        i6 = i5;
                    }
                    i6 = 5;
                } else {
                    i6 = 1;
                }
                str2 = str4;
            }
        } catch (b e5) {
            throwableMessage = e5.getMessage();
            Log.w(LOG_TAG, "getCalendarEvent", e5);
            i6 = 12;
            str2 = throwableMessage;
            sendEventJsonResult(i6, str2, j5, str3);
        } catch (SecurityException e6) {
            throwableMessage = throwableMessage(e6, "SecurityException");
            Log.w(LOG_TAG, "getCalendarEvent", e6);
            str2 = throwableMessage;
            sendEventJsonResult(i6, str2, j5, str3);
        } catch (Exception e7) {
            throwableMessage = throwableMessage(e7, "error");
            Log.w(LOG_TAG, "getCalendarEvent", e7);
            str2 = throwableMessage;
            sendEventJsonResult(i6, str2, j5, str3);
        }
        sendEventJsonResult(i6, str2, j5, str3);
    }

    private static boolean isIntegralNumber(Number number) {
        if (number == null) {
            return false;
        }
        double doubleValue = number.doubleValue();
        return (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue) || doubleValue != Math.rint(doubleValue)) ? false : true;
    }

    private static int parseColorArgb(String str) throws b {
        if (str == null || str.length() == 0) {
            if (sDefaultCalendarColorArgb == null || sDefaultCalendarColorArgb.length() <= 0) {
                return DEFAULT_CALENDAR_COLOR_ARGB;
            }
            str = sDefaultCalendarColorArgb;
        }
        if (str.startsWith("#")) {
            str = str.substring(1);
        }
        if (str.length() != 6 && str.length() != 8) {
            throw new b("colorArgb");
        }
        try {
            long parseLong = Long.parseLong(str, 16);
            return (int) (str.length() == 6 ? 4278190080L | parseLong : 4294967295L & parseLong);
        } catch (Exception unused) {
            throw new b("colorArgb");
        }
    }

    private static long parseEventDurationSec(String str) {
        long j5;
        if (str != null && str.length() != 0) {
            boolean z5 = false;
            if (Character.toUpperCase(str.charAt(0)) == 'P') {
                long j6 = 0;
                long j7 = -1;
                for (int i5 = 1; i5 < str.length(); i5++) {
                    char upperCase = Character.toUpperCase(str.charAt(i5));
                    if (upperCase >= '0' && upperCase <= '9') {
                        if (j7 < 0) {
                            j7 = 0;
                        }
                        j7 = (j7 * 10) + (upperCase - '0');
                    } else if (upperCase == 'T') {
                        j7 = -1;
                        z5 = true;
                    } else {
                        if (j7 < 0) {
                            return 0L;
                        }
                        if (upperCase == 'D') {
                            j5 = 86400;
                        } else if (upperCase == 'H') {
                            if (!z5) {
                                return 0L;
                            }
                            j5 = 3600;
                        } else if (upperCase == 'M') {
                            if (!z5) {
                                return 0L;
                            }
                            j5 = 60;
                        } else if (upperCase == 'S') {
                            if (!z5) {
                                return 0L;
                            }
                            j6 += j7;
                            j7 = -1;
                        } else {
                            if (upperCase != 'W') {
                                return 0L;
                            }
                            j5 = 604800;
                        }
                        j7 *= j5;
                        j6 += j7;
                        j7 = -1;
                    }
                }
                return j6;
            }
        }
        return 0L;
    }

    private static long parseExistingCalendarId(ContentResolver contentResolver, String str) throws b, a {
        long parseRequiredPositiveLongId = parseRequiredPositiveLongId(str, "calendarId");
        if (calendarExists(contentResolver, parseRequiredPositiveLongId)) {
            return parseRequiredPositiveLongId;
        }
        throw new a();
    }

    private static TreeSet<Integer> parseNotifyBeforeMins(JSONObject jSONObject) throws b {
        TreeSet<Integer> treeSet = new TreeSet<>();
        if (jSONObject != null && hasJsonValue(jSONObject, "notifyBeforeMins")) {
            Object opt = jSONObject.opt("notifyBeforeMins");
            if (!(opt instanceof JSONArray)) {
                throw new b("notifyBeforeMins");
            }
            JSONArray jSONArray = (JSONArray) opt;
            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                Object opt2 = jSONArray.opt(i5);
                if (opt2 instanceof Number) {
                    Number number = (Number) opt2;
                    if (isIntegralNumber(number)) {
                        int intValue = number.intValue();
                        if (intValue < 0) {
                            throw new b("notifyBeforeMins");
                        }
                        treeSet.add(Integer.valueOf(intValue));
                    }
                }
                throw new b("notifyBeforeMins");
            }
        }
        return treeSet;
    }

    private static long parseOptionalCalendarId(ContentResolver contentResolver, JSONObject jSONObject) throws b, a {
        String optionalString = getOptionalString(jSONObject, "calendarId", "");
        return optionalString.length() > 0 ? parseExistingCalendarId(contentResolver, optionalString) : pickDefaultCalendarId(contentResolver);
    }

    private static c parseQueryParams(JSONObject jSONObject) {
        String optionalString;
        c cVar = new c();
        try {
            optionalString = getOptionalString(jSONObject, "calendarId", "");
        } catch (b e5) {
            cVar.f11828d = 12;
            cVar.f11829e = e5.getMessage();
        }
        if (optionalString.length() == 0) {
            cVar.f11828d = 7;
            return cVar;
        }
        cVar.f11825a = String.valueOf(parseRequiredPositiveLongId(optionalString, "calendarId"));
        if (hasJsonValue(jSONObject, "startEpochSec") && hasJsonValue(jSONObject, "endEpochSec") && (jSONObject.opt("startEpochSec") instanceof Number) && (jSONObject.opt("endEpochSec") instanceof Number) && isIntegralNumber((Number) jSONObject.opt("startEpochSec")) && isIntegralNumber((Number) jSONObject.opt("endEpochSec"))) {
            cVar.f11826b = ((Number) jSONObject.opt("startEpochSec")).longValue();
            long longValue = ((Number) jSONObject.opt("endEpochSec")).longValue();
            cVar.f11827c = longValue;
            if (longValue <= cVar.f11826b) {
                cVar.f11828d = 9;
                cVar.f11829e = "invalid time range";
                return cVar;
            }
            return cVar;
        }
        cVar.f11828d = 9;
        cVar.f11829e = "invalid time range";
        return cVar;
    }

    private static long parseRequiredPositiveLongId(String str, String str2) throws b {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 0) {
                return parseLong;
            }
        } catch (Exception unused) {
        }
        throw new b(str2);
    }

    private static int parseSafeInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    private static long parseUtcUntil(String str) {
        Date parse;
        if (str != null && str.length() != 0) {
            String[] strArr = {"yyyyMMdd'T'HHmmss'Z'", "yyyyMMdd"};
            for (int i5 = 0; i5 < 2; i5++) {
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strArr[i5], Locale.US);
                    simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
                    parse = simpleDateFormat.parse(str);
                } catch (Exception unused) {
                }
                if (parse != null) {
                    return parse.getTime() / 1000;
                }
                continue;
            }
        }
        return 0L;
    }

    private static long pickDefaultCalendarId(ContentResolver contentResolver) {
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(CalendarContract.Calendars.CONTENT_URI, new String[]{"_id"}, "(calendar_access_level >= ?)", new String[]{String.valueOf(500)}, "_id ASC");
            } catch (Exception e5) {
                Log.w(LOG_TAG, "pickDefaultCalendarId", e5);
                if (cursor == null) {
                    return -1L;
                }
            }
            if (cursor != null && cursor.moveToFirst()) {
                long j5 = cursor.getLong(0);
                cursor.close();
                return j5;
            }
            if (cursor == null) {
                return -1L;
            }
            cursor.close();
            return -1L;
        } finally {
        }
    }

    private static Cursor queryInstancesCursor(ContentResolver contentResolver, c cVar) {
        Uri.Builder buildUpon = CalendarContract.Instances.CONTENT_URI.buildUpon();
        ContentUris.appendId(buildUpon, cVar.f11826b * 1000);
        ContentUris.appendId(buildUpon, cVar.f11827c * 1000);
        return contentResolver.query(buildUpon.build(), new String[]{"event_id", "calendar_id", "begin", "end"}, "calendar_id=?", new String[]{cVar.f11825a}, "begin ASC");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        if (r2 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        r9 = new org.json.JSONArray();
        r10 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r10.hasNext() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        r9.put((java.lang.Integer) r10.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0054, code lost:
    
        if (r2 == null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static org.json.JSONArray queryNotifyBeforeMins(android.content.ContentResolver r9, long r10) {
        /*
            java.lang.String r0 = "minutes"
            java.util.TreeSet r1 = new java.util.TreeSet
            r1.<init>()
            r2 = 0
            android.net.Uri r4 = android.provider.CalendarContract.Reminders.CONTENT_URI     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            java.lang.String[] r5 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            java.lang.String r6 = "event_id=?"
            java.lang.String r10 = java.lang.String.valueOf(r10)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            java.lang.String[] r7 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            java.lang.String r8 = "minutes ASC"
            r3 = r9
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
        L1f:
            if (r2 == 0) goto L47
            boolean r9 = r2.moveToNext()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            if (r9 == 0) goto L47
            int r9 = r2.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            if (r9 < 0) goto L1f
            boolean r10 = r2.isNull(r9)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            if (r10 != 0) goto L1f
            int r9 = r2.getInt(r9)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            if (r9 < 0) goto L1f
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            r1.add(r9)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            goto L1f
        L41:
            r0 = move-exception
            r9 = r0
            goto L71
        L44:
            r0 = move-exception
            r9 = r0
            goto L4d
        L47:
            if (r2 == 0) goto L57
        L49:
            r2.close()
            goto L57
        L4d:
            java.lang.String r10 = "OpSysExt.CalendarMgr"
            java.lang.String r11 = "queryNotifyBeforeMins"
            android.util.Log.w(r10, r11, r9)     // Catch: java.lang.Throwable -> L41
            if (r2 == 0) goto L57
            goto L49
        L57:
            org.json.JSONArray r9 = new org.json.JSONArray
            r9.<init>()
            java.util.Iterator r10 = r1.iterator()
        L60:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L70
            java.lang.Object r11 = r10.next()
            java.lang.Integer r11 = (java.lang.Integer) r11
            r9.put(r11)
            goto L60
        L70:
            return r9
        L71:
            if (r2 == 0) goto L76
            r2.close()
        L76:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.opsysext.calendar.CalendarMgr.queryNotifyBeforeMins(android.content.ContentResolver, long):org.json.JSONArray");
    }

    private static String safeGetString(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        return (columnIndex < 0 || cursor.isNull(columnIndex)) ? "" : cursor.getString(columnIndex);
    }

    private static void sendEventJsonResult(int i5, String str, long j5, String str2) {
        ICalendarMgrCallback iCalendarMgrCallback = _Callback;
        if (iCalendarMgrCallback != null) {
            iCalendarMgrCallback.onGetCalendarEventResult(i5, str, j5, str2);
        }
    }

    private static void sendStringResult(int i5, String str, long j5, String str2) {
        ICalendarMgrCallback iCalendarMgrCallback = _Callback;
        if (iCalendarMgrCallback != null) {
            iCalendarMgrCallback.onStringResult(i5, str, j5, str2);
        }
    }

    private static void sendVoidResult(int i5, String str, long j5) {
        ICalendarMgrCallback iCalendarMgrCallback = _Callback;
        if (iCalendarMgrCallback != null) {
            iCalendarMgrCallback.onVoidResult(i5, str, j5);
        }
    }

    public static void setAppCalendarAccountName(String str) {
        sAppCalendarAccountName = str == null ? "" : str.trim();
    }

    public static void setCallback(ICalendarMgrCallback iCalendarMgrCallback) {
        _Callback = iCalendarMgrCallback;
    }

    public static void setDefaultCalendarColorArgb(String str) {
        if (str == null || str.length() == 0) {
            sDefaultCalendarColorArgb = null;
        } else {
            sDefaultCalendarColorArgb = str;
        }
    }

    private static void syncEventReminders(ContentResolver contentResolver, long j5, TreeSet<Integer> treeSet) throws d {
        Uri uri = CalendarContract.Reminders.CONTENT_URI;
        try {
            contentResolver.delete(uri, "event_id=?", new String[]{String.valueOf(j5)});
            if (treeSet == null) {
                return;
            }
            Iterator<Integer> it = treeSet.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                ContentValues contentValues = new ContentValues();
                contentValues.put("event_id", Long.valueOf(j5));
                contentValues.put("minutes", next);
                contentValues.put("method", (Integer) 1);
                try {
                    if (contentResolver.insert(uri, contentValues) == null) {
                        throw new d("insert reminder returned null, eventId=" + j5 + ", minutes=" + next);
                    }
                } catch (d e5) {
                    throw e5;
                } catch (Exception e6) {
                    throw new d("insert reminder, eventId=" + j5 + ", minutes=" + next, e6);
                }
            }
        } catch (Exception e7) {
            throw new d("delete existing reminders, eventId=" + j5, e7);
        }
    }

    private static String throwableMessage(Throwable th, String str) {
        return (th == null || th.getMessage() == null) ? str : th.getMessage();
    }

    public static void updateAppCalendar(final long j5, final String str) {
        _Executor.execute(new Runnable() { // from class: S2.b
            @Override // java.lang.Runnable
            public final void run() {
                CalendarMgr.h(str, j5);
            }
        });
    }

    public static void updateCalendarEvent(final long j5, final String str, final String str2) {
        _Executor.execute(new Runnable() { // from class: S2.g
            @Override // java.lang.Runnable
            public final void run() {
                CalendarMgr.d(str, str2, j5);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        if (r1 > 0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.content.ContentValues buildEventValues(org.json.JSONObject r8, long r9, boolean r11) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.opsysext.calendar.CalendarMgr.buildEventValues(org.json.JSONObject, long, boolean):android.content.ContentValues");
    }
}
