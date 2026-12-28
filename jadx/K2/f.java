package K2;

import I2.g;
import O8.a;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f implements g {

    /* renamed from: d, reason: collision with root package name */
    private static final String f1166d = "f";

    /* renamed from: a, reason: collision with root package name */
    private final AudioManager f1167a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f1168b;

    /* renamed from: c, reason: collision with root package name */
    private final g.a f1169c;

    public f(AudioManager audioManager, Handler handler, g.a aVar) {
        this.f1167a = audioManager;
        this.f1168b = handler;
        this.f1169c = aVar;
    }

    private AudioDeviceInfo[] o() {
        List availableCommunicationDevices;
        if (Build.VERSION.SDK_INT < 31) {
            return new AudioDeviceInfo[0];
        }
        try {
            availableCommunicationDevices = this.f1167a.getAvailableCommunicationDevices();
            return (AudioDeviceInfo[]) availableCommunicationDevices.toArray(new AudioDeviceInfo[0]);
        } catch (Exception e5) {
            O8.a.f(f1166d).i(e5, "Failed to query available communication devices", new Object[0]);
            return new AudioDeviceInfo[0];
        }
    }

    private String p(AudioDeviceInfo audioDeviceInfo) {
        int type;
        int id;
        if (audioDeviceInfo == null) {
            return "none";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("type=");
        type = audioDeviceInfo.getType();
        sb.append(type);
        sb.append(",id=");
        id = audioDeviceInfo.getId();
        sb.append(id);
        return sb.toString();
    }

    private boolean q() {
        AudioDeviceInfo[] devices;
        int type;
        AudioManager audioManager = this.f1167a;
        if (audioManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            try {
                return audioManager.isWiredHeadsetOn();
            } catch (Exception e5) {
                O8.a.f(f1166d).i(e5, "Failed to query wired headset state", new Object[0]);
                return false;
            }
        }
        try {
            devices = audioManager.getDevices(2);
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                type = audioDeviceInfo.getType();
                if (r(type)) {
                    return true;
                }
            }
        } catch (Exception e6) {
            O8.a.f(f1166d).i(e6, "Failed to query wired audio devices", new Object[0]);
        }
        return false;
    }

    private boolean r(int i5) {
        return i5 == 3 || i5 == 4 || i5 == 22 || i5 == 11 || i5 == 12;
    }

    private boolean s(AudioDeviceInfo audioDeviceInfo) {
        int type;
        if (audioDeviceInfo == null) {
            return false;
        }
        type = audioDeviceInfo.getType();
        return r(type);
    }

    private boolean t() {
        AudioDeviceInfo communicationDevice;
        AudioManager audioManager = this.f1167a;
        if (audioManager != null && Build.VERSION.SDK_INT >= 31) {
            try {
                communicationDevice = audioManager.getCommunicationDevice();
                return s(communicationDevice);
            } catch (Exception e5) {
                O8.a.f(f1166d).i(e5, "Failed to query current wired communication device", new Object[0]);
            }
        }
        return false;
    }

    private boolean u() {
        AudioManager audioManager = this.f1167a;
        if (audioManager == null) {
            return false;
        }
        try {
            return audioManager.getMode() == 3;
        } catch (Exception e5) {
            O8.a.f(f1166d).i(e5, "Failed to query audio mode for wired route", new Object[0]);
            return false;
        }
    }

    private void v(AudioDeviceInfo[] audioDeviceInfoArr) {
        if (audioDeviceInfoArr.length == 0) {
            O8.a.f(f1166d).h("Available communication devices: none", new Object[0]);
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(p(audioDeviceInfo));
        }
        O8.a.f(f1166d).h("Available communication devices: %s", new Object[]{sb});
    }

    private boolean w() {
        int type;
        AudioDeviceInfo communicationDevice;
        boolean communicationDevice2;
        int type2;
        int id;
        int id2;
        int id3;
        AudioDeviceInfo communicationDevice3;
        if (Build.VERSION.SDK_INT < 31) {
            this.f1167a.setSpeakerphoneOn(false);
            return true;
        }
        AudioDeviceInfo[] o5 = o();
        v(o5);
        AudioDeviceInfo y5 = y(o5);
        if (y5 != null) {
            try {
                communicationDevice = this.f1167a.getCommunicationDevice();
                if (communicationDevice != null) {
                    id2 = communicationDevice.getId();
                    id3 = y5.getId();
                    if (id2 != id3) {
                    }
                    this.f1167a.setSpeakerphoneOn(false);
                    return true;
                }
                communicationDevice2 = this.f1167a.setCommunicationDevice(y5);
                a.c f5 = O8.a.f(f1166d);
                type2 = y5.getType();
                Integer valueOf = Integer.valueOf(type2);
                id = y5.getId();
                f5.h("Route wired communication device: type=%d, id=%d, applied=%s", new Object[]{valueOf, Integer.valueOf(id), Boolean.valueOf(communicationDevice2)});
                this.f1167a.setSpeakerphoneOn(false);
                return true;
            } catch (Exception e5) {
                a.c f6 = O8.a.f(f1166d);
                type = y5.getType();
                f6.i(e5, "setCommunicationDevice failed for wired headset type=%d", new Object[]{Integer.valueOf(type)});
            }
        } else {
            a.c f7 = O8.a.f(f1166d);
            communicationDevice3 = this.f1167a.getCommunicationDevice();
            f7.o("No wired communication device exposed (current=%s); skip earpiece fallback for wired headset", new Object[]{p(communicationDevice3)});
        }
        this.f1167a.setSpeakerphoneOn(false);
        return true;
    }

    private boolean x() {
        AudioManager audioManager = this.f1167a;
        if (audioManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 31) {
            audioManager.setSpeakerphoneOn(false);
            return true;
        }
        if (u()) {
            return w();
        }
        this.f1167a.clearCommunicationDevice();
        return true;
    }

    private AudioDeviceInfo y(AudioDeviceInfo[] audioDeviceInfoArr) {
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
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
    public boolean d(int i5) {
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
    public void i(IntentFilter intentFilter) {
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
    }

    @Override // I2.g
    public boolean j(AudioDeviceInfo[] audioDeviceInfoArr) {
        boolean isSink;
        int type;
        if (audioDeviceInfoArr == null) {
            return false;
        }
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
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
    public boolean k(Context context, Intent intent, final int i5) {
        if (!"android.intent.action.HEADSET_PLUG".equals(intent.getAction())) {
            return false;
        }
        int intExtra = intent.getIntExtra("state", -1);
        O8.a.f(f1166d).a("Wired headset plug state changed: %d", new Object[]{Integer.valueOf(intExtra)});
        if (intExtra == 1) {
            this.f1168b.postDelayed(new Runnable() { // from class: K2.c
                @Override // java.lang.Runnable
                public final void run() {
                    r0.f1169c.a(f.this, "wiredHeadsetPlugSettled", i5);
                }
            }, 300L);
            return true;
        }
        if (intExtra == 0) {
            this.f1168b.postDelayed(new Runnable() { // from class: K2.d
                @Override // java.lang.Runnable
                public final void run() {
                    r0.f1169c.d(f.this, "wiredHeadsetUnplugSettled", i5);
                }
            }, 300L);
            return true;
        }
        this.f1168b.postDelayed(new Runnable() { // from class: K2.e
            @Override // java.lang.Runnable
            public final void run() {
                r0.f1169c.c(f.this, "wiredHeadsetPlugUnknown", i5);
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
    public void c(int i5) {
    }

    @Override // I2.g
    public void e(int i5) {
    }
}
