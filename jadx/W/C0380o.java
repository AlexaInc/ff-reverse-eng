package W;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.FF.voiceengine.FFVoiceConst;

/* renamed from: W.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0380o {

    /* renamed from: a, reason: collision with root package name */
    private final Context f3148a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0382p f3149b;

    /* renamed from: c, reason: collision with root package name */
    private final b f3150c;

    /* renamed from: d, reason: collision with root package name */
    private final a f3151d;

    /* renamed from: e, reason: collision with root package name */
    private VelocityTracker f3152e;

    /* renamed from: f, reason: collision with root package name */
    private float f3153f;

    /* renamed from: g, reason: collision with root package name */
    private int f3154g;

    /* renamed from: h, reason: collision with root package name */
    private int f3155h;

    /* renamed from: i, reason: collision with root package name */
    private int f3156i;

    /* renamed from: j, reason: collision with root package name */
    private final int[] f3157j;

    /* renamed from: W.o$a */
    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i5);
    }

    /* renamed from: W.o$b */
    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i5);
    }

    public C0380o(Context context, InterfaceC0382p interfaceC0382p) {
        this(context, interfaceC0382p, new b() { // from class: W.m
            @Override // W.C0380o.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i5) {
                C0380o.c(context2, iArr, motionEvent, i5);
            }
        }, new a() { // from class: W.n
            @Override // W.C0380o.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i5) {
                float f5;
                f5 = C0380o.f(velocityTracker, motionEvent, i5);
                return f5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i5) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = AbstractC0353a0.i(context, viewConfiguration, motionEvent.getDeviceId(), i5, motionEvent.getSource());
        iArr[1] = AbstractC0353a0.h(context, viewConfiguration, motionEvent.getDeviceId(), i5, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i5) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f3155h == source && this.f3156i == deviceId && this.f3154g == i5) {
            return false;
        }
        this.f3150c.a(this.f3148a, this.f3157j, motionEvent, i5);
        this.f3155h = source;
        this.f3156i = deviceId;
        this.f3154g = i5;
        return true;
    }

    private float e(MotionEvent motionEvent, int i5) {
        if (this.f3152e == null) {
            this.f3152e = VelocityTracker.obtain();
        }
        return this.f3151d.a(this.f3152e, motionEvent, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i5) {
        U.a(velocityTracker, motionEvent);
        U.b(velocityTracker, FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        return U.d(velocityTracker, i5);
    }

    public void g(MotionEvent motionEvent, int i5) {
        boolean d5 = d(motionEvent, i5);
        if (this.f3157j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f3152e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3152e = null;
                return;
            }
            return;
        }
        float e5 = e(motionEvent, i5) * this.f3149b.b();
        float signum = Math.signum(e5);
        if (d5 || (signum != Math.signum(this.f3153f) && signum != 0.0f)) {
            this.f3149b.c();
        }
        float abs = Math.abs(e5);
        int[] iArr = this.f3157j;
        if (abs < iArr[0]) {
            return;
        }
        float max = Math.max(-r6, Math.min(e5, iArr[1]));
        this.f3153f = this.f3149b.a(max) ? max : 0.0f;
    }

    C0380o(Context context, InterfaceC0382p interfaceC0382p, b bVar, a aVar) {
        this.f3154g = -1;
        this.f3155h = -1;
        this.f3156i = -1;
        this.f3157j = new int[]{Integer.MAX_VALUE, 0};
        this.f3148a = context;
        this.f3149b = interfaceC0382p;
        this.f3150c = bVar;
        this.f3151d = aVar;
    }
}
