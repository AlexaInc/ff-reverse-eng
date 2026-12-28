package J2;

import P2.o;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class h {

    /* renamed from: g, reason: collision with root package name */
    private static final String f1099g = "h";

    /* renamed from: a, reason: collision with root package name */
    private final AudioManager f1100a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f1101b;

    /* renamed from: c, reason: collision with root package name */
    private final e f1102c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f1103d = new Object();

    /* renamed from: e, reason: collision with root package name */
    private boolean f1104e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1105f = false;

    h(AudioManager audioManager, Handler handler, e eVar) {
        this.f1100a = audioManager;
        this.f1101b = handler;
        this.f1102c = eVar;
    }

    public static /* synthetic */ void b(final h hVar, final int i5) {
        final boolean g5 = hVar.g();
        hVar.f1101b.post(new Runnable() { // from class: J2.g
            @Override // java.lang.Runnable
            public final void run() {
                h.this.p(i5, g5);
            }
        });
    }

    private void d() {
        AudioDeviceInfo communicationDevice;
        AudioManager audioManager = this.f1100a;
        if (audioManager == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        try {
            communicationDevice = audioManager.getCommunicationDevice();
            if (h(communicationDevice)) {
                O8.a.f(f1099g).a("clear Bluetooth communication device", new Object[0]);
                this.f1100a.clearCommunicationDevice();
            }
        } catch (Exception e5) {
            O8.a.f(f1099g).i(e5, "Failed to clear Bluetooth communication device", new Object[0]);
        }
    }

    private AudioDeviceInfo e() {
        List availableCommunicationDevices;
        int type;
        AudioManager audioManager = this.f1100a;
        if (audioManager != null && Build.VERSION.SDK_INT >= 31) {
            try {
                availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
                Iterator it = availableCommunicationDevices.iterator();
                AudioDeviceInfo audioDeviceInfo = null;
                while (it.hasNext()) {
                    AudioDeviceInfo a5 = com.FF.voiceengine.b.a(it.next());
                    if (a5 != null) {
                        type = a5.getType();
                        if (type == 7) {
                            return a5;
                        }
                        if (audioDeviceInfo == null && h(a5)) {
                            audioDeviceInfo = a5;
                        }
                    }
                }
                return audioDeviceInfo;
            } catch (Exception e5) {
                O8.a.f(f1099g).i(e5, "Failed to query available communication devices", new Object[0]);
            }
        }
        return null;
    }

    private boolean g() {
        AudioManager audioManager = this.f1100a;
        if (audioManager == null) {
            return false;
        }
        try {
            return audioManager.isBluetoothScoOn();
        } catch (Exception e5) {
            O8.a.f(f1099g).i(e5, "Failed to query Bluetooth SCO state", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(int i5, boolean z5) {
        try {
            try {
                if (!j()) {
                    O8.a.f(f1099g).a("Skip SCO start after async check outside communication mode", new Object[0]);
                    this.f1102c.C(i5);
                    synchronized (this.f1103d) {
                        this.f1105f = false;
                    }
                    return;
                }
                if (!this.f1100a.isBluetoothScoAvailableOffCall()) {
                    O8.a.f(f1099g).a("SCO not available", new Object[0]);
                    this.f1102c.C(i5);
                    synchronized (this.f1103d) {
                        this.f1105f = false;
                    }
                    return;
                }
                O8.a.f(f1099g).a("startBluetoothSco (scoOnQuery=%s)", new Object[]{Boolean.valueOf(z5)});
                this.f1100a.startBluetoothSco();
                this.f1100a.setBluetoothScoOn(true);
                synchronized (this.f1103d) {
                    this.f1105f = false;
                }
            } catch (Exception e5) {
                O8.a.f(f1099g).i(e5, "Failed to start Bluetooth SCO", new Object[0]);
                this.f1102c.C(i5);
                synchronized (this.f1103d) {
                    this.f1105f = false;
                }
            }
        } catch (Throwable th) {
            synchronized (this.f1103d) {
                this.f1105f = false;
                throw th;
            }
        }
    }

    private void q(String str) {
        if (this.f1100a == null) {
            return;
        }
        try {
            O8.a.f(f1099g).a("%s: stopBluetoothSco", new Object[]{str});
            this.f1100a.stopBluetoothSco();
            this.f1100a.setBluetoothScoOn(false);
        } catch (Exception e5) {
            O8.a.f(f1099g).i(e5, "Failed to stop Bluetooth SCO", new Object[0]);
        }
    }

    boolean c() {
        AudioDeviceInfo communicationDevice;
        if (this.f1100a == null) {
            return false;
        }
        String str = f1099g;
        O8.a.f(str).a("Routing to Bluetooth communication device", new Object[0]);
        if (Build.VERSION.SDK_INT < 31) {
            try {
                this.f1100a.setSpeakerphoneOn(false);
                return true;
            } catch (Exception e5) {
                O8.a.f(f1099g).i(e5, "Failed to route legacy Bluetooth communication", new Object[0]);
                return false;
            }
        }
        AudioDeviceInfo e6 = e();
        if (e6 == null) {
            O8.a.f(str).h("No Bluetooth communication device is available", new Object[0]);
            return false;
        }
        try {
            communicationDevice = this.f1100a.getCommunicationDevice();
            if (communicationDevice != e6) {
                this.f1100a.setCommunicationDevice(e6);
            }
            this.f1100a.setSpeakerphoneOn(false);
            return true;
        } catch (Exception e7) {
            O8.a.f(f1099g).i(e7, "Failed to set Bluetooth communication device", new Object[0]);
            return false;
        }
    }

    boolean f() {
        return e() != null;
    }

    boolean h(AudioDeviceInfo audioDeviceInfo) {
        int type;
        if (audioDeviceInfo == null) {
            return false;
        }
        type = audioDeviceInfo.getType();
        return type == 7 || type == 26 || type == 27;
    }

    boolean i() {
        AudioDeviceInfo communicationDevice;
        AudioManager audioManager = this.f1100a;
        if (audioManager != null && Build.VERSION.SDK_INT >= 31) {
            try {
                communicationDevice = audioManager.getCommunicationDevice();
                return h(communicationDevice);
            } catch (Exception e5) {
                O8.a.f(f1099g).i(e5, "Failed to query current communication device", new Object[0]);
            }
        }
        return false;
    }

    boolean j() {
        AudioManager audioManager = this.f1100a;
        if (audioManager == null) {
            return false;
        }
        try {
            return audioManager.getMode() == 3;
        } catch (Exception e5) {
            O8.a.f(f1099g).i(e5, "Failed to query audio mode for Bluetooth route", new Object[0]);
            return false;
        }
    }

    boolean k() {
        return this.f1104e;
    }

    void l() {
        this.f1104e = true;
    }

    void m() {
        this.f1104e = false;
    }

    void n() {
        if (this.f1104e || g()) {
            q("releaseCommunicationRoute");
        } else {
            O8.a.f(f1099g).a("releaseCommunicationRoute: no active SCO route", new Object[0]);
        }
        d();
        this.f1104e = false;
        synchronized (this.f1103d) {
            this.f1105f = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(final int i5) {
        if (!j()) {
            O8.a.f(f1099g).a("Skip SCO start outside communication mode", new Object[0]);
            this.f1102c.C(i5);
            return;
        }
        if (Build.VERSION.SDK_INT >= 31 && f()) {
            if (!c()) {
                this.f1102c.C(i5);
                return;
            } else {
                l();
                this.f1102c.B("bluetoothCommunicationDeviceActivated", i5);
                return;
            }
        }
        synchronized (this.f1103d) {
            try {
                if (this.f1105f) {
                    O8.a.f(f1099g).a("SCO operation already in progress", new Object[0]);
                } else {
                    this.f1105f = true;
                    o.g(new Runnable() { // from class: J2.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            h.b(h.this, i5);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
