package I2;

import I2.g;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.garena.android.vodka.model.VodkaNetConfigs;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d {

    /* renamed from: s, reason: collision with root package name */
    private static final String f929s = "d";

    /* renamed from: a, reason: collision with root package name */
    private final Context f930a;

    /* renamed from: b, reason: collision with root package name */
    private final AudioManager f931b;

    /* renamed from: c, reason: collision with root package name */
    private final Handler f932c;

    /* renamed from: d, reason: collision with root package name */
    private final HandlerThread f933d;

    /* renamed from: e, reason: collision with root package name */
    private final Handler f934e;

    /* renamed from: f, reason: collision with root package name */
    private final AtomicInteger f935f;

    /* renamed from: g, reason: collision with root package name */
    private final List f936g;

    /* renamed from: h, reason: collision with root package name */
    private final g.a f937h;

    /* renamed from: i, reason: collision with root package name */
    private AudioDeviceCallback f938i;

    /* renamed from: j, reason: collision with root package name */
    private BroadcastReceiver f939j;

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f940k;

    /* renamed from: l, reason: collision with root package name */
    private volatile boolean f941l;

    /* renamed from: m, reason: collision with root package name */
    private volatile boolean f942m;

    /* renamed from: n, reason: collision with root package name */
    private volatile int f943n;

    /* renamed from: o, reason: collision with root package name */
    private InterfaceC0026d f944o;

    /* renamed from: p, reason: collision with root package name */
    private volatile int f945p;

    /* renamed from: q, reason: collision with root package name */
    private volatile g f946q;

    /* renamed from: r, reason: collision with root package name */
    private volatile boolean f947r;

    class a implements g.a {
        a() {
        }

        @Override // I2.g.a
        public void a(g gVar, String str, int i5) {
            if (!d.this.O(i5)) {
                O8.a.f(d.f929s).a("Ignore route ready for stale routing version: %s", new Object[]{str});
            } else if (d.this.w0(gVar)) {
                O8.a.f(d.f929s).a("Ignore ready route from non-current controller: %s, reason=%s", new Object[]{gVar.getClass().getSimpleName(), str});
            } else {
                d.this.m(gVar, str, i5);
            }
        }

        @Override // I2.g.a
        public void b(g gVar, int i5) {
            if (!d.this.O(i5)) {
                O8.a.f(d.f929s).a("Ignore route setup failure for stale routing version", new Object[0]);
            } else if (d.this.f946q == null || d.this.f946q == gVar) {
                d.this.f0(gVar, "routeSetupFailed", i5);
            } else {
                O8.a.f(d.f929s).a("Ignore route setup failure from non-current controller: %s", new Object[]{gVar.getClass().getSimpleName()});
            }
        }

        @Override // I2.g.a
        public void c(g gVar, String str, int i5) {
            if (!d.this.O(i5)) {
                O8.a.f(d.f929s).a("Ignore route status for stale routing version: %s", new Object[]{str});
                return;
            }
            if (d.this.w0(gVar)) {
                O8.a.f(d.f929s).a("Ignore route status from non-current controller: %s, reason=%s", new Object[]{gVar.getClass().getSimpleName(), str});
            } else if (!d.this.f941l) {
                O8.a.f(d.f929s).a("[Route] ignore route status while microphone disabled: %s", new Object[]{str});
            } else {
                d dVar = d.this;
                dVar.a0(str, i5, dVar.C());
            }
        }

        @Override // I2.g.a
        public void d(g gVar, String str, int i5) {
            if (!d.this.O(i5)) {
                O8.a.f(d.f929s).a("Ignore route lost for stale routing version: %s", new Object[]{str});
                return;
            }
            if (!d.this.f941l) {
                O8.a.f(d.f929s).a("[Route] ignore route lost while microphone disabled: %s", new Object[]{str});
            } else if (d.this.f946q == null || d.this.f946q == gVar) {
                d.this.f0(gVar, str, i5);
            } else {
                O8.a.f(d.f929s).a("Ignore lost route from non-current controller: %s, reason=%s", new Object[]{gVar.getClass().getSimpleName(), str});
            }
        }
    }

    class b extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f949a;

        b(int i5) {
            this.f949a = i5;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!d.this.O(this.f949a)) {
                O8.a.f(d.f929s).a("Ignore audio receiver for stale routing version: %s", new Object[]{intent.getAction()});
                return;
            }
            if (!d.this.f941l) {
                O8.a.f(d.f929s).a("[Route] ignore media-mode audio receiver: %s", new Object[]{intent.getAction()});
                return;
            }
            g gVar = d.this.f946q;
            if (gVar != null) {
                gVar.k(context, intent, this.f949a);
                return;
            }
            Iterator it = d.this.f936g.iterator();
            while (it.hasNext() && !((g) it.next()).k(context, intent, this.f949a)) {
            }
        }
    }

    class c extends AudioDeviceCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f951a;

        c(int i5) {
            this.f951a = i5;
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!d.this.f941l) {
                O8.a.f(d.f929s).a("[Route] ignore audio device added while microphone disabled", new Object[0]);
                return;
            }
            final g A5 = d.this.A(audioDeviceInfoArr);
            if (A5 != null) {
                O8.a.f(d.f929s).a("Audio device added: %s", new Object[]{A5.getClass().getSimpleName()});
                Handler handler = d.this.f932c;
                final int i5 = this.f951a;
                handler.post(new Runnable() { // from class: I2.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.this.m(A5, "audioDeviceAdded", i5);
                    }
                });
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!d.this.f941l) {
                O8.a.f(d.f929s).a("[Route] ignore audio device removed while microphone disabled", new Object[0]);
                return;
            }
            final g gVar = d.this.f946q;
            if (gVar == null || !gVar.j(audioDeviceInfoArr)) {
                return;
            }
            O8.a.f(d.f929s).a("Current audio device removed: %s", new Object[]{gVar.getClass().getSimpleName()});
            Handler handler = d.this.f932c;
            final int i5 = this.f951a;
            handler.post(new Runnable() { // from class: I2.f
                @Override // java.lang.Runnable
                public final void run() {
                    d.this.f0(gVar, "audioDeviceRemoved", i5);
                }
            });
        }
    }

    /* renamed from: I2.d$d, reason: collision with other inner class name */
    public interface InterfaceC0026d {
        void a(String str);
    }

    public d(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public g A(AudioDeviceInfo[] audioDeviceInfoArr) {
        if (G() != null) {
            return null;
        }
        for (g gVar : this.f936g) {
            if (gVar.j(audioDeviceInfoArr)) {
                return gVar;
            }
        }
        return null;
    }

    private void A0() {
        if (this.f947r) {
            return;
        }
        int i5 = this.f945p;
        boolean z5 = false;
        for (g gVar : this.f936g) {
            if (x0(gVar)) {
                gVar.c(i5);
                z5 = true;
            }
        }
        this.f947r = z5;
        if (z5) {
            return;
        }
        O8.a.f(f929s).a("[Route] skip communication route monitoring: no headset device", new Object[0]);
    }

    private void B0() {
        Iterator it = this.f936g.iterator();
        while (it.hasNext()) {
            ((g) it.next()).f();
        }
        this.f947r = false;
    }

    private static String[] C0() {
        return new String[]{"unknown", "unknown"};
    }

    private AudioDeviceInfo D() {
        AudioDeviceInfo communicationDevice;
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        try {
            communicationDevice = this.f931b.getCommunicationDevice();
            return communicationDevice;
        } catch (RuntimeException e5) {
            O8.a.f(f929s).i(e5, "Failed to query communication device", new Object[0]);
            return null;
        }
    }

    private String E() {
        AudioDeviceInfo[] devices;
        int type;
        AudioManager audioManager = this.f931b;
        if (audioManager == null || Build.VERSION.SDK_INT < 23) {
            if (R()) {
                return "wired_headset";
            }
            return null;
        }
        try {
            devices = audioManager.getDevices(3);
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                type = audioDeviceInfo.getType();
                String[] r5 = r(type);
                if ("wired".equals(r5[0])) {
                    return r5[1];
                }
            }
        } catch (Exception e5) {
            O8.a.f(f929s).i(e5, "Failed to query connected wired route detail", new Object[0]);
        }
        return null;
    }

    private String[] F() {
        AudioDeviceInfo communicationDevice;
        int type;
        AudioManager audioManager = this.f931b;
        if (audioManager == null || Build.VERSION.SDK_INT < 31) {
            return C0();
        }
        try {
            communicationDevice = audioManager.getCommunicationDevice();
            if (communicationDevice == null) {
                return C0();
            }
            type = communicationDevice.getType();
            return r(type);
        } catch (Exception e5) {
            O8.a.f(f929s).i(e5, "Failed to query current audio route info", new Object[0]);
            return C0();
        }
    }

    private g G() {
        g gVar = this.f946q;
        if (gVar == null) {
            return null;
        }
        if (W(gVar)) {
            return gVar;
        }
        this.f946q = null;
        return null;
    }

    private String H(g gVar) {
        if (!(gVar instanceof K2.f)) {
            return null;
        }
        String E5 = E();
        return E5 != null ? E5 : "wired_headset";
    }

    private int I() {
        try {
            return this.f931b.getMode();
        } catch (RuntimeException e5) {
            O8.a.f(f929s).i(e5, "Failed to query audio mode", new Object[0]);
            return Integer.MIN_VALUE;
        }
    }

    private boolean K() {
        AudioManager audioManager = this.f931b;
        if (audioManager == null) {
            return false;
        }
        try {
            return audioManager.isBluetoothScoOn();
        } catch (Exception e5) {
            O8.a.f(f929s).i(e5, "Failed to query Bluetooth SCO state", new Object[0]);
            return false;
        }
    }

    private boolean L(g gVar) {
        if (gVar instanceof J2.e) {
            return K();
        }
        return false;
    }

    private boolean M() {
        if (this.f946q != null || y0()) {
            return true;
        }
        return V();
    }

    private boolean N(int i5) {
        return i5 == this.f935f.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O(int i5) {
        return this.f940k && i5 == this.f945p;
    }

    private boolean Q(AudioDeviceInfo audioDeviceInfo) {
        int type;
        if (audioDeviceInfo == null) {
            return false;
        }
        type = audioDeviceInfo.getType();
        return type == 3 || type == 4 || type == 7 || type == 22 || type == 26;
    }

    private boolean R() {
        AudioManager audioManager = this.f931b;
        if (audioManager == null) {
            return false;
        }
        try {
            return audioManager.isWiredHeadsetOn();
        } catch (Exception e5) {
            O8.a.f(f929s).i(e5, "Failed to query wired headset state", new Object[0]);
            return false;
        }
    }

    private boolean S() {
        AudioDeviceInfo D5 = D();
        return D5 == null || X(D5);
    }

    private boolean T(boolean z5) {
        if (this.f931b == null) {
            return true;
        }
        if (this.f943n != h0(z5)) {
            return false;
        }
        return z5 ? M() : S();
    }

    private boolean V() {
        AudioManager audioManager = this.f931b;
        if (audioManager == null) {
            return false;
        }
        try {
            return audioManager.isSpeakerphoneOn();
        } catch (Exception e5) {
            O8.a.f(f929s).i(e5, "Failed to query speakerphone state", new Object[0]);
            return false;
        }
    }

    private boolean W(g gVar) {
        return gVar.g() || gVar.h();
    }

    private boolean X(AudioDeviceInfo audioDeviceInfo) {
        int type;
        if (audioDeviceInfo == null) {
            return false;
        }
        type = audioDeviceInfo.getType();
        return type == 2;
    }

    private static boolean Y(String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            return true;
        }
        return "unknown".equals(str) && "unknown".equals(str2);
    }

    private void Z(String str, String str2) {
        if (this.f944o == null) {
            return;
        }
        try {
            O8.a.f(f929s).h("[Route] notify headset route changed: reason=%s, previous=%s, current=%s, mic=%s, speakerOn=%s", new Object[]{str, str2, m0(this.f946q), Boolean.valueOf(this.f941l), Boolean.valueOf(V())});
            this.f944o.a(str2);
        } catch (Exception e5) {
            O8.a.f(f929s).i(e5, "Failed to notify headset route changed: %s", new Object[]{str});
        }
    }

    public static /* synthetic */ void a(d dVar, int i5, boolean z5, String str, Runnable runnable, Runnable runnable2) {
        if (!dVar.N(i5)) {
            O8.a.f(f929s).a("Ignore stale microphone route update: enabled=%s, reason=%s", new Object[]{Boolean.valueOf(z5), str});
            return;
        }
        dVar.p0(runnable, "before", z5, str);
        if (!dVar.N(i5)) {
            O8.a.f(f929s).a("Ignore stale microphone route update after before task: enabled=%s, reason=%s", new Object[]{Boolean.valueOf(z5), str});
        } else {
            dVar.p(z5);
            dVar.p0(runnable2, "after", z5, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(String str, int i5, String str2) {
        if (O(i5)) {
            Z(str, str2);
        } else {
            O8.a.f(f929s).a("Ignore headset route notification for stale routing version: %s", new Object[]{str});
        }
    }

    private void d0(String str) {
        if (this.f946q != null || this.f947r) {
            e0(str);
            B0();
        }
    }

    private void e0(String str) {
        g gVar = this.f946q;
        if (gVar == null) {
            return;
        }
        gVar.e(this.f945p);
        this.f946q = null;
        O8.a.f(f929s).h("[Route] release current route for media mode: controller=%s, reason=%s", new Object[]{m0(gVar), str});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(g gVar, String str, int i5) {
        if (!O(i5)) {
            O8.a.f(f929s).a("Ignore route release for stale routing version: %s", new Object[]{str});
            return;
        }
        if (this.f946q == gVar) {
            String C5 = C();
            gVar.e(i5);
            this.f946q = null;
            O8.a.f(f929s).h("[Route] release current route: controller=%s, reason=%s, version=%d", new Object[]{m0(gVar), str, Integer.valueOf(i5)});
            i0();
            Z(str, C5);
            return;
        }
        if (this.f946q != null || !this.f941l) {
            O8.a.f(f929s).a("Ignore route release from non-current controller: %s, reason=%s", new Object[]{gVar.getClass().getSimpleName(), str});
            return;
        }
        O8.a.f(f929s).h("[Route] pending route gave up before activation: controller=%s, reason=%s, version=%d", new Object[]{m0(gVar), str, Integer.valueOf(i5)});
        String C6 = C();
        i0();
        Z(str, C6);
    }

    static String[] g0(String str, String str2, boolean z5, boolean z6, String str3) {
        return !Y(str, str2) ? n0(str, str2) : z5 ? n0("speaker", "speaker") : z6 ? n0("bluetooth", "bluetooth_sco") : (str3 == null || str3.isEmpty()) ? C0() : n0("wired", str3);
    }

    private int h0(boolean z5) {
        return z5 ? 3 : 0;
    }

    private void i0() {
        if (this.f931b == null) {
            return;
        }
        O8.a.f(f929s).a("Restore route after headset: speakerphoneOn=%s", new Object[]{Boolean.valueOf(this.f942m)});
        t("headset route restore");
        s0(this.f942m, "headset route restore");
    }

    private void j0(boolean z5) {
        if (z5) {
            k0("immediate");
        }
    }

    private void k0(String str) {
        if (!this.f941l || this.f931b == null || P()) {
            return;
        }
        if (J()) {
            O8.a.f(f929s).h("[AudioMode] skip restoreSpeakerphoneRoute(%s): BT media output present, defer to headset route", new Object[]{str});
            return;
        }
        try {
            this.f931b.setSpeakerphoneOn(this.f942m);
            O8.a.f(f929s).a("[AudioMode] restoreSpeakerphoneRoute(%s): speakerOn=%s, mode=%d", new Object[]{str, Boolean.valueOf(this.f942m), Integer.valueOf(this.f931b.getMode())});
        } catch (RuntimeException e5) {
            O8.a.f(f929s).i(e5, "Failed to restore speakerphone route for communication mode", new Object[0]);
        }
    }

    private void l0() {
        if (this.f931b == null) {
            return;
        }
        Iterator it = this.f936g.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a();
        }
        t("idle route restore");
        try {
            this.f931b.setSpeakerphoneOn(false);
        } catch (Exception e5) {
            O8.a.f(f929s).i(e5, "Failed to disable speakerphone", new Object[0]);
        }
        try {
            int I5 = I();
            if (this.f943n == 0 && I5 == 0) {
                return;
            }
            this.f931b.setMode(0);
            this.f943n = 0;
        } catch (Exception e6) {
            O8.a.f(f929s).i(e6, "Failed to restore audio mode", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(g gVar, String str, int i5) {
        if (!O(i5)) {
            O8.a.f(f929s).a("Ignore route activation for stale routing version: %s", new Object[]{str});
            return;
        }
        if (!this.f941l) {
            O8.a.f(f929s).a("[Route] ignore route activation while microphone disabled: %s", new Object[]{str});
            return;
        }
        if (!gVar.b() && !gVar.h()) {
            O8.a.f(f929s).a("Ignore route activation because controller is unavailable: %s, reason=%s", new Object[]{gVar.getClass().getSimpleName(), str});
            return;
        }
        String str2 = f929s;
        O8.a.f(str2).h("[Route] activate requested: controller=%s, reason=%s, version=%d, available=%s, waiting=%s", new Object[]{m0(gVar), str, Integer.valueOf(i5), Boolean.valueOf(gVar.b()), Boolean.valueOf(gVar.h())});
        String C5 = C();
        o0(gVar, i5);
        O8.a.f(str2).h("[Route] activate result: controller=%s, reason=%s, active=%s", new Object[]{m0(gVar), str, Boolean.valueOf(this.f946q == gVar)});
        a0(str, i5, C5);
    }

    private String m0(g gVar) {
        return gVar == null ? "none" : gVar.getClass().getSimpleName();
    }

    private void n() {
        this.f945p++;
    }

    private static String[] n0(String str, String str2) {
        return (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) ? C0() : new String[]{str, str2};
    }

    private void o() {
        boolean z5 = this.f941l;
        if (this.f931b == null) {
            return;
        }
        int h02 = h0(z5);
        int i5 = this.f943n;
        int I5 = I();
        if (i5 != h02) {
            O8.a.f(f929s).h("[AudioMode] setCommunicationMode: %d -> %d (requestedComm=%s, speakerOn=%s, platformPrev=%d)", new Object[]{Integer.valueOf(i5), Integer.valueOf(h02), Boolean.valueOf(z5), Boolean.valueOf(this.f931b.isSpeakerphoneOn()), Integer.valueOf(I5)});
            this.f931b.setMode(h02);
            this.f943n = h02;
        } else {
            O8.a.f(f929s).a("[AudioMode] setCommunicationMode noop: mode=%d (requestedComm=%s, platformPrev=%d)", new Object[]{Integer.valueOf(h02), Boolean.valueOf(z5), Integer.valueOf(I5)});
        }
        int I6 = I();
        if (I6 != h02) {
            O8.a.f(f929s).o("[AudioMode] setCommunicationMode platform mismatch: expected=%d, platform=%d (vendor may report stale mode)", new Object[]{Integer.valueOf(h02), Integer.valueOf(I6)});
        }
        j0(z5);
    }

    private void o0(g gVar, int i5) {
        if (!O(i5)) {
            O8.a.f(f929s).a("Ignore routeToController for stale routing version", new Object[0]);
            return;
        }
        if (!this.f941l) {
            O8.a.f(f929s).a("Ignore routeToController while microphone is disabled", new Object[0]);
            return;
        }
        g gVar2 = this.f946q;
        if (gVar2 != null && gVar2 != gVar) {
            O8.a.f(f929s).h("[Route] handoff: previous=%s, selected=%s, version=%d", new Object[]{m0(gVar2), m0(gVar), Integer.valueOf(i5)});
            gVar2.e(i5);
        }
        this.f946q = gVar;
        if (gVar.d(i5)) {
            return;
        }
        O8.a.f(f929s).h("[Route] activation failed: controller=%s, version=%d", new Object[]{m0(gVar), Integer.valueOf(i5)});
        if (this.f946q == gVar) {
            this.f946q = null;
        }
        gVar.e(i5);
        i0();
    }

    private void p0(Runnable runnable, String str, boolean z5, String str2) {
        if (runnable == null) {
            return;
        }
        try {
            runnable.run();
        } catch (RuntimeException e5) {
            O8.a.f(f929s).i(e5, "Failed to run %s microphone route task: enabled=%s, reason=%s", new Object[]{str, Boolean.valueOf(z5), str2});
        }
    }

    static String[] r(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 7 ? i5 != 8 ? i5 != 22 ? i5 != 26 ? i5 != 27 ? C0() : n0("bluetooth", "bluetooth_ble_speaker") : n0("bluetooth", "bluetooth_ble_headset") : n0("wired", "usb_headset") : n0("bluetooth", "bluetooth_a2dp") : n0("bluetooth", "bluetooth_sco") : n0("wired", "wired_headphones") : n0("wired", "wired_headset") : n0("speaker", "speaker") : n0("earpiece", "earpiece");
    }

    private void s0(boolean z5, String str) {
        AudioManager audioManager = this.f931b;
        if (audioManager == null) {
            return;
        }
        try {
            if (audioManager.isSpeakerphoneOn() == z5) {
                O8.a.f(f929s).a("[Route] speakerphone unchanged: enabled=%s, reason=%s", new Object[]{Boolean.valueOf(z5), str});
            } else {
                this.f931b.setSpeakerphoneOn(z5);
                O8.a.f(f929s).h("[Route] speakerphone: enabled=%s, reason=%s", new Object[]{Boolean.valueOf(z5), str});
            }
        } catch (RuntimeException e5) {
            O8.a.f(f929s).i(e5, "Failed to set speakerphone route: %s", new Object[]{str});
        }
    }

    private void t(String str) {
        AudioDeviceInfo communicationDevice;
        AudioManager audioManager = this.f931b;
        if (audioManager == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        try {
            communicationDevice = audioManager.getCommunicationDevice();
            if (communicationDevice == null) {
                O8.a.f(f929s).a("Communication device unchanged: none, reason=%s", new Object[]{str});
            } else {
                this.f931b.clearCommunicationDevice();
            }
        } catch (Exception e5) {
            O8.a.f(f929s).i(e5, "Failed to clear communication device: %s", new Object[]{str});
        }
    }

    private void t0() {
        if (!v0()) {
            O8.a.f(f929s).a("[Route] skip communication headset route setup: no headset device", new Object[0]);
        } else {
            A0();
            u0();
        }
    }

    private void u(String str) {
        if (Q(D())) {
            t(str);
        }
    }

    private void u0() {
        if (!this.f941l) {
            O8.a.f(f929s).a("[Route] skip headset route setup while microphone is disabled", new Object[0]);
            return;
        }
        int i5 = this.f945p;
        String C5 = C();
        g z5 = z();
        if (z5 != null) {
            O8.a.f(f929s).h("[Route] initial headset playback route: controller=%s, version=%d", new Object[]{m0(z5), Integer.valueOf(i5)});
            o0(z5, i5);
        } else if (y0()) {
            O8.a.f(f929s).h("[Route] initial headset playback route waiting: version=%d", new Object[]{Integer.valueOf(i5)});
        } else {
            O8.a.f(f929s).h("[Route] initial headset playback route unavailable: version=%d", new Object[]{Integer.valueOf(i5)});
        }
        a0("headsetPlaybackRouteSetup", i5, C5);
    }

    private AudioDeviceCallback v(int i5) {
        return new c(i5);
    }

    private boolean v0() {
        if (this.f946q != null || this.f947r) {
            return true;
        }
        Iterator it = this.f936g.iterator();
        while (it.hasNext()) {
            if (x0((g) it.next())) {
                return true;
            }
        }
        return false;
    }

    private BroadcastReceiver w(int i5) {
        return new b(i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean w0(g gVar) {
        g G5 = G();
        return (G5 == null || G5 == gVar) ? false : true;
    }

    private List x() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new K2.f(this.f931b, this.f932c, this.f937h));
        arrayList.add(new J2.e(this.f930a, this.f931b, this.f932c, this.f937h));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    private boolean x0(g gVar) {
        if (gVar.b() || gVar.g() || gVar.h()) {
            return true;
        }
        return (gVar instanceof J2.e) && J();
    }

    private g.a y() {
        return new a();
    }

    private boolean y0() {
        Iterator it = this.f936g.iterator();
        while (it.hasNext()) {
            if (((g) it.next()).h()) {
                return true;
            }
        }
        return false;
    }

    private g z() {
        for (g gVar : this.f936g) {
            if (gVar.b()) {
                return gVar;
            }
        }
        return null;
    }

    private void z0() {
        if (this.f940k) {
            return;
        }
        this.f940k = true;
        n();
        int i5 = this.f945p;
        O8.a.f(f929s).a("AudioManager onChannelJoined", new Object[0]);
        IntentFilter intentFilter = new IntentFilter();
        Iterator it = this.f936g.iterator();
        while (it.hasNext()) {
            ((g) it.next()).i(intentFilter);
        }
        BroadcastReceiver w5 = w(i5);
        this.f939j = w5;
        this.f930a.registerReceiver(w5, intentFilter);
        if (Build.VERSION.SDK_INT >= 23) {
            AudioDeviceCallback v5 = v(i5);
            this.f938i = v5;
            this.f931b.registerAudioDeviceCallback(v5, this.f932c);
        }
        if (this.f941l) {
            t0();
        }
    }

    public String[] B() {
        String[] F5 = F();
        g G5 = G();
        return g0(F5[0], F5[1], V(), L(G5), H(G5));
    }

    public String C() {
        String str;
        String str2;
        String[] B5 = B();
        String str3 = "unknown";
        if (B5 == null || B5.length <= 0 || (str = B5[0]) == null) {
            str = "unknown";
        }
        if (B5 != null && B5.length > 1 && (str2 = B5[1]) != null) {
            str3 = str2;
        }
        return str + "_" + str3;
    }

    public boolean J() {
        AudioDeviceInfo[] devices;
        int type;
        AudioManager audioManager = this.f931b;
        if (audioManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            try {
                return audioManager.isBluetoothA2dpOn();
            } catch (Exception e5) {
                O8.a.f(f929s).i(e5, "Failed to query legacy Bluetooth output state", new Object[0]);
                return false;
            }
        }
        try {
            devices = audioManager.getDevices(2);
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (audioDeviceInfo != null) {
                    type = audioDeviceInfo.getType();
                    if (type == 8) {
                        return true;
                    }
                }
            }
        } catch (Exception e6) {
            O8.a.f(f929s).i(e6, "Failed to query Bluetooth output devices", new Object[0]);
        }
        return false;
    }

    public boolean P() {
        if (G() != null) {
            return true;
        }
        for (g gVar : this.f936g) {
            if (gVar.b() || gVar.g() || gVar.h()) {
                return true;
            }
        }
        return false;
    }

    public boolean U() {
        return this.f941l;
    }

    public void b0(VodkaNetConfigs vodkaNetConfigs) {
        this.f941l = false;
        this.f942m = true;
        O8.a.f(f929s).h("[Route] onChannelJoined: mic=%s, speakerOn=%s", new Object[]{Boolean.valueOf(this.f941l), Boolean.valueOf(this.f942m)});
        o();
        z0();
    }

    public void c0() {
        AudioDeviceCallback audioDeviceCallback;
        s();
        this.f941l = false;
        o();
        if (this.f940k) {
            this.f940k = false;
            n();
            O8.a.f(f929s).a("AudioManager onChannelLeft", new Object[0]);
            l0();
            this.f932c.removeCallbacksAndMessages(null);
            Iterator it = this.f936g.iterator();
            while (it.hasNext()) {
                ((g) it.next()).f();
            }
            if (Build.VERSION.SDK_INT >= 23 && (audioDeviceCallback = this.f938i) != null) {
                this.f931b.unregisterAudioDeviceCallback(audioDeviceCallback);
                this.f938i = null;
            }
            BroadcastReceiver broadcastReceiver = this.f939j;
            if (broadcastReceiver != null) {
                this.f930a.unregisterReceiver(broadcastReceiver);
                this.f939j = null;
            }
            this.f946q = null;
            this.f947r = false;
        }
    }

    public void p(boolean z5) {
        if (this.f941l == z5 && T(z5)) {
            O8.a.f(f929s).h("[AudioMode] applyMicrophoneAudioRouteState unchanged: %s", new Object[]{Boolean.valueOf(z5)});
            return;
        }
        O8.a.f(f929s).h("[AudioMode] applyMicrophoneAudioRouteState: %s -> %s", new Object[]{Boolean.valueOf(this.f941l), Boolean.valueOf(z5)});
        this.f941l = z5;
        if (z5) {
            o();
            if (this.f940k) {
                t0();
                return;
            }
            return;
        }
        if (this.f940k) {
            d0("microphoneDisabled");
        }
        u("microphoneDisabled");
        o();
    }

    public void q(final boolean z5, final String str, final Runnable runnable, final Runnable runnable2) {
        final int incrementAndGet = this.f935f.incrementAndGet();
        this.f934e.post(new Runnable() { // from class: I2.c
            @Override // java.lang.Runnable
            public final void run() {
                d.a(d.this, incrementAndGet, z5, str, runnable, runnable2);
            }
        });
    }

    public void q0(InterfaceC0026d interfaceC0026d) {
        this.f944o = interfaceC0026d;
    }

    public void r0(boolean z5) {
        this.f941l = z5;
    }

    public void s() {
        this.f935f.incrementAndGet();
        this.f934e.removeCallbacksAndMessages(null);
    }

    d(Context context, List list) {
        this.f932c = new Handler(Looper.getMainLooper());
        this.f935f = new AtomicInteger(0);
        this.f940k = false;
        this.f941l = false;
        this.f942m = true;
        this.f943n = 0;
        this.f945p = 0;
        this.f947r = false;
        this.f930a = context.getApplicationContext();
        this.f931b = (AudioManager) context.getSystemService("audio");
        HandlerThread handlerThread = new HandlerThread("VodkaAudioRoute");
        this.f933d = handlerThread;
        handlerThread.setDaemon(true);
        handlerThread.start();
        this.f934e = new Handler(handlerThread.getLooper());
        this.f937h = y();
        if (list == null) {
            this.f936g = x();
        } else {
            this.f936g = DesugarCollections.unmodifiableList(new ArrayList(list));
        }
    }
}
