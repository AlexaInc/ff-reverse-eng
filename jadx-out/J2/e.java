package J2;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e implements I2.g {

    /* renamed from: j, reason: collision with root package name */
    private static final java.lang.String f1789j = "e";

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f1790a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.Handler f1791b;

    /* renamed from: c, reason: collision with root package name */
    private final I2.g.a f1792c;

    /* renamed from: d, reason: collision with root package name */
    private final J2.h f1793d;

    /* renamed from: f, reason: collision with root package name */
    private android.bluetooth.BluetoothProfile f1795f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1796g = false;

    /* renamed from: h, reason: collision with root package name */
    private int f1797h = 0;

    /* renamed from: i, reason: collision with root package name */
    private int f1798i = 0;

    /* renamed from: e, reason: collision with root package name */
    private android.bluetooth.BluetoothAdapter f1794e = android.bluetooth.BluetoothAdapter.getDefaultAdapter();

    class a implements android.bluetooth.BluetoothProfile.ServiceListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1799a;

        a(int i9) {
            this.f1799a = i9;
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i9, android.bluetooth.BluetoothProfile bluetoothProfile) {
            if (i9 == 1) {
                O8.a.f(J2.e.f1789j).a("Bluetooth headset profile connected", new java.lang.Object[0]);
                J2.e.this.f1795f = bluetoothProfile;
                if (J2.e.this.b()) {
                    J2.e.this.B("bluetoothProfileConnected", this.f1799a);
                }
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i9) {
            if (i9 == 1) {
                O8.a.f(J2.e.f1789j).a("Bluetooth headset profile disconnected", new java.lang.Object[0]);
                J2.e.this.f1795f = null;
                J2.e.this.A("bluetoothProfileDisconnected", this.f1799a);
            }
        }
    }

    public e(android.content.Context context, android.media.AudioManager audioManager, android.os.Handler handler, I2.g.a aVar) {
        this.f1790a = context.getApplicationContext();
        this.f1791b = handler;
        this.f1792c = aVar;
        this.f1793d = new J2.h(audioManager, handler, this);
    }

    private void E(int i9) {
        if (this.f1794e == null) {
            return;
        }
        r();
        this.f1794e.getProfileProxy(this.f1790a, new J2.e.a(i9), 1);
    }

    private void F() {
        this.f1797h = 0;
    }

    private void G() {
        this.f1798i = 0;
    }

    private void H(final int i9) {
        if (!this.f1793d.j()) {
            O8.a.f(f1789j).a("Skip SCO retry outside communication mode", new java.lang.Object[0]);
            return;
        }
        if (!b()) {
            O8.a.f(f1789j).a("Skip SCO retry: no connected Bluetooth headset", new java.lang.Object[0]);
            C(i9);
            return;
        }
        int i10 = this.f1798i;
        if (i10 >= 3) {
            O8.a.f(f1789j).h("SCO retry limit reached", new java.lang.Object[0]);
            C(i9);
        } else {
            this.f1798i = i10 + 1;
            O8.a.f(f1789j).a("Retry SCO %s", java.lang.Integer.valueOf(this.f1798i));
            this.f1791b.postDelayed(new java.lang.Runnable() { // from class: J2.b
                @Override // java.lang.Runnable
                public final void run() {
                    J2.e.this.f1793d.o(i9);
                }
            }, 1000L);
        }
    }

    private void I() {
        this.f1796g = true;
    }

    private void J() {
        this.f1796g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(final int i9) {
        if (this.f1796g) {
            if (b()) {
                J();
                F();
                O8.a.f(f1789j).a("Bluetooth communication route available", new java.lang.Object[0]);
                B("bluetoothProfileReady", i9);
                return;
            }
            int i10 = this.f1797h;
            if (i10 < 8) {
                this.f1797h = i10 + 1;
                O8.a.f(f1789j).a("Bluetooth headset profile not ready, retry %d", java.lang.Integer.valueOf(this.f1797h));
                this.f1791b.postDelayed(new java.lang.Runnable() { // from class: J2.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        J2.e.this.K(i9);
                    }
                }, 1000L);
            } else {
                O8.a.f(f1789j).h("Bluetooth headset profile not ready after max retries", new java.lang.Object[0]);
                J();
                F();
                A("bluetoothProfileRetryExhausted", i9);
            }
        }
    }

    private void r() {
        if (this.f1795f == null) {
            return;
        }
        O8.a.f(f1789j).a("Closing Bluetooth headset profile proxy", new java.lang.Object[0]);
        try {
            android.bluetooth.BluetoothAdapter bluetoothAdapter = this.f1794e;
            if (bluetoothAdapter != null) {
                bluetoothAdapter.closeProfileProxy(1, this.f1795f);
            }
        } catch (java.lang.Exception e9) {
            O8.a.f(f1789j).i(e9, "Failed to close Bluetooth profile proxy", new java.lang.Object[0]);
        } finally {
            this.f1795f = null;
        }
    }

    private void s(android.content.Intent intent, int i9) {
        int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
        if (intExtra == 13 || intExtra == 10) {
            O8.a.f(f1789j).a("Bluetooth adapter disabled: state=%s", java.lang.Integer.valueOf(intExtra));
            J();
            this.f1793d.n();
            A("bluetoothAdapterDisabled", i9);
        }
    }

    private void t(final int i9) {
        O8.a.f(f1789j).a("Bluetooth device connected, wait for headset profile", new java.lang.Object[0]);
        F();
        I();
        E(i9);
        K(i9);
        this.f1791b.post(new java.lang.Runnable() { // from class: J2.a
            @Override // java.lang.Runnable
            public final void run() {
                r0.f1792c.c(J2.e.this, "bluetoothDeviceConnected", i9);
            }
        });
    }

    private void u(final int i9) {
        O8.a.f(f1789j).a("Bluetooth device disconnected", new java.lang.Object[0]);
        J();
        this.f1793d.n();
        this.f1791b.postDelayed(new java.lang.Runnable() { // from class: J2.d
            @Override // java.lang.Runnable
            public final void run() {
                r0.f1792c.d(J2.e.this, "bluetoothDeviceDisconnected", i9);
            }
        }, 1000L);
    }

    private void v(android.content.Intent intent, int i9) {
        int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
        O8.a.f(f1789j).a("SCO state = %s", java.lang.Integer.valueOf(intExtra));
        if (intExtra == 1) {
            w(i9);
        } else if (intExtra == 0) {
            x(i9);
        }
    }

    private void w(int i9) {
        if (this.f1793d.j()) {
            this.f1793d.l();
            this.f1798i = 0;
            B("bluetoothScoConnected", i9);
        } else {
            O8.a.f(f1789j).a("Release SCO connected outside communication mode", new java.lang.Object[0]);
            this.f1793d.n();
            D("bluetoothScoConnectedInMediaMode", i9);
        }
    }

    private void x(int i9) {
        this.f1793d.m();
        if (!this.f1793d.j()) {
            D("bluetoothScoDisconnectedInMediaMode", i9);
        } else {
            H(i9);
            D("bluetoothScoDisconnected", i9);
        }
    }

    private boolean y() {
        if (this.f1795f == null) {
            return false;
        }
        if (android.os.Build.VERSION.SDK_INT >= 31 && androidx.core.content.b.a(this.f1790a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            O8.a.f(f1789j).h("Missing BLUETOOTH_CONNECT permission, skip connected headset query", new java.lang.Object[0]);
            return false;
        }
        try {
            java.util.List<android.bluetooth.BluetoothDevice> connectedDevices = this.f1795f.getConnectedDevices();
            if (connectedDevices != null) {
                if (!connectedDevices.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (java.lang.SecurityException e9) {
            O8.a.f(f1789j).i(e9, "Missing permission while querying Bluetooth headset devices", new java.lang.Object[0]);
            return false;
        } catch (java.lang.Exception e10) {
            O8.a.f(f1789j).i(e10, "Failed to query Bluetooth headset devices", new java.lang.Object[0]);
            return false;
        }
    }

    private boolean z() {
        if (this.f1794e == null) {
            return false;
        }
        if (android.os.Build.VERSION.SDK_INT >= 31 && androidx.core.content.b.a(this.f1790a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return false;
        }
        try {
            return this.f1794e.getProfileConnectionState(1) == 2;
        } catch (java.lang.Exception e9) {
            O8.a.f(f1789j).i(e9, "Failed to query Bluetooth headset profile state", new java.lang.Object[0]);
            return false;
        }
    }

    void A(java.lang.String str, int i9) {
        this.f1792c.d(this, str, i9);
    }

    void B(java.lang.String str, int i9) {
        this.f1792c.a(this, str, i9);
    }

    void C(int i9) {
        this.f1792c.b(this, i9);
    }

    void D(java.lang.String str, int i9) {
        this.f1792c.c(this, str, i9);
    }

    @Override // I2.g
    public void a() {
        this.f1793d.n();
    }

    @Override // I2.g
    public boolean b() {
        return y() || this.f1793d.f() || z();
    }

    @Override // I2.g
    public void c(int i9) {
        F();
        G();
        I();
        E(i9);
        K(i9);
    }

    @Override // I2.g
    public boolean d(int i9) {
        if (!b() && !this.f1793d.k()) {
            O8.a.f(f1789j).a("Skip Bluetooth communication route activation: no headset", new java.lang.Object[0]);
            return false;
        }
        J();
        if (!this.f1793d.j()) {
            O8.a.f(f1789j).a("Skip Bluetooth communication route outside communication mode", new java.lang.Object[0]);
            this.f1793d.n();
            return false;
        }
        if (this.f1793d.f() || this.f1793d.k()) {
            return this.f1793d.c();
        }
        this.f1793d.o(i9);
        return true;
    }

    @Override // I2.g
    public void e(int i9) {
        this.f1793d.n();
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
        return b() || this.f1793d.k() || this.f1793d.i();
    }

    @Override // I2.g
    public boolean h() {
        if (this.f1796g) {
            return z() || this.f1793d.f();
        }
        return false;
    }

    @Override // I2.g
    public void i(android.content.IntentFilter intentFilter) {
        intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
    }

    @Override // I2.g
    public boolean j(android.media.AudioDeviceInfo[] audioDeviceInfoArr) {
        if (audioDeviceInfoArr == null) {
            return false;
        }
        for (android.media.AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (this.f1793d.h(audioDeviceInfo)) {
                return true;
            }
        }
        return false;
    }

    @Override // I2.g
    public boolean k(android.content.Context context, android.content.Intent intent, int i9) {
        java.lang.String action = intent.getAction();
        if ("android.media.ACTION_SCO_AUDIO_STATE_UPDATED".equals(action)) {
            v(intent, i9);
            return true;
        }
        if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(action)) {
            s(intent, i9);
            return true;
        }
        if ("android.bluetooth.device.action.ACL_CONNECTED".equals(action)) {
            t(i9);
            return true;
        }
        if (!"android.bluetooth.device.action.ACL_DISCONNECTED".equals(action)) {
            return false;
        }
        u(i9);
        return true;
    }
}
