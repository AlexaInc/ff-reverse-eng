package I2;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d {

    /* renamed from: s, reason: collision with root package name */
    private static final java.lang.String f1579s = "d";

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f1580a;

    /* renamed from: b, reason: collision with root package name */
    private final android.media.AudioManager f1581b;

    /* renamed from: c, reason: collision with root package name */
    private final android.os.Handler f1582c;

    /* renamed from: d, reason: collision with root package name */
    private final android.os.HandlerThread f1583d;

    /* renamed from: e, reason: collision with root package name */
    private final android.os.Handler f1584e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicInteger f1585f;

    /* renamed from: g, reason: collision with root package name */
    private final java.util.List f1586g;

    /* renamed from: h, reason: collision with root package name */
    private final I2.g.a f1587h;

    /* renamed from: i, reason: collision with root package name */
    private android.media.AudioDeviceCallback f1588i;

    /* renamed from: j, reason: collision with root package name */
    private android.content.BroadcastReceiver f1589j;

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f1590k;

    /* renamed from: l, reason: collision with root package name */
    private volatile boolean f1591l;

    /* renamed from: m, reason: collision with root package name */
    private volatile boolean f1592m;

    /* renamed from: n, reason: collision with root package name */
    private volatile int f1593n;

    /* renamed from: o, reason: collision with root package name */
    private I2.d.InterfaceC0033d f1594o;

    /* renamed from: p, reason: collision with root package name */
    private volatile int f1595p;

    /* renamed from: q, reason: collision with root package name */
    private volatile I2.g f1596q;

    /* renamed from: r, reason: collision with root package name */
    private volatile boolean f1597r;

    class a implements I2.g.a {
        a() {
        }

        @Override // I2.g.a
        public void a(I2.g gVar, java.lang.String str, int i9) {
            if (!I2.d.this.O(i9)) {
                O8.a.f(I2.d.f1579s).a("Ignore route ready for stale routing version: %s", str);
            } else if (I2.d.this.w0(gVar)) {
                O8.a.f(I2.d.f1579s).a("Ignore ready route from non-current controller: %s, reason=%s", gVar.getClass().getSimpleName(), str);
            } else {
                I2.d.this.m(gVar, str, i9);
            }
        }

        @Override // I2.g.a
        public void b(I2.g gVar, int i9) {
            if (!I2.d.this.O(i9)) {
                O8.a.f(I2.d.f1579s).a("Ignore route setup failure for stale routing version", new java.lang.Object[0]);
            } else if (I2.d.this.f1596q == null || I2.d.this.f1596q == gVar) {
                I2.d.this.f0(gVar, "routeSetupFailed", i9);
            } else {
                O8.a.f(I2.d.f1579s).a("Ignore route setup failure from non-current controller: %s", gVar.getClass().getSimpleName());
            }
        }

        @Override // I2.g.a
        public void c(I2.g gVar, java.lang.String str, int i9) {
            if (!I2.d.this.O(i9)) {
                O8.a.f(I2.d.f1579s).a("Ignore route status for stale routing version: %s", str);
                return;
            }
            if (I2.d.this.w0(gVar)) {
                O8.a.f(I2.d.f1579s).a("Ignore route status from non-current controller: %s, reason=%s", gVar.getClass().getSimpleName(), str);
            } else if (!I2.d.this.f1591l) {
                O8.a.f(I2.d.f1579s).a("[Route] ignore route status while microphone disabled: %s", str);
            } else {
                I2.d dVar = I2.d.this;
                dVar.a0(str, i9, dVar.C());
            }
        }

        @Override // I2.g.a
        public void d(I2.g gVar, java.lang.String str, int i9) {
            if (!I2.d.this.O(i9)) {
                O8.a.f(I2.d.f1579s).a("Ignore route lost for stale routing version: %s", str);
                return;
            }
            if (!I2.d.this.f1591l) {
                O8.a.f(I2.d.f1579s).a("[Route] ignore route lost while microphone disabled: %s", str);
            } else if (I2.d.this.f1596q == null || I2.d.this.f1596q == gVar) {
                I2.d.this.f0(gVar, str, i9);
            } else {
                O8.a.f(I2.d.f1579s).a("Ignore lost route from non-current controller: %s, reason=%s", gVar.getClass().getSimpleName(), str);
            }
        }
    }

    class b extends android.content.BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1599a;

        b(int i9) {
            this.f1599a = i9;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context context, android.content.Intent intent) {
            if (!I2.d.this.O(this.f1599a)) {
                O8.a.f(I2.d.f1579s).a("Ignore audio receiver for stale routing version: %s", intent.getAction());
                return;
            }
            if (!I2.d.this.f1591l) {
                O8.a.f(I2.d.f1579s).a("[Route] ignore media-mode audio receiver: %s", intent.getAction());
                return;
            }
            I2.g gVar = I2.d.this.f1596q;
            if (gVar != null) {
                gVar.k(context, intent, this.f1599a);
                return;
            }
            java.util.Iterator it = I2.d.this.f1586g.iterator();
            while (it.hasNext() && !((I2.g) it.next()).k(context, intent, this.f1599a)) {
            }
        }
    }

    class c extends android.media.AudioDeviceCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1601a;

        c(int i9) {
            this.f1601a = i9;
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(android.media.AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!I2.d.this.f1591l) {
                O8.a.f(I2.d.f1579s).a("[Route] ignore audio device added while microphone disabled", new java.lang.Object[0]);
                return;
            }
            final I2.g A9 = I2.d.this.A(audioDeviceInfoArr);
            if (A9 != null) {
                O8.a.f(I2.d.f1579s).a("Audio device added: %s", A9.getClass().getSimpleName());
                android.os.Handler handler = I2.d.this.f1582c;
                final int i9 = this.f1601a;
                handler.post(new java.lang.Runnable() { // from class: I2.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        I2.d.this.m(A9, "audioDeviceAdded", i9);
                    }
                });
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(android.media.AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!I2.d.this.f1591l) {
                O8.a.f(I2.d.f1579s).a("[Route] ignore audio device removed while microphone disabled", new java.lang.Object[0]);
                return;
            }
            final I2.g gVar = I2.d.this.f1596q;
            if (gVar == null || !gVar.j(audioDeviceInfoArr)) {
                return;
            }
            O8.a.f(I2.d.f1579s).a("Current audio device removed: %s", gVar.getClass().getSimpleName());
            android.os.Handler handler = I2.d.this.f1582c;
            final int i9 = this.f1601a;
            handler.post(new java.lang.Runnable() { // from class: I2.f
                @Override // java.lang.Runnable
                public final void run() {
                    I2.d.this.f0(gVar, "audioDeviceRemoved", i9);
                }
            });
        }
    }

    /* renamed from: I2.d$d, reason: collision with other inner class name */
    public interface InterfaceC0033d {
        void a(java.lang.String str);
    }

    public d(android.content.Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public I2.g A(android.media.AudioDeviceInfo[] audioDeviceInfoArr) {
        if (G() != null) {
            return null;
        }
        for (I2.g gVar : this.f1586g) {
            if (gVar.j(audioDeviceInfoArr)) {
                return gVar;
            }
        }
        return null;
    }

    private void A0() {
        if (this.f1597r) {
            return;
        }
        int i9 = this.f1595p;
        boolean z9 = false;
        for (I2.g gVar : this.f1586g) {
            if (x0(gVar)) {
                gVar.c(i9);
                z9 = true;
            }
        }
        this.f1597r = z9;
        if (z9) {
            return;
        }
        O8.a.f(f1579s).a("[Route] skip communication route monitoring: no headset device", new java.lang.Object[0]);
    }

    private void B0() {
        java.util.Iterator it = this.f1586g.iterator();
        while (it.hasNext()) {
            ((I2.g) it.next()).f();
        }
        this.f1597r = false;
    }

    private static java.lang.String[] C0() {
        return new java.lang.String[]{"unknown", "unknown"};
    }

    private android.media.AudioDeviceInfo D() {
        android.media.AudioDeviceInfo communicationDevice;
        if (android.os.Build.VERSION.SDK_INT < 31) {
            return null;
        }
        try {
            communicationDevice = this.f1581b.getCommunicationDevice();
            return communicationDevice;
        } catch (java.lang.RuntimeException e9) {
            O8.a.f(f1579s).i(e9, "Failed to query communication device", new java.lang.Object[0]);
            return null;
        }
    }

    private java.lang.String E() {
        android.media.AudioDeviceInfo[] devices;
        int type;
        android.media.AudioManager audioManager = this.f1581b;
        if (audioManager == null || android.os.Build.VERSION.SDK_INT < 23) {
            if (R()) {
                return "wired_headset";
            }
            return null;
        }
        try {
            devices = audioManager.getDevices(3);
            for (android.media.AudioDeviceInfo audioDeviceInfo : devices) {
                type = audioDeviceInfo.getType();
                java.lang.String[] r9 = r(type);
                if ("wired".equals(r9[0])) {
                    return r9[1];
                }
            }
        } catch (java.lang.Exception e9) {
            O8.a.f(f1579s).i(e9, "Failed to query connected wired route detail", new java.lang.Object[0]);
        }
        return null;
    }

    private java.lang.String[] F() {
        android.media.AudioDeviceInfo communicationDevice;
        int type;
        android.media.AudioManager audioManager = this.f1581b;
        if (audioManager == null || android.os.Build.VERSION.SDK_INT < 31) {
            return C0();
        }
        try {
            communicationDevice = audioManager.getCommunicationDevice();
            if (communicationDevice == null) {
                return C0();
            }
            type = communicationDevice.getType();
            return r(type);
        } catch (java.lang.Exception e9) {
            O8.a.f(f1579s).i(e9, "Failed to query current audio route info", new java.lang.Object[0]);
            return C0();
        }
    }

    private I2.g G() {
        I2.g gVar = this.f1596q;
        if (gVar == null) {
            return null;
        }
        if (W(gVar)) {
            return gVar;
        }
        this.f1596q = null;
        return null;
    }

    private java.lang.String H(I2.g gVar) {
        if (!(gVar instanceof K2.f)) {
            return null;
        }
        java.lang.String E9 = E();
        return E9 != null ? E9 : "wired_headset";
    }

    private int I() {
        try {
            return this.f1581b.getMode();
        } catch (java.lang.RuntimeException e9) {
            O8.a.f(f1579s).i(e9, "Failed to query audio mode", new java.lang.Object[0]);
            return Integer.MIN_VALUE;
        }
    }

    private boolean K() {
        android.media.AudioManager audioManager = this.f1581b;
        if (audioManager == null) {
            return false;
        }
        try {
            return audioManager.isBluetoothScoOn();
        } catch (java.lang.Exception e9) {
            O8.a.f(f1579s).i(e9, "Failed to query Bluetooth SCO state", new java.lang.Object[0]);
            return false;
        }
    }

    private boolean L(I2.g gVar) {
        if (gVar instanceof J2.e) {
            return K();
        }
        return false;
    }

    private boolean M() {
        if (this.f1596q != null || y0()) {
            return true;
        }
        return V();
    }

    private boolean N(int i9) {
        return i9 == this.f1585f.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O(int i9) {
        return this.f1590k && i9 == this.f1595p;
    }

    private boolean Q(android.media.AudioDeviceInfo audioDeviceInfo) {
        int type;
        if (audioDeviceInfo == null) {
            return false;
        }
        type = audioDeviceInfo.getType();
        return type == 3 || type == 4 || type == 7 || type == 22 || type == 26;
    }

    private boolean R() {
        android.media.AudioManager audioManager = this.f1581b;
        if (audioManager == null) {
            return false;
        }
        try {
            return audioManager.isWiredHeadsetOn();
        } catch (java.lang.Exception e9) {
            O8.a.f(f1579s).i(e9, "Failed to query wired headset state", new java.lang.Object[0]);
            return false;
        }
    }

    private boolean S() {
        android.media.AudioDeviceInfo D9 = D();
        return D9 == null || X(D9);
    }

    private boolean T(boolean z9) {
        if (this.f1581b == null) {
            return true;
        }
        if (this.f1593n != h0(z9)) {
            return false;
        }
        return z9 ? M() : S();
    }

    private boolean V() {
        android.media.AudioManager audioManager = this.f1581b;
        if (audioManager == null) {
            return false;
        }
        try {
            return audioManager.isSpeakerphoneOn();
        } catch (java.lang.Exception e9) {
            O8.a.f(f1579s).i(e9, "Failed to query speakerphone state", new java.lang.Object[0]);
            return false;
        }
    }

    private boolean W(I2.g gVar) {
        return gVar.g() || gVar.h();
    }

    private boolean X(android.media.AudioDeviceInfo audioDeviceInfo) {
        int type;
        if (audioDeviceInfo == null) {
            return false;
        }
        type = audioDeviceInfo.getType();
        return type == 2;
    }

    private static boolean Y(java.lang.String str, java.lang.String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            return true;
        }
        return "unknown".equals(str) && "unknown".equals(str2);
    }

    private void Z(java.lang.String str, java.lang.String str2) {
        if (this.f1594o == null) {
            return;
        }
        try {
            O8.a.f(f1579s).h("[Route] notify headset route changed: reason=%s, previous=%s, current=%s, mic=%s, speakerOn=%s", str, str2, m0(this.f1596q), java.lang.Boolean.valueOf(this.f1591l), java.lang.Boolean.valueOf(V()));
            this.f1594o.a(str2);
        } catch (java.lang.Exception e9) {
            O8.a.f(f1579s).i(e9, "Failed to notify headset route changed: %s", str);
        }
    }

    public static /* synthetic */ void a(I2.d dVar, int i9, boolean z9, java.lang.String str, java.lang.Runnable runnable, java.lang.Runnable runnable2) {
        if (!dVar.N(i9)) {
            O8.a.f(f1579s).a("Ignore stale microphone route update: enabled=%s, reason=%s", java.lang.Boolean.valueOf(z9), str);
            return;
        }
        dVar.p0(runnable, "before", z9, str);
        if (!dVar.N(i9)) {
            O8.a.f(f1579s).a("Ignore stale microphone route update after before task: enabled=%s, reason=%s", java.lang.Boolean.valueOf(z9), str);
        } else {
            dVar.p(z9);
            dVar.p0(runnable2, "after", z9, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(java.lang.String str, int i9, java.lang.String str2) {
        if (O(i9)) {
            Z(str, str2);
        } else {
            O8.a.f(f1579s).a("Ignore headset route notification for stale routing version: %s", str);
        }
    }

    private void d0(java.lang.String str) {
        if (this.f1596q != null || this.f1597r) {
            e0(str);
            B0();
        }
    }

    private void e0(java.lang.String str) {
        I2.g gVar = this.f1596q;
        if (gVar == null) {
            return;
        }
        gVar.e(this.f1595p);
        this.f1596q = null;
        O8.a.f(f1579s).h("[Route] release current route for media mode: controller=%s, reason=%s", m0(gVar), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(I2.g gVar, java.lang.String str, int i9) {
        if (!O(i9)) {
            O8.a.f(f1579s).a("Ignore route release for stale routing version: %s", str);
            return;
        }
        if (this.f1596q == gVar) {
            java.lang.String C9 = C();
            gVar.e(i9);
            this.f1596q = null;
            O8.a.f(f1579s).h("[Route] release current route: controller=%s, reason=%s, version=%d", m0(gVar), str, java.lang.Integer.valueOf(i9));
            i0();
            Z(str, C9);
            return;
        }
        if (this.f1596q != null || !this.f1591l) {
            O8.a.f(f1579s).a("Ignore route release from non-current controller: %s, reason=%s", gVar.getClass().getSimpleName(), str);
            return;
        }
        O8.a.f(f1579s).h("[Route] pending route gave up before activation: controller=%s, reason=%s, version=%d", m0(gVar), str, java.lang.Integer.valueOf(i9));
        java.lang.String C10 = C();
        i0();
        Z(str, C10);
    }

    static java.lang.String[] g0(java.lang.String str, java.lang.String str2, boolean z9, boolean z10, java.lang.String str3) {
        return !Y(str, str2) ? n0(str, str2) : z9 ? n0("speaker", "speaker") : z10 ? n0("bluetooth", "bluetooth_sco") : (str3 == null || str3.isEmpty()) ? C0() : n0("wired", str3);
    }

    private int h0(boolean z9) {
        return z9 ? 3 : 0;
    }

    private void i0() {
        if (this.f1581b == null) {
            return;
        }
        O8.a.f(f1579s).a("Restore route after headset: speakerphoneOn=%s", java.lang.Boolean.valueOf(this.f1592m));
        t("headset route restore");
        s0(this.f1592m, "headset route restore");
    }

    private void j0(boolean z9) {
        if (z9) {
            k0("immediate");
        }
    }

    private void k0(java.lang.String str) {
        if (!this.f1591l || this.f1581b == null || P()) {
            return;
        }
        if (J()) {
            O8.a.f(f1579s).h("[AudioMode] skip restoreSpeakerphoneRoute(%s): BT media output present, defer to headset route", str);
            return;
        }
        try {
            this.f1581b.setSpeakerphoneOn(this.f1592m);
            O8.a.f(f1579s).a("[AudioMode] restoreSpeakerphoneRoute(%s): speakerOn=%s, mode=%d", str, java.lang.Boolean.valueOf(this.f1592m), java.lang.Integer.valueOf(this.f1581b.getMode()));
        } catch (java.lang.RuntimeException e9) {
            O8.a.f(f1579s).i(e9, "Failed to restore speakerphone route for communication mode", new java.lang.Object[0]);
        }
    }

    private void l0() {
        if (this.f1581b == null) {
            return;
        }
        java.util.Iterator it = this.f1586g.iterator();
        while (it.hasNext()) {
            ((I2.g) it.next()).a();
        }
        t("idle route restore");
        try {
            this.f1581b.setSpeakerphoneOn(false);
        } catch (java.lang.Exception e9) {
            O8.a.f(f1579s).i(e9, "Failed to disable speakerphone", new java.lang.Object[0]);
        }
        try {
            int I9 = I();
            if (this.f1593n == 0 && I9 == 0) {
                return;
            }
            this.f1581b.setMode(0);
            this.f1593n = 0;
        } catch (java.lang.Exception e10) {
            O8.a.f(f1579s).i(e10, "Failed to restore audio mode", new java.lang.Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(I2.g gVar, java.lang.String str, int i9) {
        if (!O(i9)) {
            O8.a.f(f1579s).a("Ignore route activation for stale routing version: %s", str);
            return;
        }
        if (!this.f1591l) {
            O8.a.f(f1579s).a("[Route] ignore route activation while microphone disabled: %s", str);
            return;
        }
        if (!gVar.b() && !gVar.h()) {
            O8.a.f(f1579s).a("Ignore route activation because controller is unavailable: %s, reason=%s", gVar.getClass().getSimpleName(), str);
            return;
        }
        java.lang.String str2 = f1579s;
        O8.a.f(str2).h("[Route] activate requested: controller=%s, reason=%s, version=%d, available=%s, waiting=%s", m0(gVar), str, java.lang.Integer.valueOf(i9), java.lang.Boolean.valueOf(gVar.b()), java.lang.Boolean.valueOf(gVar.h()));
        java.lang.String C9 = C();
        o0(gVar, i9);
        O8.a.f(str2).h("[Route] activate result: controller=%s, reason=%s, active=%s", m0(gVar), str, java.lang.Boolean.valueOf(this.f1596q == gVar));
        a0(str, i9, C9);
    }

    private java.lang.String m0(I2.g gVar) {
        return gVar == null ? "none" : gVar.getClass().getSimpleName();
    }

    private void n() {
        this.f1595p++;
    }

    private static java.lang.String[] n0(java.lang.String str, java.lang.String str2) {
        return (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) ? C0() : new java.lang.String[]{str, str2};
    }

    private void o() {
        boolean z9 = this.f1591l;
        if (this.f1581b == null) {
            return;
        }
        int h02 = h0(z9);
        int i9 = this.f1593n;
        int I9 = I();
        if (i9 != h02) {
            O8.a.f(f1579s).h("[AudioMode] setCommunicationMode: %d -> %d (requestedComm=%s, speakerOn=%s, platformPrev=%d)", java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(h02), java.lang.Boolean.valueOf(z9), java.lang.Boolean.valueOf(this.f1581b.isSpeakerphoneOn()), java.lang.Integer.valueOf(I9));
            this.f1581b.setMode(h02);
            this.f1593n = h02;
        } else {
            O8.a.f(f1579s).a("[AudioMode] setCommunicationMode noop: mode=%d (requestedComm=%s, platformPrev=%d)", java.lang.Integer.valueOf(h02), java.lang.Boolean.valueOf(z9), java.lang.Integer.valueOf(I9));
        }
        int I10 = I();
        if (I10 != h02) {
            O8.a.f(f1579s).o("[AudioMode] setCommunicationMode platform mismatch: expected=%d, platform=%d (vendor may report stale mode)", java.lang.Integer.valueOf(h02), java.lang.Integer.valueOf(I10));
        }
        j0(z9);
    }

    private void o0(I2.g gVar, int i9) {
        if (!O(i9)) {
            O8.a.f(f1579s).a("Ignore routeToController for stale routing version", new java.lang.Object[0]);
            return;
        }
        if (!this.f1591l) {
            O8.a.f(f1579s).a("Ignore routeToController while microphone is disabled", new java.lang.Object[0]);
            return;
        }
        I2.g gVar2 = this.f1596q;
        if (gVar2 != null && gVar2 != gVar) {
            O8.a.f(f1579s).h("[Route] handoff: previous=%s, selected=%s, version=%d", m0(gVar2), m0(gVar), java.lang.Integer.valueOf(i9));
            gVar2.e(i9);
        }
        this.f1596q = gVar;
        if (gVar.d(i9)) {
            return;
        }
        O8.a.f(f1579s).h("[Route] activation failed: controller=%s, version=%d", m0(gVar), java.lang.Integer.valueOf(i9));
        if (this.f1596q == gVar) {
            this.f1596q = null;
        }
        gVar.e(i9);
        i0();
    }

    private void p0(java.lang.Runnable runnable, java.lang.String str, boolean z9, java.lang.String str2) {
        if (runnable == null) {
            return;
        }
        try {
            runnable.run();
        } catch (java.lang.RuntimeException e9) {
            O8.a.f(f1579s).i(e9, "Failed to run %s microphone route task: enabled=%s, reason=%s", str, java.lang.Boolean.valueOf(z9), str2);
        }
    }

    static java.lang.String[] r(int i9) {
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 7 ? i9 != 8 ? i9 != 22 ? i9 != 26 ? i9 != 27 ? C0() : n0("bluetooth", "bluetooth_ble_speaker") : n0("bluetooth", "bluetooth_ble_headset") : n0("wired", "usb_headset") : n0("bluetooth", "bluetooth_a2dp") : n0("bluetooth", "bluetooth_sco") : n0("wired", "wired_headphones") : n0("wired", "wired_headset") : n0("speaker", "speaker") : n0("earpiece", "earpiece");
    }

    private void s0(boolean z9, java.lang.String str) {
        android.media.AudioManager audioManager = this.f1581b;
        if (audioManager == null) {
            return;
        }
        try {
            if (audioManager.isSpeakerphoneOn() == z9) {
                O8.a.f(f1579s).a("[Route] speakerphone unchanged: enabled=%s, reason=%s", java.lang.Boolean.valueOf(z9), str);
            } else {
                this.f1581b.setSpeakerphoneOn(z9);
                O8.a.f(f1579s).h("[Route] speakerphone: enabled=%s, reason=%s", java.lang.Boolean.valueOf(z9), str);
            }
        } catch (java.lang.RuntimeException e9) {
            O8.a.f(f1579s).i(e9, "Failed to set speakerphone route: %s", str);
        }
    }

    private void t(java.lang.String str) {
        android.media.AudioDeviceInfo communicationDevice;
        android.media.AudioManager audioManager = this.f1581b;
        if (audioManager == null || android.os.Build.VERSION.SDK_INT < 31) {
            return;
        }
        try {
            communicationDevice = audioManager.getCommunicationDevice();
            if (communicationDevice == null) {
                O8.a.f(f1579s).a("Communication device unchanged: none, reason=%s", str);
            } else {
                this.f1581b.clearCommunicationDevice();
            }
        } catch (java.lang.Exception e9) {
            O8.a.f(f1579s).i(e9, "Failed to clear communication device: %s", str);
        }
    }

    private void t0() {
        if (!v0()) {
            O8.a.f(f1579s).a("[Route] skip communication headset route setup: no headset device", new java.lang.Object[0]);
        } else {
            A0();
            u0();
        }
    }

    private void u(java.lang.String str) {
        if (Q(D())) {
            t(str);
        }
    }

    private void u0() {
        if (!this.f1591l) {
            O8.a.f(f1579s).a("[Route] skip headset route setup while microphone is disabled", new java.lang.Object[0]);
            return;
        }
        int i9 = this.f1595p;
        java.lang.String C9 = C();
        I2.g z9 = z();
        if (z9 != null) {
            O8.a.f(f1579s).h("[Route] initial headset playback route: controller=%s, version=%d", m0(z9), java.lang.Integer.valueOf(i9));
            o0(z9, i9);
        } else if (y0()) {
            O8.a.f(f1579s).h("[Route] initial headset playback route waiting: version=%d", java.lang.Integer.valueOf(i9));
        } else {
            O8.a.f(f1579s).h("[Route] initial headset playback route unavailable: version=%d", java.lang.Integer.valueOf(i9));
        }
        a0("headsetPlaybackRouteSetup", i9, C9);
    }

    private android.media.AudioDeviceCallback v(int i9) {
        return new I2.d.c(i9);
    }

    private boolean v0() {
        if (this.f1596q != null || this.f1597r) {
            return true;
        }
        java.util.Iterator it = this.f1586g.iterator();
        while (it.hasNext()) {
            if (x0((I2.g) it.next())) {
                return true;
            }
        }
        return false;
    }

    private android.content.BroadcastReceiver w(int i9) {
        return new I2.d.b(i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean w0(I2.g gVar) {
        I2.g G9 = G();
        return (G9 == null || G9 == gVar) ? false : true;
    }

    private java.util.List x() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(new K2.f(this.f1581b, this.f1582c, this.f1587h));
        arrayList.add(new J2.e(this.f1580a, this.f1581b, this.f1582c, this.f1587h));
        return j$.util.DesugarCollections.unmodifiableList(arrayList);
    }

    private boolean x0(I2.g gVar) {
        if (gVar.b() || gVar.g() || gVar.h()) {
            return true;
        }
        return (gVar instanceof J2.e) && J();
    }

    private I2.g.a y() {
        return new I2.d.a();
    }

    private boolean y0() {
        java.util.Iterator it = this.f1586g.iterator();
        while (it.hasNext()) {
            if (((I2.g) it.next()).h()) {
                return true;
            }
        }
        return false;
    }

    private I2.g z() {
        for (I2.g gVar : this.f1586g) {
            if (gVar.b()) {
                return gVar;
            }
        }
        return null;
    }

    private void z0() {
        if (this.f1590k) {
            return;
        }
        this.f1590k = true;
        n();
        int i9 = this.f1595p;
        O8.a.f(f1579s).a("AudioManager onChannelJoined", new java.lang.Object[0]);
        android.content.IntentFilter intentFilter = new android.content.IntentFilter();
        java.util.Iterator it = this.f1586g.iterator();
        while (it.hasNext()) {
            ((I2.g) it.next()).i(intentFilter);
        }
        android.content.BroadcastReceiver w9 = w(i9);
        this.f1589j = w9;
        this.f1580a.registerReceiver(w9, intentFilter);
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            android.media.AudioDeviceCallback v9 = v(i9);
            this.f1588i = v9;
            this.f1581b.registerAudioDeviceCallback(v9, this.f1582c);
        }
        if (this.f1591l) {
            t0();
        }
    }

    public java.lang.String[] B() {
        java.lang.String[] F9 = F();
        I2.g G9 = G();
        return g0(F9[0], F9[1], V(), L(G9), H(G9));
    }

    public java.lang.String C() {
        java.lang.String str;
        java.lang.String str2;
        java.lang.String[] B9 = B();
        java.lang.String str3 = "unknown";
        if (B9 == null || B9.length <= 0 || (str = B9[0]) == null) {
            str = "unknown";
        }
        if (B9 != null && B9.length > 1 && (str2 = B9[1]) != null) {
            str3 = str2;
        }
        return str + "_" + str3;
    }

    public boolean J() {
        android.media.AudioDeviceInfo[] devices;
        int type;
        android.media.AudioManager audioManager = this.f1581b;
        if (audioManager == null) {
            return false;
        }
        if (android.os.Build.VERSION.SDK_INT < 23) {
            try {
                return audioManager.isBluetoothA2dpOn();
            } catch (java.lang.Exception e9) {
                O8.a.f(f1579s).i(e9, "Failed to query legacy Bluetooth output state", new java.lang.Object[0]);
                return false;
            }
        }
        try {
            devices = audioManager.getDevices(2);
            for (android.media.AudioDeviceInfo audioDeviceInfo : devices) {
                if (audioDeviceInfo != null) {
                    type = audioDeviceInfo.getType();
                    if (type == 8) {
                        return true;
                    }
                }
            }
        } catch (java.lang.Exception e10) {
            O8.a.f(f1579s).i(e10, "Failed to query Bluetooth output devices", new java.lang.Object[0]);
        }
        return false;
    }

    public boolean P() {
        if (G() != null) {
            return true;
        }
        for (I2.g gVar : this.f1586g) {
            if (gVar.b() || gVar.g() || gVar.h()) {
                return true;
            }
        }
        return false;
    }

    public boolean U() {
        return this.f1591l;
    }

    public void b0(com.garena.android.vodka.model.VodkaNetConfigs vodkaNetConfigs) {
        this.f1591l = false;
        this.f1592m = true;
        O8.a.f(f1579s).h("[Route] onChannelJoined: mic=%s, speakerOn=%s", java.lang.Boolean.valueOf(this.f1591l), java.lang.Boolean.valueOf(this.f1592m));
        o();
        z0();
    }

    public void c0() {
        android.media.AudioDeviceCallback audioDeviceCallback;
        s();
        this.f1591l = false;
        o();
        if (this.f1590k) {
            this.f1590k = false;
            n();
            O8.a.f(f1579s).a("AudioManager onChannelLeft", new java.lang.Object[0]);
            l0();
            this.f1582c.removeCallbacksAndMessages(null);
            java.util.Iterator it = this.f1586g.iterator();
            while (it.hasNext()) {
                ((I2.g) it.next()).f();
            }
            if (android.os.Build.VERSION.SDK_INT >= 23 && (audioDeviceCallback = this.f1588i) != null) {
                this.f1581b.unregisterAudioDeviceCallback(audioDeviceCallback);
                this.f1588i = null;
            }
            android.content.BroadcastReceiver broadcastReceiver = this.f1589j;
            if (broadcastReceiver != null) {
                this.f1580a.unregisterReceiver(broadcastReceiver);
                this.f1589j = null;
            }
            this.f1596q = null;
            this.f1597r = false;
        }
    }

    public void p(boolean z9) {
        if (this.f1591l == z9 && T(z9)) {
            O8.a.f(f1579s).h("[AudioMode] applyMicrophoneAudioRouteState unchanged: %s", java.lang.Boolean.valueOf(z9));
            return;
        }
        O8.a.f(f1579s).h("[AudioMode] applyMicrophoneAudioRouteState: %s -> %s", java.lang.Boolean.valueOf(this.f1591l), java.lang.Boolean.valueOf(z9));
        this.f1591l = z9;
        if (z9) {
            o();
            if (this.f1590k) {
                t0();
                return;
            }
            return;
        }
        if (this.f1590k) {
            d0("microphoneDisabled");
        }
        u("microphoneDisabled");
        o();
    }

    public void q(final boolean z9, final java.lang.String str, final java.lang.Runnable runnable, final java.lang.Runnable runnable2) {
        final int incrementAndGet = this.f1585f.incrementAndGet();
        this.f1584e.post(new java.lang.Runnable() { // from class: I2.c
            @Override // java.lang.Runnable
            public final void run() {
                I2.d.a(I2.d.this, incrementAndGet, z9, str, runnable, runnable2);
            }
        });
    }

    public void q0(I2.d.InterfaceC0033d interfaceC0033d) {
        this.f1594o = interfaceC0033d;
    }

    public void r0(boolean z9) {
        this.f1591l = z9;
    }

    public void s() {
        this.f1585f.incrementAndGet();
        this.f1584e.removeCallbacksAndMessages(null);
    }

    d(android.content.Context context, java.util.List list) {
        this.f1582c = new android.os.Handler(android.os.Looper.getMainLooper());
        this.f1585f = new java.util.concurrent.atomic.AtomicInteger(0);
        this.f1590k = false;
        this.f1591l = false;
        this.f1592m = true;
        this.f1593n = 0;
        this.f1595p = 0;
        this.f1597r = false;
        this.f1580a = context.getApplicationContext();
        this.f1581b = (android.media.AudioManager) context.getSystemService(org.webrtc.MediaStreamTrack.AUDIO_TRACK_KIND);
        android.os.HandlerThread handlerThread = new android.os.HandlerThread("VodkaAudioRoute");
        this.f1583d = handlerThread;
        handlerThread.setDaemon(true);
        handlerThread.start();
        this.f1584e = new android.os.Handler(handlerThread.getLooper());
        this.f1587h = y();
        if (list == null) {
            this.f1586g = x();
        } else {
            this.f1586g = j$.util.DesugarCollections.unmodifiableList(new java.util.ArrayList(list));
        }
    }
}
