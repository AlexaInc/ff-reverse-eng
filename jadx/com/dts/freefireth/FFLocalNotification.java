package com.dts.freefireth;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.q;
import com.FF.voiceengine.FFVoiceConst;
import com.appff.haptic.base.Utils;
import com.dts.freefireth.variant.FreeFireBuildVariant;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.unity3d.player.UnityPlayerActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FFLocalNotification {
    public static final String INTENT_EXTRA_LOCAL_NOTIFICATION_INDEX_NAME = "LocalNotificationIndex";
    public static final String INTENT_EXTRA_LOCAL_NOTIFICATION_NAME = "LocalNotification";
    public static final String INTENT_EXTRA_NOTIFY_TYPE = "FreeFireNotifyType";
    public static final String LOG_TAG = "FFLocalNtf";
    public static final String SHARED_PREFERENCE_KEY_LOCAL_NOTIFICATIONS = "LocalNotifications";
    public static final String SHARED_PREFERENCE_KEY_LOCAL_NOTIFICATION_RECORDS = "LocalNotificationRecords";
    public static final String SHARED_PREFERENCE_KEY_LOCAL_NTF_DELAY_RECORDS = "LocalNtfdelayRecords";
    public static final String SHARED_PREFERENCE_KEY_LOCAL_NTF_TIMEOUTS = "LocalNtfTimeouts";
    public static final String SHARED_PREFERENCE_NAME = "FreeFireSharedPreference";
    private static final String SHARED_PREFS_KEY_LOG = "log";
    private static final String SHARED_PREFS_NAME = "FFLocalNtf";
    private static SimpleDateFormat sdf;

    private static class DelayRecords_V1 {

        @SerializedName("NtfDelays")
        public ArrayList<Delay> NtfDelays;

        public static class Delay {

            @SerializedName("Delay")
            public int Delay;

            @SerializedName("Timeout")
            public int Timeout;

            @SerializedName(Utils.EVENT_KEY_HE_TYPE)
            public int Type;
        }

        private DelayRecords_V1() {
        }
    }

    private static class TimeoutSettings_V1 {

        @SerializedName("TimeoutMins")
        public HashMap<Integer, Integer> TimeoutMins;

        private TimeoutSettings_V1() {
        }
    }

    static {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
            sdf = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getDefault());
        } catch (Throwable th) {
            Log.e("FFLocalNtf", "static load", th);
        }
    }

    private static int _LegacyNtfReqCode(_NtfTask _ntftask, int i5) {
        return (_ntftask.notification_id * FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF) + i5;
    }

    private static int _NtfId(int i5) {
        return i5 + FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
    }

    private static void _fileNtfTask(HashMap<Integer, HashMap<String, _NtfTask>> hashMap, _NtfTask _ntftask) {
        if (hashMap == null) {
            return;
        }
        HashMap<String, _NtfTask> hashMap2 = hashMap.get(Integer.valueOf(_ntftask.notification_id));
        if (hashMap2 == null) {
            hashMap2 = new HashMap<>();
        }
        hashMap2.put(_ntftask.guid, _ntftask);
        hashMap.put(Integer.valueOf(_ntftask.notification_id), hashMap2);
    }

    private static _NtfTask _findNtfTask(HashMap<Integer, HashMap<String, _NtfTask>> hashMap, int i5, String str) {
        HashMap<String, _NtfTask> hashMap2;
        if (hashMap == null || (hashMap2 = hashMap.get(Integer.valueOf(i5))) == null) {
            return null;
        }
        return hashMap2.get(str);
    }

    public static void _hideAllLocalNotifications(Context context) {
        androidx.core.app.u.f(context).d();
    }

    public static void _hideLocalNtf(Context context, _NtfTask _ntftask) {
        androidx.core.app.u f5 = androidx.core.app.u.f(context);
        String str = _ntftask.guid;
        if (str == null || str.length() <= 0) {
            f5.b(_ntftask.notification_id);
        } else {
            f5.c(_ntftask.guid, _ntftask.notification_id);
        }
    }

    private static DelayRecords_V1 _loadDelayRecords(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0);
            if (sharedPreferences == null) {
                return null;
            }
            return _parseDelayRecords_V1(sharedPreferences.getString(SHARED_PREFERENCE_KEY_LOCAL_NTF_DELAY_RECORDS, null));
        } catch (Throwable th) {
            Log.e("FFLocalNtf", "_loadDelayRecords", th);
            return null;
        }
    }

    private static HashMap<Integer, Integer> _loadLocalNotificationRecords(Context context) {
        Gson gson = new Gson();
        String _readLocalNotificationRecords = _readLocalNotificationRecords(context);
        if (_readLocalNotificationRecords == null) {
            return null;
        }
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        try {
            if (_readLocalNotificationRecords.length() > 0) {
                return (HashMap) gson.fromJson(_readLocalNotificationRecords, new TypeToken<HashMap<Integer, Integer>>() { // from class: com.dts.freefireth.FFLocalNotification.3
                }.getType());
            }
        } catch (JsonSyntaxException | NullPointerException unused) {
        }
        return hashMap;
    }

    private static HashMap<Integer, HashMap<String, _NtfTask>> _loadNtfTasks(Context context) {
        Gson gson = new Gson();
        String string = context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0).getString(SHARED_PREFERENCE_KEY_LOCAL_NOTIFICATIONS, null);
        HashMap<Integer, HashMap<String, _NtfTask>> hashMap = new HashMap<>();
        if (string != null) {
            try {
                if (string.length() > 0) {
                    Type type = new TypeToken<HashMap<Integer, _NtfTask>>() { // from class: com.dts.freefireth.FFLocalNotification.1
                    }.getType();
                    try {
                        HashMap<Integer, HashMap<String, _NtfTask>> hashMap2 = (HashMap) gson.fromJson(string, new TypeToken<HashMap<Integer, HashMap<String, _NtfTask>>>() { // from class: com.dts.freefireth.FFLocalNotification.2
                        }.getType());
                        if (hashMap2 != null) {
                            return hashMap2;
                        }
                    } catch (Throwable unused) {
                    }
                    try {
                        HashMap hashMap3 = (HashMap) gson.fromJson(string, type);
                        if (hashMap3 != null) {
                            HashMap<Integer, HashMap<String, _NtfTask>> hashMap4 = new HashMap<>();
                            for (Integer num : hashMap3.keySet()) {
                                num.intValue();
                                HashMap<String, _NtfTask> hashMap5 = new HashMap<>();
                                hashMap5.put("", (_NtfTask) hashMap3.get(num));
                                hashMap4.put(num, hashMap5);
                            }
                            return hashMap4;
                        }
                    } catch (Throwable unused2) {
                    }
                    return null;
                }
            } catch (JsonSyntaxException e5) {
                Log.e("FFLocalNtf", "_loadNtfTasks: " + string, e5);
            } catch (NullPointerException e6) {
                Log.e("FFLocalNtf", "_loadNtfTasks: " + string, e6);
            }
        }
        return hashMap;
    }

    private static TimeoutSettings_V1 _loadTimeoutSettings(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0);
            if (sharedPreferences == null) {
                return null;
            }
            return _parseTimeoutSettings_V1(sharedPreferences.getString(SHARED_PREFERENCE_KEY_LOCAL_NTF_TIMEOUTS, null));
        } catch (Throwable th) {
            Log.e("FFLocalNtf", "_loadTimeoutSettings", th);
            return null;
        }
    }

    private static DelayRecords_V1 _parseDelayRecords_V1(String str) {
        Gson gson = new Gson();
        if (str == null) {
            return null;
        }
        try {
            return str.length() > 0 ? (DelayRecords_V1) gson.fromJson(str, new TypeToken<DelayRecords_V1>() { // from class: com.dts.freefireth.FFLocalNotification.5
            }.getType()) : new DelayRecords_V1();
        } catch (JsonSyntaxException | NullPointerException unused) {
            return null;
        }
    }

    private static TimeoutSettings_V1 _parseTimeoutSettings_V1(String str) {
        Gson gson = new Gson();
        if (str == null) {
            return null;
        }
        try {
            return str.length() > 0 ? (TimeoutSettings_V1) gson.fromJson(str, new TypeToken<TimeoutSettings_V1>() { // from class: com.dts.freefireth.FFLocalNotification.4
            }.getType()) : new TimeoutSettings_V1();
        } catch (JsonSyntaxException | NullPointerException unused) {
            return null;
        }
    }

    private static String _readLocalNotificationRecords(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0);
        if (sharedPreferences == null) {
            return null;
        }
        return sharedPreferences.getString(SHARED_PREFERENCE_KEY_LOCAL_NOTIFICATION_RECORDS, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c2 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:3:0x0004, B:5:0x006f, B:7:0x0073, B:9:0x007d, B:11:0x00b4, B:14:0x00bc, B:16:0x00c2, B:17:0x00c8, B:19:0x00cc, B:20:0x00d3), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cc A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:3:0x0004, B:5:0x006f, B:7:0x0073, B:9:0x007d, B:11:0x00b4, B:14:0x00bc, B:16:0x00c2, B:17:0x00c8, B:19:0x00cc, B:20:0x00d3), top: B:2:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean _recordAndCheckDelay(android.content.Context r13, com.dts.freefireth._NtfTask r14, int r15) {
        /*
            r0 = 3
            r1 = 2
            r2 = 0
            r3 = 1
            long r4 = r14.time_ms     // Catch: java.lang.Throwable -> Lb9
            int r6 = r14.repeat_interval_ms     // Catch: java.lang.Throwable -> Lb9
            int r15 = r15 * r6
            long r6 = (long) r15     // Catch: java.lang.Throwable -> Lb9
            long r4 = r4 + r6
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb9
            long r8 = r6 - r4
            r10 = 60000(0xea60, double:2.9644E-319)
            long r8 = r8 / r10
            int r15 = (int) r8     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r8 = "@: %d(%s) scheduled: %s(%d), deliver: %s(%d): delayed %d mins."
            int r9 = r14.notify_type     // Catch: java.lang.Throwable -> Lb9
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r10 = r14.guid     // Catch: java.lang.Throwable -> Lb9
            java.text.SimpleDateFormat r11 = com.dts.freefireth.FFLocalNotification.sdf     // Catch: java.lang.Throwable -> Lb9
            java.util.Date r12 = new java.util.Date     // Catch: java.lang.Throwable -> Lb9
            r12.<init>(r4)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r11 = r11.format(r12)     // Catch: java.lang.Throwable -> Lb9
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> Lb9
            java.text.SimpleDateFormat r5 = com.dts.freefireth.FFLocalNotification.sdf     // Catch: java.lang.Throwable -> Lb9
            java.util.Date r12 = new java.util.Date     // Catch: java.lang.Throwable -> Lb9
            r12.<init>(r6)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r5 = r5.format(r12)     // Catch: java.lang.Throwable -> Lb9
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> Lb9
            java.lang.Integer r7 = java.lang.Integer.valueOf(r15)     // Catch: java.lang.Throwable -> Lb9
            r12 = 7
            java.lang.Object[] r12 = new java.lang.Object[r12]     // Catch: java.lang.Throwable -> Lb9
            r12[r2] = r9     // Catch: java.lang.Throwable -> Lb9
            r12[r3] = r10     // Catch: java.lang.Throwable -> Lb9
            r12[r1] = r11     // Catch: java.lang.Throwable -> Lb9
            r12[r0] = r4     // Catch: java.lang.Throwable -> Lb9
            r4 = 4
            r12[r4] = r5     // Catch: java.lang.Throwable -> Lb9
            r4 = 5
            r12[r4] = r6     // Catch: java.lang.Throwable -> Lb9
            r4 = 6
            r12[r4] = r7     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r4 = java.lang.String.format(r8, r12)     // Catch: java.lang.Throwable -> Lb9
            log(r13, r4)     // Catch: java.lang.Throwable -> Lb9
            com.dts.freefireth.FFLocalNotification$TimeoutSettings_V1 r4 = _loadTimeoutSettings(r13)     // Catch: java.lang.Throwable -> Lb9
            com.dts.freefireth.FFLocalNotification$DelayRecords_V1$Delay r5 = new com.dts.freefireth.FFLocalNotification$DelayRecords_V1$Delay     // Catch: java.lang.Throwable -> Lb9
            r5.<init>()     // Catch: java.lang.Throwable -> Lb9
            int r6 = r14.notify_type     // Catch: java.lang.Throwable -> Lb9
            r5.Type = r6     // Catch: java.lang.Throwable -> Lb9
            r5.Delay = r15     // Catch: java.lang.Throwable -> Lb9
            if (r4 == 0) goto Lbb
            java.util.HashMap<java.lang.Integer, java.lang.Integer> r15 = r4.TimeoutMins     // Catch: java.lang.Throwable -> Lb9
            if (r15 == 0) goto Lbb
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> Lb9
            boolean r15 = r15.containsKey(r6)     // Catch: java.lang.Throwable -> Lb9
            if (r15 == 0) goto Lbb
            java.util.HashMap<java.lang.Integer, java.lang.Integer> r15 = r4.TimeoutMins     // Catch: java.lang.Throwable -> Lb9
            int r4 = r14.notify_type     // Catch: java.lang.Throwable -> Lb9
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r15 = r15.get(r4)     // Catch: java.lang.Throwable -> Lb9
            java.lang.Integer r15 = (java.lang.Integer) r15     // Catch: java.lang.Throwable -> Lb9
            int r15 = r15.intValue()     // Catch: java.lang.Throwable -> Lb9
            r5.Timeout = r15     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r15 = "@: %d(%s) timeout: %d mins."
            int r4 = r14.notify_type     // Catch: java.lang.Throwable -> Lb9
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r14 = r14.guid     // Catch: java.lang.Throwable -> Lb9
            int r6 = r5.Timeout     // Catch: java.lang.Throwable -> Lb9
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> Lb9
            r0[r2] = r4     // Catch: java.lang.Throwable -> Lb9
            r0[r3] = r14     // Catch: java.lang.Throwable -> Lb9
            r0[r1] = r6     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r14 = java.lang.String.format(r15, r0)     // Catch: java.lang.Throwable -> Lb9
            log(r13, r14)     // Catch: java.lang.Throwable -> Lb9
            int r14 = r5.Timeout     // Catch: java.lang.Throwable -> Lb9
            if (r14 <= 0) goto Lbb
            int r15 = r5.Delay     // Catch: java.lang.Throwable -> Lb9
            if (r15 > r14) goto Lbc
            goto Lbb
        Lb9:
            r13 = move-exception
            goto Ldc
        Lbb:
            r2 = 1
        Lbc:
            com.dts.freefireth.FFLocalNotification$DelayRecords_V1 r14 = _loadDelayRecords(r13)     // Catch: java.lang.Throwable -> Lb9
            if (r14 != 0) goto Lc8
            com.dts.freefireth.FFLocalNotification$DelayRecords_V1 r14 = new com.dts.freefireth.FFLocalNotification$DelayRecords_V1     // Catch: java.lang.Throwable -> Lb9
            r15 = 0
            r14.<init>()     // Catch: java.lang.Throwable -> Lb9
        Lc8:
            java.util.ArrayList<com.dts.freefireth.FFLocalNotification$DelayRecords_V1$Delay> r15 = r14.NtfDelays     // Catch: java.lang.Throwable -> Lb9
            if (r15 != 0) goto Ld3
            java.util.ArrayList r15 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb9
            r15.<init>()     // Catch: java.lang.Throwable -> Lb9
            r14.NtfDelays = r15     // Catch: java.lang.Throwable -> Lb9
        Ld3:
            java.util.ArrayList<com.dts.freefireth.FFLocalNotification$DelayRecords_V1$Delay> r15 = r14.NtfDelays     // Catch: java.lang.Throwable -> Lb9
            r15.add(r5)     // Catch: java.lang.Throwable -> Lb9
            _saveDelayRecords(r13, r14)     // Catch: java.lang.Throwable -> Lb9
            return r2
        Ldc:
            java.lang.String r14 = "FFLocalNtf"
            java.lang.String r15 = "_recordAndCheckDelay"
            android.util.Log.e(r14, r15, r13)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dts.freefireth.FFLocalNotification._recordAndCheckDelay(android.content.Context, com.dts.freefireth._NtfTask, int):boolean");
    }

    private static void _recordLocalNotification(Context context, int i5) {
        HashMap<Integer, Integer> _loadLocalNotificationRecords = _loadLocalNotificationRecords(context);
        if (_loadLocalNotificationRecords == null) {
            _loadLocalNotificationRecords = new HashMap<>();
        }
        if (_loadLocalNotificationRecords.containsKey(Integer.valueOf(i5))) {
            _loadLocalNotificationRecords.put(Integer.valueOf(i5), Integer.valueOf(_loadLocalNotificationRecords.get(Integer.valueOf(i5)).intValue() + 1));
        } else {
            _loadLocalNotificationRecords.put(Integer.valueOf(i5), 1);
        }
        _saveLocalNotificationRecords(context, _loadLocalNotificationRecords);
    }

    static void _rescheduleAllLocalNtfs(Context context) {
        HashMap<Integer, HashMap<String, _NtfTask>> _loadNtfTasks = _loadNtfTasks(context);
        Iterator<HashMap<String, _NtfTask>> it = _loadNtfTasks.values().iterator();
        while (it.hasNext()) {
            Iterator<_NtfTask> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                _scheduleLocalNtf(context, it2.next());
            }
        }
        _saveNtfTasks(context, _loadNtfTasks);
    }

    private static void _saveDelayRecords(Context context, DelayRecords_V1 delayRecords_V1) {
        try {
            Gson gson = new Gson();
            context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0).edit().putString(SHARED_PREFERENCE_KEY_LOCAL_NTF_DELAY_RECORDS, delayRecords_V1 != null ? gson.toJson(delayRecords_V1) : null).commit();
        } catch (Throwable th) {
            Log.e("FFLocalNtf", "_saveDelayRecords", th);
        }
    }

    private static void _saveLocalNotificationRecords(Context context, HashMap<Integer, Integer> hashMap) {
        Gson gson = new Gson();
        context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0).edit().putString(SHARED_PREFERENCE_KEY_LOCAL_NOTIFICATION_RECORDS, hashMap != null ? gson.toJson(hashMap) : null).commit();
    }

    static void _saveNtfTasks(Context context, HashMap<Integer, HashMap<String, _NtfTask>> hashMap) {
        Gson gson = new Gson();
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0);
        sharedPreferences.edit().putString(SHARED_PREFERENCE_KEY_LOCAL_NOTIFICATIONS, gson.toJson(hashMap)).commit();
    }

    private static void _saveTimeoutSettings(Context context, TimeoutSettings_V1 timeoutSettings_V1) {
        try {
            Gson gson = new Gson();
            context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0).edit().putString(SHARED_PREFERENCE_KEY_LOCAL_NTF_TIMEOUTS, timeoutSettings_V1 != null ? gson.toJson(timeoutSettings_V1) : null).commit();
        } catch (Throwable th) {
            Log.e("FFLocalNtf", "_saveTimeoutSettings", th);
        }
    }

    static void _scheduleLocalNtf(Context context, _NtfTask _ntftask) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            log(context, String.format("+: type: %d, guid: %s, time: %s(%d), rpt: %s, intv: %s", Integer.valueOf(_ntftask.notify_type), _ntftask.guid, sdf.format(new Date(_ntftask.time_ms)), Long.valueOf(_ntftask.time_ms), Integer.valueOf(_ntftask.repeat_times), Integer.valueOf(_ntftask.repeat_interval_ms)));
            long j5 = _ntftask.time_ms;
            for (int i5 = 0; i5 <= _ntftask.repeat_times; i5++) {
                PendingIntent broadcast = PendingIntent.getBroadcast(context, _LegacyNtfReqCode(_ntftask, i5), getLocalNtfIntent(context, _ntftask, i5), 335544320);
                if (Build.VERSION.SDK_INT >= 23) {
                    alarmManager.setAndAllowWhileIdle(0, j5, broadcast);
                } else {
                    alarmManager.set(0, j5, broadcast);
                }
                j5 += _ntftask.repeat_interval_ms;
            }
        } catch (Throwable th) {
            Log.w("FFLocalNtf", "_scheduleLocalNtf", th);
        }
    }

    public static void _showLocalNtf(Context context, _NtfTask _ntftask, int i5) {
        _hideLocalNtf(context, _ntftask);
        if (isChannelEnabled(context, _ntftask.channel_id)) {
            androidx.core.app.u f5 = androidx.core.app.u.f(context);
            Intent intent = new Intent(context, (Class<?>) FFMainActivity.class);
            intent.setData(Uri.parse(_ntftask.uri));
            intent.putExtra(INTENT_EXTRA_NOTIFY_TYPE, _ntftask.notify_type);
            HashMap<Integer, HashMap<String, _NtfTask>> _loadNtfTasks = _loadNtfTasks(context);
            if (i5 > _ntftask.repeat_times) {
                String str = _ntftask.guid;
                if (str == null || str.length() <= 0) {
                    _wipeNtfTask(_loadNtfTasks, _ntftask.notification_id);
                } else {
                    _wipeNtfTask(_loadNtfTasks, _ntftask.notification_id, _ntftask.guid);
                }
                _saveNtfTasks(context, _loadNtfTasks);
                _unscheduleLocalNtf(context, _ntftask);
                return;
            }
            if (_recordAndCheckDelay(context, _ntftask, i5)) {
                PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 67108864);
                q.e eVar = new q.e(context, _ntftask.channel_id);
                eVar.j(_ntftask.title).i(_ntftask.content).h(activity).e(true);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 < 26) {
                    eVar.v(Uri.parse("android.resource://" + FreeFireBuildVariant.GetPackageName() + "/" + FFAPI.R(context, "raw", "fflogo")), 5);
                }
                if (i6 >= 23) {
                    eVar.n(BitmapFactory.decodeResource(context.getResources(), FFAPI.R_drawable(context, "notify_icon")));
                }
                eVar.t(FFAPI.R_drawable(context, "small_icon"));
                _recordLocalNotification(context, _ntftask.notify_type);
                Notification b5 = eVar.b();
                String str2 = _ntftask.guid;
                if (str2 == null || str2.length() <= 0) {
                    f5.k(_ntftask.notification_id, b5);
                } else {
                    f5.l(_ntftask.guid, _ntftask.notification_id, b5);
                }
                log(context, String.format("@ ntf: type %d guid %s, %d of %d", Integer.valueOf(_ntftask.notify_type), _ntftask.guid, Integer.valueOf(i5), Integer.valueOf(_ntftask.repeat_times)));
                if (i5 >= _ntftask.repeat_times) {
                    String str3 = _ntftask.guid;
                    if (str3 == null || str3.length() <= 0) {
                        _wipeNtfTask(_loadNtfTasks, _ntftask.notification_id);
                    } else {
                        _wipeNtfTask(_loadNtfTasks, _ntftask.notification_id, _ntftask.guid);
                    }
                    _saveNtfTasks(context, _loadNtfTasks);
                    _unscheduleLocalNtf(context, _ntftask);
                }
            }
        }
    }

    static void _unscheduleLocalNtf(Context context, _NtfTask _ntftask) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            log(context, String.format("- type: %d, guid: %s", Integer.valueOf(_ntftask.notify_type), _ntftask.guid));
            for (int i5 = 0; i5 <= _ntftask.repeat_times; i5++) {
                PendingIntent broadcast = PendingIntent.getBroadcast(context, _LegacyNtfReqCode(_ntftask, i5), getLocalNtfIntent(context, _ntftask, i5), 603979776);
                if (broadcast != null) {
                    alarmManager.cancel(broadcast);
                    return;
                }
            }
        } catch (Throwable th) {
            Log.w("FFLocalNtf", "_unscheduleLocalNtf", th);
        }
        _unscheduleLocalNtf_49(context, _ntftask);
    }

    static void _unscheduleLocalNtf_49(Context context, _NtfTask _ntftask) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            log(context, String.format("- type: %d, guid: %s", Integer.valueOf(_ntftask.notify_type), _ntftask.guid));
            for (int i5 = 0; i5 <= _ntftask.repeat_times; i5++) {
                PendingIntent broadcast = PendingIntent.getBroadcast(context, _LegacyNtfReqCode(_ntftask, i5), getLocalNotificationIntent_49(context, _ntftask, i5), 570425344);
                if (broadcast != null) {
                    alarmManager.cancel(broadcast);
                }
            }
        } catch (Throwable th) {
            Log.w("FFLocalNtf", "_unscheduleLocalNtf_48", th);
        }
    }

    static void _unscheduleLocalNtfs(Context context, int i5) {
        HashMap<Integer, HashMap<String, _NtfTask>> _loadNtfTasks = _loadNtfTasks(context);
        int _NtfId = _NtfId(i5);
        if (_loadNtfTasks.containsKey(Integer.valueOf(_NtfId))) {
            Iterator<_NtfTask> it = _loadNtfTasks.get(Integer.valueOf(_NtfId)).values().iterator();
            while (it.hasNext()) {
                _unscheduleLocalNtf(context, it.next());
            }
            _loadNtfTasks.remove(Integer.valueOf(_NtfId));
            _saveNtfTasks(context, _loadNtfTasks);
        }
    }

    static void _unsheduleAllLocalNtfs(Context context) {
        HashMap<Integer, HashMap<String, _NtfTask>> _loadNtfTasks = _loadNtfTasks(context);
        Iterator<HashMap<String, _NtfTask>> it = _loadNtfTasks.values().iterator();
        while (it.hasNext()) {
            Iterator<_NtfTask> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                _unscheduleLocalNtf(context, it2.next());
            }
        }
        _loadNtfTasks.clear();
        _saveNtfTasks(context, _loadNtfTasks);
    }

    private static void _wipeNtfTask(HashMap<Integer, HashMap<String, _NtfTask>> hashMap, int i5) {
        if (hashMap == null) {
            return;
        }
        hashMap.remove(Integer.valueOf(i5));
    }

    public static boolean areNotificationsEnabled() {
        return androidx.core.app.u.f(FFAPI.MainActivity).a();
    }

    public static void clearAllNotifications() {
        UnityPlayerActivity unityPlayerActivity = FFAPI.MainActivity;
        if (unityPlayerActivity != null) {
            androidx.core.app.u.f(unityPlayerActivity).d();
        }
    }

    public static void clearLocalNotificationRecords() {
        _saveLocalNotificationRecords(FFAPI.MainActivity, null);
    }

    public static void clearLocalNtfDelayRecords() {
        _saveDelayRecords(FFAPI.MainActivity, null);
    }

    public static String getDelayRecords() {
        try {
            DelayRecords_V1 _loadDelayRecords = _loadDelayRecords(FFAPI.MainActivity);
            if (_loadDelayRecords == null) {
                return null;
            }
            return new Gson().toJson(_loadDelayRecords);
        } catch (Throwable th) {
            Log.e("FFLocalNtf", "getDelayRecords", th);
            return "";
        }
    }

    private static Intent getLocalNotificationIntent_49(Context context, _NtfTask _ntftask, int i5) {
        Intent intent = new Intent(FFBroadcastReceiver.ACTION_LOCAL_NOTIFICATION);
        intent.setClass(context, FFBroadcastReceiver.class);
        if (Build.VERSION.SDK_INT >= 29) {
            intent.setIdentifier(_ntftask.guid);
        } else {
            String str = _ntftask.guid;
            if (str != null && str.length() > 0) {
                intent.setType(_ntftask.guid);
            }
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(INTENT_EXTRA_LOCAL_NOTIFICATION_NAME, _ntftask);
        intent.putExtra(INTENT_EXTRA_LOCAL_NOTIFICATION_NAME, bundle);
        intent.putExtra(INTENT_EXTRA_LOCAL_NOTIFICATION_INDEX_NAME, i5);
        return intent;
    }

    private static Intent getLocalNtfIntent(Context context, _NtfTask _ntftask, int i5) {
        Intent intent = new Intent(FFBroadcastReceiver.ACTION_LOCAL_NOTIFICATION);
        intent.setClass(context, FFBroadcastReceiver.class);
        String str = _ntftask.guid;
        if (str != null && str.length() > 0) {
            try {
                intent.setData(Uri.parse("fflocalntf://" + _ntftask.guid));
            } catch (Throwable th) {
                Log.w("FFLocalNtf", "getLocalNtfIntent", th);
            }
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(INTENT_EXTRA_LOCAL_NOTIFICATION_NAME, _ntftask);
        intent.putExtra(INTENT_EXTRA_LOCAL_NOTIFICATION_NAME, bundle);
        intent.putExtra(INTENT_EXTRA_LOCAL_NOTIFICATION_INDEX_NAME, i5);
        return intent;
    }

    public static void gotoChannelNotificationSettings(int i5) {
        if (Build.VERSION.SDK_INT >= 26) {
            Intent intent = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", FFAPI.MainActivity.getPackageName());
            intent.putExtra("android.provider.extra.CHANNEL_ID", i5);
            FFAPI.MainActivity.startActivity(intent);
        }
    }

    public static boolean hasNotificationChannels() {
        return Build.VERSION.SDK_INT >= 26;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        r4 = r4.getGroup();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean isChannelEnabled(android.content.Context r3, java.lang.String r4) {
        /*
            androidx.core.app.u r3 = androidx.core.app.u.f(r3)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L2f
            android.app.NotificationChannel r4 = r3.h(r4)
            if (r4 == 0) goto L2f
            int r1 = com.dts.freefireth.AbstractC0776n.a(r4)
            r2 = 0
            if (r1 != 0) goto L18
            return r2
        L18:
            r1 = 28
            if (r0 < r1) goto L2f
            java.lang.String r4 = com.dts.freefireth.AbstractC0777o.a(r4)
            if (r4 == 0) goto L2f
            android.app.NotificationChannelGroup r3 = r3.i(r4)
            if (r3 == 0) goto L2f
            boolean r3 = com.dts.freefireth.AbstractC0778p.a(r3)
            if (r3 == 0) goto L2f
            return r2
        L2f:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dts.freefireth.FFLocalNotification.isChannelEnabled(android.content.Context, java.lang.String):boolean");
    }

    public static boolean isNotificationChannelEnabled(String str) {
        return isChannelEnabled(FFAPI.MainActivity, str);
    }

    public static void log(Context context, String str) {
        log(context, str, null);
    }

    public static String readLocalNotificationRecords() {
        return _readLocalNotificationRecords(FFAPI.MainActivity);
    }

    public static void scheduleLocalNotification(int i5, String str, String str2, String str3, long j5, int i6, int i7, String str4, String str5) {
        _NtfTask _ntftask = new _NtfTask();
        _ntftask.notify_type = i5;
        _ntftask.guid = str;
        _ntftask.notification_id = _NtfId(i5);
        _ntftask.channel_id = str5;
        _ntftask.title = str2;
        _ntftask.content = str3;
        _ntftask.time_ms = j5;
        _ntftask.repeat_interval_ms = i6;
        _ntftask.repeat_times = i7;
        _ntftask.uri = str4;
        HashMap<Integer, HashMap<String, _NtfTask>> _loadNtfTasks = _loadNtfTasks(FFAPI.MainActivity);
        _fileNtfTask(_loadNtfTasks, _ntftask);
        _saveNtfTasks(FFAPI.MainActivity, _loadNtfTasks);
        _scheduleLocalNtf(FFAPI.MainActivity, _ntftask);
    }

    public static void setLocalNotificationChannel(String str, int i5, String str2, String str3) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel a5 = AbstractC0779q.a(str, str2, i5);
            a5.setDescription(str3);
            a5.setShowBadge(true);
            a5.setSound(Uri.parse("android.resource://" + FreeFireBuildVariant.GetPackageName() + "/" + FFAPI.R(FFAPI.MainActivity, "raw", "fflogo")), new AudioAttributes.Builder().setContentType(4).setUsage(5).build());
            androidx.core.app.u.f(FFAPI.MainActivity).e(a5);
        }
    }

    public static void setLog(boolean z5) {
        FFAPI.MainActivity.getSharedPreferences("FFLocalNtf", 0).edit().putBoolean(SHARED_PREFS_KEY_LOG, z5).commit();
    }

    public static void setupTimeoutSettings(String str) {
        log(FFAPI.MainActivity, "setupTimeoutSettings: " + str);
        _saveTimeoutSettings(FFAPI.MainActivity, _parseTimeoutSettings_V1(str));
    }

    public static void unscheduleAllLocalNotifications() {
        _unsheduleAllLocalNtfs(FFAPI.MainActivity);
    }

    public static void unscheduleLocalNotification(int i5, String str) {
        int _NtfId = _NtfId(i5);
        HashMap<Integer, HashMap<String, _NtfTask>> _loadNtfTasks = _loadNtfTasks(FFAPI.MainActivity);
        _NtfTask _findNtfTask = _findNtfTask(_loadNtfTasks, _NtfId, str);
        if (_findNtfTask == null) {
            return;
        }
        _unscheduleLocalNtf(FFAPI.MainActivity, _findNtfTask);
        _wipeNtfTask(_loadNtfTasks, _NtfId, str);
        _saveNtfTasks(FFAPI.MainActivity, _loadNtfTasks);
    }

    private static void _wipeNtfTask(HashMap<Integer, HashMap<String, _NtfTask>> hashMap, int i5, String str) {
        HashMap<String, _NtfTask> hashMap2;
        if (hashMap == null || (hashMap2 = hashMap.get(Integer.valueOf(i5))) == null) {
            return;
        }
        hashMap2.remove(str);
        if (hashMap2.size() <= 0) {
            hashMap.remove(Integer.valueOf(i5));
        }
    }

    public static void log(Context context, String str, Throwable th) {
        if (th == null) {
            Log.v("FFLocalNtf", str);
        } else {
            Log.w("FFLocalNtf", str, th);
        }
        if (context.getSharedPreferences("FFLocalNtf", 0).getBoolean(SHARED_PREFS_KEY_LOG, false)) {
            if (th != null) {
                Log.w("FFLocalNtf", str, th);
            } else {
                Log.i("FFLocalNtf", str);
            }
            File file = new File(context.getExternalFilesDir(null), "FFLocalNtf.log");
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e5) {
                    Log.e("FFLocalNtf", "logFile.createNewFile", e5);
                    return;
                }
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                try {
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream);
                    try {
                        String format = sdf.format(new Date());
                        if (th == null) {
                            outputStreamWriter.write("[" + format + "] " + str + "\n");
                        } else {
                            outputStreamWriter.write("[" + format + "] " + str + ": " + th.getMessage() + "\n");
                            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                                outputStreamWriter.write("\t" + stackTraceElement.toString() + "\n");
                            }
                        }
                        outputStreamWriter.flush();
                        outputStreamWriter.close();
                        fileOutputStream.close();
                    } finally {
                    }
                } finally {
                }
            } catch (IOException e6) {
                Log.e("FFLocalNtf", "log writing exception", e6);
            }
        }
    }

    public static void unscheduleLocalNotification(int i5) {
        HashMap<Integer, HashMap<String, _NtfTask>> _loadNtfTasks = _loadNtfTasks(FFAPI.MainActivity);
        int _NtfId = _NtfId(i5);
        HashMap<String, _NtfTask> hashMap = _loadNtfTasks.get(Integer.valueOf(_NtfId));
        if (hashMap == null) {
            return;
        }
        Iterator<_NtfTask> it = hashMap.values().iterator();
        while (it.hasNext()) {
            _unscheduleLocalNtf(FFAPI.MainActivity, it.next());
        }
        _wipeNtfTask(_loadNtfTasks, _NtfId);
        _saveNtfTasks(FFAPI.MainActivity, _loadNtfTasks);
    }

    public static void scheduleLocalNotification(int i5, String str, String str2, long j5, int i6, int i7, String str3, String str4) {
        _NtfTask _ntftask = new _NtfTask();
        _ntftask.notify_type = i5;
        _ntftask.guid = "";
        _ntftask.notification_id = _NtfId(i5);
        _ntftask.channel_id = str4;
        _ntftask.title = str;
        _ntftask.content = str2;
        _ntftask.time_ms = j5;
        _ntftask.repeat_interval_ms = i6;
        _ntftask.repeat_times = i7;
        _ntftask.uri = str3;
        HashMap<Integer, HashMap<String, _NtfTask>> _loadNtfTasks = _loadNtfTasks(FFAPI.MainActivity);
        _wipeNtfTask(_loadNtfTasks, _ntftask.notification_id);
        _unscheduleLocalNtf(FFAPI.MainActivity, _ntftask);
        _fileNtfTask(_loadNtfTasks, _ntftask);
        _saveNtfTasks(FFAPI.MainActivity, _loadNtfTasks);
        _scheduleLocalNtf(FFAPI.MainActivity, _ntftask);
    }
}
