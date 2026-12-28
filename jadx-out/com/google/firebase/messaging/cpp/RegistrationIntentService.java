package com.google.firebase.messaging.cpp;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class RegistrationIntentService extends androidx.core.app.JobIntentService {
    private static final java.lang.String TAG = "FirebaseRegService";

    class a implements com.google.android.gms.tasks.OnCompleteListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.content.Context f22403a;

        a(android.content.Context context) {
            this.f22403a = context;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(com.google.android.gms.tasks.Task task) {
            if (!task.isSuccessful()) {
                android.util.Log.w(com.google.firebase.messaging.cpp.RegistrationIntentService.TAG, "Fetching FCM registration token failed", task.getException());
                return;
            }
            java.lang.String str = (java.lang.String) task.getResult();
            com.google.firebase.messaging.cpp.b.a(com.google.firebase.messaging.cpp.RegistrationIntentService.TAG, java.lang.String.format("onHandleWork token=%s", str));
            if (str != null) {
                com.google.firebase.messaging.cpp.RegistrationIntentService.writeTokenToInternalStorage(this.f22403a, str);
            }
        }
    }

    private static byte[] generateTokenByteBuffer(java.lang.String str) {
        Y5.a aVar = new Y5.a(0);
        if (str == null) {
            str = "";
        }
        int m9 = aVar.m(str);
        com.google.firebase.messaging.cpp.g.c(aVar);
        com.google.firebase.messaging.cpp.g.a(aVar, m9);
        int b9 = com.google.firebase.messaging.cpp.g.b(aVar);
        com.google.firebase.messaging.cpp.d.d(aVar);
        com.google.firebase.messaging.cpp.d.b(aVar, (byte) 2);
        com.google.firebase.messaging.cpp.d.a(aVar, b9);
        aVar.p(com.google.firebase.messaging.cpp.d.c(aVar));
        return aVar.C();
    }

    public static void writeTokenToInternalStorage(android.content.Context context, java.lang.String str) {
        byte[] generateTokenByteBuffer = generateTokenByteBuffer(str);
        java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(4);
        allocate.order(java.nio.ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(generateTokenByteBuffer.length);
        try {
            java.io.FileOutputStream openFileOutput = context.openFileOutput("FIREBASE_CLOUD_MESSAGING_LOCKFILE", 0);
            try {
                java.nio.channels.FileLock lock = openFileOutput.getChannel().lock();
                try {
                    java.io.FileOutputStream openFileOutput2 = context.openFileOutput("FIREBASE_CLOUD_MESSAGING_LOCAL_STORAGE", org.webrtc.PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS);
                    try {
                        openFileOutput2.write(allocate.array());
                        openFileOutput2.write(generateTokenByteBuffer);
                        openFileOutput2.close();
                        if (lock != null) {
                            lock.close();
                        }
                        openFileOutput.close();
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
        }
    }

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(android.content.Intent intent) {
        com.google.firebase.messaging.FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new com.google.firebase.messaging.cpp.RegistrationIntentService.a(this));
    }
}
