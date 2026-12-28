package Q7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final Q7.j f3633a = new Q7.j(-1, null, null, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final int f3634b;

    /* renamed from: c, reason: collision with root package name */
    private static final int f3635c;

    /* renamed from: d, reason: collision with root package name */
    public static final T7.G f3636d;

    /* renamed from: e, reason: collision with root package name */
    private static final T7.G f3637e;

    /* renamed from: f, reason: collision with root package name */
    private static final T7.G f3638f;

    /* renamed from: g, reason: collision with root package name */
    private static final T7.G f3639g;

    /* renamed from: h, reason: collision with root package name */
    private static final T7.G f3640h;

    /* renamed from: i, reason: collision with root package name */
    private static final T7.G f3641i;

    /* renamed from: j, reason: collision with root package name */
    private static final T7.G f3642j;

    /* renamed from: k, reason: collision with root package name */
    private static final T7.G f3643k;

    /* renamed from: l, reason: collision with root package name */
    private static final T7.G f3644l;

    /* renamed from: m, reason: collision with root package name */
    private static final T7.G f3645m;

    /* renamed from: n, reason: collision with root package name */
    private static final T7.G f3646n;

    /* renamed from: o, reason: collision with root package name */
    private static final T7.G f3647o;

    /* renamed from: p, reason: collision with root package name */
    private static final T7.G f3648p;

    /* renamed from: q, reason: collision with root package name */
    private static final T7.G f3649q;

    /* renamed from: r, reason: collision with root package name */
    private static final T7.G f3650r;

    /* renamed from: s, reason: collision with root package name */
    private static final T7.G f3651s;

    /* synthetic */ class a extends G7.k implements kotlin.jvm.functions.Function2 {

        /* renamed from: a, reason: collision with root package name */
        public static final Q7.c.a f3652a = new Q7.c.a();

        a() {
            super(2, Q7.c.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        public final Q7.j c(long j9, Q7.j jVar) {
            return Q7.c.x(j9, jVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
            return c(((java.lang.Number) obj).longValue(), (Q7.j) obj2);
        }
    }

    static {
        int e9;
        int e10;
        e9 = T7.J.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);
        f3634b = e9;
        e10 = T7.J.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER, 0, 0, 12, null);
        f3635c = e10;
        f3636d = new T7.G("BUFFERED");
        f3637e = new T7.G("SHOULD_BUFFER");
        f3638f = new T7.G("S_RESUMING_BY_RCV");
        f3639g = new T7.G("RESUMING_BY_EB");
        f3640h = new T7.G("POISONED");
        f3641i = new T7.G("DONE_RCV");
        f3642j = new T7.G("INTERRUPTED_SEND");
        f3643k = new T7.G("INTERRUPTED_RCV");
        f3644l = new T7.G("CHANNEL_CLOSED");
        f3645m = new T7.G("SUSPEND");
        f3646n = new T7.G("SUSPEND_NO_WAITER");
        f3647o = new T7.G("FAILED");
        f3648p = new T7.G("NO_RECEIVE_RESULT");
        f3649q = new T7.G("CLOSE_HANDLER_CLOSED");
        f3650r = new T7.G("CLOSE_HANDLER_INVOKED");
        f3651s = new T7.G("NO_CLOSE_CAUSE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long A(int i9) {
        if (i9 == 0) {
            return 0L;
        }
        if (i9 != Integer.MAX_VALUE) {
            return i9;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(O7.InterfaceC0538l interfaceC0538l, java.lang.Object obj, kotlin.jvm.functions.Function1 function1) {
        java.lang.Object q9 = interfaceC0538l.q(obj, null, function1);
        if (q9 == null) {
            return false;
        }
        interfaceC0538l.I(q9);
        return true;
    }

    static /* synthetic */ boolean C(O7.InterfaceC0538l interfaceC0538l, java.lang.Object obj, kotlin.jvm.functions.Function1 function1, int i9, java.lang.Object obj2) {
        if ((i9 & 2) != 0) {
            function1 = null;
        }
        return B(interfaceC0538l, obj, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(long j9, boolean z9) {
        return (z9 ? 4611686018427387904L : 0L) + j9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(long j9, int i9) {
        return (i9 << 60) + j9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q7.j x(long j9, Q7.j jVar) {
        return new Q7.j(j9, jVar, jVar.y(), 0);
    }

    public static final L7.d y() {
        return Q7.c.a.f3652a;
    }

    public static final T7.G z() {
        return f3644l;
    }
}
