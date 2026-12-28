package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class MessageForwardingService extends androidx.core.app.JobIntentService {
    public static void a(android.content.Context context, android.content.Intent intent) {
        androidx.core.app.JobIntentService.enqueueWork(context, (java.lang.Class<?>) com.google.firebase.messaging.MessageForwardingService.class, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, intent);
    }

    static void b(android.content.Context context, android.content.Intent intent, com.google.firebase.messaging.cpp.c cVar) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("onHandleIntent ");
        sb.append(intent == null ? "null intent" : intent.getAction() == null ? "(null)" : intent.getAction());
        com.google.firebase.messaging.cpp.b.a("FIREBASE_MSG_FWDR", sb.toString());
        if (intent == null || intent.getAction() == null || !intent.getAction().equals("com.google.android.c2dm.intent.RECEIVE")) {
            return;
        }
        android.os.Bundle extras = intent.getExtras();
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        sb2.append("extras: ");
        sb2.append(extras != null ? extras.toString() : "(null)");
        com.google.firebase.messaging.cpp.b.a("FIREBASE_MSG_FWDR", sb2.toString());
        if (extras != null) {
            com.google.firebase.messaging.RemoteMessage remoteMessage = new com.google.firebase.messaging.RemoteMessage(extras);
            com.google.firebase.messaging.cpp.b.a("FIREBASE_MSG_FWDR", "message: " + remoteMessage.toString());
            if (remoteMessage.K2() == null || remoteMessage.L2() == null) {
                return;
            }
            cVar.e(context, remoteMessage, true, intent.getData());
        }
    }

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(android.content.Intent intent) {
        b(this, intent, com.google.firebase.messaging.cpp.c.a());
    }
}
