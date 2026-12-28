package v3;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzd;
import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class r {

    /* renamed from: a, reason: collision with root package name */
    private final Messenger f23232a;

    /* renamed from: b, reason: collision with root package name */
    private final zzd f23233b;

    r(IBinder iBinder) {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f23232a = new Messenger(iBinder);
            this.f23233b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.f23233b = new zzd(iBinder);
            this.f23232a = null;
        }
    }

    final void a(Message message) {
        Messenger messenger = this.f23232a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        zzd zzdVar = this.f23233b;
        if (zzdVar == null) {
            throw new IllegalStateException("Both messengers are null");
        }
        zzdVar.l(message);
    }
}
