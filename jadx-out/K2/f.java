package K2;

/* loaded from: /home/user/ff_apk/classes.dex */
public class f implements I2.g {

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.String f1954d = "f";

    /* renamed from: a, reason: collision with root package name */
    private final android.media.AudioManager f1955a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.Handler f1956b;

    /* renamed from: c, reason: collision with root package name */
    private final I2.g.a f1957c;

    public f(android.media.AudioManager audioManager, android.os.Handler handler, I2.g.a aVar) {
        this.f1955a = audioManager;
        this.f1956b = handler;
        this.f1957c = aVar;
    }

    private android.media.AudioDeviceInfo[] o() {
        java.util.List availableCommunicationDevices;
        if (android.os.Build.VERSION.SDK_INT < 31) {
            return new android.media.AudioDeviceInfo[0];
        }
        try {
            availableCommunicationDevices = this.f1955a.getAvailableCommunicationDevices();
            return (android.media.AudioDeviceInfo[]) availableCommunicationDevices.toArray(new android.media.AudioDeviceInfo[0]);
        } catch (java.lang.Exception e9) {
            O8.a.f(f1954d).i(e9, "Failed to query available communication devices", new java.lang.Object[0]);
            return new android.media.AudioDeviceInfo[0];
        }
    }

    private java.lang.String p(android.media.AudioDeviceInfo audioDeviceInfo) {
        int type;
        int id;
        if (audioDeviceInfo == null) {
            return "none";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("type=");
        type = audioDeviceInfo.getType();
        sb.append(type);
        sb.append(",id=");
        id = audioDeviceInfo.getId();
        sb.append(id);
        return sb.toString();
    }

    private boolean q() {
        android.media.AudioDeviceInfo[] devices;
        int type;
        android.media.AudioManager audioManager = this.f1955a;
        if (audioManager == null) {
            return false;
        }
        if (android.os.Build.VERSION.SDK_INT < 23) {
            try {
                return audioManager.isWiredHeadsetOn();
            } catch (java.lang.Exception e9) {
                O8.a.f(f1954d).i(e9, "Failed to query wired headset state", new java.lang.Object[0]);
                return false;
            }
        }
        try {
            devices = audioManager.getDevices(2);
            for (android.media.AudioDeviceInfo audioDeviceInfo : devices) {
                type = audioDeviceInfo.getType();
                if (r(type)) {
                    return true;
                }
            }
        } catch (java.lang.Exception e10) {
            O8.a.f(f1954d).i(e10, "Failed to query wired audio devices", new java.lang.Object[0]);
        }
        return false;
    }

    private boolean r(int i9) {
        return i9 == 3 || i9 == 4 || i9 == 22 || i9 == 11 || i9 == 12;
    }

    private boolean s(android.media.AudioDeviceInfo audioDeviceInfo) {
        int type;
        if (audioDeviceInfo == null) {
            return false;
        }
        type = audioDeviceInfo.getType();
        return r(type);
    }

    private boolean t() {
        android.media.AudioDeviceInfo communicationDevice;
        android.media.AudioManager audioManager = this.f1955a;
        if (audioManager != null && android.os.Build.VERSION.SDK_INT >= 31) {
            try {
                communicationDevice = audioManager.getCommunicationDevice();
                return s(communicationDevice);
            } catch (java.lang.Exception e9) {
                O8.a.f(f1954d).i(e9, "Failed to query current wired communication device", new java.lang.Object[0]);
            }
        }
        return false;
    }

    private boolean u() {
        android.media.AudioManager audioManager = this.f1955a;
        if (audioManager == null) {
            return false;
        }
        try {
            return audioManager.getMode() == 3;
        } catch (java.lang.Exception e9) {
            O8.a.f(f1954d).i(e9, "Failed to query audio mode for wired route", new java.lang.Object[0]);
            return false;
        }
    }

    private void v(android.media.AudioDeviceInfo[] audioDeviceInfoArr) {
        if (audioDeviceInfoArr.length == 0) {
            O8.a.f(f1954d).h("Available communication devices: none", new java.lang.Object[0]);
            return;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (android.media.AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(p(audioDeviceInfo));
        }
        O8.a.f(f1954d).h("Available communication devices: %s", sb);
    }

    private boolean w() {
        int type;
        android.media.AudioDeviceInfo communicationDevice;
        boolean communicationDevice2;
        int type2;
        int id;
        int id2;
        int id3;
        android.media.AudioDeviceInfo communicationDevice3;
        if (android.os.Build.VERSION.SDK_INT < 31) {
            this.f1955a.setSpeakerphoneOn(false);
            return true;
        }
        android.media.AudioDeviceInfo[] o9 = o();
        v(o9);
        android.media.AudioDeviceInfo y9 = y(o9);
        if (y9 != null) {
            try {
                communicationDevice = this.f1955a.getCommunicationDevice();
                if (communicationDevice != null) {
                    id2 = communicationDevice.getId();
                    id3 = y9.getId();
                    if (id2 != id3) {
                    }
                    this.f1955a.setSpeakerphoneOn(false);
                    return true;
                }
                communicationDevice2 = this.f1955a.setCommunicationDevice(y9);
                O8.a.c f9 = O8.a.f(f1954d);
                type2 = y9.getType();
                java.lang.Integer valueOf = java.lang.Integer.valueOf(type2);
                id = y9.getId();
                f9.h("Route wired communication device: type=%d, id=%d, applied=%s", valueOf, java.lang.Integer.valueOf(id), java.lang.Boolean.valueOf(communicationDevice2));
                this.f1955a.setSpeakerphoneOn(false);
                return true;
            } catch (java.lang.Exception e9) {
                O8.a.c f10 = O8.a.f(f1954d);
                type = y9.getType();
                f10.i(e9, "setCommunicationDevice failed for wired headset type=%d", java.lang.Integer.valueOf(type));
            }
        } else {
            O8.a.c f11 = O8.a.f(f1954d);
            communicationDevice3 = this.f1955a.getCommunicationDevice();
            f11.o("No wired communication device exposed (current=%s); skip earpiece fallback for wired headset", p(communicationDevice3));
        }
        this.f1955a.setSpeakerphoneOn(false);
        return true;
    }

    private boolean x() {
        android.media.AudioManager audioManager = this.f1955a;
        if (audioManager == null) {
            return false;
        }
        if (android.os.Build.VERSION.SDK_INT < 31) {
            audioManager.setSpeakerphoneOn(false);
            return true;
        }
        if (u()) {
            return w();
        }
        this.f1955a.clearCommunicationDevice();
        return true;
    }

    private android.media.AudioDeviceInfo y(android.media.AudioDeviceInfo[] audioDeviceInfoArr) {
        for (android.media.AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (s(audioDeviceInfo)) {
                return audioDeviceInfo;
            }
        }
        return null;
    }

    @Override // I2.g
    public boolean b() {
        return q();
    }

    @Override // I2.g
    public boolean d(int i9) {
        return x();
    }

    @Override // I2.g
    public boolean g() {
        return t() || q();
    }

    @Override // I2.g
    public boolean h() {
        return false;
    }

    @Override // I2.g
    public void i(android.content.IntentFilter intentFilter) {
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
    }

    @Override // I2.g
    public boolean j(android.media.AudioDeviceInfo[] audioDeviceInfoArr) {
        boolean isSink;
        int type;
        if (audioDeviceInfoArr == null) {
            return false;
        }
        for (android.media.AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (audioDeviceInfo != null) {
                isSink = audioDeviceInfo.isSink();
                if (isSink) {
                    type = audioDeviceInfo.getType();
                    if (r(type)) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    @Override // I2.g
    public boolean k(android.content.Context context, android.content.Intent intent, final int i9) {
        if (!"android.intent.action.HEADSET_PLUG".equals(intent.getAction())) {
            return false;
        }
        int intExtra = intent.getIntExtra("state", -1);
        O8.a.f(f1954d).a("Wired headset plug state changed: %d", java.lang.Integer.valueOf(intExtra));
        if (intExtra == 1) {
            this.f1956b.postDelayed(new java.lang.Runnable() { // from class: K2.c
                @Override // java.lang.Runnable
                public final void run() {
                    r0.f1957c.a(K2.f.this, "wiredHeadsetPlugSettled", i9);
                }
            }, 300L);
            return true;
        }
        if (intExtra == 0) {
            this.f1956b.postDelayed(new java.lang.Runnable() { // from class: K2.d
                @Override // java.lang.Runnable
                public final void run() {
                    r0.f1957c.d(K2.f.this, "wiredHeadsetUnplugSettled", i9);
                }
            }, 300L);
            return true;
        }
        this.f1956b.postDelayed(new java.lang.Runnable() { // from class: K2.e
            @Override // java.lang.Runnable
            public final void run() {
                r0.f1957c.c(K2.f.this, "wiredHeadsetPlugUnknown", i9);
            }
        }, 300L);
        return true;
    }

    @Override // I2.g
    public void a() {
    }

    @Override // I2.g
    public void f() {
    }

    @Override // I2.g
    public void c(int i9) {
    }

    @Override // I2.g
    public void e(int i9) {
    }
}
