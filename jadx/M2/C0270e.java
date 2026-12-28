package M2;

import com.garena.android.vodka.engine.WebRTCEngine;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.webrtc.DataChannel;
import prototcp.Signalingservice;

/* renamed from: M2.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0270e {

    /* renamed from: i, reason: collision with root package name */
    private static final String f1359i = "M2.e";

    /* renamed from: a, reason: collision with root package name */
    private DataChannel f1360a;

    /* renamed from: b, reason: collision with root package name */
    private final WebRTCEngine f1361b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC0272g f1362c;

    /* renamed from: d, reason: collision with root package name */
    private final long f1363d;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicLong f1364e = new AtomicLong(1);

    /* renamed from: f, reason: collision with root package name */
    private final AtomicLong f1365f = new AtomicLong(0);

    /* renamed from: g, reason: collision with root package name */
    private final AtomicLong f1366g = new AtomicLong(0);

    /* renamed from: h, reason: collision with root package name */
    private ScheduledFuture f1367h;

    /* renamed from: M2.e$a */
    class a implements DataChannel.Observer {
        a() {
        }

        public void onBufferedAmountChange(long j5) {
            O8.a.f(C0270e.f1359i).a("onDataChannel onBufferedAmountChange %s", new Object[]{C0270e.m(C0270e.this.f1360a)});
        }

        public void onMessage(DataChannel.Buffer buffer) {
            C0270e.this.j(buffer);
        }

        public void onStateChange() {
            O8.a.f(C0270e.f1359i).a("onDataChannel onStateChange %s", new Object[]{C0270e.m(C0270e.this.f1360a)});
        }
    }

    /* renamed from: M2.e$b */
    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f1369a;

        /* renamed from: b, reason: collision with root package name */
        private final long f1370b;

        /* renamed from: c, reason: collision with root package name */
        private final long f1371c;

        private b(String str, long j5, long j6) {
            this.f1369a = str;
            this.f1370b = j5;
            this.f1371c = j6;
        }
    }

    public C0270e(DataChannel dataChannel, WebRTCEngine webRTCEngine, InterfaceC0272g interfaceC0272g, long j5) {
        this.f1360a = dataChannel;
        this.f1361b = webRTCEngine;
        this.f1362c = interfaceC0272g;
        this.f1363d = j5;
    }

    private b f(P2.a aVar, String str) {
        int d5 = aVar.d();
        if (d5 >= 0 && d5 <= aVar.i() - 16) {
            return new b(aVar.h(d5), aVar.e(), aVar.e());
        }
        O8.a.f(f1359i).o("onDataChannel invalid %s sender length %d", new Object[]{str, Integer.valueOf(d5)});
        return null;
    }

    private b g(byte[] bArr, String str) {
        return f(new P2.a(ByteBuffer.wrap(bArr)), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(DataChannel.Buffer buffer) {
        ByteBuffer byteBuffer;
        b f5;
        DataChannel dataChannel = this.f1360a;
        if (dataChannel == null || buffer == null || (byteBuffer = buffer.data) == null) {
            return;
        }
        try {
            P2.a aVar = new P2.a(byteBuffer);
            byte b5 = aVar.b();
            if (b5 != ((byte) Signalingservice.ESignaling.DataChannelProto.DataChannelProto_BOUNCE_BACK_PING.getNumber())) {
                if (b5 == ((byte) Signalingservice.ESignaling.DataChannelProto.DataChannelProto_BOUNCE_BACK_PONG.getNumber()) && (f5 = f(aVar, "pong")) != null) {
                    if (f5.f1370b != this.f1364e.get()) {
                        O8.a.f(f1359i).o("onDataChannel onMessage not equal", new Object[0]);
                        return;
                    }
                    long currentTimeMillis = (System.currentTimeMillis() - f5.f1371c) / 2;
                    this.f1365f.set(currentTimeMillis);
                    O8.a.f(f1359i).a("onDataChannel onMessage Delay %s", new Object[]{Long.valueOf(currentTimeMillis)});
                    l((float) ((currentTimeMillis * 1.0d) / 1000.0d), (float) ((this.f1366g.get() * 1.0d) / 1000.0d));
                    return;
                }
                return;
            }
            byte[] f6 = aVar.f();
            b g5 = g(f6, "ping");
            if (g5 == null) {
                return;
            }
            InterfaceC0272g interfaceC0272g = this.f1362c;
            if (!Objects.equals(g5.f1369a, interfaceC0272g != null ? interfaceC0272g.getBindAccountId() : "")) {
                P2.b bVar = new P2.b(10);
                bVar.f(Signalingservice.ESignaling.DataChannelProto.DataChannelProto_BOUNCE_BACK_PONG.getNumber());
                bVar.g(f6);
                dataChannel.send(new DataChannel.Buffer(ByteBuffer.wrap(bVar.d()), true));
                return;
            }
            if (g5.f1370b != this.f1364e.get()) {
                O8.a.f(f1359i).o("onDataChannel self ping seq not equal", new Object[0]);
                return;
            }
            long max = Math.max(0L, System.currentTimeMillis() - g5.f1371c);
            this.f1366g.set(max);
            O8.a.f(f1359i).a("onDataChannel self Ping %s", new Object[]{Long.valueOf(max)});
            l((float) ((this.f1365f.get() * 1.0d) / 1000.0d), (float) ((max * 1.0d) / 1000.0d));
        } catch (RuntimeException e5) {
            O8.a.f(f1359i).p(e5, "DataChannel message ignored", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        DataChannel dataChannel = this.f1360a;
        if (dataChannel == null) {
            return;
        }
        InterfaceC0272g interfaceC0272g = this.f1362c;
        String bindAccountId = interfaceC0272g != null ? interfaceC0272g.getBindAccountId() : "";
        if (Objects.equals(bindAccountId, "")) {
            return;
        }
        long addAndGet = this.f1364e.addAndGet(1L);
        P2.b bVar = new P2.b(10);
        bVar.f(Signalingservice.ESignaling.DataChannelProto.DataChannelProto_BOUNCE_BACK_PING.getNumber());
        byte[] bytes = bindAccountId.getBytes(StandardCharsets.UTF_8);
        bVar.h(bytes.length);
        bVar.g(bytes);
        bVar.i(addAndGet);
        bVar.i(System.currentTimeMillis());
        try {
            dataChannel.send(new DataChannel.Buffer(ByteBuffer.wrap(bVar.d()), true));
        } catch (RuntimeException e5) {
            O8.a.f(f1359i).p(e5, "DataChannel ping send failed", new Object[0]);
        }
    }

    private void l(float f5, float f6) {
        WebRTCEngine webRTCEngine;
        InterfaceC0272g interfaceC0272g = this.f1362c;
        if (interfaceC0272g == null || (webRTCEngine = this.f1361b) == null) {
            return;
        }
        interfaceC0272g.reportMetrics(f5, webRTCEngine.P0(), this.f1361b.K0(), f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m(DataChannel dataChannel) {
        if (dataChannel == null) {
            return "";
        }
        try {
            return dataChannel.state().toString();
        } catch (RuntimeException unused) {
            return "unknown";
        }
    }

    public double h() {
        return (this.f1365f.get() * 1.0d) / 1000.0d;
    }

    public double i() {
        return (this.f1366g.get() * 1.0d) / 1000.0d;
    }

    public void n() {
        DataChannel dataChannel = this.f1360a;
        if (dataChannel == null) {
            O8.a.f(f1359i).o("DataChannel start skipped because channel is null", new Object[0]);
        } else {
            dataChannel.registerObserver(new a());
            this.f1367h = P2.o.i(new Runnable() { // from class: M2.d
                @Override // java.lang.Runnable
                public final void run() {
                    C0270e.this.k();
                }
            }, 3000L, this.f1363d, TimeUnit.MILLISECONDS);
        }
    }

    public void o() {
        ScheduledFuture scheduledFuture = this.f1367h;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f1367h = null;
        }
        DataChannel dataChannel = this.f1360a;
        if (dataChannel != null) {
            try {
                dataChannel.unregisterObserver();
            } catch (RuntimeException e5) {
                O8.a.f(f1359i).p(e5, "DataChannel unregisterObserver failed", new Object[0]);
            }
            try {
                this.f1360a.close();
            } catch (RuntimeException e6) {
                O8.a.f(f1359i).p(e6, "DataChannel close failed", new Object[0]);
            }
            try {
                this.f1360a.dispose();
            } catch (RuntimeException e7) {
                O8.a.f(f1359i).p(e7, "DataChannel dispose failed", new Object[0]);
            }
            this.f1360a = null;
        }
    }
}
