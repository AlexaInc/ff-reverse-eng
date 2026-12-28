package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class FirebaseMessagingService extends com.google.firebase.messaging.AbstractServiceC1869i {
    public static final java.lang.String ACTION_DIRECT_BOOT_REMOTE_INTENT = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT";
    static final java.lang.String ACTION_NEW_TOKEN = "com.google.firebase.messaging.NEW_TOKEN";
    static final java.lang.String ACTION_REMOTE_INTENT = "com.google.android.c2dm.intent.RECEIVE";
    static final java.lang.String EXTRA_TOKEN = "token";
    private static final int RECENTLY_RECEIVED_MESSAGE_IDS_MAX_SIZE = 10;
    private static final java.util.Queue<java.lang.String> recentlyReceivedMessageIds = new java.util.ArrayDeque(10);
    private com.google.android.gms.cloudmessaging.a rpc;

    private boolean e(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return false;
        }
        java.util.Queue<java.lang.String> queue = recentlyReceivedMessageIds;
        if (!queue.contains(str)) {
            if (queue.size() >= 10) {
                queue.remove();
            }
            queue.add(str);
            return false;
        }
        if (!android.util.Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        android.util.Log.d("FirebaseMessaging", "Received duplicate message: " + str);
        return true;
    }

    private void f(android.content.Intent intent) {
        android.os.Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new android.os.Bundle();
        }
        extras.remove("androidx.content.wakelockid");
        if (com.google.firebase.messaging.N.t(extras)) {
            com.google.firebase.messaging.N n9 = new com.google.firebase.messaging.N(extras);
            java.util.concurrent.ExecutorService e9 = com.google.firebase.messaging.AbstractC1875o.e();
            try {
                if (new com.google.firebase.messaging.C1866f(this, n9, e9).a()) {
                    return;
                }
                e9.shutdown();
                if (com.google.firebase.messaging.M.E(intent)) {
                    com.google.firebase.messaging.M.w(intent);
                }
            } finally {
                e9.shutdown();
            }
        }
        onMessageReceived(new com.google.firebase.messaging.RemoteMessage(extras));
    }

    private java.lang.String g(android.content.Intent intent) {
        java.lang.String stringExtra = intent.getStringExtra("google.message_id");
        return stringExtra == null ? intent.getStringExtra("message_id") : stringExtra;
    }

    private com.google.android.gms.cloudmessaging.a h(android.content.Context context) {
        if (this.rpc == null) {
            this.rpc = new com.google.android.gms.cloudmessaging.a(context.getApplicationContext());
        }
        return this.rpc;
    }

    private void i(android.content.Intent intent) {
        if (!e(intent.getStringExtra("google.message_id"))) {
            j(intent);
        }
        h(this).b(new com.google.android.gms.cloudmessaging.CloudMessage(intent));
    }

    private void j(android.content.Intent intent) {
        java.lang.String stringExtra;
        stringExtra = intent.getStringExtra("message_type");
        if (stringExtra == null) {
            stringExtra = "gcm";
        }
        switch (stringExtra) {
            case "deleted_messages":
                onDeletedMessages();
                break;
            case "gcm":
                com.google.firebase.messaging.M.y(intent);
                f(intent);
                break;
            case "send_error":
                onSendError(g(intent), new com.google.firebase.messaging.Y(intent.getStringExtra("error")));
                break;
            case "send_event":
                onMessageSent(intent.getStringExtra("google.message_id"));
                break;
            default:
                android.util.Log.w("FirebaseMessaging", "Received message with unknown type: " + stringExtra);
                break;
        }
    }

    static void resetForTesting() {
        recentlyReceivedMessageIds.clear();
    }

    @Override // com.google.firebase.messaging.AbstractServiceC1869i
    protected android.content.Intent getStartCommandIntent(android.content.Intent intent) {
        return com.google.firebase.messaging.Z.b().c();
    }

    @Override // com.google.firebase.messaging.AbstractServiceC1869i
    public void handleIntent(android.content.Intent intent) {
        java.lang.String action = intent.getAction();
        if (ACTION_REMOTE_INTENT.equals(action) || ACTION_DIRECT_BOOT_REMOTE_INTENT.equals(action)) {
            i(intent);
            return;
        }
        if (ACTION_NEW_TOKEN.equals(action)) {
            onNewToken(intent.getStringExtra(EXTRA_TOKEN));
            return;
        }
        android.util.Log.d("FirebaseMessaging", "Unknown intent action: " + intent.getAction());
    }

    public void onDeletedMessages() {
    }

    public void onMessageReceived(@androidx.annotation.NonNull com.google.firebase.messaging.RemoteMessage remoteMessage) {
    }

    @java.lang.Deprecated
    public void onMessageSent(@androidx.annotation.NonNull java.lang.String str) {
    }

    public void onNewToken(java.lang.String str) {
    }

    @java.lang.Deprecated
    public void onSendError(@androidx.annotation.NonNull java.lang.String str, @androidx.annotation.NonNull java.lang.Exception exc) {
    }

    void setRpcForTesting(com.google.android.gms.cloudmessaging.a aVar) {
        this.rpc = aVar;
    }
}
