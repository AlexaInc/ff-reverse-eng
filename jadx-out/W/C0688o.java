package W;

/* renamed from: W.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0688o {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f5292a;

    /* renamed from: b, reason: collision with root package name */
    private final W.InterfaceC0690p f5293b;

    /* renamed from: c, reason: collision with root package name */
    private final W.C0688o.b f5294c;

    /* renamed from: d, reason: collision with root package name */
    private final W.C0688o.a f5295d;

    /* renamed from: e, reason: collision with root package name */
    private android.view.VelocityTracker f5296e;

    /* renamed from: f, reason: collision with root package name */
    private float f5297f;

    /* renamed from: g, reason: collision with root package name */
    private int f5298g;

    /* renamed from: h, reason: collision with root package name */
    private int f5299h;

    /* renamed from: i, reason: collision with root package name */
    private int f5300i;

    /* renamed from: j, reason: collision with root package name */
    private final int[] f5301j;

    /* renamed from: W.o$a */
    interface a {
        float a(android.view.VelocityTracker velocityTracker, android.view.MotionEvent motionEvent, int i9);
    }

    /* renamed from: W.o$b */
    interface b {
        void a(android.content.Context context, int[] iArr, android.view.MotionEvent motionEvent, int i9);
    }

    public C0688o(android.content.Context context, W.InterfaceC0690p interfaceC0690p) {
        this(context, interfaceC0690p, new W.C0688o.b() { // from class: W.m
            @Override // W.C0688o.b
            public final void a(android.content.Context context2, int[] iArr, android.view.MotionEvent motionEvent, int i9) {
                W.C0688o.c(context2, iArr, motionEvent, i9);
            }
        }, new W.C0688o.a() { // from class: W.n
            @Override // W.C0688o.a
            public final float a(android.view.VelocityTracker velocityTracker, android.view.MotionEvent motionEvent, int i9) {
                float f9;
                f9 = W.C0688o.f(velocityTracker, motionEvent, i9);
                return f9;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(android.content.Context context, int[] iArr, android.view.MotionEvent motionEvent, int i9) {
        android.view.ViewConfiguration viewConfiguration = android.view.ViewConfiguration.get(context);
        iArr[0] = W.AbstractC0661a0.i(context, viewConfiguration, motionEvent.getDeviceId(), i9, motionEvent.getSource());
        iArr[1] = W.AbstractC0661a0.h(context, viewConfiguration, motionEvent.getDeviceId(), i9, motionEvent.getSource());
    }

    private boolean d(android.view.MotionEvent motionEvent, int i9) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f5299h == source && this.f5300i == deviceId && this.f5298g == i9) {
            return false;
        }
        this.f5294c.a(this.f5292a, this.f5301j, motionEvent, i9);
        this.f5299h = source;
        this.f5300i = deviceId;
        this.f5298g = i9;
        return true;
    }

    private float e(android.view.MotionEvent motionEvent, int i9) {
        if (this.f5296e == null) {
            this.f5296e = android.view.VelocityTracker.obtain();
        }
        return this.f5295d.a(this.f5296e, motionEvent, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(android.view.VelocityTracker velocityTracker, android.view.MotionEvent motionEvent, int i9) {
        W.U.a(velocityTracker, motionEvent);
        W.U.b(velocityTracker, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        return W.U.d(velocityTracker, i9);
    }

    public void g(android.view.MotionEvent motionEvent, int i9) {
        boolean d9 = d(motionEvent, i9);
        if (this.f5301j[0] == Integer.MAX_VALUE) {
            android.view.VelocityTracker velocityTracker = this.f5296e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f5296e = null;
                return;
            }
            return;
        }
        float e9 = e(motionEvent, i9) * this.f5293b.b();
        float signum = java.lang.Math.signum(e9);
        if (d9 || (signum != java.lang.Math.signum(this.f5297f) && signum != 0.0f)) {
            this.f5293b.c();
        }
        float abs = java.lang.Math.abs(e9);
        int[] iArr = this.f5301j;
        if (abs < iArr[0]) {
            return;
        }
        float max = java.lang.Math.max(-r6, java.lang.Math.min(e9, iArr[1]));
        this.f5297f = this.f5293b.a(max) ? max : 0.0f;
    }

    C0688o(android.content.Context context, W.InterfaceC0690p interfaceC0690p, W.C0688o.b bVar, W.C0688o.a aVar) {
        this.f5298g = -1;
        this.f5299h = -1;
        this.f5300i = -1;
        this.f5301j = new int[]{com.google.protobuf.Reader.READ_DONE, 0};
        this.f5292a = context;
        this.f5293b = interfaceC0690p;
        this.f5294c = bVar;
        this.f5295d = aVar;
    }
}
