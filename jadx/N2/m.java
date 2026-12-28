package N2;

import P2.o;
import android.os.SystemClock;
import com.FF.voiceengine.FFVoiceConst;
import com.garena.android.vodka.model.ErrorCode;
import com.garena.android.vodka.model.VodkaLogLevel;
import com.garena.android.vodka.model.VodkaNetConfigs;
import com.garena.android.vodka.model.unity.BaseResult;
import com.garena.android.vodka.model.unity.ChannelType;
import com.garena.android.vodka.model.unity.ReconnectResult;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import j$.util.concurrent.ThreadLocalRandom;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.webrtc.IceCandidate;
import org.webrtc.SessionDescription;
import protocommon.Common;
import prototcp.Account;
import prototcp.Signalingservice;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class m {

    /* renamed from: A, reason: collision with root package name */
    private final b f1634A;

    /* renamed from: B, reason: collision with root package name */
    private volatile long f1635B;

    /* renamed from: C, reason: collision with root package name */
    private volatile int f1636C;

    /* renamed from: E, reason: collision with root package name */
    private final byte[] f1638E;

    /* renamed from: I, reason: collision with root package name */
    private long f1642I;

    /* renamed from: L, reason: collision with root package name */
    private boolean f1645L;

    /* renamed from: M, reason: collision with root package name */
    private Thread f1646M;

    /* renamed from: b, reason: collision with root package name */
    private final String f1648b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1649c;

    /* renamed from: d, reason: collision with root package name */
    private final String f1650d;

    /* renamed from: e, reason: collision with root package name */
    private final VodkaNetConfigs f1651e;

    /* renamed from: l, reason: collision with root package name */
    private int f1658l;

    /* renamed from: o, reason: collision with root package name */
    private Socket f1661o;

    /* renamed from: p, reason: collision with root package name */
    private DataInputStream f1662p;

    /* renamed from: q, reason: collision with root package name */
    private DataOutputStream f1663q;

    /* renamed from: t, reason: collision with root package name */
    private ScheduledExecutorService f1666t;

    /* renamed from: u, reason: collision with root package name */
    private ScheduledFuture f1667u;

    /* renamed from: v, reason: collision with root package name */
    private ScheduledFuture f1668v;

    /* renamed from: x, reason: collision with root package name */
    private ScheduledFuture f1670x;

    /* renamed from: y, reason: collision with root package name */
    private final a f1671y;

    /* renamed from: z, reason: collision with root package name */
    private final String f1672z;

    /* renamed from: a, reason: collision with root package name */
    private final String f1647a = "SignalingClient";

    /* renamed from: f, reason: collision with root package name */
    private int f1652f = -1;

    /* renamed from: g, reason: collision with root package name */
    private int f1653g = FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;

    /* renamed from: h, reason: collision with root package name */
    private int f1654h = FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER;

    /* renamed from: i, reason: collision with root package name */
    private int f1655i = 5000;

    /* renamed from: j, reason: collision with root package name */
    private int f1656j = 3000;

    /* renamed from: k, reason: collision with root package name */
    private long f1657k = 0;

    /* renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f1659m = new AtomicBoolean(false);

    /* renamed from: n, reason: collision with root package name */
    private final AtomicBoolean f1660n = new AtomicBoolean(false);

    /* renamed from: r, reason: collision with root package name */
    private final AtomicReference f1664r = new AtomicReference();

    /* renamed from: s, reason: collision with root package name */
    private final Object f1665s = new Object();

    /* renamed from: w, reason: collision with root package name */
    private final Object f1669w = new Object();

    /* renamed from: D, reason: collision with root package name */
    private volatile n f1637D = n.DISCONNECTED;

    /* renamed from: F, reason: collision with root package name */
    private volatile boolean f1639F = false;

    /* renamed from: G, reason: collision with root package name */
    private final List f1640G = new ArrayList();

    /* renamed from: H, reason: collision with root package name */
    private final Object f1641H = new Object();

    /* renamed from: J, reason: collision with root package name */
    private boolean f1643J = false;

    /* renamed from: K, reason: collision with root package name */
    private boolean f1644K = false;

    public interface a {
        void a(ReconnectResult reconnectResult);

        void b();

        void c(String str, String str2);

        void d(BaseResult baseResult, Signalingservice.JoinChannelResp joinChannelResp);

        void e();

        void f(int i5, String str);

        void g(Signalingservice.UpdateSDPReq updateSDPReq);

        void h(ErrorCode errorCode, String str);

        void i(String str, int i5);

        void j(IceCandidate iceCandidate);

        void k(ErrorCode errorCode, String str, boolean z5);

        void l(m mVar);

        void m(m mVar, int i5, String str);

        void n(ErrorCode errorCode, String str);

        void o(String str);

        void p(String str);

        void q(String str, boolean z5);

        void r(Signalingservice.UpdateSDPResp updateSDPResp);

        void s(List list);

        void t();

        void u(List list);

        void v(String str);
    }

    public m(String str, int i5, String str2, VodkaNetConfigs vodkaNetConfigs, a aVar, String str3, b bVar) {
        byte[] bArr;
        this.f1650d = str2;
        this.f1648b = str;
        this.f1649c = i5;
        this.f1651e = vodkaNetConfigs;
        this.f1672z = str3;
        this.f1634A = bVar;
        try {
        } catch (Exception e5) {
            O8.a.f("SignalingClient").p(e5, "Failed to pre-encrypt token; will encrypt at tcpInit", new Object[0]);
        }
        try {
            if (!E(str2)) {
                bArr = P2.c.b(str2.getBytes("UTF-8"));
                this.f1638E = bArr;
                A(this.f1651e);
                this.f1671y = aVar;
                this.f1646M = new Thread(new Runnable() { // from class: N2.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.this.n();
                    }
                });
                Runtime.getRuntime().addShutdownHook(this.f1646M);
                return;
            }
            this.f1646M = new Thread(new Runnable() { // from class: N2.g
                @Override // java.lang.Runnable
                public final void run() {
                    m.this.n();
                }
            });
            Runtime.getRuntime().addShutdownHook(this.f1646M);
            return;
        } catch (RuntimeException e6) {
            O8.a.f("SignalingClient").p(e6, "Failed to add shutdown hook", new Object[0]);
            this.f1646M = null;
            return;
        }
        bArr = null;
        this.f1638E = bArr;
        A(this.f1651e);
        this.f1671y = aVar;
    }

    private void A(VodkaNetConfigs vodkaNetConfigs) {
        this.f1653g = vodkaNetConfigs.getTcpRetryDelayMs();
        this.f1654h = vodkaNetConfigs.getTcpMaxRetryDelayMs();
        this.f1655i = vodkaNetConfigs.getTcpTimeout();
        this.f1656j = vodkaNetConfigs.getTcpHeartbeatInternal();
        int tcpRetries = vodkaNetConfigs.getTcpRetries();
        this.f1652f = -1;
        O8.a.f("SignalingClient").a("SignalingClient: configuredRetries=%d, retryLimit=unlimited, retryDelayMs=%d, maxRetryDelayMs=%d, connectTimeoutMs=%d, heartbeatIntervalMs=%d", new Object[]{Integer.valueOf(tcpRetries), Integer.valueOf(this.f1653g), Integer.valueOf(this.f1654h), Integer.valueOf(this.f1655i), Integer.valueOf(this.f1656j)});
    }

    private synchronized void A0(n nVar) {
        this.f1637D = n.g(this.f1637D, nVar);
    }

    private boolean B() {
        boolean z5;
        synchronized (this.f1669w) {
            try {
                ScheduledFuture scheduledFuture = this.f1670x;
                z5 = (scheduledFuture == null || scheduledFuture.isDone()) ? false : true;
            } finally {
            }
        }
        return z5;
    }

    private boolean C(Socket socket, DataInputStream dataInputStream) {
        return socket == this.f1661o && dataInputStream == this.f1662p;
    }

    private boolean D() {
        VodkaNetConfigs vodkaNetConfigs = this.f1651e;
        return vodkaNetConfigs != null && vodkaNetConfigs.getLogLevel() <= VodkaLogLevel.Debug.getValue();
    }

    private static boolean E(String str) {
        return str == null || str.isEmpty();
    }

    private boolean G() {
        Socket socket = this.f1661o;
        return (socket == null || !socket.isConnected() || this.f1661o.isClosed()) ? false : true;
    }

    private static boolean H(IceCandidate iceCandidate) {
        return (iceCandidate == null || E(iceCandidate.sdpMid) || iceCandidate.sdpMLineIndex < 0 || E(iceCandidate.sdp)) ? false : true;
    }

    private int I(int i5) {
        int max = Math.max(1, Math.round(i5 * 0.2f));
        int max2 = Math.max(0, i5 - max);
        int min = Math.min(this.f1654h, i5 + max);
        return max2 >= min ? max2 : ThreadLocalRandom.current().nextInt(max2, min + 1);
    }

    private boolean J(Signalingservice.JoinChannelResp joinChannelResp) {
        String sdp;
        return joinChannelResp != null && joinChannelResp.hasAnswer() && (sdp = joinChannelResp.getAnswer().getSdp()) != null && sdp.contains("a=candidate:");
    }

    private void L() {
        int read;
        Socket socket = this.f1661o;
        DataInputStream dataInputStream = this.f1662p;
        if (socket == null || dataInputStream == null) {
            O8.a.f("SignalingClient").o("listenForTcpMessages skipped: socket or inputStream is null", new Object[0]);
            return;
        }
        O8.a.a("listenForTcpMessages, Socket connected: %s", new Object[]{Boolean.valueOf(socket.isConnected())});
        while (!this.f1660n.get() && C(socket, dataInputStream) && this.f1637D.e()) {
            try {
                n nVar = this.f1637D;
                if (nVar.c()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime() - this.f1642I;
                    if (elapsedRealtime > 10000 && !this.f1639F) {
                        O8.a.f("SignalingClient").a("Waiting for ICE Candidate timeout: %d ms", new Object[]{Long.valueOf(elapsedRealtime)});
                        O8.a.f("SignalingClient").h("%s event=join_flow_timeout ts_ms=%d state=%s joinRespReceived=%s answerHasCandidate=%s firstRemoteIceReceived=%s", new Object[]{"[JoinTiming]", Long.valueOf(SystemClock.elapsedRealtime()), nVar, Boolean.valueOf(this.f1643J), Boolean.valueOf(this.f1645L), Boolean.valueOf(this.f1639F)});
                        if (nVar.d()) {
                            x(ErrorCode.JOIN_CHANNEL_REMOTE_TRICKLE_NOT_RECEIVED, "Did not receive remote ICE Candidate in time.");
                        } else {
                            x(ErrorCode.JOIN_CHANNEL_REMOTE_SDP_NOT_RECEIVED, "Did not receive Join response in time.");
                        }
                        n();
                        return;
                    }
                }
                try {
                    read = dataInputStream.read();
                } catch (SocketTimeoutException unused) {
                }
                if (read == -1) {
                    O8.a.f("SignalingClient").o("End of stream reached, server closed connection.", new Object[0]);
                    if (s0(socket, dataInputStream)) {
                        y();
                        return;
                    }
                    return;
                }
                if (read == Common.EProtocol.Proto.HEARTBEAT.getNumber()) {
                    O8.a.f("SignalingClient").n("Received heartbeat response.", new Object[0]);
                    j();
                    if (!this.f1637D.f()) {
                        if (!this.f1660n.get() && C(socket, dataInputStream)) {
                            A0(n.READY);
                            O8.a.f("SignalingClient").h("%s event=tcp_ready ts_ms=%d", new Object[]{"[JoinTiming]", Long.valueOf(SystemClock.elapsedRealtime())});
                            O8.a.f("SignalingClient").a("TCP connection established, notifying callback.", new Object[0]);
                            this.f1671y.t();
                            c0();
                        }
                        O8.a.f("SignalingClient").a("Ignoring heartbeat from inactive TCP connection.", new Object[0]);
                        return;
                    }
                    continue;
                } else {
                    int readInt = dataInputStream.readInt();
                    O8.a.f("SignalingClient").a("Received message: protocol=%d, length=%d", new Object[]{Integer.valueOf(read), Integer.valueOf(readInt)});
                    if (readInt > 0 && readInt <= 10485760) {
                        byte[] bArr = new byte[readInt];
                        dataInputStream.readFully(bArr);
                        if (!this.f1660n.get() && C(socket, dataInputStream)) {
                            j();
                            Common.MessageNotify parseFrom = Common.MessageNotify.parseFrom(P2.c.a(bArr));
                            if (read == 11) {
                                w(parseFrom);
                            } else if (read == 40) {
                                z(parseFrom);
                            } else {
                                O8.a.b("Received unexpected protocol byte: %d", new Object[]{Integer.valueOf(read)});
                                O8.a.b("Received unexpected bytes: %s", new Object[]{Arrays.toString(bArr)});
                            }
                        }
                        O8.a.f("SignalingClient").a("Ignoring TCP message from inactive connection.", new Object[0]);
                        return;
                    }
                    O8.a.f("SignalingClient").b("Invalid message length: %d, skipping.", new Object[]{Integer.valueOf(readInt)});
                }
            } catch (EOFException e5) {
                if (!s0(socket, dataInputStream)) {
                    O8.a.f("SignalingClient").a("listenTcp- Stream closed due to active disconnect (EOFException).", new Object[0]);
                    return;
                } else {
                    O8.a.b("listenTcp- Unexpected end of stream (readFully): %s", new Object[]{Z(e5)});
                    y();
                    return;
                }
            } catch (IOException e6) {
                if (!s0(socket, dataInputStream)) {
                    O8.a.f("SignalingClient").a("listenTcp- Stream closed due to active disconnect.", new Object[0]);
                    return;
                } else {
                    O8.a.b("listenTcp- Connection lost: %s", new Object[]{Z(e6)});
                    y();
                    return;
                }
            } catch (Exception e7) {
                if (!s0(socket, dataInputStream)) {
                    O8.a.f("SignalingClient").a("listenTcp- Exception after active disconnect: %s", new Object[]{Z(e7)});
                    return;
                }
                O8.a.b("listenTcp- Failed to process message: %s", new Object[]{Z(e7)});
                this.f1671y.k(ErrorCode.TCP_MESSAGE_RECEIVE_FAILED, "Failed to process message, " + e7.getMessage(), true);
                return;
            }
        }
        O8.a.a("listenTcp- Exiting listen loop, state=%s", new Object[]{this.f1637D});
    }

    private Signalingservice.JoinChannelResp N(Signalingservice.JoinChannelResp joinChannelResp) {
        if (joinChannelResp == null || !joinChannelResp.hasAnswer()) {
            return joinChannelResp;
        }
        return joinChannelResp.toBuilder().setAnswer(q(joinChannelResp.getAnswer())).build();
    }

    private Signalingservice.UpdateSDPReq O(Signalingservice.UpdateSDPReq updateSDPReq) {
        if (updateSDPReq == null || !updateSDPReq.hasOffer()) {
            return updateSDPReq;
        }
        return updateSDPReq.toBuilder().setOffer(q(updateSDPReq.getOffer())).build();
    }

    private Signalingservice.UpdateSDPResp P(Signalingservice.UpdateSDPResp updateSDPResp) {
        if (updateSDPResp == null || !updateSDPResp.hasAnswer()) {
            return updateSDPResp;
        }
        return updateSDPResp.toBuilder().setAnswer(q(updateSDPResp.getAnswer())).build();
    }

    private void Q(Common.MessageNotify messageNotify, int i5) {
        Signalingservice.JoinChannelResp parseFrom = Signalingservice.JoinChannelResp.parseFrom(messageNotify.getContent());
        if (i5 == 0) {
            parseFrom = N(parseFrom);
        }
        b bVar = this.f1634A;
        if (bVar != null && i5 != 0) {
            bVar.e(parseFrom.getChannelId(), i5, 0L);
        }
        BaseResult baseResult = new BaseResult();
        if (i5 == 0) {
            long r5 = r();
            this.f1643J = true;
            boolean J5 = J(parseFrom);
            this.f1645L = J5;
            this.f1639F = J5;
            O8.a.f("SignalingClient").h("%s event=join_response_received ts_ms=%d answerHasCandidate=%s sdpLength=%d", new Object[]{"[JoinTiming]", Long.valueOf(r5), Boolean.valueOf(this.f1645L), Integer.valueOf(parseFrom.hasAnswer() ? parseFrom.getAnswer().getSdp().length() : 0)});
            if (this.f1645L && !this.f1644K) {
                this.f1644K = true;
                O8.a.f("SignalingClient").h("%s event=first_remote_ice_candidate_in_answer ts_ms=%d", new Object[]{"[JoinTiming]", Long.valueOf(r5)});
            }
            A0(n.JOINED);
            u();
            O8.a.f("SignalingClient").a("Joined channel successfully: %s", new Object[]{parseFrom.getChannelId()});
        } else if (i5 == 2) {
            baseResult = new BaseResult(ErrorCode.JOIN_CHANNEL_FULL.getCode(), "Channel is full.");
        } else {
            baseResult = new BaseResult(ErrorCode.JOIN_CHANNEL_FAILED.getCode(), "Failed to join channel, server ret= " + i5);
        }
        this.f1671y.d(baseResult, parseFrom);
    }

    private void T(Common.MessageNotify messageNotify) {
        try {
            String reporter = Signalingservice.ReportedNty.parseFrom(messageNotify.getContent()).getReporter();
            O8.a.f("SignalingClient").a("Report ED Nty received: reporter=%s", new Object[]{reporter});
            this.f1671y.o(reporter);
        } catch (InvalidProtocolBufferException e5) {
            O8.a.f("SignalingClient").b("Failed to parse ReportEDNty: %s", new Object[]{Z(e5)});
        }
    }

    private void U(Common.MessageNotify messageNotify, int i5) {
        this.f1639F = true;
        if (i5 != 0) {
            O8.a.f("SignalingClient").b("Received TRICKLE error: %d", new Object[]{Integer.valueOf(i5)});
            x(ErrorCode.JOIN_CHANNEL_RECEIVED_TRICKLE_ERROR, "Received TRICKLE error: ret= " + i5);
            return;
        }
        if (!this.f1644K) {
            this.f1644K = true;
            O8.a.f("SignalingClient").h("%s event=first_remote_trickle_ice_candidate ts_ms=%d", new Object[]{"[JoinTiming]", Long.valueOf(SystemClock.elapsedRealtime())});
        }
        Signalingservice.TrickleReq parseFrom = Signalingservice.TrickleReq.parseFrom(messageNotify.getContent());
        IceCandidate iceCandidate = new IceCandidate(parseFrom.getIceCandidateInit().getSdpMid(), parseFrom.getIceCandidateInit().getSdpMLineIndex(), parseFrom.getIceCandidateInit().getCandidate());
        if (D()) {
            O8.a.f("SignalingClient").a("Received ICE candidate: %s, sdpMid: %s, sdpMLineIndex: %d", new Object[]{P2.f.q(iceCandidate.sdp), iceCandidate.sdpMid, Integer.valueOf(iceCandidate.sdpMLineIndex)});
        }
        this.f1671y.j(iceCandidate);
    }

    private void V(Common.MessageNotify messageNotify, int i5) {
        Signalingservice.UpdateSDPResp parseFrom = Signalingservice.UpdateSDPResp.parseFrom(messageNotify.getContent());
        if (i5 == 0) {
            Signalingservice.UpdateSDPResp P5 = P(parseFrom);
            O8.a.f("SignalingClient").a("SDP updated successfully.", new Object[0]);
            this.f1671y.r(P5);
            return;
        }
        String str = "UpdateSdp response server error, ret=" + i5 + ", escalating to full reconnect";
        O8.a.f("SignalingClient").o("%s", new Object[]{str});
        this.f1671y.f(i5, str);
    }

    private void W() {
        if (this.f1660n.get()) {
            this.f1659m.set(false);
            O8.a.f("SignalingClient").a("reconnectToServer ignored after terminal disconnect.", new Object[0]);
        } else {
            x0();
            n();
            o();
        }
    }

    private void X() {
        if (this.f1660n.get()) {
            this.f1659m.set(false);
            O8.a.f("SignalingClient").a("Reconnect scheduling skipped after terminal disconnect.", new Object[0]);
            return;
        }
        ScheduledExecutorService scheduledExecutorService = this.f1666t;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            O8.a.f("SignalingClient").o("Scheduler is not available or has been shut down. Cannot schedule reconnection.", new Object[0]);
            this.f1659m.set(false);
            return;
        }
        final int I5 = I(this.f1653g);
        final int i5 = this.f1653g;
        synchronized (this.f1669w) {
            ScheduledFuture scheduledFuture = this.f1670x;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                O8.a.f("SignalingClient").a("Reconnect attempt already queued (delay=%d ms), coalescing duplicate signal.", new Object[]{Integer.valueOf(I5)});
                return;
            }
            try {
                this.f1670x = this.f1666t.schedule(new Runnable() { // from class: N2.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.b(m.this, I5, i5);
                    }
                }, I5, TimeUnit.MILLISECONDS);
            } catch (RuntimeException e5) {
                O8.a.f("SignalingClient").b("Failed to schedule reconnect: %s", new Object[]{Z(e5)});
                this.f1659m.set(false);
                this.f1670x = null;
                this.f1671y.k(ErrorCode.TCP_RECONNECT_FAIL_AGAIN, "Failed to schedule reconnect: " + e5.getClass().getSimpleName(), true);
            }
        }
    }

    private void Y() {
        this.f1636C++;
    }

    private static String Z(Throwable th) {
        String message = th.getMessage();
        if (message == null) {
            return th.getClass().getSimpleName();
        }
        return th.getClass().getSimpleName() + ": " + P2.f.q(message);
    }

    public static /* synthetic */ void b(m mVar, int i5, int i6) {
        synchronized (mVar.f1669w) {
            mVar.f1670x = null;
        }
        if (mVar.f1660n.get()) {
            mVar.f1659m.set(false);
            O8.a.f("SignalingClient").a("Reconnect attempt skipped after terminal disconnect.", new Object[0]);
        } else {
            mVar.f1658l++;
            O8.a.f("SignalingClient").o("Attempting to reconnect, attempt %d, delay: %d ms, baseDelay: %d ms, retryLimit: unlimited", new Object[]{Integer.valueOf(mVar.f1658l), Integer.valueOf(i5), Integer.valueOf(i6)});
            mVar.W();
        }
    }

    public static /* synthetic */ void c(m mVar) {
        mVar.n();
        mVar.f1671y.l(mVar);
    }

    private void c0() {
        b bVar = this.f1634A;
        if (bVar != null) {
            bVar.f(this.f1672z, this.f1648b, this.f1649c, v(), this.f1636C, this.f1659m.get(), true);
        }
        this.f1635B = 0L;
        this.f1636C = 0;
    }

    public static /* synthetic */ void d(m mVar) {
        mVar.getClass();
        try {
            mVar.L();
        } catch (Throwable th) {
            try {
                O8.a.f("SignalingClient").d(th, "listenTcp- Unrecoverable failure on TCP listen thread", new Object[0]);
                if (!mVar.f1660n.get()) {
                    mVar.f1671y.k(ErrorCode.TCP_MESSAGE_RECEIVE_FAILED, "Unrecoverable failure on TCP listen thread, " + Z(th), true);
                }
            } finally {
                mVar.l();
            }
        }
    }

    public static /* synthetic */ void e(m mVar, Signalingservice.ESignaling.Proto proto, ByteString byteString) {
        if (mVar.f1660n.get()) {
            return;
        }
        try {
            mVar.l0(proto, byteString);
        } catch (Exception e5) {
            if (mVar.f1660n.get()) {
                return;
            }
            String message = e5.getMessage() != null ? e5.getMessage() : "Unknown error";
            O8.a.f("SignalingClient").b("Failed to send tcp message, proto = %s, error: %s", new Object[]{proto.name(), P2.f.q(message)});
            mVar.f1671y.k(ErrorCode.TCP_MESSAGE_SEND_FAILED, "Failed to send tcp message, proto = " + proto.name() + ", error: " + message, true);
        }
    }

    private void e0() {
        this.f1643J = false;
        this.f1644K = false;
        this.f1645L = false;
        this.f1642I = 0L;
    }

    private void f0() {
        this.f1635B = System.currentTimeMillis();
        this.f1636C = 0;
    }

    public static /* synthetic */ void g(m mVar) {
        mVar.getClass();
        if (Thread.currentThread().isInterrupted()) {
            O8.a.f("SignalingClient").o("Heartbeat task interrupted. Exiting...", new Object[0]);
        } else {
            mVar.h0();
        }
    }

    private static List g0(List list) {
        if (list == null || list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        if (list.size() == 1) {
            String str = (String) list.get(0);
            return (str == null || str.isEmpty()) ? Collections.EMPTY_LIST : Collections.singletonList(str);
        }
        ArrayList arrayList = null;
        for (int i5 = 0; i5 < list.size(); i5++) {
            String str2 = (String) list.get(i5);
            if (str2 == null || str2.isEmpty()) {
                if (arrayList == null) {
                    arrayList = new ArrayList(list.size());
                    for (int i6 = 0; i6 < i5; i6++) {
                        arrayList.add((String) list.get(i6));
                    }
                }
            } else if (arrayList != null) {
                arrayList.add(str2);
            }
        }
        return arrayList == null ? list : arrayList;
    }

    private void h(String str) {
        if (this.f1660n.compareAndSet(false, true) && D()) {
            O8.a.f("SignalingClient").a("Terminal disconnect: %s", new Object[]{P2.f.q(str)});
        }
        this.f1659m.set(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void h0() {
        /*
            r5 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f1660n
            boolean r0 = r0.get()
            r1 = 0
            java.lang.String r2 = "SignalingClient"
            if (r0 == 0) goto L17
            O8.a$c r0 = O8.a.f(r2)
            java.lang.String r2 = "Heartbeat skipped after terminal disconnect."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.a(r2, r1)
            return
        L17:
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            boolean r0 = r0.isInterrupted()     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            if (r0 == 0) goto L31
            O8.a$c r0 = O8.a.f(r2)     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            java.lang.String r3 = "Heartbeat task interrupted before sending. Exiting..."
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            r0.o(r3, r4)     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            return
        L2d:
            r0 = move-exception
            goto L5d
        L2f:
            r0 = move-exception
            goto L5d
        L31:
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            boolean r0 = r0.isInterrupted()     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            if (r0 == 0) goto L47
            O8.a$c r0 = O8.a.f(r2)     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            java.lang.String r3 = "Heartbeat task interrupted during preparation. Exiting..."
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            r0.o(r3, r4)     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            return
        L47:
            protocommon.Common$EProtocol$Proto r0 = protocommon.Common.EProtocol.Proto.HEARTBEAT     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            int r0 = r0.getNumber()     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            r3 = 0
            r5.p0(r0, r3)     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            O8.a$c r0 = O8.a.f(r2)     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            java.lang.String r3 = "Heartbeat sent"
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            r0.n(r3, r4)     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
            return
        L5d:
            O8.a$c r2 = O8.a.f(r2)
            java.lang.String r0 = Z(r0)
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r1] = r0
            java.lang.String r0 = "Failed to send heartbeat: %s"
            r2.b(r0, r3)
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f1660n
            boolean r0 = r0.get()
            if (r0 == 0) goto L78
            goto L7b
        L78:
            r5.B0()
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N2.m.h0():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (!this.f1660n.get() && System.currentTimeMillis() - this.f1657k > this.f1655i) {
            O8.a.f("SignalingClient").o("Listen heartbeat timeout detected. %s", new Object[]{Long.valueOf(this.f1657k)});
            if (!this.f1637D.f()) {
                Y();
            }
            B0();
        }
    }

    private void j() {
        if (this.f1660n.get()) {
            return;
        }
        ScheduledFuture scheduledFuture = this.f1668v;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.f1668v.cancel(true);
        }
        this.f1657k = System.currentTimeMillis();
        ScheduledExecutorService scheduledExecutorService = this.f1666t;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            O8.a.f("SignalingClient").o("Cannot schedule heartbeat listener check because scheduler is unavailable", new Object[0]);
            return;
        }
        try {
            this.f1668v = this.f1666t.schedule(new Runnable() { // from class: N2.l
                @Override // java.lang.Runnable
                public final void run() {
                    m.this.i();
                }
            }, this.f1655i, TimeUnit.MILLISECONDS);
        } catch (RuntimeException e5) {
            O8.a.f("SignalingClient").b("Failed to schedule heartbeat listener check: %s", new Object[]{Z(e5)});
            if (this.f1660n.get()) {
                return;
            }
            B0();
        }
    }

    private void j0(IceCandidate iceCandidate) {
        if (H(iceCandidate)) {
            if (D()) {
                O8.a.f("SignalingClient").a("Sending ICE candidate: %s, sdpMid: %s, sdpMLineIndex: %d, serverUrl: %s", new Object[]{P2.f.q(iceCandidate.sdp), iceCandidate.sdpMid, Integer.valueOf(iceCandidate.sdpMLineIndex), P2.f.q(iceCandidate.serverUrl)});
            }
            Common.ICECandidateInit.Builder sdpMLineIndex = Common.ICECandidateInit.newBuilder().setCandidate(iceCandidate.sdp).setSdpMid(iceCandidate.sdpMid).setSdpMLineIndex(iceCandidate.sdpMLineIndex);
            String str = iceCandidate.serverUrl;
            if (str == null) {
                str = "";
            }
            m0(Signalingservice.ESignaling.Proto.Proto_TRICKLE, Signalingservice.TrickleReq.newBuilder().setIceCandidateInit(sdpMLineIndex.setUsernameFragment(str).build()).build().toByteString());
        }
    }

    private void k() {
        o.f(new Runnable() { // from class: N2.j
            @Override // java.lang.Runnable
            public final void run() {
                m.c(m.this);
            }
        });
    }

    private void l() {
        k.b.a(this.f1664r, Thread.currentThread(), null);
    }

    private void l0(Signalingservice.ESignaling.Proto proto, ByteString byteString) {
        if (proto == null) {
            throw new IllegalArgumentException("proto is null");
        }
        if (byteString == null) {
            byteString = ByteString.EMPTY;
        }
        O8.a.f("SignalingClient").a("sendMessage() called with: proto = [%s], payloadBytes = [%d]", new Object[]{proto.name(), Integer.valueOf(byteString.size())});
        if (G()) {
            p0(Common.EProtocol.Proto.SIGNALING.getNumber(), P2.c.b(Common.ProtoReq.newBuilder().setCmd(proto.getNumber()).setData(byteString).build().toByteArray()));
        } else {
            O8.a.f("SignalingClient").o("Socket is not connected, cannot send message: %s", new Object[]{proto.name()});
        }
    }

    private void m() {
        synchronized (this.f1669w) {
            try {
                ScheduledFuture scheduledFuture = this.f1670x;
                this.f1670x = null;
                if (scheduledFuture != null && !scheduledFuture.isDone()) {
                    scheduledFuture.cancel(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean m0(final Signalingservice.ESignaling.Proto proto, final ByteString byteString) {
        if (proto == null) {
            O8.a.f("SignalingClient").b("Cannot send null proto", new Object[0]);
            return false;
        }
        if (this.f1660n.get()) {
            O8.a.f("SignalingClient").o("Cannot send message after terminal disconnect: %s", new Object[]{proto.name()});
            return false;
        }
        if (this.f1637D.f()) {
            o.g(new Runnable() { // from class: N2.h
                @Override // java.lang.Runnable
                public final void run() {
                    m.e(m.this, proto, byteString);
                }
            });
            return true;
        }
        String str = "TCP connection is not established. Cannot send message:" + proto.name();
        O8.a.f("SignalingClient").b(str, new Object[0]);
        this.f1671y.k(ErrorCode.TCP_MESSAGE_SEND_FAILED, str, false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        O8.a.f("SignalingClient").a("Tcp Closing connection...", new Object[0]);
        this.f1637D = n.DISCONNECTED;
        ScheduledFuture scheduledFuture = this.f1667u;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f1667u = null;
        }
        ScheduledFuture scheduledFuture2 = this.f1668v;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
            this.f1668v = null;
        }
        w0();
        try {
            DataInputStream dataInputStream = this.f1662p;
            if (dataInputStream != null) {
                dataInputStream.close();
                this.f1662p = null;
            }
        } catch (IOException e5) {
            O8.a.f("SignalingClient").o("Error closing inputStream: %s", new Object[]{Z(e5)});
        }
        try {
            DataOutputStream dataOutputStream = this.f1663q;
            if (dataOutputStream != null) {
                dataOutputStream.close();
                this.f1663q = null;
            }
        } catch (IOException e6) {
            O8.a.f("SignalingClient").o("Error closing outputStream: %s", new Object[]{Z(e6)});
        }
        try {
            Socket socket = this.f1661o;
            if (socket != null && !socket.isClosed()) {
                this.f1661o.close();
                O8.a.f("SignalingClient").a("Socket connection closed", new Object[0]);
            }
            this.f1661o = null;
        } catch (IOException e7) {
            String localizedMessage = e7.getLocalizedMessage() != null ? e7.getLocalizedMessage() : "Unknown error";
            O8.a.f("SignalingClient").b("closeConnection failed: %s", new Object[]{Z(e7)});
            this.f1671y.k(ErrorCode.TCP_ClOSE_FAILED, localizedMessage, false);
        }
        try {
            if (this.f1646M != null) {
                Runtime.getRuntime().removeShutdownHook(this.f1646M);
                this.f1646M = null;
            }
        } catch (IllegalStateException unused) {
        }
    }

    private ScheduledExecutorService p() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        return scheduledThreadPoolExecutor;
    }

    private void p0(int i5, byte[] bArr) {
        synchronized (this.f1665s) {
            try {
                DataOutputStream dataOutputStream = this.f1663q;
                if (dataOutputStream == null) {
                    O8.a.f("SignalingClient").b("Output stream is null, skip tcp frame: protocol=%d, payloadBytes=%d", new Object[]{Integer.valueOf(i5), Integer.valueOf(bArr == null ? 0 : bArr.length)});
                    return;
                }
                dataOutputStream.writeByte(i5);
                if (bArr != null && bArr.length > 0) {
                    dataOutputStream.writeInt(bArr.length);
                    dataOutputStream.write(bArr);
                }
                dataOutputStream.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Common.RTCSessionDescription q(Common.RTCSessionDescription rTCSessionDescription) {
        String b5 = P2.k.b(rTCSessionDescription);
        Common.RTCSessionDescription.Builder type = Common.RTCSessionDescription.newBuilder().setType(rTCSessionDescription == null ? Common.EVoiceService.SDP.SDP_OFFER : rTCSessionDescription.getType());
        if (b5 == null) {
            b5 = "";
        }
        return type.setSdp(b5).setSdpIsCompressed(false).build();
    }

    private void q0(SessionDescription sessionDescription, Common.EVoiceService.SDP sdp) {
        String str = sessionDescription == null ? null : sessionDescription.description;
        if (D()) {
            O8.a.f("SignalingClient").a("sendUpdateSdp() called with: type = [%s], sdp = [%s]", new Object[]{sdp, P2.f.q(str)});
        }
        if (E(str)) {
            O8.a.f("SignalingClient").o("sendUpdateSdp skipped: SDP is empty", new Object[0]);
        } else {
            m0(Signalingservice.ESignaling.Proto.Proto_UPDATE_SDP, Signalingservice.UpdateSDPReq.newBuilder().setOffer(s(sdp, str, this.f1651e.isAudioSdpCompressEnable())).build().toByteString());
        }
    }

    private static long r() {
        try {
            return SystemClock.elapsedRealtime();
        } catch (RuntimeException unused) {
            return System.nanoTime() / 1000000;
        }
    }

    public static Common.RTCSessionDescription s(Common.EVoiceService.SDP sdp, String str, boolean z5) {
        return P2.k.a(sdp, str, z5);
    }

    private boolean s0(Socket socket, DataInputStream dataInputStream) {
        if (this.f1660n.get()) {
            return false;
        }
        if (C(socket, dataInputStream)) {
            return this.f1637D.e();
        }
        O8.a.f("SignalingClient").a("Ignoring stale TCP listener disconnect.", new Object[0]);
        return false;
    }

    private void t() {
        if (this.f1635B <= 0) {
            this.f1635B = System.currentTimeMillis();
            this.f1636C = 0;
        }
    }

    private void u() {
        int i5 = 0;
        O8.a.f("SignalingClient").a("Flushing ICE candidate cache (TCP is now ready).", new Object[0]);
        synchronized (this.f1641H) {
            try {
                if (this.f1640G.isEmpty()) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f1640G);
                this.f1640G.clear();
                int size = arrayList.size();
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    j0((IceCandidate) obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void u0() {
        if (this.f1660n.get()) {
            O8.a.f("SignalingClient").a("Heartbeat task skipped after terminal disconnect.", new Object[0]);
            return;
        }
        ScheduledExecutorService scheduledExecutorService = this.f1666t;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            O8.a.f("SignalingClient").o("Cannot start heartbeat task because scheduler is unavailable", new Object[0]);
            return;
        }
        try {
            this.f1667u = this.f1666t.scheduleWithFixedDelay(new Runnable() { // from class: N2.k
                @Override // java.lang.Runnable
                public final void run() {
                    m.g(m.this);
                }
            }, 0L, this.f1656j, TimeUnit.MILLISECONDS);
        } catch (RuntimeException e5) {
            O8.a.f("SignalingClient").b("Failed to schedule heartbeat task: %s", new Object[]{Z(e5)});
            if (this.f1660n.get()) {
                return;
            }
            B0();
        }
    }

    private long v() {
        t();
        return System.currentTimeMillis() - this.f1635B;
    }

    private void v0() {
        Thread thread = (Thread) this.f1664r.get();
        if (thread != null && thread.isAlive()) {
            O8.a.f("SignalingClient").o("Replacing active TCP listen thread", new Object[0]);
            thread.interrupt();
        }
        Thread thread2 = new Thread(new Runnable() { // from class: N2.i
            @Override // java.lang.Runnable
            public final void run() {
                m.d(m.this);
            }
        }, "VodkaTcpListen");
        thread2.setDaemon(true);
        this.f1664r.set(thread2);
        thread2.start();
    }

    private void w(Common.MessageNotify messageNotify) {
        if (messageNotify == null) {
            return;
        }
        O8.a.a("Received ACCOUNT protocol message: %s", new Object[]{Integer.valueOf(messageNotify.getProtocol())});
        h("account protocol");
        x0();
        n();
        Account.EAccount.Proto forNumber = Account.EAccount.Proto.forNumber(messageNotify.getCmd());
        String name = forNumber != null ? forNumber.name() : "Unknown command";
        int cmd = messageNotify.getCmd();
        if (cmd == 1) {
            cmd = ErrorCode.ACCOUNT_MULTI_LOGIN.getCode();
            name = "Account multi login";
        } else if (cmd == 2) {
            cmd = ErrorCode.ACCOUNT_INVALID_CLIENT.getCode();
            name = "Invalid client version";
        } else if (cmd == 3) {
            cmd = ErrorCode.ACCOUNT_IN_BLACKLIST.getCode();
            name = "Account is in blacklist";
        } else if (cmd == 4) {
            cmd = ErrorCode.ACCOUNT_LEVEL_UP.getCode();
            name = "Account level up";
        } else if (cmd == 5) {
            cmd = ErrorCode.ACCOUNT_ROLE_CHANGED.getCode();
            name = "Account role changed";
        }
        this.f1671y.m(this, cmd, name);
    }

    private void w0() {
        Thread thread = (Thread) this.f1664r.getAndSet(null);
        if (thread == null || thread == Thread.currentThread()) {
            return;
        }
        thread.interrupt();
    }

    private void x(ErrorCode errorCode, String str) {
        if (this.f1660n.get()) {
            O8.a.f("SignalingClient").a("Ignoring join flow failure after terminal disconnect.", new Object[0]);
            return;
        }
        if (this.f1659m.get()) {
            O8.a.f("SignalingClient").o("Reconnect flow failed during join stage: %s", new Object[]{P2.f.q(str)});
            this.f1671y.e();
            R();
        } else {
            O8.a.f("SignalingClient").o("Initial join flow failed, triggering reconnect. code=%s, message=%s", new Object[]{errorCode, P2.f.q(str)});
            this.f1671y.e();
            A0(n.DISCONNECTED);
            B0();
        }
    }

    private void y() {
        if (this.f1660n.get()) {
            O8.a.f("SignalingClient").a("Ignoring read-side disconnect after terminal disconnect.", new Object[0]);
            return;
        }
        if (!this.f1637D.f()) {
            Y();
        }
        if (this.f1659m.get()) {
            R();
        } else {
            B0();
        }
    }

    private void z(Common.MessageNotify messageNotify) {
        if (messageNotify == null) {
            return;
        }
        long accountId = messageNotify.getAccountId();
        int protocol = messageNotify.getProtocol();
        int ret = messageNotify.getRet();
        int cmd = messageNotify.getCmd();
        O8.a.f("SignalingClient").a("Received tcp message:commandName=%s, accountId=%d, protocol=%d, ret=%d, cmd=%d, contentBytes=%d", new Object[]{Signalingservice.ESignaling.Proto.forNumber(cmd) != null ? Signalingservice.ESignaling.Proto.forNumber(cmd).name() : "Unknown Command", Long.valueOf(accountId), Integer.valueOf(protocol), Integer.valueOf(ret), Integer.valueOf(cmd), Integer.valueOf(messageNotify.getContent().size())});
        try {
            if (cmd == 1) {
                Q(messageNotify, ret);
                return;
            }
            if (cmd == 18) {
                this.f1671y.v(Signalingservice.OtherMuteNfy.parseFrom(messageNotify.getContent()).getAccountId());
                return;
            }
            if (cmd == 19) {
                this.f1671y.p(Signalingservice.OtherUnMuteNfy.parseFrom(messageNotify.getContent()).getAccountId());
                return;
            }
            switch (cmd) {
                case 6:
                    U(messageNotify, ret);
                    break;
                case 7:
                    Signalingservice.OtherJoinChannelNty parseFrom = Signalingservice.OtherJoinChannelNty.parseFrom(messageNotify.getContent());
                    this.f1671y.c(parseFrom.getAccountId(), parseFrom.getPlatform());
                    break;
                case 8:
                    Signalingservice.OtherLeaveChannelNty parseFrom2 = Signalingservice.OtherLeaveChannelNty.parseFrom(messageNotify.getContent());
                    int number = parseFrom2.getReason().getNumber();
                    O8.a.a("User %s left the channel, reason code: %d", new Object[]{parseFrom2.getAccountId(), Integer.valueOf(number)});
                    this.f1671y.i(parseFrom2.getAccountId(), number);
                    break;
                case 9:
                    T(messageNotify);
                    break;
                default:
                    switch (cmd) {
                        case 13:
                            Signalingservice.OtherSyncSpeakingStatusNty parseFrom3 = Signalingservice.OtherSyncSpeakingStatusNty.parseFrom(messageNotify.getContent());
                            O8.a.a("Member %s speaking status changed: isSpeaking=%s", new Object[]{parseFrom3.getAccountId(), Boolean.valueOf(parseFrom3.getIsSpeaking())});
                            this.f1671y.q(parseFrom3.getAccountId(), parseFrom3.getIsSpeaking());
                            break;
                        case 14:
                            V(messageNotify, ret);
                            break;
                        case 15:
                            this.f1671y.g(O(Signalingservice.UpdateSDPReq.parseFrom(messageNotify.getContent())));
                            break;
                        default:
                            O8.a.h("Unhandled command: %d", new Object[]{Integer.valueOf(cmd)});
                            break;
                    }
            }
        } catch (InvalidProtocolBufferException e5) {
            O8.a.b("Failed to parse message content: %s", new Object[]{Z(e5)});
            this.f1671y.k(ErrorCode.TCP_MESSAGE_PARSE_FAILED, "Failed to parse message content, " + e5.getMessage(), true);
        }
    }

    public void B0() {
        if (this.f1660n.get()) {
            O8.a.f("SignalingClient").a("Reconnect ignored after terminal disconnect.", new Object[0]);
            return;
        }
        boolean f5 = this.f1637D.f();
        if (!this.f1659m.compareAndSet(false, true)) {
            O8.a.f("SignalingClient").o("Reconnection is already in progress. Skipping...", new Object[0]);
            return;
        }
        if (f5) {
            f0();
        }
        this.f1658l = 0;
        O8.a.f("SignalingClient").a("Triggering reconnection...", new Object[0]);
        this.f1671y.b();
        X();
    }

    public boolean C0(List list) {
        List g02 = g0(list);
        if (!m0(Signalingservice.ESignaling.Proto.Proto_UNMUTE, Signalingservice.ChannelUnMuteReq.newBuilder().addAllAccountIds(g02).build().toByteString())) {
            return false;
        }
        this.f1671y.u(g02);
        return true;
    }

    public void D0(SessionDescription sessionDescription) {
        q0(sessionDescription, Common.EVoiceService.SDP.SDP_OFFER);
    }

    public void E0(String str) {
        if (D()) {
            O8.a.f("SignalingClient").a("updateServerSdp() called with: sdp = [%s]", new Object[]{P2.f.q(str)});
        }
        if (E(str)) {
            O8.a.f("SignalingClient").o("updateServerSdp skipped: SDP is empty", new Object[0]);
        } else {
            m0(Signalingservice.ESignaling.Proto.Proto_SERVER_UPDATE_SDP, Signalingservice.UpdateSDPReq.newBuilder().setOffer(s(Common.EVoiceService.SDP.SDP_ANSWER, str, this.f1651e.isAudioSdpCompressEnable())).build().toByteString());
        }
    }

    public boolean F() {
        return this.f1659m.get();
    }

    public void K() {
        h("leaveRoom");
        x0();
        k();
    }

    public boolean M(List list) {
        List g02 = g0(list);
        if (!m0(Signalingservice.ESignaling.Proto.Proto_MUTE, Signalingservice.ChannelMuteReq.newBuilder().addAllAccountIds(g02).build().toByteString())) {
            return false;
        }
        this.f1671y.s(g02);
        return true;
    }

    public void R() {
        if (this.f1660n.get()) {
            this.f1659m.set(false);
            O8.a.f("SignalingClient").a("Reconnect retry ignored after terminal disconnect.", new Object[0]);
        } else {
            if (B()) {
                O8.a.f("SignalingClient").a("Reconnect again: retry already queued, coalescing duplicate failure signal.", new Object[0]);
                return;
            }
            O8.a.f("SignalingClient").o("Reconnect again, currentRetryCount=%d , will retry...", new Object[]{Integer.valueOf(this.f1658l)});
            ReconnectResult reconnectResult = new ReconnectResult(this.f1658l, this.f1652f);
            reconnectResult.setErrorCode(ErrorCode.TCP_RECONNECT_FAIL_AGAIN);
            this.f1671y.a(reconnectResult);
            this.f1653g = Math.min(this.f1653g + FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, this.f1654h);
            X();
        }
    }

    public void S() {
        if (this.f1660n.get()) {
            O8.a.f("SignalingClient").a("Reconnect success ignored after terminal disconnect.", new Object[0]);
            return;
        }
        O8.a.f("SignalingClient").h("Reconnect successful!", new Object[0]);
        this.f1671y.a(new ReconnectResult(this.f1658l, this.f1652f));
        this.f1659m.set(false);
        m();
        this.f1653g = this.f1651e.getTcpRetryDelayMs();
    }

    public void a0(float f5, float f6, float f7, float f8) {
        O8.a.f("SignalingClient").a("reportMetrics() called with: delay = [%s], dropRate = [%s], jitter = [%s], ping = [%s]", new Object[]{Float.valueOf(f5), Float.valueOf(f6), Float.valueOf(f7), Float.valueOf(f8)});
        m0(Signalingservice.ESignaling.Proto.Proto_REPORT_METRICS, Signalingservice.ReportMetricsReq.newBuilder().setDelay(f5).setDropRate(f6).setJitter(f7).setPing(f8).build().toByteString());
    }

    public boolean b0() {
        b bVar = this.f1634A;
        if (bVar == null || !bVar.d()) {
            return false;
        }
        bVar.f(this.f1672z, this.f1648b, this.f1649c, this.f1635B > 0 ? System.currentTimeMillis() - this.f1635B : 0L, this.f1636C, this.f1659m.get(), false);
        this.f1635B = 0L;
        this.f1636C = 0;
        return true;
    }

    public void d0(List list) {
        m0(Signalingservice.ESignaling.Proto.Proto_REPORT, Signalingservice.ChannelReportReq.newBuilder().addAllAccountIds(g0(list)).build().toByteString());
    }

    public void i0(IceCandidate iceCandidate) {
        if (!H(iceCandidate)) {
            O8.a.f("SignalingClient").o("Invalid ICE candidate, skip send", new Object[0]);
            return;
        }
        synchronized (this.f1641H) {
            try {
                if (this.f1637D.d()) {
                    j0(iceCandidate);
                    return;
                }
                if (this.f1640G.size() >= 128) {
                    this.f1640G.remove(0);
                }
                this.f1640G.add(iceCandidate);
                O8.a.f("SignalingClient").a("Caching ICE candidate (Join response not ready). Cache size: %d", new Object[]{Integer.valueOf(this.f1640G.size())});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k0(String str, SessionDescription sessionDescription, boolean z5, ChannelType channelType) {
        if (this.f1660n.get()) {
            O8.a.f("SignalingClient").o("sendJoinRoomMessage ignored after terminal disconnect.", new Object[0]);
            return;
        }
        String str2 = sessionDescription == null ? null : sessionDescription.description;
        if (D()) {
            O8.a.f("SignalingClient").a("sendJoinRoomMessage() called with: channelId = [%s], sdp = [%s], isMicrophoneClosed = [%s], channelType = [%s], sdpFmtpLine = [%s]", new Object[]{str, P2.f.q(str2), Boolean.valueOf(z5), channelType, P2.j.g(P2.j.a(this.f1651e))});
        }
        if (E(str) || E(str2)) {
            this.f1671y.d(new BaseResult(ErrorCode.INVALID_PARAMETER.getCode(), "Channel ID or local SDP is empty"), null);
            return;
        }
        A0(n.JOINING);
        this.f1642I = SystemClock.elapsedRealtime();
        try {
            l0(Signalingservice.ESignaling.Proto.Proto_JOIN_Channel, Signalingservice.JoinChannelReq.newBuilder().setChannelId(str).setOffer(s(Common.EVoiceService.SDP.SDP_OFFER, str2, this.f1651e.isAudioSdpCompressEnable())).setMicrophoneIsClose(z5).setChannelType(channelType == ChannelType.SFU ? Common.EVoiceService.ChannelType.ChannelType_SFU : Common.EVoiceService.ChannelType.ChannelType_MCU).setClientTimestamp((int) (System.currentTimeMillis() / 1000)).setInitRemoteSpeakingCount(this.f1651e.getAudioInitialRemoteSpeakingCount()).setMaxRemoteSpeakingCount(this.f1651e.getAudioMaxRemoteSpeakingCount()).build().toByteString());
            O8.a.f("SignalingClient").h("%s event=join_request_sent ts_ms=%d", new Object[]{"[JoinTiming]", Long.valueOf(this.f1642I)});
        } catch (Exception e5) {
            O8.a.f("SignalingClient").b("Failed to send join room request: %s", new Object[]{Z(e5)});
            this.f1671y.d(new BaseResult(ErrorCode.TCP_MESSAGE_SEND_FAILED.getCode(), "Failed to send join room request, " + e5.getMessage()), null);
        }
    }

    public void n0(boolean z5) {
        O8.a.f("SignalingClient").a("sendMicrophoneState() called with: isMicrophoneOn = [%s]", new Object[]{Boolean.valueOf(z5)});
        m0(Signalingservice.ESignaling.Proto.Proto_CHANGE_MICROPHONE_STATUS, Signalingservice.ChangeMicrophoneStatusReq.newBuilder().setIsOpen(z5).build().toByteString());
    }

    public void o() {
        O8.a.f("SignalingClient").a("connectToSignalingServer called, state=%s", new Object[]{this.f1637D});
        if (this.f1660n.get()) {
            O8.a.f("SignalingClient").o("connectToSignalingServer ignored after terminal disconnect.", new Object[0]);
            return;
        }
        if (this.f1637D.f()) {
            O8.a.f("SignalingClient").o("TCP is already connected and ready.", new Object[0]);
            this.f1671y.d(new BaseResult(ErrorCode.JOIN_CHANNEL_ALREADY_CONNECTED.getCode(), "Signaling service is already connected and ready."), null);
            return;
        }
        if (E(this.f1648b) || this.f1649c <= 0 || E(this.f1650d)) {
            O8.a.f("SignalingClient").b("Invalid signaling params, ip=%s, port=%d, tokenEmpty=%s", new Object[]{P2.f.q(this.f1648b), Integer.valueOf(this.f1649c), Boolean.valueOf(E(this.f1650d))});
            this.f1671y.h(ErrorCode.INVALID_PARAMETER, "Invalid signaling parameters");
            return;
        }
        t();
        x0();
        this.f1666t = p();
        e0();
        this.f1639F = false;
        synchronized (this.f1641H) {
            this.f1640G.clear();
        }
        A0(n.CONNECTING);
        try {
            Socket socket = new Socket();
            this.f1661o = socket;
            socket.connect(new InetSocketAddress(this.f1648b, this.f1649c), this.f1655i);
            this.f1661o.setSoTimeout(this.f1655i);
            O8.a.f("SignalingClient").h("%s event=tcp_socket_connected ts_ms=%d", new Object[]{"[JoinTiming]", Long.valueOf(SystemClock.elapsedRealtime())});
            if (this.f1660n.get()) {
                O8.a.f("SignalingClient").a("TCP connect completed after terminal disconnect, closing socket.", new Object[0]);
                n();
            } else {
                this.f1663q = new DataOutputStream(this.f1661o.getOutputStream());
                this.f1662p = new DataInputStream(new BufferedInputStream(this.f1661o.getInputStream()));
                z0(this.f1650d);
            }
        } catch (IOException e5) {
            if (this.f1660n.get()) {
                O8.a.f("SignalingClient").a("connectToSignalingServer stopped after terminal disconnect: %s", new Object[]{Z(e5)});
                A0(n.DISCONNECTED);
            } else {
                O8.a.f("SignalingClient").b("connectToSignalingServer failed: %s", new Object[]{Z(e5)});
                A0(n.DISCONNECTED);
                Y();
                this.f1671y.h(ErrorCode.TCP_CONNECT_FAILED, "Failed to connect to signaling server");
            }
        }
    }

    public void o0(boolean z5) {
        O8.a.f("SignalingClient").a("sendSpeakerMuteState() called with: isMute = [%s]", new Object[]{Boolean.valueOf(z5)});
        m0(Signalingservice.ESignaling.Proto.Proto_CHANGE_SPEAKER_MUTE_STATUS, Signalingservice.ChangeSpeakerMuteStatusReq.newBuilder().setIsMute(z5).build().toByteString());
    }

    public void r0(List list, boolean z5) {
        m0(Signalingservice.ESignaling.Proto.Proto_SET_RECEIVER, Signalingservice.SetReceiverReq.newBuilder().addAllAccountIds(g0(list)).setIsAll(z5).build().toByteString());
    }

    public void t0(String str) {
        h(str);
        x0();
        n();
    }

    public void x0() {
        ScheduledExecutorService scheduledExecutorService = this.f1666t;
        if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
            O8.a.f("SignalingClient").o("Cancelled %d pending tasks.", new Object[]{Integer.valueOf(this.f1666t.shutdownNow().size())});
        }
        this.f1666t = null;
        this.f1667u = null;
        this.f1668v = null;
        m();
    }

    public void y0(boolean z5, List list) {
        Signalingservice.SyncSpeakingStatusReq.Builder isSpeaking = Signalingservice.SyncSpeakingStatusReq.newBuilder().setIsSpeaking(z5);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        Signalingservice.SyncSpeakingStatusReq build = isSpeaking.addAllChannelMates(list).build();
        O8.a.f("SignalingClient").a("[SpeakingStatusTargets] sending isSpeaking=%s, channelMates=%s", new Object[]{Boolean.valueOf(z5), build.getChannelMatesList()});
        m0(Signalingservice.ESignaling.Proto.Proto_SYNC_SPEAKING_STATUS, build.toByteString());
    }

    public void z0(String str) {
        t();
        if (this.f1660n.get()) {
            O8.a.f("SignalingClient").a("tcpInit ignored after terminal disconnect.", new Object[0]);
            n();
            return;
        }
        try {
            if (this.f1663q == null || E(str)) {
                throw new IOException("Output stream or token is empty");
            }
            byte[] bArr = this.f1638E;
            if (bArr == null) {
                bArr = P2.c.b(str.getBytes("UTF-8"));
            }
            p0(Common.EProtocol.Proto.INIT.getNumber(), bArr);
            A0(n.AUTHENTICATING);
            v0();
            u0();
        } catch (Exception e5) {
            if (this.f1660n.get()) {
                O8.a.f("SignalingClient").a("tcpInit stopped after terminal disconnect: %s", new Object[]{Z(e5)});
                n();
                return;
            }
            String str2 = "tcpInit Failed:" + e5.getMessage();
            O8.a.f("SignalingClient").b("%s", new Object[]{P2.f.q(str2)});
            Y();
            this.f1671y.h(ErrorCode.SIGNALING_STREAM_INIT_FAILED, str2);
            n();
        }
    }
}
