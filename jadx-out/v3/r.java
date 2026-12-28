package v3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class r {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Messenger f31130a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.cloudmessaging.zzd f31131b;

    r(android.os.IBinder iBinder) {
        java.lang.String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (j$.util.Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f31130a = new android.os.Messenger(iBinder);
            this.f31131b = null;
        } else {
            if (!j$.util.Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                android.util.Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(java.lang.String.valueOf(interfaceDescriptor)));
                throw new android.os.RemoteException();
            }
            this.f31131b = new com.google.android.gms.cloudmessaging.zzd(iBinder);
            this.f31130a = null;
        }
    }

    final void a(android.os.Message message) {
        android.os.Messenger messenger = this.f31130a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        com.google.android.gms.cloudmessaging.zzd zzdVar = this.f31131b;
        if (zzdVar == null) {
            throw new java.lang.IllegalStateException("Both messengers are null");
        }
        zzdVar.l(message);
    }
}
