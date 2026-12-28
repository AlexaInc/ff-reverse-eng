package com.google.firebase.messaging.cpp;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class ListenerService extends com.google.firebase.messaging.FirebaseMessagingService {
    public static final java.lang.String MESSAGE_TYPE_DELETED = "deleted_messages";
    public static final java.lang.String MESSAGE_TYPE_SEND_ERROR = "send_error";
    public static final java.lang.String MESSAGE_TYPE_SEND_EVENT = "send_event";
    private static final java.lang.String TAG = "FIREBASE_LISTENER";
    private final com.google.firebase.messaging.cpp.c messageWriter;

    public ListenerService() {
        this(com.google.firebase.messaging.cpp.c.a());
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onDeletedMessages() {
        com.google.firebase.messaging.cpp.b.a(TAG, "onDeletedMessages");
        this.messageWriter.f(this, null, MESSAGE_TYPE_DELETED, null);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(com.google.firebase.messaging.RemoteMessage remoteMessage) {
        this.messageWriter.e(this, remoteMessage, false, null);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageSent(java.lang.String str) {
        com.google.firebase.messaging.cpp.b.a(TAG, java.lang.String.format("onMessageSent messageId=%s", str));
        this.messageWriter.f(this, str, MESSAGE_TYPE_SEND_EVENT, null);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(java.lang.String str) {
        com.google.firebase.messaging.cpp.b.a(TAG, java.lang.String.format("onNewToken token=%s", str));
        com.google.firebase.messaging.cpp.RegistrationIntentService.writeTokenToInternalStorage(this, str);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onSendError(java.lang.String str, java.lang.Exception exc) {
        com.google.firebase.messaging.cpp.b.a(TAG, java.lang.String.format("onSendError messageId=%s exception=%s", str, exc.toString()));
        this.messageWriter.f(this, str, MESSAGE_TYPE_SEND_ERROR, exc.toString());
    }

    public ListenerService(com.google.firebase.messaging.cpp.c cVar) {
        this.messageWriter = cVar;
    }
}
