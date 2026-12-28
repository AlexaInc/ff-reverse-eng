package J2;

import I2.g;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e implements I2.g {

    /* renamed from: j, reason: collision with root package name */
    private static final String f1082j = "e";

    /* renamed from: a, reason: collision with root package name */
    private final Context f1083a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f1084b;

    /* renamed from: c, reason: collision with root package name */
    private final g.a f1085c;

    /* renamed from: d, reason: collision with root package name */
    private final h f1086d;

    /* renamed from: f, reason: collision with root package name */
    private BluetoothProfile f1088f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1089g = false;

    /* renamed from: h, reason: collision with root package name */
    private int f1090h = 0;

    /* renamed from: i, reason: collision with root package name */
    private int f1091i = 0;

    /* renamed from: e, reason: collision with root package name */
    private BluetoothAdapter f1087e = BluetoothAdapter.getDefaultAdapter();

    class a implements BluetoothProfile.ServiceListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1092a;

        a(int i5) {
            this.f1092a = i5;
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i5, BluetoothProfile bluetoothProfile) {
            if (i5 == 1) {
                O8.a.f(e.f1082j).a("Bluetooth headset profile connected", new Object[0]);
                e.this.f1088f = bluetoothProfile;
                if (e.this.b()) {
                    e.this.B("bluetoothProfileConnected", this.f1092a);
                }
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i5) {
            if (i5 == 1) {
                O8.a.f(e.f1082j).a("Bluetooth headset profile disconnected", new Object[0]);
                e.this.f1088f = null;
                e.this.A("bluetoothProfileDisconnected", this.f1092a);
            }
        }
    }

    public e(Context context, AudioManager audioManager, Handler handler, g.a aVar) {
        this.f1083a = context.getApplicationContext();
        this.f1084b = handler;
        this.f1085c = aVar;
        this.f1086d = new h(audioManager, handler, this);
    }

    private void E(int i5) {
        if (this.f1087e == null) {
            return;
        }
        r();
        this.f1087e.getProfileProxy(this.f1083a, new a(i5), 1);
    }

    private void F() {
        this.f1090h = 0;
    }

    private void G() {
        this.f1091i = 0;
    }

    private void H(final int i5) {
        if (!this.f1086d.j()) {
            O8.a.f(f1082j).a("Skip SCO retry outside communication mode", new Object[0]);
            return;
        }
        if (!b()) {
            O8.a.f(f1082j).a("Skip SCO retry: no connected Bluetooth headset", new Object[0]);
            C(i5);
            return;
        }
        int i6 = this.f1091i;
        if (i6 >= 3) {
            O8.a.f(f1082j).h("SCO retry limit reached", new Object[0]);
            C(i5);
        } else {
            this.f1091i = i6 + 1;
            O8.a.f(f1082j).a("Retry SCO %s", new Object[]{Integer.valueOf(this.f1091i)});
            this.f1084b.postDelayed(new Runnable() { // from class: J2.b
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.f1086d.o(i5);
                }
            }, 1000L);
        }
    }

    private void I() {
        this.f1089g = true;
    }

    private void J() {
        this.f1089g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(final int i5) {
        if (this.f1089g) {
            if (b()) {
                J();
                F();
                O8.a.f(f1082j).a("Bluetooth communication route available", new Object[0]);
                B("bluetoothProfileReady", i5);
                return;
            }
            int i6 = this.f1090h;
            if (i6 < 8) {
                this.f1090h = i6 + 1;
                O8.a.f(f1082j).a("Bluetooth headset profile not ready, retry %d", new Object[]{Integer.valueOf(this.f1090h)});
                this.f1084b.postDelayed(new Runnable() { // from class: J2.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        e.this.K(i5);
                    }
                }, 1000L);
            } else {
                O8.a.f(f1082j).h("Bluetooth headset profile not ready after max retries", new Object[0]);
                J();
                F();
                A("bluetoothProfileRetryExhausted", i5);
            }
        }
    }

    private void r() {
        if (this.f1088f == null) {
            return;
        }
        O8.a.f(f1082j).a("Closing Bluetooth headset profile proxy", new Object[0]);
        try {
            BluetoothAdapter bluetoothAdapter = this.f1087e;
            if (bluetoothAdapter != null) {
                bluetoothAdapter.closeProfileProxy(1, this.f1088f);
            }
        } catch (Exception e5) {
            O8.a.f(f1082j).i(e5, "Failed to close Bluetooth profile proxy", new Object[0]);
        } finally {
            this.f1088f = null;
        }
    }

    private void s(Intent intent, int i5) {
        int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
        if (intExtra == 13 || intExtra == 10) {
            O8.a.f(f1082j).a("Bluetooth adapter disabled: state=%s", new Object[]{Integer.valueOf(intExtra)});
            J();
            this.f1086d.n();
            A("bluetoothAdapterDisabled", i5);
        }
    }

    private void t(final int i5) {
        O8.a.f(f1082j).a("Bluetooth device connected, wait for headset profile", new Object[0]);
        F();
        I();
        E(i5);
        K(i5);
        this.f1084b.post(new Runnable() { // from class: J2.a
            @Override // java.lang.Runnable
            public final void run() {
                r0.f1085c.c(e.this, "bluetoothDeviceConnected", i5);
            }
        });
    }

    private void u(final int i5) {
        O8.a.f(f1082j).a("Bluetooth device disconnected", new Object[0]);
        J();
        this.f1086d.n();
        this.f1084b.postDelayed(new Runnable() { // from class: J2.d
            @Override // java.lang.Runnable
            public final void run() {
                r0.f1085c.d(e.this, "bluetoothDeviceDisconnected", i5);
            }
        }, 1000L);
    }

    private void v(Intent intent, int i5) {
        int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
        O8.a.f(f1082j).a("SCO state = %s", new Object[]{Integer.valueOf(intExtra)});
        if (intExtra == 1) {
            w(i5);
        } else if (intExtra == 0) {
            x(i5);
        }
    }

    private void w(int i5) {
        if (this.f1086d.j()) {
            this.f1086d.l();
            this.f1091i = 0;
            B("bluetoothScoConnected", i5);
        } else {
            O8.a.f(f1082j).a("Release SCO connected outside communication mode", new Object[0]);
            this.f1086d.n();
            D("bluetoothScoConnectedInMediaMode", i5);
        }
    }

    private void x(int i5) {
        this.f1086d.m();
        if (!this.f1086d.j()) {
            D("bluetoothScoDisconnectedInMediaMode", i5);
        } else {
            H(i5);
            D("bluetoothScoDisconnected", i5);
        }
    }

    private boolean y() {
        if (this.f1088f == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31 && androidx.core.content.b.a(this.f1083a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            O8.a.f(f1082j).h("Missing BLUETOOTH_CONNECT permission, skip connected headset query", new Object[0]);
            return false;
        }
        try {
            List<BluetoothDevice> connectedDevices = this.f1088f.getConnectedDevices();
            if (connectedDevices != null) {
                if (!connectedDevices.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException e5) {
            O8.a.f(f1082j).i(e5, "Missing permission while querying Bluetooth headset devices", new Object[0]);
            return false;
        } catch (Exception e6) {
            O8.a.f(f1082j).i(e6, "Failed to query Bluetooth headset devices", new Object[0]);
            return false;
        }
    }

    private boolean z() {
        if (this.f1087e == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31 && androidx.core.content.b.a(this.f1083a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return false;
        }
        try {
            return this.f1087e.getProfileConnectionState(1) == 2;
        } catch (Exception e5) {
            O8.a.f(f1082j).i(e5, "Failed to query Bluetooth headset profile state", new Object[0]);
            return false;
        }
    }

    void A(String str, int i5) {
        this.f1085c.d(this, str, i5);
    }

    void B(String str, int i5) {
        this.f1085c.a(this, str, i5);
    }

    void C(int i5) {
        this.f1085c.b(this, i5);
    }

    void D(String str, int i5) {
        this.f1085c.c(this, str, i5);
    }

    @Override // I2.g
    public void a() {
        this.f1086d.n();
    }

    @Override // I2.g
    public boolean b() {
        return y() || this.f1086d.f() || z();
    }

    @Override // I2.g
    public void c(int i5) {
        F();
        G();
        I();
        E(i5);
        K(i5);
    }

    @Override // I2.g
    public boolean d(int i5) {
        if (!b() && !this.f1086d.k()) {
            O8.a.f(f1082j).a("Skip Bluetooth communication route activation: no headset", new Object[0]);
            return false;
        }
        J();
        if (!this.f1086d.j()) {
            O8.a.f(f1082j).a("Skip Bluetooth communication route outside communication mode", new Object[0]);
            this.f1086d.n();
            return false;
        }
        if (this.f1086d.f() || this.f1086d.k()) {
            return this.f1086d.c();
        }
        this.f1086d.o(i5);
        return true;
    }

    @Override // I2.g
    public void e(int i5) {
        this.f1086d.n();
    }

    @Override // I2.g
    public void f() {
        F();
        G();
        J();
        r();
    }

    @Override // I2.g
    public boolean g() {
        return b() || this.f1086d.k() || this.f1086d.i();
    }

    @Override // I2.g
    public boolean h() {
        if (this.f1089g) {
            return z() || this.f1086d.f();
        }
        return false;
    }

    @Override // I2.g
    public void i(IntentFilter intentFilter) {
        intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
    }

    @Override // I2.g
    public boolean j(AudioDeviceInfo[] audioDeviceInfoArr) {
        if (audioDeviceInfoArr == null) {
            return false;
        }
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (this.f1086d.h(audioDeviceInfo)) {
                return true;
            }
        }
        return false;
    }

    @Override // I2.g
    public boolean k(Context context, Intent intent, int i5) {
        String action = intent.getAction();
        if ("android.media.ACTION_SCO_AUDIO_STATE_UPDATED".equals(action)) {
            v(intent, i5);
            return true;
        }
        if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(action)) {
            s(intent, i5);
            return true;
        }
        if ("android.bluetooth.device.action.ACL_CONNECTED".equals(action)) {
            t(i5);
            return true;
        }
        if (!"android.bluetooth.device.action.ACL_DISCONNECTED".equals(action)) {
            return false;
        }
        u(i5);
        return true;
    }
}
