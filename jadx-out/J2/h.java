package J2;

/* loaded from: /home/user/ff_apk/classes.dex */
class h {

    /* renamed from: g, reason: collision with root package name */
    private static final java.lang.String f1806g = "h";

    /* renamed from: a, reason: collision with root package name */
    private final android.media.AudioManager f1807a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.Handler f1808b;

    /* renamed from: c, reason: collision with root package name */
    private final J2.e f1809c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Object f1810d = new java.lang.Object();

    /* renamed from: e, reason: collision with root package name */
    private boolean f1811e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1812f = false;

    h(android.media.AudioManager audioManager, android.os.Handler handler, J2.e eVar) {
        this.f1807a = audioManager;
        this.f1808b = handler;
        this.f1809c = eVar;
    }

    public static /* synthetic */ void b(final J2.h hVar, final int i9) {
        final boolean g9 = hVar.g();
        hVar.f1808b.post(new java.lang.Runnable() { // from class: J2.g
            @Override // java.lang.Runnable
            public final void run() {
                J2.h.this.p(i9, g9);
            }
        });
    }

    private void d() {
        android.media.AudioDeviceInfo communicationDevice;
        android.media.AudioManager audioManager = this.f1807a;
        if (audioManager == null || android.os.Build.VERSION.SDK_INT < 31) {
            return;
        }
        try {
            communicationDevice = audioManager.getCommunicationDevice();
            if (h(communicationDevice)) {
                O8.a.f(f1806g).a("clear Bluetooth communication device", new java.lang.Object[0]);
                this.f1807a.clearCommunicationDevice();
            }
        } catch (java.lang.Exception e9) {
            O8.a.f(f1806g).i(e9, "Failed to clear Bluetooth communication device", new java.lang.Object[0]);
        }
    }

    private android.media.AudioDeviceInfo e() {
        java.util.List availableCommunicationDevices;
        int type;
        android.media.AudioManager audioManager = this.f1807a;
        if (audioManager != null && android.os.Build.VERSION.SDK_INT >= 31) {
            try {
                availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
                java.util.Iterator it = availableCommunicationDevices.iterator();
                android.media.AudioDeviceInfo audioDeviceInfo = null;
                while (it.hasNext()) {
                    android.media.AudioDeviceInfo a9 = com.FF.voiceengine.b.a(it.next());
                    if (a9 != null) {
                        type = a9.getType();
                        if (type == 7) {
                            return a9;
                        }
                        if (audioDeviceInfo == null && h(a9)) {
                            audioDeviceInfo = a9;
                        }
                    }
                }
                return audioDeviceInfo;
            } catch (java.lang.Exception e9) {
                O8.a.f(f1806g).i(e9, "Failed to query available communication devices", new java.lang.Object[0]);
            }
        }
        return null;
    }

