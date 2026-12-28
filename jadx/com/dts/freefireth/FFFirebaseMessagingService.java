package com.dts.freefireth;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.RemoteMessage;
import com.google.firebase.messaging.cpp.ListenerService;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FFFirebaseMessagingService extends ListenerService {
    private static final String INTENT_ACTION_RECEIVE = "com.google.android.c2dm.intent.RECEIVE";
    private static final String INTENT_EXTRA_KEY_MSG_ID = "google.message_id";
    private static final String INTENT_EXTRA_KEY_SENT_TIME = "google.sent_time";
    private static final String LOG_TAG = "FF_FCM_SVC";
    private static final String SHARED_PREFS_KEY_CACHE_RMT_MSG = "CACHE_RMT_MSG";
    private static final String SHARED_PREFS_KEY_RMT_MSG = "RMT_MSG";
    private static final String SHARED_PREFS_NAME = "FF_FCM_SVC";

    private static class FcmRmtMsg {
        public HashMap<String, String> Data;
        public long RecvTime;

        private FcmRmtMsg() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void cacheMessage(Bundle bundle) {
        if (bundle == null) {
            Log.w("FF_FCM_SVC", "cacheMessage: bundle is null");
            return;
        }
        if (bundle.size() <= 0) {
            Log.w("FF_FCM_SVC", "cacheMessage: bundle is empty");
            return;
        }
        String string = bundle.getString(INTENT_EXTRA_KEY_MSG_ID);
        if (string == null || string.length() <= 0) {
            Log.w("FF_FCM_SVC", "cacheMessage: msg id empty");
            return;
        }
        FcmRmtMsg fcmRmtMsg = new FcmRmtMsg();
        fcmRmtMsg.RecvTime = System.currentTimeMillis();
        fcmRmtMsg.Data = new HashMap<>();
        for (String str : bundle.keySet()) {
            fcmRmtMsg.Data.put(str, bundle.get(str).toString());
        }
        List cachedMessages = getCachedMessages(this);
        if (cachedMessages == null) {
            cachedMessages = new LinkedList();
        }
        cachedMessages.add(fcmRmtMsg);
        setCachedMessages(this, cachedMessages);
    }

    public static void cacheRmtMsg(Context context, boolean z5) {
        context.getSharedPreferences("FF_FCM_SVC", 0).edit().putBoolean(SHARED_PREFS_KEY_CACHE_RMT_MSG, z5).apply();
    }

    public static List<FcmRmtMsg> getCachedMessages(Context context) {
        String cachedMessagesString = getCachedMessagesString(context);
        if (cachedMessagesString == null) {
            return null;
        }
        try {
            return (List) new Gson().fromJson(cachedMessagesString, new TypeToken<List<FcmRmtMsg>>() { // from class: com.dts.freefireth.FFFirebaseMessagingService.1
            }.getType());
        } catch (Throwable th) {
            Log.e("FF_FCM_SVC", "getCachedMessages: " + th.getMessage(), th);
            return null;
        }
    }

    public static String getCachedMessagesString(Context context) {
        return context.getSharedPreferences("FF_FCM_SVC", 0).getString(SHARED_PREFS_KEY_RMT_MSG, null);
    }

    public static void setCachedMessages(Context context, List<FcmRmtMsg> list) {
        String str;
        Gson gson = new Gson();
        if (list != null && !list.isEmpty()) {
            try {
                str = gson.toJson(list);
            } catch (Throwable th) {
                Log.e("FF_FCM_SVC", "setCachedMessages: " + th.getMessage(), th);
            }
            context.getSharedPreferences("FF_FCM_SVC", 0).edit().putString(SHARED_PREFS_KEY_RMT_MSG, str).apply();
        }
        str = null;
        context.getSharedPreferences("FF_FCM_SVC", 0).edit().putString(SHARED_PREFS_KEY_RMT_MSG, str).apply();
    }

    public static boolean shouldCacheRmtMsg(Context context) {
        return context.getSharedPreferences("FF_FCM_SVC", 0).getBoolean(SHARED_PREFS_KEY_CACHE_RMT_MSG, true);
    }

    public static void wipeMessages(Context context, String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        List<FcmRmtMsg> cachedMessages = getCachedMessages(context);
        LinkedList linkedList = new LinkedList();
        for (FcmRmtMsg fcmRmtMsg : cachedMessages) {
            int length = strArr.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    linkedList.add(fcmRmtMsg);
                    break;
                } else if (strArr[i5].equals(fcmRmtMsg.Data.get(INTENT_EXTRA_KEY_MSG_ID))) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        setCachedMessages(context, linkedList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void handleIntent(Intent intent) {
        super/*com.google.firebase.messaging.FirebaseMessagingService*/.handleIntent(intent);
        if (INTENT_ACTION_RECEIVE.equals(intent.getAction()) && shouldCacheRmtMsg(this)) {
            cacheMessage(intent.getExtras());
        }
    }

    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
    }

    public void onNewToken(@NonNull String str) {
        super.onNewToken(str);
    }
}
