package com.dts.freefireth;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FFLocalNotification {
    public static final java.lang.String INTENT_EXTRA_LOCAL_NOTIFICATION_INDEX_NAME = "LocalNotificationIndex";
    public static final java.lang.String INTENT_EXTRA_LOCAL_NOTIFICATION_NAME = "LocalNotification";
    public static final java.lang.String INTENT_EXTRA_NOTIFY_TYPE = "FreeFireNotifyType";
    public static final java.lang.String LOG_TAG = "FFLocalNtf";
    public static final java.lang.String SHARED_PREFERENCE_KEY_LOCAL_NOTIFICATIONS = "LocalNotifications";
    public static final java.lang.String SHARED_PREFERENCE_KEY_LOCAL_NOTIFICATION_RECORDS = "LocalNotificationRecords";
    public static final java.lang.String SHARED_PREFERENCE_KEY_LOCAL_NTF_DELAY_RECORDS = "LocalNtfdelayRecords";
    public static final java.lang.String SHARED_PREFERENCE_KEY_LOCAL_NTF_TIMEOUTS = "LocalNtfTimeouts";
    public static final java.lang.String SHARED_PREFERENCE_NAME = "FreeFireSharedPreference";
    private static final java.lang.String SHARED_PREFS_KEY_LOG = "log";
    private static final java.lang.String SHARED_PREFS_NAME = "FFLocalNtf";
    private static java.text.SimpleDateFormat sdf;

    private static class DelayRecords_V1 {

        @com.google.gson.annotations.SerializedName("NtfDelays")
        public java.util.ArrayList<com.dts.freefireth.FFLocalNotification.DelayRecords_V1.Delay> NtfDelays;

        public static class Delay {

            @com.google.gson.annotations.SerializedName("Delay")
            public int Delay;

            @com.google.gson.annotations.SerializedName("Timeout")
            public int Timeout;

            @com.google.gson.annotations.SerializedName(com.appff.haptic.base.Utils.EVENT_KEY_HE_TYPE)
            public int Type;
        }

        private DelayRecords_V1() {
        }
    }

    private static class TimeoutSettings_V1 {

        @com.google.gson.annotations.SerializedName("TimeoutMins")
        public java.util.HashMap<java.lang.Integer, java.lang.Integer> TimeoutMins;

        private TimeoutSettings_V1() {
        }
    }

    static {
        try {
            java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", java.util.Locale.getDefault());
            sdf = simpleDateFormat;
            simpleDateFormat.setTimeZone(java.util.TimeZone.getDefault());
        } catch (java.lang.Throwable th) {
            android.util.Log.e("FFLocalNtf", "static load", th);
        }
    }

    private static int _LegacyNtfReqCode(com.dts.freefireth._NtfTask _ntftask, int i9) {
        return (_ntftask.notification_id * com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF) + i9;
    }

    private static int _NtfId(int i9) {
        return i9 + com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
    }

    private static void _fileNtfTask(java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> hashMap, com.dts.freefireth._NtfTask _ntftask) {
        if (hashMap == null) {
            return;
        }
        java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask> hashMap2 = hashMap.get(java.lang.Integer.valueOf(_ntftask.notification_id));
        if (hashMap2 == null) {
            hashMap2 = new java.util.HashMap<>();
        }
        hashMap2.put(_ntftask.guid, _ntftask);
        hashMap.put(java.lang.Integer.valueOf(_ntftask.notification_id), hashMap2);
    }

    private static com.dts.freefireth._NtfTask _findNtfTask(java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> hashMap, int i9, java.lang.String str) {
        java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask> hashMap2;
        if (hashMap == null || (hashMap2 = hashMap.get(java.lang.Integer.valueOf(i9))) == null) {
            return null;
        }
        return hashMap2.get(str);
    }

    public static void _hideAllLocalNotifications(android.content.Context context) {
        androidx.core.app.u.f(context).d();
    }

    public static void _hideLocalNtf(android.content.Context context, com.dts.freefireth._NtfTask _ntftask) {
        androidx.core.app.u f9 = androidx.core.app.u.f(context);
        java.lang.String str = _ntftask.guid;
        if (str == null || str.length() <= 0) {
            f9.b(_ntftask.notification_id);
        } else {
            f9.c(_ntftask.guid, _ntftask.notification_id);
        }
    }

    private static com.dts.freefireth.FFLocalNotification.DelayRecords_V1 _loadDelayRecords(android.content.Context context) {
        try {
            android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0);
            if (sharedPreferences == null) {
                return null;
            }
            return _parseDelayRecords_V1(sharedPreferences.getString(SHARED_PREFERENCE_KEY_LOCAL_NTF_DELAY_RECORDS, null));
        } catch (java.lang.Throwable th) {
            android.util.Log.e("FFLocalNtf", "_loadDelayRecords", th);
            return null;
        }
    }

    private static java.util.HashMap<java.lang.Integer, java.lang.Integer> _loadLocalNotificationRecords(android.content.Context context) {
        com.google.gson.Gson gson = new com.google.gson.Gson();
        java.lang.String _readLocalNotificationRecords = _readLocalNotificationRecords(context);
        if (_readLocalNotificationRecords == null) {
            return null;
        }
        java.util.HashMap<java.lang.Integer, java.lang.Integer> hashMap = new java.util.HashMap<>();
        try {
            if (_readLocalNotificationRecords.length() > 0) {
                return (java.util.HashMap) gson.fromJson(_readLocalNotificationRecords, new com.google.gson.reflect.TypeToken<java.util.HashMap<java.lang.Integer, java.lang.Integer>>() { // from class: com.dts.freefireth.FFLocalNotification.3
                }.getType());
            }
        } catch (com.google.gson.JsonSyntaxException | java.lang.NullPointerException unused) {
        }
        return hashMap;
    }

    private static java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> _loadNtfTasks(android.content.Context context) {
        com.google.gson.Gson gson = new com.google.gson.Gson();
        java.lang.String string = context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0).getString(SHARED_PREFERENCE_KEY_LOCAL_NOTIFICATIONS, null);
        java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> hashMap = new java.util.HashMap<>();
        if (string != null) {
            try {
                if (string.length() > 0) {
                    java.lang.reflect.Type type = new com.google.gson.reflect.TypeToken<java.util.HashMap<java.lang.Integer, com.dts.freefireth._NtfTask>>() { // from class: com.dts.freefireth.FFLocalNotification.1
                    }.getType();
                    try {
                        java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> hashMap2 = (java.util.HashMap) gson.fromJson(string, new com.google.gson.reflect.TypeToken<java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>>>() { // from class: com.dts.freefireth.FFLocalNotification.2
                        }.getType());
                        if (hashMap2 != null) {
                            return hashMap2;
                        }
                    } catch (java.lang.Throwable unused) {
                    }
                    try {
                        java.util.HashMap hashMap3 = (java.util.HashMap) gson.fromJson(string, type);
                        if (hashMap3 != null) {
                            java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> hashMap4 = new java.util.HashMap<>();
                            for (java.lang.Integer num : hashMap3.keySet()) {
                                num.intValue();
                                java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask> hashMap5 = new java.util.HashMap<>();
                                hashMap5.put("", (com.dts.freefireth._NtfTask) hashMap3.get(num));
                                hashMap4.put(num, hashMap5);
                            }
                            return hashMap4;
                        }
                    } catch (java.lang.Throwable unused2) {
                    }
                    return null;
                }
            } catch (com.google.gson.JsonSyntaxException e9) {
                android.util.Log.e("FFLocalNtf", "_loadNtfTasks: " + string, e9);
            } catch (java.lang.NullPointerException e10) {
                android.util.Log.e("FFLocalNtf", "_loadNtfTasks: " + string, e10);
            }
        }
        return hashMap;
    }

    private static com.dts.freefireth.FFLocalNotification.TimeoutSettings_V1 _loadTimeoutSettings(android.content.Context context) {
        try {
            android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0);
            if (sharedPreferences == null) {
                return null;
            }
            return _parseTimeoutSettings_V1(sharedPreferences.getString(SHARED_PREFERENCE_KEY_LOCAL_NTF_TIMEOUTS, null));
        } catch (java.lang.Throwable th) {
            android.util.Log.e("FFLocalNtf", "_loadTimeoutSettings", th);
            return null;
        }
    }

    private static com.dts.freefireth.FFLocalNotification.DelayRecords_V1 _parseDelayRecords_V1(java.lang.String str) {
        com.google.gson.Gson gson = new com.google.gson.Gson();
        if (str == null) {
            return null;
        }
        try {
            return str.length() > 0 ? (com.dts.freefireth.FFLocalNotification.DelayRecords_V1) gson.fromJson(str, new com.google.gson.reflect.TypeToken<com.dts.freefireth.FFLocalNotification.DelayRecords_V1>() { // from class: com.dts.freefireth.FFLocalNotification.5
            }.getType()) : new com.dts.freefireth.FFLocalNotification.DelayRecords_V1();
        } catch (com.google.gson.JsonSyntaxException | java.lang.NullPointerException unused) {
            return null;
        }
    }

    private static com.dts.freefireth.FFLocalNotification.TimeoutSettings_V1 _parseTimeoutSettings_V1(java.lang.String str) {
        com.google.gson.Gson gson = new com.google.gson.Gson();
        if (str == null) {
            return null;
        }
        try {
            return str.length() > 0 ? (com.dts.freefireth.FFLocalNotification.TimeoutSettings_V1) gson.fromJson(str, new com.google.gson.reflect.TypeToken<com.dts.freefireth.FFLocalNotification.TimeoutSettings_V1>() { // from class: com.dts.freefireth.FFLocalNotification.4
            }.getType()) : new com.dts.freefireth.FFLocalNotification.TimeoutSettings_V1();
        } catch (com.google.gson.JsonSyntaxException | java.lang.NullPointerException unused) {
            return null;
        }
    }

    private static java.lang.String _readLocalNotificationRecords(android.content.Context context) {
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0);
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

    private static void _recordLocalNotification(android.content.Context context, int i9) {
        java.util.HashMap<java.lang.Integer, java.lang.Integer> _loadLocalNotificationRecords = _loadLocalNotificationRecords(context);
        if (_loadLocalNotificationRecords == null) {
            _loadLocalNotificationRecords = new java.util.HashMap<>();
        }
        if (_loadLocalNotificationRecords.containsKey(java.lang.Integer.valueOf(i9))) {
            _loadLocalNotificationRecords.put(java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(_loadLocalNotificationRecords.get(java.lang.Integer.valueOf(i9)).intValue() + 1));
        } else {
            _loadLocalNotificationRecords.put(java.lang.Integer.valueOf(i9), 1);
        }
        _saveLocalNotificationRecords(context, _loadLocalNotificationRecords);
    }

    static void _rescheduleAllLocalNtfs(android.content.Context context) {
        java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> _loadNtfTasks = _loadNtfTasks(context);
        java.util.Iterator<java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> it = _loadNtfTasks.values().iterator();
        while (it.hasNext()) {
            java.util.Iterator<com.dts.freefireth._NtfTask> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                _scheduleLocalNtf(context, it2.next());
            }
        }
        _saveNtfTasks(context, _loadNtfTasks);
    }

    private static void _saveDelayRecords(android.content.Context context, com.dts.freefireth.FFLocalNotification.DelayRecords_V1 delayRecords_V1) {
        try {
            com.google.gson.Gson gson = new com.google.gson.Gson();
            context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0).edit().putString(SHARED_PREFERENCE_KEY_LOCAL_NTF_DELAY_RECORDS, delayRecords_V1 != null ? gson.toJson(delayRecords_V1) : null).commit();
        } catch (java.lang.Throwable th) {
            android.util.Log.e("FFLocalNtf", "_saveDelayRecords", th);
        }
    }

    private static void _saveLocalNotificationRecords(android.content.Context context, java.util.HashMap<java.lang.Integer, java.lang.Integer> hashMap) {
        com.google.gson.Gson gson = new com.google.gson.Gson();
        context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0).edit().putString(SHARED_PREFERENCE_KEY_LOCAL_NOTIFICATION_RECORDS, hashMap != null ? gson.toJson(hashMap) : null).commit();
    }

    static void _saveNtfTasks(android.content.Context context, java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> hashMap) {
        com.google.gson.Gson gson = new com.google.gson.Gson();
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0);
        sharedPreferences.edit().putString(SHARED_PREFERENCE_KEY_LOCAL_NOTIFICATIONS, gson.toJson(hashMap)).commit();
    }

    private static void _saveTimeoutSettings(android.content.Context context, com.dts.freefireth.FFLocalNotification.TimeoutSettings_V1 timeoutSettings_V1) {
        try {
            com.google.gson.Gson gson = new com.google.gson.Gson();
            context.getSharedPreferences(SHARED_PREFERENCE_NAME, 0).edit().putString(SHARED_PREFERENCE_KEY_LOCAL_NTF_TIMEOUTS, timeoutSettings_V1 != null ? gson.toJson(timeoutSettings_V1) : null).commit();
        } catch (java.lang.Throwable th) {
            android.util.Log.e("FFLocalNtf", "_saveTimeoutSettings", th);
        }
    }

    static void _scheduleLocalNtf(android.content.Context context, com.dts.freefireth._NtfTask _ntftask) {
        try {
            android.app.AlarmManager alarmManager = (android.app.AlarmManager) context.getSystemService("alarm");
            log(context, java.lang.String.format("+: type: %d, guid: %s, time: %s(%d), rpt: %s, intv: %s", java.lang.Integer.valueOf(_ntftask.notify_type), _ntftask.guid, sdf.format(new java.util.Date(_ntftask.time_ms)), java.lang.Long.valueOf(_ntftask.time_ms), java.lang.Integer.valueOf(_ntftask.repeat_times), java.lang.Integer.valueOf(_ntftask.repeat_interval_ms)));
            long j9 = _ntftask.time_ms;
            for (int i9 = 0; i9 <= _ntftask.repeat_times; i9++) {
                android.app.PendingIntent broadcast = android.app.PendingIntent.getBroadcast(context, _LegacyNtfReqCode(_ntftask, i9), getLocalNtfIntent(context, _ntftask, i9), 335544320);
                if (android.os.Build.VERSION.SDK_INT >= 23) {
                    alarmManager.setAndAllowWhileIdle(0, j9, broadcast);
                } else {
                    alarmManager.set(0, j9, broadcast);
                }
                j9 += _ntftask.repeat_interval_ms;
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.w("FFLocalNtf", "_scheduleLocalNtf", th);
        }
    }

    public static void _showLocalNtf(android.content.Context context, com.dts.freefireth._NtfTask _ntftask, int i9) {
        _hideLocalNtf(context, _ntftask);
        if (isChannelEnabled(context, _ntftask.channel_id)) {
            androidx.core.app.u f9 = androidx.core.app.u.f(context);
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.dts.freefireth.FFMainActivity.class);
            intent.setData(android.net.Uri.parse(_ntftask.uri));
            intent.putExtra(INTENT_EXTRA_NOTIFY_TYPE, _ntftask.notify_type);
            java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> _loadNtfTasks = _loadNtfTasks(context);
            if (i9 > _ntftask.repeat_times) {
                java.lang.String str = _ntftask.guid;
                if (str == null || str.length() <= 0) {
                    _wipeNtfTask(_loadNtfTasks, _ntftask.notification_id);
                } else {
                    _wipeNtfTask(_loadNtfTasks, _ntftask.notification_id, _ntftask.guid);
                }
                _saveNtfTasks(context, _loadNtfTasks);
                _unscheduleLocalNtf(context, _ntftask);
                return;
            }
            if (_recordAndCheckDelay(context, _ntftask, i9)) {
                android.app.PendingIntent activity = android.app.PendingIntent.getActivity(context, 0, intent, 67108864);
                androidx.core.app.q.e eVar = new androidx.core.app.q.e(context, _ntftask.channel_id);
                eVar.j(_ntftask.title).i(_ntftask.content).h(activity).e(true);
                int i10 = android.os.Build.VERSION.SDK_INT;
                if (i10 < 26) {
                    eVar.v(android.net.Uri.parse("android.resource://" + com.dts.freefireth.variant.FreeFireBuildVariant.GetPackageName() + "/" + com.dts.freefireth.FFAPI.R(context, "raw", "fflogo")), 5);
                }
                if (i10 >= 23) {
                    eVar.n(android.graphics.BitmapFactory.decodeResource(context.getResources(), com.dts.freefireth.FFAPI.R_drawable(context, "notify_icon")));
                }
                eVar.t(com.dts.freefireth.FFAPI.R_drawable(context, "small_icon"));
                _recordLocalNotification(context, _ntftask.notify_type);
                android.app.Notification b9 = eVar.b();
                java.lang.String str2 = _ntftask.guid;
                if (str2 == null || str2.length() <= 0) {
                    f9.k(_ntftask.notification_id, b9);
                } else {
                    f9.l(_ntftask.guid, _ntftask.notification_id, b9);
                }
                log(context, java.lang.String.format("@ ntf: type %d guid %s, %d of %d", java.lang.Integer.valueOf(_ntftask.notify_type), _ntftask.guid, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(_ntftask.repeat_times)));
                if (i9 >= _ntftask.repeat_times) {
                    java.lang.String str3 = _ntftask.guid;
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

    static void _unscheduleLocalNtf(android.content.Context context, com.dts.freefireth._NtfTask _ntftask) {
        try {
            android.app.AlarmManager alarmManager = (android.app.AlarmManager) context.getSystemService("alarm");
            log(context, java.lang.String.format("- type: %d, guid: %s", java.lang.Integer.valueOf(_ntftask.notify_type), _ntftask.guid));
            for (int i9 = 0; i9 <= _ntftask.repeat_times; i9++) {
                android.app.PendingIntent broadcast = android.app.PendingIntent.getBroadcast(context, _LegacyNtfReqCode(_ntftask, i9), getLocalNtfIntent(context, _ntftask, i9), 603979776);
                if (broadcast != null) {
                    alarmManager.cancel(broadcast);
                    return;
                }
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.w("FFLocalNtf", "_unscheduleLocalNtf", th);
        }
        _unscheduleLocalNtf_49(context, _ntftask);
    }

    static void _unscheduleLocalNtf_49(android.content.Context context, com.dts.freefireth._NtfTask _ntftask) {
        try {
            android.app.AlarmManager alarmManager = (android.app.AlarmManager) context.getSystemService("alarm");
            log(context, java.lang.String.format("- type: %d, guid: %s", java.lang.Integer.valueOf(_ntftask.notify_type), _ntftask.guid));
            for (int i9 = 0; i9 <= _ntftask.repeat_times; i9++) {
                android.app.PendingIntent broadcast = android.app.PendingIntent.getBroadcast(context, _LegacyNtfReqCode(_ntftask, i9), getLocalNotificationIntent_49(context, _ntftask, i9), 570425344);
                if (broadcast != null) {
                    alarmManager.cancel(broadcast);
                }
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.w("FFLocalNtf", "_unscheduleLocalNtf_48", th);
        }
    }

    static void _unscheduleLocalNtfs(android.content.Context context, int i9) {
        java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> _loadNtfTasks = _loadNtfTasks(context);
        int _NtfId = _NtfId(i9);
        if (_loadNtfTasks.containsKey(java.lang.Integer.valueOf(_NtfId))) {
            java.util.Iterator<com.dts.freefireth._NtfTask> it = _loadNtfTasks.get(java.lang.Integer.valueOf(_NtfId)).values().iterator();
            while (it.hasNext()) {
                _unscheduleLocalNtf(context, it.next());
            }
            _loadNtfTasks.remove(java.lang.Integer.valueOf(_NtfId));
            _saveNtfTasks(context, _loadNtfTasks);
        }
    }

    static void _unsheduleAllLocalNtfs(android.content.Context context) {
        java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> _loadNtfTasks = _loadNtfTasks(context);
        java.util.Iterator<java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> it = _loadNtfTasks.values().iterator();
        while (it.hasNext()) {
            java.util.Iterator<com.dts.freefireth._NtfTask> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                _unscheduleLocalNtf(context, it2.next());
            }
        }
        _loadNtfTasks.clear();
        _saveNtfTasks(context, _loadNtfTasks);
    }

    private static void _wipeNtfTask(java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> hashMap, int i9) {
        if (hashMap == null) {
            return;
        }
        hashMap.remove(java.lang.Integer.valueOf(i9));
    }

    public static boolean areNotificationsEnabled() {
        return androidx.core.app.u.f(com.dts.freefireth.FFAPI.MainActivity).a();
    }

    public static void clearAllNotifications() {
        com.dts.freefireth.FFMainActivity fFMainActivity = com.dts.freefireth.FFAPI.MainActivity;
        if (fFMainActivity != null) {
            androidx.core.app.u.f(fFMainActivity).d();
        }
    }

    public static void clearLocalNotificationRecords() {
        _saveLocalNotificationRecords(com.dts.freefireth.FFAPI.MainActivity, null);
    }

    public static void clearLocalNtfDelayRecords() {
        _saveDelayRecords(com.dts.freefireth.FFAPI.MainActivity, null);
    }

    public static java.lang.String getDelayRecords() {
        try {
            com.dts.freefireth.FFLocalNotification.DelayRecords_V1 _loadDelayRecords = _loadDelayRecords(com.dts.freefireth.FFAPI.MainActivity);
            if (_loadDelayRecords == null) {
                return null;
            }
            return new com.google.gson.Gson().toJson(_loadDelayRecords);
        } catch (java.lang.Throwable th) {
            android.util.Log.e("FFLocalNtf", "getDelayRecords", th);
            return "";
        }
    }

    private static android.content.Intent getLocalNotificationIntent_49(android.content.Context context, com.dts.freefireth._NtfTask _ntftask, int i9) {
        android.content.Intent intent = new android.content.Intent(com.dts.freefireth.FFBroadcastReceiver.ACTION_LOCAL_NOTIFICATION);
        intent.setClass(context, com.dts.freefireth.FFBroadcastReceiver.class);
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            intent.setIdentifier(_ntftask.guid);
        } else {
            java.lang.String str = _ntftask.guid;
            if (str != null && str.length() > 0) {
                intent.setType(_ntftask.guid);
            }
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putParcelable(INTENT_EXTRA_LOCAL_NOTIFICATION_NAME, _ntftask);
        intent.putExtra(INTENT_EXTRA_LOCAL_NOTIFICATION_NAME, bundle);
        intent.putExtra(INTENT_EXTRA_LOCAL_NOTIFICATION_INDEX_NAME, i9);
        return intent;
    }

    private static android.content.Intent getLocalNtfIntent(android.content.Context context, com.dts.freefireth._NtfTask _ntftask, int i9) {
        android.content.Intent intent = new android.content.Intent(com.dts.freefireth.FFBroadcastReceiver.ACTION_LOCAL_NOTIFICATION);
        intent.setClass(context, com.dts.freefireth.FFBroadcastReceiver.class);
        java.lang.String str = _ntftask.guid;
        if (str != null && str.length() > 0) {
            try {
                intent.setData(android.net.Uri.parse("fflocalntf://" + _ntftask.guid));
            } catch (java.lang.Throwable th) {
                android.util.Log.w("FFLocalNtf", "getLocalNtfIntent", th);
            }
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putParcelable(INTENT_EXTRA_LOCAL_NOTIFICATION_NAME, _ntftask);
        intent.putExtra(INTENT_EXTRA_LOCAL_NOTIFICATION_NAME, bundle);
        intent.putExtra(INTENT_EXTRA_LOCAL_NOTIFICATION_INDEX_NAME, i9);
        return intent;
    }

    public static void gotoChannelNotificationSettings(int i9) {
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            android.content.Intent intent = new android.content.Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", com.dts.freefireth.FFAPI.MainActivity.getPackageName());
            intent.putExtra("android.provider.extra.CHANNEL_ID", i9);
            com.dts.freefireth.FFAPI.MainActivity.startActivity(intent);
        }
    }

    public static boolean hasNotificationChannels() {
        return android.os.Build.VERSION.SDK_INT >= 26;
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
            int r1 = com.dts.freefireth.AbstractC1136n.a(r4)
            r2 = 0
            if (r1 != 0) goto L18
            return r2
        L18:
            r1 = 28
            if (r0 < r1) goto L2f
            java.lang.String r4 = com.dts.freefireth.AbstractC1137o.a(r4)
            if (r4 == 0) goto L2f
            android.app.NotificationChannelGroup r3 = r3.i(r4)
            if (r3 == 0) goto L2f
            boolean r3 = com.dts.freefireth.AbstractC1138p.a(r3)
            if (r3 == 0) goto L2f
            return r2
        L2f:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dts.freefireth.FFLocalNotification.isChannelEnabled(android.content.Context, java.lang.String):boolean");
    }

    public static boolean isNotificationChannelEnabled(java.lang.String str) {
        return isChannelEnabled(com.dts.freefireth.FFAPI.MainActivity, str);
    }

    public static void log(android.content.Context context, java.lang.String str) {
        log(context, str, null);
    }

    public static java.lang.String readLocalNotificationRecords() {
        return _readLocalNotificationRecords(com.dts.freefireth.FFAPI.MainActivity);
    }

    public static void scheduleLocalNotification(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3, long j9, int i10, int i11, java.lang.String str4, java.lang.String str5) {
        com.dts.freefireth._NtfTask _ntftask = new com.dts.freefireth._NtfTask();
        _ntftask.notify_type = i9;
        _ntftask.guid = str;
        _ntftask.notification_id = _NtfId(i9);
        _ntftask.channel_id = str5;
        _ntftask.title = str2;
        _ntftask.content = str3;
        _ntftask.time_ms = j9;
        _ntftask.repeat_interval_ms = i10;
        _ntftask.repeat_times = i11;
        _ntftask.uri = str4;
        java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> _loadNtfTasks = _loadNtfTasks(com.dts.freefireth.FFAPI.MainActivity);
        _fileNtfTask(_loadNtfTasks, _ntftask);
        _saveNtfTasks(com.dts.freefireth.FFAPI.MainActivity, _loadNtfTasks);
        _scheduleLocalNtf(com.dts.freefireth.FFAPI.MainActivity, _ntftask);
    }

    public static void setLocalNotificationChannel(java.lang.String str, int i9, java.lang.String str2, java.lang.String str3) {
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            android.app.NotificationChannel a9 = com.dts.freefireth.AbstractC1139q.a(str, str2, i9);
            a9.setDescription(str3);
            a9.setShowBadge(true);
            a9.setSound(android.net.Uri.parse("android.resource://" + com.dts.freefireth.variant.FreeFireBuildVariant.GetPackageName() + "/" + com.dts.freefireth.FFAPI.R(com.dts.freefireth.FFAPI.MainActivity, "raw", "fflogo")), new android.media.AudioAttributes.Builder().setContentType(4).setUsage(5).build());
            androidx.core.app.u.f(com.dts.freefireth.FFAPI.MainActivity).e(a9);
        }
    }

    public static void setLog(boolean z9) {
        com.dts.freefireth.FFAPI.MainActivity.getSharedPreferences("FFLocalNtf", 0).edit().putBoolean(SHARED_PREFS_KEY_LOG, z9).commit();
    }

    public static void setupTimeoutSettings(java.lang.String str) {
        log(com.dts.freefireth.FFAPI.MainActivity, "setupTimeoutSettings: " + str);
        _saveTimeoutSettings(com.dts.freefireth.FFAPI.MainActivity, _parseTimeoutSettings_V1(str));
    }

    public static void unscheduleAllLocalNotifications() {
        _unsheduleAllLocalNtfs(com.dts.freefireth.FFAPI.MainActivity);
    }

    public static void unscheduleLocalNotification(int i9, java.lang.String str) {
        int _NtfId = _NtfId(i9);
        java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> _loadNtfTasks = _loadNtfTasks(com.dts.freefireth.FFAPI.MainActivity);
        com.dts.freefireth._NtfTask _findNtfTask = _findNtfTask(_loadNtfTasks, _NtfId, str);
        if (_findNtfTask == null) {
            return;
        }
        _unscheduleLocalNtf(com.dts.freefireth.FFAPI.MainActivity, _findNtfTask);
        _wipeNtfTask(_loadNtfTasks, _NtfId, str);
        _saveNtfTasks(com.dts.freefireth.FFAPI.MainActivity, _loadNtfTasks);
    }

    private static void _wipeNtfTask(java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> hashMap, int i9, java.lang.String str) {
        java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask> hashMap2;
        if (hashMap == null || (hashMap2 = hashMap.get(java.lang.Integer.valueOf(i9))) == null) {
            return;
        }
        hashMap2.remove(str);
        if (hashMap2.size() <= 0) {
            hashMap.remove(java.lang.Integer.valueOf(i9));
        }
    }

    public static void log(android.content.Context context, java.lang.String str, java.lang.Throwable th) {
        if (th == null) {
            android.util.Log.v("FFLocalNtf", str);
        } else {
            android.util.Log.w("FFLocalNtf", str, th);
        }
        if (context.getSharedPreferences("FFLocalNtf", 0).getBoolean(SHARED_PREFS_KEY_LOG, false)) {
            if (th != null) {
                android.util.Log.w("FFLocalNtf", str, th);
            } else {
                android.util.Log.i("FFLocalNtf", str);
            }
            java.io.File file = new java.io.File(context.getExternalFilesDir(null), "FFLocalNtf.log");
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (java.io.IOException e9) {
                    android.util.Log.e("FFLocalNtf", "logFile.createNewFile", e9);
                    return;
                }
            }
            try {
                java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file, true);
                try {
                    java.io.OutputStreamWriter outputStreamWriter = new java.io.OutputStreamWriter(fileOutputStream);
                    try {
                        java.lang.String format = sdf.format(new java.util.Date());
                        if (th == null) {
                            outputStreamWriter.write("[" + format + "] " + str + "\n");
                        } else {
                            outputStreamWriter.write("[" + format + "] " + str + ": " + th.getMessage() + "\n");
                            for (java.lang.StackTraceElement stackTraceElement : th.getStackTrace()) {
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
            } catch (java.io.IOException e10) {
                android.util.Log.e("FFLocalNtf", "log writing exception", e10);
            }
        }
    }

    public static void unscheduleLocalNotification(int i9) {
        java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> _loadNtfTasks = _loadNtfTasks(com.dts.freefireth.FFAPI.MainActivity);
        int _NtfId = _NtfId(i9);
        java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask> hashMap = _loadNtfTasks.get(java.lang.Integer.valueOf(_NtfId));
        if (hashMap == null) {
            return;
        }
        java.util.Iterator<com.dts.freefireth._NtfTask> it = hashMap.values().iterator();
        while (it.hasNext()) {
            _unscheduleLocalNtf(com.dts.freefireth.FFAPI.MainActivity, it.next());
        }
        _wipeNtfTask(_loadNtfTasks, _NtfId);
        _saveNtfTasks(com.dts.freefireth.FFAPI.MainActivity, _loadNtfTasks);
    }

    public static void scheduleLocalNotification(int i9, java.lang.String str, java.lang.String str2, long j9, int i10, int i11, java.lang.String str3, java.lang.String str4) {
        com.dts.freefireth._NtfTask _ntftask = new com.dts.freefireth._NtfTask();
        _ntftask.notify_type = i9;
        _ntftask.guid = "";
        _ntftask.notification_id = _NtfId(i9);
        _ntftask.channel_id = str4;
        _ntftask.title = str;
        _ntftask.content = str2;
        _ntftask.time_ms = j9;
        _ntftask.repeat_interval_ms = i10;
        _ntftask.repeat_times = i11;
        _ntftask.uri = str3;
        java.util.HashMap<java.lang.Integer, java.util.HashMap<java.lang.String, com.dts.freefireth._NtfTask>> _loadNtfTasks = _loadNtfTasks(com.dts.freefireth.FFAPI.MainActivity);
        _wipeNtfTask(_loadNtfTasks, _ntftask.notification_id);
        _unscheduleLocalNtf(com.dts.freefireth.FFAPI.MainActivity, _ntftask);
        _fileNtfTask(_loadNtfTasks, _ntftask);
        _saveNtfTasks(com.dts.freefireth.FFAPI.MainActivity, _loadNtfTasks);
        _scheduleLocalNtf(com.dts.freefireth.FFAPI.MainActivity, _ntftask);
    }
}