    private boolean g() {
        android.media.AudioManager audioManager = this.f1807a;
        if (audioManager == null) {
            return false;
        }
        try {
            return audioManager.isBluetoothScoOn();
        } catch (java.lang.Exception e9) {
            O8.a.f(f1806g).i(e9, "Failed to query Bluetooth SCO state", new java.lang.Object[0]);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(int i9, boolean z9) {
        try {
            try {
                if (!j()) {
                    O8.a.f(f1806g).a("Skip SCO start after async check outside communication mode", new java.lang.Object[0]);
                    this.f1809c.C(i9);
                    synchronized (this.f1810d) {
                        this.f1812f = false;
                    }
                    return;
                }
                if (!this.f1807a.isBluetoothScoAvailableOffCall()) {
                    O8.a.f(f1806g).a("SCO not available", new java.lang.Object[0]);
                    this.f1809c.C(i9);
                    synchronized (this.f1810d) {
                        this.f1812f = false;
                    }
                    return;
                }
                O8.a.f(f1806g).a("startBluetoothSco (scoOnQuery=%s)", java.lang.Boolean.valueOf(z9));
                this.f1807a.startBluetoothSco();
                this.f1807a.setBluetoothScoOn(true);
                synchronized (this.f1810d) {
                    this.f1812f = false;
                }
            } catch (java.lang.Exception e9) {
                O8.a.f(f1806g).i(e9, "Failed to start Bluetooth SCO", new java.lang.Object[0]);
                this.f1809c.C(i9);
                synchronized (this.f1810d) {
                    this.f1812f = false;
                }
            }
        } catch (java.lang.Throwable th) {
            synchronized (this.f1810d) {
                this.f1812f = false;
                throw th;
            }
        }
    }

    private void q(java.lang.String str) {
        if (this.f1807a == null) {
            return;
        }
        try {
            O8.a.f(f1806g).a("%s: stopBluetoothSco", str);
            this.f1807a.stopBluetoothSco();
            this.f1807a.setBluetoothScoOn(false);
        } catch (java.lang.Exception e9) {
            O8.a.f(f1806g).i(e9, "Failed to stop Bluetooth SCO", new java.lang.Object[0]);
        }
    }

    boolean c() {
        android.media.AudioDeviceInfo communicationDevice;
        if (this.f1807a == null) {
            return false;
        }
        java.lang.String str = f1806g;
        O8.a.f(str).a("Routing to Bluetooth communication device", new java.lang.Object[0]);
        if (android.os.Build.VERSION.SDK_INT < 31) {
            try {
                this.f1807a.setSpeakerphoneOn(false);
                return true;
            } catch (java.lang.Exception e9) {
                O8.a.f(f1806g).i(e9, "Failed to route legacy Bluetooth communication", new java.lang.Object[0]);
                return false;
            }
        }
        android.media.AudioDeviceInfo e10 = e();
        if (e10 == null) {
            O8.a.f(str).h("No Bluetooth communication device is available", new java.lang.Object[0]);
            return false;
        }
        try {
            communicationDevice = this.f1807a.getCommunicationDevice();
            if (communicationDevice != e10) {
                this.f1807a.setCommunicationDevice(e10);
            }
            this.f1807a.setSpeakerphoneOn(false);
            return true;
        } catch (java.lang.Exception e11) {
            O8.a.f(f1806g).i(e11, "Failed to set Bluetooth communication device", new java.lang.Object[0]);
            return false;
        }
    }

    boolean f() {
        return e() != null;
    }

    boolean h(android.media.AudioDeviceInfo audioDeviceInfo) {
        int type;
        if (audioDeviceInfo == null) {
            return false;
        }
        type = audioDeviceInfo.getType();
        return type == 7 || type == 26 || type == 27;
    }

    boolean i() {
        android.media.AudioDeviceInfo communicationDevice;
        android.media.AudioManager audioManager = this.f1807a;
        if (audioManager != null && android.os.Build.VERSION.SDK_INT >= 31) {
            try {
                communicationDevice = audioManager.getCommunicationDevice();
                return h(communicationDevice);
            } catch (java.lang.Exception e9) {
                O8.a.f(f1806g).i(e9, "Failed to query current communication device", new java.lang.Object[0]);
            }
        }
        return false;
    }

    boolean j() {
        android.media.AudioManager audioManager = this.f1807a;
        if (audioManager == null) {
            return false;
        }
        try {
            return audioManager.getMode() == 3;
        } catch (java.lang.Exception e9) {
            O8.a.f(f1806g).i(e9, "Failed to query audio mode for Bluetooth route", new java.lang.Object[0]);
            return false;
        }
    }

    boolean k() {
        return this.f1811e;
    }

    void l() {
        this.f1811e = true;
    }

    void m() {
        this.f1811e = false;
    }

    void n() {
        if (this.f1811e || g()) {
            q("releaseCommunicationRoute");
        } else {
            O8.a.f(f1806g).a("releaseCommunicationRoute: no active SCO route", new java.lang.Object[0]);
        }
        d();
        this.f1811e = false;
        synchronized (this.f1810d) {
            this.f1812f = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(final int i9) {
        if (!j()) {
            O8.a.f(f1806g).a("Skip SCO start outside communication mode", new java.lang.Object[0]);
            this.f1809c.C(i9);
            return;
        }
        if (android.os.Build.VERSION.SDK_INT >= 31 && f()) {
            if (!c()) {
                this.f1809c.C(i9);
                return;
            } else {
                l();
                this.f1809c.B("bluetoothCommunicationDeviceActivated", i9);
                return;
            }
        }
        synchronized (this.f1810d) {
            try {
                if (this.f1812f) {
                    O8.a.f(f1806g).a("SCO operation already in progress", new java.lang.Object[0]);
                } else {
                    this.f1812f = true;
                    P2.o.g(new java.lang.Runnable() { // from class: J2.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            J2.h.b(J2.h.this, i9);
                        }
                    });
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
