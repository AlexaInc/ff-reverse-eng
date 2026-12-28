package com.garena.android.vodka;

import M2.InterfaceC0272g;
import M2.r;
import N2.m;
import P2.d;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.garena.android.vodka.InterfaceC0788d;
import com.garena.android.vodka.VodkaSDK;
import com.garena.android.vodka.diagnostics.VodkaNativeDiagnostics;
import com.garena.android.vodka.engine.WebRTCEngine;
import com.garena.android.vodka.model.ChannelState;
import com.garena.android.vodka.model.ErrorCode;
import com.garena.android.vodka.model.LoginResponseData;
import com.garena.android.vodka.model.LoginResponseResult;
import com.garena.android.vodka.model.TrafficStats;
import com.garena.android.vodka.model.VodkaConfig;
import com.garena.android.vodka.model.VodkaLogLevel;
import com.garena.android.vodka.model.VodkaNetConfigs;
import com.garena.android.vodka.model.unity.BaseResult;
import com.garena.android.vodka.model.unity.ChannelEnvType;
import com.garena.android.vodka.model.unity.ChannelType;
import com.garena.android.vodka.model.unity.MemberEventType;
import com.garena.android.vodka.model.unity.MemberInfo;
import com.garena.android.vodka.model.unity.ReconnectResult;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStream;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SessionDescription;
import prototcp.Signalingservice;

@Keep
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class VodkaSDK implements M2.I, InterfaceC0272g {
    private static final float MAX_VOLUME_GAIN = 10.0f;
    private static VodkaSDK instance;
    private d.c debugLogTree;
    private P2.d fileLogTree;
    private N2.c httpClient;
    private ScheduledFuture<?> iceDisconnectedRecoveryFuture;
    private int iceRestartAttempts;
    private volatile boolean isTcpReadyForJoin;
    private volatile PeerConnection.IceConnectionState latestIceConnectionState;
    private volatile SessionDescription pendingLocalSdp;
    private InterfaceC0787c pendingMuteUserCallback;
    private N2.m signalingClient;
    private VodkaConfig vodkaConfig;
    private WebRTCEngine webRTCEngine;
    private final C0789e roomSession = new C0789e();
    private final Object joinLeaveLock = new Object();
    private final Object iceRecoveryLock = new Object();
    private volatile boolean userMicrophoneEnabled = false;
    private volatile boolean isSpeakerphonePaused = false;
    private volatile boolean isMicrophonePaused = false;
    private volatile boolean isIceRecoveryInProgress = false;
    private volatile Map<String, String> effectiveJoinRoomParams = Collections.EMPTY_MAP;
    private final Object joinGateLock = new Object();
    private final m.a signalingCallback = new a();

    class a implements m.a {

        /* renamed from: com.garena.android.vodka.VodkaSDK$a$a, reason: collision with other inner class name */
        class C0176a implements WebRTCEngine.r {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Signalingservice.JoinChannelResp f11640a;

            C0176a(Signalingservice.JoinChannelResp joinChannelResp) {
                this.f11640a = joinChannelResp;
            }

            @Override // com.garena.android.vodka.engine.WebRTCEngine.r
            public void a(String str) {
                VodkaSDK.this.signalingCallback.n(ErrorCode.JOIN_CHANNEL_REMOTE_SDP_SET_FAILED, "Failed to set remote SDP: " + str);
            }

            @Override // com.garena.android.vodka.engine.WebRTCEngine.r
            public void b(String str) {
                VodkaSDK.this.roomSession.K(true);
                VodkaSDK.this.roomSession.J(this.f11640a);
                VodkaSDK.this.roomSession.M(this.f11640a.getChannelInfo());
                VodkaSDK.this.syncStatsMemberCount();
            }
        }

        class b implements WebRTCEngine.r {
            b() {
            }

            @Override // com.garena.android.vodka.engine.WebRTCEngine.r
            public void a(String str) {
                VodkaSDK.this.signalingCallback.n(ErrorCode.JOIN_CHANNEL_REMOTE_SDP_SET_FAILED, "Failed to set ICE restart remote SDP: " + str);
            }

            @Override // com.garena.android.vodka.engine.WebRTCEngine.r
            public void b(String str) {
                O8.a.a("onUpdateSdpResponse: Handled remote SDP successfully", new Object[0]);
                O8.a.a("ICE restart SDP exchange completed, waiting for ICE recovery", new Object[0]);
            }
        }

        class c implements WebRTCEngine.r {
            c() {
            }

            public static /* synthetic */ void c(c cVar, String str) {
                if (VodkaSDK.this.signalingClient != null) {
                    VodkaSDK.this.signalingClient.E0(str);
                }
            }

            @Override // com.garena.android.vodka.engine.WebRTCEngine.r
            public void a(String str) {
                O8.a.b("onServerUpdatedSdpReq: Failed to handle remote SDP: %s", new Object[]{P2.f.q(str)});
            }

            @Override // com.garena.android.vodka.engine.WebRTCEngine.r
            public void b(final String str) {
                O8.a.a("onServerUpdatedSdpReq: Handled remote SDP successfully", new Object[0]);
                P2.o.g(new Runnable() { // from class: com.garena.android.vodka.K
                    @Override // java.lang.Runnable
                    public final void run() {
                        VodkaSDK.a.c.c(VodkaSDK.a.c.this, str);
                    }
                });
            }
        }

        class d implements r.a {
            d() {
            }

            @Override // M2.r.a
            public void a(String str) {
                O8.a.b("Report File Upload failed: %s", new Object[]{P2.f.q(str)});
            }

            @Override // M2.r.a
            public void b(String str) {
                O8.a.a("Report File Upload response: %s", new Object[]{P2.f.q(str)});
            }
        }

        a() {
        }

        public static /* synthetic */ void A(a aVar, String str, boolean z5, File file) {
            aVar.getClass();
            if (!z5 || file == null || !file.exists()) {
                O8.a.b("No recorded PCM file found to upload for reporting.", new Object[0]);
                return;
            }
            if (file.length() <= 0) {
                O8.a.d("Ignore reported upload because recorded file is empty.", new Object[0]);
                return;
            }
            String p5 = VodkaSDK.this.roomSession.p();
            if (TextUtils.isEmpty(p5)) {
                O8.a.b("No report URLs configured.", new Object[0]);
                return;
            }
            M2.r.i(VodkaSDK.this.roomSession.m(), p5, VodkaSDK.this.roomSession.h() + "_" + str, file, aVar.new d());
        }

        public static /* synthetic */ void B(a aVar, InterfaceC0785a interfaceC0785a, int i5, String str) {
            aVar.getClass();
            try {
                interfaceC0785a.k(i5, str);
            } finally {
                VodkaSDK.this.closeFileLogTree();
                VodkaSDK.this.clearChannelCallback(interfaceC0785a);
            }
        }

        public static /* synthetic */ void C(a aVar, String str, MemberEventType memberEventType) {
            InterfaceC0785a f5 = VodkaSDK.this.roomSession.f();
            if (f5 != null) {
                f5.d(str, memberEventType);
            }
        }

        public static /* synthetic */ void w(a aVar, String str) {
            InterfaceC0785a f5 = VodkaSDK.this.roomSession.f();
            if (f5 != null) {
                f5.d(str, MemberEventType.LEAVE);
            }
        }

        public static /* synthetic */ void x(a aVar, InterfaceC0785a interfaceC0785a, String str) {
            aVar.getClass();
            try {
                O8.a.d("[LeaveJoinTiming] leave complete", new Object[0]);
                interfaceC0785a.g(str);
            } finally {
                VodkaSDK.this.closeFileLogTree();
                VodkaSDK.this.clearChannelCallback(interfaceC0785a);
            }
        }

        public static /* synthetic */ void y(InterfaceC0785a interfaceC0785a, String str, String str2) {
            interfaceC0785a.c(str, str2);
            interfaceC0785a.d(str, MemberEventType.JOIN);
        }

        @Override // N2.m.a
        public void a(final ReconnectResult reconnectResult) {
            final InterfaceC0785a f5 = VodkaSDK.this.roomSession.f();
            if (f5 != null) {
                P2.o.f(new Runnable() { // from class: com.garena.android.vodka.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0785a.this.a(reconnectResult);
                    }
                });
            }
        }

        @Override // N2.m.a
        public void b() {
            VodkaSDK.this.resetJoinGate();
            final InterfaceC0785a f5 = VodkaSDK.this.roomSession.f();
            if (f5 != null) {
                P2.o.f(new Runnable() { // from class: com.garena.android.vodka.E
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0785a.this.b();
                    }
                });
            }
        }

        @Override // N2.m.a
        public void c(final String str, final String str2) {
            if (TextUtils.isEmpty(str)) {
                O8.a.h("Ignore member join with empty memberId", new Object[0]);
                return;
            }
            VodkaSDK.this.roomSession.a(str);
            if (VodkaSDK.this.signalingClient != null && (VodkaSDK.this.roomSession.y() || VodkaSDK.this.roomSession.s().contains(str))) {
                VodkaSDK.this.signalingClient.r0(VodkaSDK.this.roomSession.s(), VodkaSDK.this.roomSession.y());
            }
            if (VodkaSDK.this.webRTCEngine != null && VodkaSDK.this.signalingClient != null && VodkaSDK.this.roomSession.t().contains(str)) {
                VodkaSDK.this.signalingClient.y0(VodkaSDK.this.webRTCEngine.v1(), Collections.singletonList(str));
            }
            VodkaSDK.this.syncStatsMemberCount();
            final InterfaceC0785a f5 = VodkaSDK.this.roomSession.f();
            if (f5 != null) {
                P2.o.f(new Runnable() { // from class: com.garena.android.vodka.H
                    @Override // java.lang.Runnable
                    public final void run() {
                        VodkaSDK.a.y(InterfaceC0785a.this, str, str2);
                    }
                });
            }
        }

        @Override // N2.m.a
        public void d(BaseResult baseResult, Signalingservice.JoinChannelResp joinChannelResp) {
            if (baseResult == null) {
                baseResult = new BaseResult(ErrorCode.JOIN_CHANNEL_FAILED.getCode(), "Join response is null");
            }
            int resultCode = baseResult.getResultCode();
            O8.a.d("Received join room response: %s", new Object[]{Integer.valueOf(resultCode)});
            if (resultCode != ErrorCode.SUCCESS.getCode()) {
                if (VodkaSDK.this.signalingClient != null && VodkaSDK.this.signalingClient.F()) {
                    VodkaSDK.this.closePeerConnection();
                    VodkaSDK.this.signalingClient.R();
                    return;
                } else {
                    if (VodkaSDK.this.retryInitialJoinFailureIfNeeded(resultCode, baseResult.getMessage())) {
                        return;
                    }
                    if (resultCode != ErrorCode.JOIN_CHANNEL_ALREADY_CONNECTED.getCode()) {
                        VodkaSDK.this.roomSession.H(ChannelState.CHANNEL_STATE_IDLE);
                    }
                    VodkaSDK.this.onConnectFailed(resultCode, baseResult.getMessage());
                    return;
                }
            }
            if (joinChannelResp == null || TextUtils.isEmpty(joinChannelResp.getAnswer().getSdp())) {
                VodkaSDK.this.signalingCallback.n(ErrorCode.JOIN_CHANNEL_REMOTE_SDP_NOT_RECEIVED, "Join response does not contain remote SDP");
                return;
            }
            if (VodkaSDK.this.webRTCEngine == null) {
                VodkaSDK.this.signalingCallback.n(ErrorCode.ERROR_NOT_INIT, "WebRTCEngine is null when handling join response");
                return;
            }
            String sdp = joinChannelResp.getAnswer().getSdp();
            if (TextUtils.isEmpty(sdp)) {
                VodkaSDK.this.signalingCallback.n(ErrorCode.JOIN_CHANNEL_REMOTE_SDP_NOT_RECEIVED, "Join response remote SDP is empty");
            } else {
                VodkaSDK.this.webRTCEngine.W0(sdp, new C0176a(joinChannelResp));
            }
        }

        @Override // N2.m.a
        public void e() {
            VodkaSDK.this.closePeerConnection();
        }

        @Override // N2.m.a
        public void f(int i5, String str) {
            O8.a.h("ICE restart UPDATE_SDP rejected by server (ret=%d): %s", new Object[]{Integer.valueOf(i5), P2.f.q(str)});
            VodkaSDK.this.cancelIceDisconnectedRecovery();
            VodkaSDK.this.triggerReconnectAfterIceRestartFailure("server error during ice restart, ret=" + i5);
        }

        @Override // N2.m.a
        public void g(Signalingservice.UpdateSDPReq updateSDPReq) {
            if (VodkaSDK.this.webRTCEngine == null) {
                O8.a.h("WebRTCEngine is null, ignore server update SDP request", new Object[0]);
                return;
            }
            if (updateSDPReq == null || TextUtils.isEmpty(updateSDPReq.getOffer().getSdp())) {
                O8.a.h("Server update SDP request is empty, ignore", new Object[0]);
                return;
            }
            String sdp = updateSDPReq.getOffer().getSdp();
            if (TextUtils.isEmpty(sdp)) {
                O8.a.h("Server update SDP request is empty, ignore", new Object[0]);
            } else {
                VodkaSDK.this.webRTCEngine.X0(sdp, new c());
            }
        }

        @Override // N2.m.a
        public void h(ErrorCode errorCode, String str) {
            if (errorCode == null) {
                errorCode = ErrorCode.INTERNAL_ERROR;
            }
            if (VodkaSDK.this.retryInitialJoinFailureIfNeeded(errorCode.getCode(), str)) {
                return;
            }
            if (VodkaSDK.this.signalingClient == null || !VodkaSDK.this.signalingClient.F()) {
                VodkaSDK.this.roomSession.H(ChannelState.CHANNEL_STATE_IDLE);
            }
            VodkaSDK.this.onConnectFailed(errorCode.getCode(), str);
        }

        @Override // N2.m.a
        public void i(final String str, int i5) {
            if (TextUtils.isEmpty(str)) {
                O8.a.h("Ignore member leave with empty memberId", new Object[0]);
                return;
            }
            VodkaSDK.this.roomSession.D(str);
            VodkaSDK.this.syncStatsMemberCount();
            if (VodkaSDK.this.webRTCEngine != null) {
                VodkaSDK.this.webRTCEngine.a0(str);
            }
            P2.o.f(new Runnable() { // from class: com.garena.android.vodka.G
                @Override // java.lang.Runnable
                public final void run() {
                    VodkaSDK.a.w(VodkaSDK.a.this, str);
                }
            });
        }

        @Override // N2.m.a
        public void j(IceCandidate iceCandidate) {
            if (iceCandidate == null) {
                O8.a.h("Ignore null ICE candidate from signaling", new Object[0]);
                return;
            }
            if (TextUtils.isEmpty(iceCandidate.sdpMid) || iceCandidate.sdpMLineIndex < 0 || TextUtils.isEmpty(iceCandidate.sdp)) {
                O8.a.b("Invalid ICE candidate received: sdpMid=%s, sdpMLineIndex=%d, sdp=%s", new Object[]{iceCandidate.sdpMid, Integer.valueOf(iceCandidate.sdpMLineIndex), P2.f.q(iceCandidate.sdp)});
            } else if (VodkaSDK.this.webRTCEngine == null) {
                O8.a.h("WebRTCEngine is null, ignore remote ICE candidate", new Object[0]);
            } else {
                VodkaSDK.this.webRTCEngine.H(iceCandidate);
            }
        }

        @Override // N2.m.a
        public void k(ErrorCode errorCode, String str, boolean z5) {
            if (VodkaSDK.this.handleTcpSignalingError(errorCode, str, z5)) {
                return;
            }
            VodkaSDK.this.notifyChannelError(errorCode, str);
        }

        @Override // N2.m.a
        public void l(N2.m mVar) {
            O8.a.d("Left the room", new Object[0]);
            synchronized (VodkaSDK.this.joinLeaveLock) {
                try {
                    if (VodkaSDK.this.signalingClient != null && mVar != null && mVar != VodkaSDK.this.signalingClient) {
                        O8.a.h("onLeave ignored: signaling client already replaced by a new session", new Object[0]);
                        return;
                    }
                    VodkaSDK.this.roomSession.H(ChannelState.CHANNEL_STATE_IDLE);
                    VodkaSDK.this.userMicrophoneEnabled = false;
                    final InterfaceC0785a f5 = VodkaSDK.this.roomSession.f();
                    final String h5 = VodkaSDK.this.roomSession.h();
                    if (f5 != null) {
                        P2.o.f(new Runnable() { // from class: com.garena.android.vodka.C
                            @Override // java.lang.Runnable
                            public final void run() {
                                VodkaSDK.a.x(VodkaSDK.a.this, f5, h5);
                            }
                        });
                    } else {
                        VodkaSDK.this.closeFileLogTree();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // N2.m.a
        public void m(N2.m mVar, final int i5, final String str) {
            O8.a.d("Kicked off from room, errorCode: %d, message: %s", new Object[]{Integer.valueOf(i5), P2.f.q(str)});
            synchronized (VodkaSDK.this.joinLeaveLock) {
                try {
                    if (mVar != VodkaSDK.this.signalingClient) {
                        O8.a.h("onKickoff ignored: kickoff from a non-current signaling client", new Object[0]);
                        return;
                    }
                    VodkaSDK.this.cancelIceDisconnectedRecovery();
                    VodkaSDK.this.roomSession.H(ChannelState.CHANNEL_STATE_IDLE);
                    VodkaSDK.this.userMicrophoneEnabled = false;
                    N2.m mVar2 = VodkaSDK.this.signalingClient;
                    VodkaSDK.this.signalingClient = null;
                    final InterfaceC0785a f5 = VodkaSDK.this.roomSession.f();
                    if (mVar2 != null) {
                        mVar2.t0("kickoff");
                    }
                    VodkaSDK.this.closePeerConnection();
                    if (f5 != null) {
                        P2.o.f(new Runnable() { // from class: com.garena.android.vodka.F
                            @Override // java.lang.Runnable
                            public final void run() {
                                VodkaSDK.a.B(VodkaSDK.a.this, f5, i5, str);
                            }
                        });
                    } else {
                        VodkaSDK.this.closeFileLogTree();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // N2.m.a
        public void n(ErrorCode errorCode, String str) {
            if (errorCode == null) {
                errorCode = ErrorCode.INTERNAL_ERROR;
            }
            VodkaSDK.this.handleIceRestartFailure("ICE restart update SDP failed: code=" + errorCode + ", message=" + str);
        }

        @Override // N2.m.a
        public void o(final String str) {
            if (!VodkaSDK.this.roomSession.x()) {
                O8.a.d("Ignore reported message because REPORT_ENABLE is disabled.", new Object[0]);
            } else if (VodkaSDK.this.webRTCEngine == null) {
                O8.a.h("WebRTCEngine is null, cannot export reported PCM file", new Object[0]);
            } else {
                VodkaSDK.this.webRTCEngine.H1(new O2.a() { // from class: com.garena.android.vodka.I
                    @Override // O2.a
                    public final void a(boolean z5, File file) {
                        VodkaSDK.a.A(VodkaSDK.a.this, str, z5, file);
                    }
                });
            }
        }

        @Override // N2.m.a
        public void p(String str) {
            VodkaSDK.this.roomSession.B(str);
        }

        @Override // N2.m.a
        public void q(final String str, boolean z5) {
            if (TextUtils.isEmpty(str)) {
                O8.a.h("Ignore speaking status change with empty accountId", new Object[0]);
            } else {
                final MemberEventType memberEventType = z5 ? MemberEventType.START_SPEAKING : MemberEventType.STOP_SPEAKING;
                P2.o.f(new Runnable() { // from class: com.garena.android.vodka.J
                    @Override // java.lang.Runnable
                    public final void run() {
                        VodkaSDK.a.C(VodkaSDK.a.this, str, memberEventType);
                    }
                });
            }
        }

        @Override // N2.m.a
        public void r(Signalingservice.UpdateSDPResp updateSDPResp) {
            if (VodkaSDK.this.webRTCEngine == null) {
                O8.a.h("WebRTCEngine is null, ignore update SDP response", new Object[0]);
                return;
            }
            if (updateSDPResp == null || TextUtils.isEmpty(updateSDPResp.getAnswer().getSdp())) {
                O8.a.h("Update SDP response is empty, ignore", new Object[0]);
                VodkaSDK.this.signalingCallback.n(ErrorCode.JOIN_CHANNEL_REMOTE_SDP_NOT_RECEIVED, "empty update SDP response");
                return;
            }
            String sdp = updateSDPResp.getAnswer().getSdp();
            if (TextUtils.isEmpty(sdp)) {
                VodkaSDK.this.signalingCallback.n(ErrorCode.JOIN_CHANNEL_REMOTE_SDP_NOT_RECEIVED, "Update SDP response is empty");
            } else {
                VodkaSDK.this.webRTCEngine.W0(sdp, new b());
            }
        }

        @Override // N2.m.a
        public void s(List list) {
            VodkaSDK.this.notifyPendingMuteUserCallback(true, "Mute request sent");
        }

        @Override // N2.m.a
        public void t() {
            SessionDescription sessionDescription;
            if (VodkaSDK.this.webRTCEngine == null) {
                O8.a.b("WebRTCEngine is null when TCP connected, cannot create PeerConnection", new Object[0]);
                h(ErrorCode.ERROR_NOT_INIT, "VodkaSDK not initialized");
                return;
            }
            if (VodkaSDK.this.signalingClient != null && VodkaSDK.this.signalingClient.F()) {
                synchronized (VodkaSDK.this.joinGateLock) {
                    VodkaSDK.this.isTcpReadyForJoin = true;
                    VodkaSDK.this.pendingLocalSdp = null;
                }
                VodkaSDK.this.closePeerConnection();
                VodkaSDK vodkaSDK = VodkaSDK.this;
                vodkaSDK.startParallelPeerConnectionInit(vodkaSDK.signalingClient);
                return;
            }
            synchronized (VodkaSDK.this.joinGateLock) {
                VodkaSDK.this.isTcpReadyForJoin = true;
                sessionDescription = VodkaSDK.this.pendingLocalSdp;
                VodkaSDK.this.pendingLocalSdp = null;
            }
            if (sessionDescription == null) {
                O8.a.d("[JoinTiming] parallel-join: TCP ready, waiting for offer", new Object[0]);
            } else {
                O8.a.d("[JoinTiming] parallel-join: TCP ready, offer was already set — sending immediately", new Object[0]);
                VodkaSDK.this.dispatchJoinRoomMessage(sessionDescription);
            }
        }

        @Override // N2.m.a
        public void u(List list) {
            VodkaSDK.this.notifyPendingMuteUserCallback(true, "Unmute request sent");
        }

        @Override // N2.m.a
        public void v(String str) {
            VodkaSDK.this.roomSession.A(str);
            if (TextUtils.isEmpty(str) || VodkaSDK.this.signalingClient == null || !VodkaSDK.this.isMicrophoneEnabled()) {
                return;
            }
            VodkaSDK.this.signalingClient.y0(false, Collections.singletonList(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    enum b {
        PAUSE,
        RESUME
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface c {
        void a(BaseResult baseResult);
    }

    private VodkaSDK() {
    }

    private void applyMicrophoneStateToPeerConnection(boolean z5, final c cVar) {
        if (this.roomSession.i() != ChannelState.CHANNEL_STATE_JOINED) {
            O8.a.h("Channel is not connected, skip micControl to %s", new Object[]{Boolean.valueOf(z5)});
            runCompletion(cVar, new BaseResult(ErrorCode.INVALID_STATE.getCode(), "Channel is not connected, skip micControl"));
            return;
        }
        notifyMicrophoneStateToSignaling(z5);
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null) {
            if (cVar == null) {
                webRTCEngine.z1(z5, null);
                return;
            } else {
                webRTCEngine.z1(z5, new WebRTCEngine.n() { // from class: com.garena.android.vodka.g
                    @Override // com.garena.android.vodka.engine.WebRTCEngine.n
                    public final void a(WebRTCEngine.o oVar) {
                        VodkaSDK.c(VodkaSDK.this, cVar, oVar);
                    }
                });
                return;
            }
        }
        O8.a.h("WebRTCEngine is null, cannot change microphone state", new Object[0]);
        if (cVar != null) {
            runCompletion(cVar, new BaseResult(ErrorCode.INTERNAL_ERROR.getCode(), "WebRTCEngine is null, cannot change microphone state"));
        }
    }

    private String buildSdkRuntimeInfo() {
        WebRTCEngine webRTCEngine;
        VodkaNetConfigs l5 = this.roomSession.l();
        if (l5 == null && (webRTCEngine = this.webRTCEngine) != null) {
            l5 = webRTCEngine.N0();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("=== Vodka SDK Info ===\n");
        sb.append("Mic Enabled: ");
        sb.append(isMicrophoneEnabled());
        sb.append('\n');
        sb.append("Speaker On: ");
        sb.append(isSpeakerphoneOn());
        sb.append('\n');
        sb.append("Channel ID: ");
        sb.append(valueOrEmpty(this.roomSession.h()));
        sb.append('\n');
        sb.append("SDK Version: ");
        sb.append(getSdkVersion());
        sb.append('\n');
        sb.append("PCM Dump Enabled: ");
        sb.append(isPcmDumpEnable());
        sb.append('\n');
        sb.append("PCM Dump Exist: ");
        sb.append(isPcmDumpFilesExist());
        sb.append('\n');
        sb.append("Voice Server IP: ");
        sb.append(P2.f.q(valueOrEmpty(getVoiceServerIp())));
        sb.append('\n');
        sb.append("Voice Server Port: ");
        sb.append(getVoiceServerPort());
        sb.append('\n');
        sb.append("Report Enabled: ");
        sb.append(this.roomSession.x());
        sb.append('\n');
        if (l5 != null) {
            sb.append("Report Config Enabled: ");
            sb.append(l5.isReportEnable());
            sb.append('\n');
            sb.append("Report Address Configured: ");
            sb.append(!l5.getReportAddresses().isEmpty());
            sb.append('\n');
            sb.append("Event Report Enabled: ");
            sb.append(l5.isEventReportEnable());
            sb.append('\n');
            sb.append("Event Report Address Configured: ");
            sb.append(!l5.getEventReportAddresses().isEmpty());
            sb.append('\n');
            sb.append("Event Report Interval: ");
            sb.append(l5.getEventReportInternal());
            sb.append(" ms\n");
            sb.append("Log Level: ");
            sb.append(formatVodkaLogLevel(l5.getLogLevel()));
            sb.append(" (");
            sb.append(l5.getLogLevel());
            sb.append(")\n");
            sb.append("Log File: ");
            sb.append(l5.getLogName());
            sb.append(".log\n");
            sb.append("Log Max File MB: ");
            sb.append(l5.getLogMaxFileMb());
            sb.append('\n');
        } else {
            int logLevel = getConfig().getLogLevel();
            sb.append("Log Level: ");
            sb.append(formatVodkaLogLevel(logLevel));
            sb.append(" (");
            sb.append(VodkaLogLevel.Companion.normalize(logLevel));
            sb.append(")\n");
        }
        sb.append('\n');
        return sb.toString();
    }

    public static /* synthetic */ void c(VodkaSDK vodkaSDK, c cVar, WebRTCEngine.o oVar) {
        vodkaSDK.getClass();
        vodkaSDK.runCompletion(cVar, new BaseResult(oVar.b(), oVar.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelIceDisconnectedRecovery() {
        synchronized (this.iceRecoveryLock) {
            try {
                ScheduledFuture<?> scheduledFuture = this.iceDisconnectedRecoveryFuture;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    this.iceDisconnectedRecoveryFuture = null;
                }
                this.isIceRecoveryInProgress = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChannelCallback(InterfaceC0785a interfaceC0785a) {
        if (interfaceC0785a == null || this.roomSession.f() != interfaceC0785a) {
            return;
        }
        this.roomSession.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeFileLogTree() {
        P2.d dVar = this.fileLogTree;
        if (dVar != null) {
            dVar.s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closePeerConnection() {
        cancelIceDisconnectedRecovery();
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine == null) {
            return;
        }
        webRTCEngine.c0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchJoinRoomMessage(final SessionDescription sessionDescription) {
        P2.o.g(new Runnable() { // from class: com.garena.android.vodka.z
            @Override // java.lang.Runnable
            public final void run() {
                VodkaSDK.l(VodkaSDK.this, sessionDescription);
            }
        });
    }

    private static String formatVodkaLogLevel(int i5) {
        int normalize = VodkaLogLevel.Companion.normalize(i5);
        return normalize == VodkaLogLevel.Fatal.getValue() ? "Fatal" : normalize == VodkaLogLevel.Error.getValue() ? "Error" : normalize == VodkaLogLevel.Warning.getValue() ? "Warning" : normalize == VodkaLogLevel.Info.getValue() ? "Info" : normalize == VodkaLogLevel.Debug.getValue() ? "Debug" : normalize == VodkaLogLevel.Verbose.getValue() ? "Verbose" : "Warning";
    }

    public static /* synthetic */ void g(VodkaSDK vodkaSDK, LoginResponseResult loginResponseResult, String str, InterfaceC0786b interfaceC0786b) {
        ErrorCode errorCode;
        LoginResponseData loginResponseData;
        vodkaSDK.getClass();
        if (loginResponseResult == null || !loginResponseResult.isSuccess() || (loginResponseData = loginResponseResult.data) == null || TextUtils.isEmpty(loginResponseData.token) || TextUtils.isEmpty(loginResponseResult.data.signalingIP)) {
            if (loginResponseResult == null || (errorCode = loginResponseResult.code) == null) {
                errorCode = ErrorCode.MAJOR_LOGIN_FAILED;
            }
            String str2 = loginResponseResult == null ? "Login response is null" : loginResponseResult.msg;
            O8.a.b("Init failed: %s", new Object[]{P2.f.q(str2)});
            vodkaSDK.notifyInitCallback(interfaceC0786b, errorCode.getCode(), "Init failed: " + str2);
            return;
        }
        LoginResponseData loginResponseData2 = loginResponseResult.data;
        vodkaSDK.roomSession.L(str, loginResponseData2);
        WebRTCEngine webRTCEngine = vodkaSDK.webRTCEngine;
        if (webRTCEngine != null) {
            webRTCEngine.G1(loginResponseData2.netConfigs, loginResponseData2.token, str, vodkaSDK.vodkaConfig.getRegion(), vodkaSDK.vodkaConfig.getAppKey(), vodkaSDK.getSdkVersion(), vodkaSDK.vodkaConfig.getServerUrl());
            N2.b I02 = vodkaSDK.webRTCEngine.I0();
            if (I02 != null) {
                I02.g(loginResponseResult.responseCode, loginResponseResult.durationTime);
            }
        }
        vodkaSDK.updateFileLogConfig(loginResponseData2.netConfigs);
        vodkaSDK.notifyInitCallback(interfaceC0786b, ErrorCode.SUCCESS.getCode(), "Init successful");
    }

    private VodkaNetConfigs getCurrentIceNetConfigs() {
        if (this.roomSession.l() != null) {
            return resolveNetConfigsForCurrentChannel();
        }
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        return (webRTCEngine == null || webRTCEngine.N0() == null) ? new VodkaNetConfigs() : this.webRTCEngine.N0();
    }

    public static synchronized VodkaSDK getInstance() {
        VodkaSDK vodkaSDK;
        synchronized (VodkaSDK.class) {
            try {
                if (instance == null) {
                    instance = new VodkaSDK();
                }
                vodkaSDK = instance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vodkaSDK;
    }

    public static /* synthetic */ void h(final VodkaSDK vodkaSDK, final String str, final InterfaceC0786b interfaceC0786b) {
        final LoginResponseResult loginResponseResult;
        vodkaSDK.getClass();
        try {
            loginResponseResult = vodkaSDK.httpClient.g(str);
        } catch (RuntimeException e5) {
            O8.a.c(e5, "Major login crashed", new Object[0]);
            loginResponseResult = new LoginResponseResult(ErrorCode.MAJOR_LOGIN_FAILED, e5.getMessage());
        }
        P2.o.f(new Runnable() { // from class: com.garena.android.vodka.A
            @Override // java.lang.Runnable
            public final void run() {
                VodkaSDK.g(VodkaSDK.this, loginResponseResult, str, interfaceC0786b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleIceRestartFailure(String str) {
        O8.a.h("ICE restart failed: %s", new Object[]{P2.f.q(str)});
        cancelIceDisconnectedRecovery();
        this.isIceRecoveryInProgress = true;
        scheduleIceDisconnectedRecovery(getCurrentIceNetConfigs().getAudioIceRestartFailureRetryDelayMs());
    }

    private void handleIceTerminalState(PeerConnection.IceConnectionState iceConnectionState) {
        cancelIceDisconnectedRecovery();
        N2.m mVar = this.signalingClient;
        if (mVar == null) {
            O8.a.h("ICE %s unexpectedly but signalingClient is null, skip reconnect.", new Object[]{iceConnectionState});
            return;
        }
        if (mVar.F()) {
            O8.a.h("ICE %s while reconnecting, retrying reconnect.", new Object[]{iceConnectionState});
            closePeerConnection();
            this.signalingClient.R();
        } else {
            if (this.roomSession.i() != ChannelState.CHANNEL_STATE_JOINED) {
                O8.a.a("ICE %s while channel state is %s, skip reconnect.", new Object[]{iceConnectionState, this.roomSession.i()});
                return;
            }
            O8.a.h("ICE %s unexpectedly while joined, triggering reconnect.", new Object[]{iceConnectionState});
            markChannelReconnecting("ICE " + iceConnectionState + " while joined");
            this.signalingClient.B0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleTcpSignalingError(ErrorCode errorCode, String str, boolean z5) {
        if (errorCode == null) {
            errorCode = ErrorCode.INTERNAL_ERROR;
        }
        String q5 = P2.f.q(str);
        if (!z5) {
            O8.a.h("TCP signaling failed without reconnect request: code=%s, message=%s", new Object[]{errorCode, q5});
            return true;
        }
        cancelIceDisconnectedRecovery();
        N2.m mVar = this.signalingClient;
        if (mVar == null) {
            O8.a.h("TCP signaling failed but signaling client is null: code=%s, message=%s", new Object[]{errorCode, q5});
            return false;
        }
        if (mVar.F()) {
            O8.a.h("TCP signaling failed while reconnecting (reconnect already in flight, letting it own the peer connection): code=%s, message=%s", new Object[]{errorCode, q5});
            markChannelReconnecting("TCP signaling failed during reconnect");
            return true;
        }
        O8.a.h("TCP signaling failed, triggering reconnect: code=%s, message=%s", new Object[]{errorCode, q5});
        markChannelReconnecting("TCP signaling failed");
        closePeerConnection();
        mVar.B0();
        return true;
    }

    private static boolean isInvalidVolumeGain(float f5) {
        return Float.isNaN(f5) || Float.isInfinite(f5) || f5 < 0.0f || f5 > MAX_VOLUME_GAIN;
    }

    private boolean isReconnectInProgress() {
        N2.m mVar = this.signalingClient;
        return mVar != null && mVar.F();
    }

    private boolean isRetryableInitialJoinFailure(int i5) {
        return (i5 == ErrorCode.INVALID_PARAMETER.getCode() || i5 == ErrorCode.ERROR_NOT_INIT.getCode() || i5 == ErrorCode.JOIN_CHANNEL_FULL.getCode() || i5 == ErrorCode.JOIN_CHANNEL_ALREADY_CONNECTED.getCode()) ? false : true;
    }

    public static /* synthetic */ void j(VodkaSDK vodkaSDK, BaseResult baseResult) {
        if (vodkaSDK.isSpeakerphonePaused) {
            vodkaSDK.setSpeakerphoneOn(true);
            vodkaSDK.isSpeakerphonePaused = false;
        }
        vodkaSDK.notifyPauseResumeResult(b.RESUME, baseResult);
    }

    public static /* synthetic */ void k(VodkaSDK vodkaSDK, InterfaceC0785a interfaceC0785a, String str) {
        vodkaSDK.getClass();
        try {
            interfaceC0785a.g(str);
        } finally {
            vodkaSDK.closeFileLogTree();
            vodkaSDK.clearChannelCallback(interfaceC0785a);
        }
    }

    public static /* synthetic */ void l(VodkaSDK vodkaSDK, SessionDescription sessionDescription) {
        N2.m mVar = vodkaSDK.signalingClient;
        if (mVar == null) {
            O8.a.h("Signaling client is null, cannot send local SDP", new Object[0]);
        } else {
            mVar.k0(vodkaSDK.roomSession.h(), sessionDescription, true, vodkaSDK.roomSession.j());
        }
    }

    private void leaveRoomForRejoin() {
        N2.m mVar = this.signalingClient;
        this.signalingClient = null;
        reportPendingConnectFailureOnLeave(mVar);
        cancelIceDisconnectedRecovery();
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null) {
            try {
                webRTCEngine.D1();
            } catch (RuntimeException e5) {
                O8.a.i(e5, "leaveRoomForRejoin WebRTC/audio cleanup failed", new Object[0]);
            }
        }
        if (mVar != null) {
            try {
                mVar.t0("leaveRoomForRejoin");
            } catch (RuntimeException e6) {
                O8.a.i(e6, "leaveRoomForRejoin signaling shutdown failed", new Object[0]);
            }
        }
        this.userMicrophoneEnabled = false;
        this.isMicrophonePaused = false;
        this.isSpeakerphonePaused = false;
        this.roomSession.c();
        this.roomSession.H(ChannelState.CHANNEL_STATE_IDLE);
        closeFileLogTree();
    }

    public static /* synthetic */ void m(VodkaSDK vodkaSDK, BaseResult baseResult) {
        vodkaSDK.getClass();
        vodkaSDK.notifyPauseResumeResult(b.PAUSE, baseResult);
    }

    private void markChannelReconnecting(String str) {
        if (this.roomSession.i() == ChannelState.CHANNEL_STATE_JOINED) {
            O8.a.h("[JoinTiming] %s while channel state is JOINED, forcing JOINING", new Object[]{str});
            this.roomSession.H(ChannelState.CHANNEL_STATE_JOINING);
        }
    }

    public static /* synthetic */ void n(VodkaSDK vodkaSDK, InterfaceC0785a interfaceC0785a, Signalingservice.JoinChannelResp joinChannelResp) {
        vodkaSDK.getClass();
        if (interfaceC0785a != null) {
            O8.a.d("[LeaveJoinTiming] join complete", new Object[0]);
            interfaceC0785a.f(joinChannelResp.getChannelId(), joinChannelResp.getChannelInfo().getAccountIdsList());
            interfaceC0785a.h(joinChannelResp.getChannelId(), vodkaSDK.roomSession.b(joinChannelResp.getChannelInfo()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyChannelError(ErrorCode errorCode, String str) {
        if (errorCode == null) {
            errorCode = ErrorCode.INTERNAL_ERROR;
        }
        notifyChannelError(errorCode.getCode(), str);
    }

    private void notifyInitCallback(final InterfaceC0786b interfaceC0786b, final int i5, final String str) {
        if (interfaceC0786b == null) {
            return;
        }
        P2.o.f(new Runnable() { // from class: com.garena.android.vodka.y
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC0786b.this.a(i5, str);
            }
        });
    }

    private void notifyMicrophoneStateToSignaling(boolean z5) {
        N2.m mVar = this.signalingClient;
        if (mVar != null) {
            try {
                mVar.n0(z5);
            } catch (RuntimeException e5) {
                O8.a.i(e5, "Failed to send microphone state", new Object[0]);
            }
            if (z5) {
                return;
            }
            onSpeakingStop();
            onSignalingSpeakingStop();
        }
    }

    private void notifyMuteUserCallback(final InterfaceC0787c interfaceC0787c, final boolean z5, final String str) {
        if (interfaceC0787c != null) {
            P2.o.f(new Runnable() { // from class: com.garena.android.vodka.k
                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC0787c.this.a(z5, str);
                }
            });
        }
    }

    private void notifyPauseResumeResult(final b bVar, final BaseResult baseResult) {
        final InterfaceC0785a f5 = this.roomSession.f();
        if (f5 != null) {
            P2.o.f(new Runnable() { // from class: com.garena.android.vodka.f
                @Override // java.lang.Runnable
                public final void run() {
                    VodkaSDK.p(VodkaSDK.b.this, f5, baseResult);
                }
            });
        }
    }

    private void notifyPcmDumpUploadStatus(final InterfaceC0788d interfaceC0788d, final InterfaceC0788d.a aVar, final String str) {
        if (interfaceC0788d == null) {
            return;
        }
        P2.o.f(new Runnable() { // from class: com.garena.android.vodka.v
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC0788d.this.a(aVar, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyPendingMuteUserCallback(boolean z5, String str) {
        InterfaceC0787c interfaceC0787c = this.pendingMuteUserCallback;
        this.pendingMuteUserCallback = null;
        notifyMuteUserCallback(interfaceC0787c, z5, str);
    }

    private void notifySpeakerMuteStateToSignaling() {
        WebRTCEngine webRTCEngine;
        N2.m mVar = this.signalingClient;
        if (mVar == null || (webRTCEngine = this.webRTCEngine) == null) {
            return;
        }
        try {
            mVar.o0(webRTCEngine.w1());
        } catch (RuntimeException e5) {
            O8.a.i(e5, "Failed to send speaker mute state", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onConnectFailed(final int i5, final String str) {
        N2.m mVar = this.signalingClient;
        if (mVar == null || !mVar.F()) {
            P2.o.f(new Runnable() { // from class: com.garena.android.vodka.w
                @Override // java.lang.Runnable
                public final void run() {
                    VodkaSDK.r(VodkaSDK.this, i5, str);
                }
            });
        } else {
            closePeerConnection();
            this.signalingClient.R();
        }
    }

    private void onConnectSuccess() {
        final Signalingservice.JoinChannelResp k5 = this.roomSession.k();
        if (this.roomSession.w()) {
            if (k5 == null) {
                O8.a.b("Join TCP flag is set but join response is null", new Object[0]);
                this.roomSession.K(false);
                this.signalingCallback.n(ErrorCode.JOIN_CHANNEL_FAILED, "Join response is null");
                return;
            }
            O8.a.d("Joined room successfully, channelId: %s, members: %s", new Object[]{k5.getChannelId(), k5.getChannelInfo().getAccountIdsList()});
            this.roomSession.H(ChannelState.CHANNEL_STATE_JOINED);
            WebRTCEngine webRTCEngine = this.webRTCEngine;
            N2.b I02 = webRTCEngine != null ? webRTCEngine.I0() : null;
            if (I02 != null) {
                I02.e(k5.getChannelId(), 0, this.roomSession.d(SystemClock.elapsedRealtime()));
            }
            if (this.webRTCEngine != null) {
                N2.m mVar = this.signalingClient;
                boolean z5 = mVar != null && mVar.F();
                boolean z6 = this.userMicrophoneEnabled;
                if (z5) {
                    final WebRTCEngine webRTCEngine2 = this.webRTCEngine;
                    final N2.m mVar2 = this.signalingClient;
                    webRTCEngine2.E1(resolveNetConfigsForCurrentChannel(), z6, z6 ? new WebRTCEngine.n() { // from class: com.garena.android.vodka.s
                        @Override // com.garena.android.vodka.engine.WebRTCEngine.n
                        public final void a(WebRTCEngine.o oVar) {
                            VodkaSDK.this.onReconnectMicrophoneRestoreResult(webRTCEngine2, mVar2, oVar);
                        }
                    } : null);
                } else {
                    this.webRTCEngine.C1(resolveNetConfigsForCurrentChannel());
                }
                if (z5) {
                    notifySpeakerMuteStateToSignaling();
                    this.signalingClient.r0(this.roomSession.s(), this.roomSession.y());
                }
            }
            this.roomSession.K(false);
            N2.m mVar3 = this.signalingClient;
            if (mVar3 != null && mVar3.F()) {
                this.signalingClient.S();
            }
            final InterfaceC0785a f5 = this.roomSession.f();
            P2.o.f(new Runnable() { // from class: com.garena.android.vodka.t
                @Override // java.lang.Runnable
                public final void run() {
                    VodkaSDK.n(VodkaSDK.this, f5, k5);
                }
            });
        }
    }

    private void onIceConnected() {
        cancelIceDisconnectedRecovery();
        synchronized (this.iceRecoveryLock) {
            this.iceRestartAttempts = 0;
            this.isIceRecoveryInProgress = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onIceDisconnectedRecoveryTimeout() {
        int i5;
        boolean z5;
        synchronized (this.iceRecoveryLock) {
            this.iceDisconnectedRecoveryFuture = null;
        }
        if (shouldRecoverDisconnectedIce()) {
            this.isIceRecoveryInProgress = true;
            this.webRTCEngine.F1();
            VodkaNetConfigs currentIceNetConfigs = getCurrentIceNetConfigs();
            int audioIceMaxRestartAttempts = currentIceNetConfigs.getAudioIceMaxRestartAttempts();
            synchronized (this.iceRecoveryLock) {
                i5 = this.iceRestartAttempts;
                if (i5 >= audioIceMaxRestartAttempts) {
                    z5 = true;
                } else {
                    i5++;
                    this.iceRestartAttempts = i5;
                    z5 = false;
                }
            }
            if (z5) {
                triggerReconnectAfterIceRestartFailure("ICE restart attempts exhausted");
                return;
            }
            O8.a.h("ICE still not connected after grace period, state=%s, starting ICE restart attempt %d/%d", new Object[]{this.latestIceConnectionState, Integer.valueOf(i5), Integer.valueOf(audioIceMaxRestartAttempts)});
            this.webRTCEngine.Y1();
            scheduleIceDisconnectedRecovery(currentIceNetConfigs.getAudioIceRestartRecoveryTimeoutMs());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onReconnectMicrophoneRestoreResult(WebRTCEngine webRTCEngine, N2.m mVar, WebRTCEngine.o oVar) {
        if (this.webRTCEngine != webRTCEngine || this.signalingClient != mVar || this.roomSession.i() != ChannelState.CHANNEL_STATE_JOINED) {
            O8.a.a("Ignore stale microphone restore result after reconnect", new Object[0]);
            return;
        }
        if (oVar != null && oVar.d()) {
            this.isMicrophonePaused = false;
            notifyMicrophoneStateToSignaling(true);
            return;
        }
        notifyMicrophoneStateToSignaling(false);
        notifyChannelError(oVar == null ? ErrorCode.INTERNAL_ERROR.getCode() : oVar.b(), "Failed to restore microphone after reconnect: " + (oVar == null ? "Unknown microphone restore failure" : oVar.c()));
    }

    public static /* synthetic */ void p(b bVar, InterfaceC0785a interfaceC0785a, BaseResult baseResult) {
        if (bVar == b.PAUSE) {
            interfaceC0785a.j(baseResult);
        } else {
            interfaceC0785a.e(baseResult);
        }
    }

    private VodkaNetConfigs prepareNetConfigsForChannelEnv(ChannelEnvType channelEnvType) {
        VodkaNetConfigs resolveNetConfigsForChannelEnv = resolveNetConfigsForChannelEnv(channelEnvType);
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null) {
            webRTCEngine.d1(resolveNetConfigsForChannelEnv);
        }
        return resolveNetConfigsForChannelEnv;
    }

    public static /* synthetic */ void q(VodkaSDK vodkaSDK, SessionDescription sessionDescription) {
        N2.m mVar = vodkaSDK.signalingClient;
        if (mVar == null) {
            vodkaSDK.handleIceRestartFailure("Signaling client is null when sending ICE restart SDP");
        } else {
            mVar.D0(sessionDescription);
        }
    }

    public static /* synthetic */ void r(VodkaSDK vodkaSDK, int i5, String str) {
        InterfaceC0785a f5 = vodkaSDK.roomSession.f();
        if (f5 != null) {
            f5.i(i5, str);
        }
    }

    private void reportPendingConnectFailureOnLeave(N2.m mVar) {
        if (mVar == null) {
            return;
        }
        if (mVar.F()) {
            mVar.b0();
        } else {
            if (this.webRTCEngine == null || !this.isIceRecoveryInProgress) {
                return;
            }
            this.webRTCEngine.O1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetJoinGate() {
        synchronized (this.joinGateLock) {
            this.isTcpReadyForJoin = false;
            this.pendingLocalSdp = null;
        }
    }

    private VodkaNetConfigs resolveNetConfigsForChannelEnv(ChannelEnvType channelEnvType) {
        VodkaNetConfigs copy = this.roomSession.l().copy();
        copy.applyChannelEnvType(channelEnvType);
        return copy;
    }

    private VodkaNetConfigs resolveNetConfigsForCurrentChannel() {
        return resolveNetConfigsForChannelEnv(this.roomSession.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean retryInitialJoinFailureIfNeeded(int i5, String str) {
        N2.m mVar = this.signalingClient;
        if (mVar == null || mVar.F() || this.roomSession.i() != ChannelState.CHANNEL_STATE_JOINING || !isRetryableInitialJoinFailure(i5)) {
            return false;
        }
        O8.a.h("Initial join failed, triggering reconnect. resultCode=%d, message=%s", new Object[]{Integer.valueOf(i5), P2.f.q(str)});
        closePeerConnection();
        this.signalingClient.B0();
        return true;
    }

    private void runCompletion(c cVar, BaseResult baseResult) {
        if (cVar != null) {
            cVar.a(baseResult);
        }
    }

    private void scheduleIceDisconnectedRecovery(long j5) {
        synchronized (this.iceRecoveryLock) {
            try {
                ScheduledFuture<?> scheduledFuture = this.iceDisconnectedRecoveryFuture;
                if (scheduledFuture == null || scheduledFuture.isDone()) {
                    this.iceDisconnectedRecoveryFuture = P2.o.h(new Runnable() { // from class: com.garena.android.vodka.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            VodkaSDK.this.onIceDisconnectedRecoveryTimeout();
                        }
                    }, j5, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean shouldRecoverDisconnectedIce() {
        PeerConnection.IceConnectionState iceConnectionState = this.latestIceConnectionState;
        if (iceConnectionState != PeerConnection.IceConnectionState.DISCONNECTED && iceConnectionState != PeerConnection.IceConnectionState.CHECKING && iceConnectionState != PeerConnection.IceConnectionState.FAILED) {
            O8.a.a("Skip ICE disconnected recovery, current ICE state is %s", new Object[]{iceConnectionState});
            return false;
        }
        ChannelState i5 = this.roomSession.i();
        if (i5 != ChannelState.CHANNEL_STATE_JOINED && !this.roomSession.w()) {
            O8.a.a("Skip ICE disconnected recovery, channel state is %s, joinedTcpFlag=%s", new Object[]{i5, Boolean.valueOf(this.roomSession.w())});
            return false;
        }
        N2.m mVar = this.signalingClient;
        if (mVar == null) {
            O8.a.h("Skip ICE disconnected recovery, signaling client is null", new Object[0]);
            return false;
        }
        if (mVar.F()) {
            O8.a.a("Skip ICE disconnected recovery, reconnect is already running", new Object[0]);
            return false;
        }
        if (this.webRTCEngine != null) {
            return true;
        }
        O8.a.h("Skip ICE disconnected recovery, WebRTCEngine is null", new Object[0]);
        return false;
    }

    private boolean startIceRecoveryImmediately() {
        cancelIceDisconnectedRecovery();
        if (!shouldRecoverDisconnectedIce()) {
            return false;
        }
        onIceDisconnectedRecoveryTimeout();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startParallelPeerConnectionInit(N2.m mVar) {
        if (this.signalingClient != mVar) {
            O8.a.h("[JoinTiming] parallel-join: session changed before PC init ran, aborting", new Object[0]);
            return;
        }
        ChannelState i5 = this.roomSession.i();
        if (i5 != ChannelState.CHANNEL_STATE_JOINING && (!mVar.F() || i5 != ChannelState.CHANNEL_STATE_JOINED)) {
            O8.a.h("[JoinTiming] parallel-join: channel no longer JOINING (state=%s), aborting", new Object[]{i5});
            return;
        }
        if (this.webRTCEngine == null) {
            O8.a.h("[JoinTiming] parallel-join: webRTCEngine is null, skip parallel PC init", new Object[0]);
            return;
        }
        O8.a.d("[JoinTiming] parallel-join: starting PC init in parallel with TCP", new Object[0]);
        this.webRTCEngine.q2(mVar.F());
        this.webRTCEngine.k0();
        this.webRTCEngine.g0();
        this.webRTCEngine.i0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncStatsMemberCount() {
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null) {
            webRTCEngine.B2(this.roomSession.o().size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void triggerReconnectAfterIceRestartFailure(String str) {
        N2.m mVar = this.signalingClient;
        if (mVar == null) {
            O8.a.h("Cannot fallback to full reconnect because signaling client is null, reason=%s", new Object[]{str});
            return;
        }
        O8.a.h("Triggering full reconnect, reason=%s", new Object[]{str});
        this.isIceRecoveryInProgress = false;
        markChannelReconnecting(str);
        closePeerConnection();
        mVar.B0();
    }

    private void updateFileLogConfig(VodkaNetConfigs vodkaNetConfigs) {
        if (this.fileLogTree == null) {
            return;
        }
        this.fileLogTree.G(VodkaLogLevel.Companion.mapVodkaLogLevelToAndroid(vodkaNetConfigs.getLogLevel()));
        this.fileLogTree.H(vodkaNetConfigs.getLogName());
        this.fileLogTree.I(vodkaNetConfigs.getLogMaxFileMb());
        O8.a.a("File log config: name=%s, max MB=%d, logLevel=%d", new Object[]{vodkaNetConfigs.getLogName(), Integer.valueOf(vodkaNetConfigs.getLogMaxFileMb()), Integer.valueOf(vodkaNetConfigs.getLogLevel())});
    }

    private static String valueOrEmpty(String str) {
        return str == null ? "" : str;
    }

    public boolean cancelPcmDumpUploadFiles() {
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null) {
            return webRTCEngine.U();
        }
        O8.a.h("WebRTCEngine is null, cannot cancel PCM dump upload", new Object[0]);
        return false;
    }

    public boolean deletePcmDumpFiles() {
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null) {
            return webRTCEngine.r0();
        }
        O8.a.h("WebRTCEngine is null, cannot delete PCM dump files", new Object[0]);
        return false;
    }

    public boolean dumpThreadStates(String str) {
        return VodkaNativeDiagnostics.a(str);
    }

    public String getAlgorithmInfo() {
        if (this.webRTCEngine == null) {
            return "VodkaSDK not initialized.";
        }
        String buildSdkRuntimeInfo = buildSdkRuntimeInfo();
        String C02 = this.webRTCEngine.C0();
        if (TextUtils.isEmpty(C02)) {
            return buildSdkRuntimeInfo;
        }
        return buildSdkRuntimeInfo + "\n" + C02;
    }

    public TrafficStats getAverageTrafficStats() {
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        return webRTCEngine == null ? new TrafficStats(0L, 0L) : new TrafficStats(webRTCEngine.F0(), this.webRTCEngine.E0());
    }

    @Override // M2.InterfaceC0272g
    public String getBindAccountId() {
        return this.roomSession.e();
    }

    public VodkaConfig getConfig() {
        if (this.vodkaConfig == null) {
            this.vodkaConfig = new VodkaConfig.Builder().build();
        }
        return this.vodkaConfig;
    }

    public String getCurrentChannelId() {
        return this.roomSession.h();
    }

    public List<String> getCurrentMemberIds() {
        return this.roomSession.n();
    }

    public List<MemberInfo> getCurrentMemberList() {
        return this.roomSession.o();
    }

    public Map<String, String> getEffectiveJoinRoomParams() {
        return this.effectiveJoinRoomParams;
    }

    public String getSdkVersion() {
        return "0.5.4";
    }

    public String getVoiceServerIp() {
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null) {
            return webRTCEngine.U0();
        }
        return null;
    }

    public int getVoiceServerPort() {
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null) {
            return webRTCEngine.V0();
        }
        return 0;
    }

    public void init(Context context, VodkaConfig vodkaConfig) {
        if (context == null) {
            O8.a.b("init failed: context is null", new Object[0]);
            return;
        }
        if (vodkaConfig == null) {
            vodkaConfig = new VodkaConfig.Builder().build();
        }
        this.vodkaConfig = vodkaConfig;
        this.httpClient = new N2.c(vodkaConfig, getSdkVersion());
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        if (O8.a.g() == 0) {
            int mapVodkaLogLevelToAndroid = VodkaLogLevel.Companion.mapVodkaLogLevelToAndroid(vodkaConfig.getLogLevel());
            try {
                P2.d dVar = new P2.d(context, mapVodkaLogLevelToAndroid);
                this.fileLogTree = dVar;
                O8.a.e(dVar);
                if (vodkaConfig.isDebug()) {
                    d.c cVar = new d.c(mapVodkaLogLevelToAndroid);
                    this.debugLogTree = cVar;
                    O8.a.e(cVar);
                }
            } catch (RuntimeException e5) {
                O8.a.i(e5, "Failed to initialize file logger", new Object[0]);
            }
        }
        O8.a.d("Init vodka(%s) with log level: %s", new Object[]{getSdkVersion(), Integer.valueOf(vodkaConfig.getLogLevel())});
        if (this.webRTCEngine == null) {
            try {
                WebRTCEngine webRTCEngine = new WebRTCEngine(context);
                this.webRTCEngine = webRTCEngine;
                webRTCEngine.m2(this);
                this.webRTCEngine.k2(this);
            } catch (RuntimeException e6) {
                O8.a.c(e6, "Failed to initialize WebRTCEngine", new Object[0]);
                this.webRTCEngine = null;
            }
        }
        WebRTCEngine webRTCEngine2 = this.webRTCEngine;
        if (webRTCEngine2 != null) {
            webRTCEngine2.h2(new WebRTCEngine.l() { // from class: com.garena.android.vodka.o
                @Override // com.garena.android.vodka.engine.WebRTCEngine.l
                public final String get() {
                    return VodkaSDK.this.getCurrentChannelId();
                }
            });
            this.webRTCEngine.f2(new WebRTCEngine.j() { // from class: com.garena.android.vodka.p
                @Override // com.garena.android.vodka.engine.WebRTCEngine.j
                public final String get() {
                    return VodkaSDK.this.getBindAccountId();
                }
            });
        }
    }

    @Override // M2.InterfaceC0272g
    public boolean isEventReportEnabled() {
        return this.roomSession.v();
    }

    public boolean isMicTouchDetectorSupported() {
        try {
            return PeerConnectionFactory.isMicTouchDetectorSupported();
        } catch (RuntimeException | UnsatisfiedLinkError e5) {
            O8.a.i(e5, "Failed to query Mic Touch Detector support", new Object[0]);
            return false;
        }
    }

    public boolean isMicrophoneEnabled() {
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        return webRTCEngine != null && webRTCEngine.n1();
    }

    public boolean isPcmDumpEnable() {
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        return webRTCEngine != null && webRTCEngine.q1();
    }

    public boolean isPcmDumpFilesExist() {
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        return webRTCEngine != null && webRTCEngine.r1();
    }

    @Override // M2.InterfaceC0272g
    public boolean isReportEnabled() {
        return this.roomSession.x();
    }

    public boolean isSpeakerphoneOn() {
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        return (webRTCEngine == null || webRTCEngine.w1()) ? false : true;
    }

    public void joinRoom(String str, ChannelType channelType, ChannelEnvType channelEnvType, InterfaceC0785a interfaceC0785a) {
        WebRTCEngine webRTCEngine;
        if (channelEnvType == null) {
            channelEnvType = ChannelEnvType.SIMPLE;
        }
        O8.a.d("[LeaveJoinTiming] join begin, channelId=%s", new Object[]{str});
        O8.a.d("Joining room: %s, channelType: %s, channelEnvType: %s", new Object[]{str, channelType, channelEnvType});
        if (this.httpClient == null || (webRTCEngine = this.webRTCEngine) == null || !webRTCEngine.e1()) {
            O8.a.b("VodkaSDK is not fully initialized, cannot join room.", new Object[0]);
            this.signalingCallback.d(new BaseResult(ErrorCode.ERROR_NOT_INIT.getCode(), "VodkaSDK not initialized."), null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            O8.a.b("Room ID is empty, cannot join room.", new Object[0]);
            this.signalingCallback.d(new BaseResult(ErrorCode.INVALID_PARAMETER.getCode(), "Room ID is empty."), null);
            return;
        }
        if (!this.roomSession.u()) {
            O8.a.b("Signaling parameters are not set. Please login first before joining a room.", new Object[0]);
            this.signalingCallback.d(new BaseResult(ErrorCode.ERROR_NOT_INIT.getCode(), "Signaling parameters are not set. Please login first."), null);
            return;
        }
        synchronized (this.joinLeaveLock) {
            try {
                ChannelState i5 = this.roomSession.i();
                ChannelState channelState = ChannelState.CHANNEL_STATE_JOINING;
                if (i5 != channelState) {
                    if (i5 == ChannelState.CHANNEL_STATE_JOINED) {
                    }
                    if (i5 != ChannelState.CHANNEL_STATE_JOINED || i5 == channelState || this.signalingClient != null) {
                        O8.a.d("[LeaveJoinTiming] auto-leave before join, oldChannelId=%s", new Object[]{this.roomSession.h()});
                        leaveRoomForRejoin();
                    }
                    this.roomSession.H(channelState);
                    this.roomSession.z(SystemClock.elapsedRealtime());
                    this.roomSession.E(interfaceC0785a);
                    VodkaNetConfigs prepareNetConfigsForChannelEnv = prepareNetConfigsForChannelEnv(channelEnvType);
                    this.effectiveJoinRoomParams = prepareNetConfigsForChannelEnv.toConfigValueMap();
                    this.signalingClient = new N2.m(this.roomSession.q(), this.roomSession.r(), this.roomSession.m(), prepareNetConfigsForChannelEnv, this.signalingCallback, str, this.webRTCEngine.I0());
                    this.roomSession.G(str);
                    this.roomSession.I(channelType);
                    this.roomSession.F(channelEnvType);
                    resetJoinGate();
                    final N2.m mVar = this.signalingClient;
                    Objects.requireNonNull(mVar);
                    P2.o.g(new Runnable() { // from class: com.garena.android.vodka.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            N2.m.this.o();
                        }
                    });
                    P2.o.g(new Runnable() { // from class: com.garena.android.vodka.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            VodkaSDK.this.startParallelPeerConnectionInit(mVar);
                        }
                    });
                }
                if (TextUtils.equals(str, this.roomSession.h())) {
                    O8.a.d("[LeaveJoinTiming] duplicate join ignored, channelId=%s", new Object[]{str});
                    return;
                }
                if (i5 != ChannelState.CHANNEL_STATE_JOINED) {
                }
                O8.a.d("[LeaveJoinTiming] auto-leave before join, oldChannelId=%s", new Object[]{this.roomSession.h()});
                leaveRoomForRejoin();
                this.roomSession.H(channelState);
                this.roomSession.z(SystemClock.elapsedRealtime());
                this.roomSession.E(interfaceC0785a);
                VodkaNetConfigs prepareNetConfigsForChannelEnv2 = prepareNetConfigsForChannelEnv(channelEnvType);
                this.effectiveJoinRoomParams = prepareNetConfigsForChannelEnv2.toConfigValueMap();
                this.signalingClient = new N2.m(this.roomSession.q(), this.roomSession.r(), this.roomSession.m(), prepareNetConfigsForChannelEnv2, this.signalingCallback, str, this.webRTCEngine.I0());
                this.roomSession.G(str);
                this.roomSession.I(channelType);
                this.roomSession.F(channelEnvType);
                resetJoinGate();
                final N2.m mVar2 = this.signalingClient;
                Objects.requireNonNull(mVar2);
                P2.o.g(new Runnable() { // from class: com.garena.android.vodka.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        N2.m.this.o();
                    }
                });
                P2.o.g(new Runnable() { // from class: com.garena.android.vodka.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        VodkaSDK.this.startParallelPeerConnectionInit(mVar2);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void leaveRoom() {
        final String h5;
        N2.m mVar;
        final InterfaceC0785a interfaceC0785a;
        boolean z5 = true;
        synchronized (this.joinLeaveLock) {
            try {
                ChannelState i5 = this.roomSession.i();
                ChannelState channelState = ChannelState.CHANNEL_STATE_LEAVING;
                if (i5 == channelState) {
                    O8.a.a("leaveRoom called while leave is already in progress", new Object[0]);
                    return;
                }
                if (i5 != ChannelState.CHANNEL_STATE_IDLE) {
                    O8.a.d("[LeaveJoinTiming] leave begin, channelId=%s", new Object[]{this.roomSession.h()});
                    N2.m mVar2 = this.signalingClient;
                    this.signalingClient = null;
                    this.roomSession.H(channelState);
                    mVar = mVar2;
                    interfaceC0785a = null;
                    h5 = null;
                } else {
                    O8.a.a("leaveRoom called but channelState is IDLE, just callback onLeaveChannel", new Object[0]);
                    InterfaceC0785a f5 = this.roomSession.f();
                    h5 = this.roomSession.h();
                    mVar = null;
                    interfaceC0785a = f5;
                    z5 = false;
                }
                if (!z5) {
                    if (interfaceC0785a != null) {
                        P2.o.f(new Runnable() { // from class: com.garena.android.vodka.l
                            @Override // java.lang.Runnable
                            public final void run() {
                                VodkaSDK.k(VodkaSDK.this, interfaceC0785a, h5);
                            }
                        });
                        return;
                    } else {
                        closeFileLogTree();
                        return;
                    }
                }
                reportPendingConnectFailureOnLeave(mVar);
                WebRTCEngine webRTCEngine = this.webRTCEngine;
                if (webRTCEngine != null) {
                    try {
                        webRTCEngine.D1();
                    } catch (RuntimeException e5) {
                        O8.a.i(e5, "leaveRoom WebRTC/audio cleanup failed", new Object[0]);
                    }
                }
                if (mVar != null) {
                    try {
                        mVar.K();
                    } catch (RuntimeException e6) {
                        O8.a.i(e6, "leaveRoom signaling failed", new Object[0]);
                        mVar.t0("leaveRoom signaling failed");
                        this.signalingCallback.l(mVar);
                    }
                } else {
                    this.signalingCallback.l(null);
                }
                this.isMicrophonePaused = false;
                this.isSpeakerphonePaused = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void login(final String str, final InterfaceC0786b interfaceC0786b) {
        if (this.httpClient == null) {
            O8.a.h("login failed: SDK not initialized", new Object[0]);
            notifyInitCallback(interfaceC0786b, ErrorCode.ERROR_NOT_INIT.getCode(), "VodkaSDK not initialized");
        } else if (!TextUtils.isEmpty(str)) {
            P2.o.g(new Runnable() { // from class: com.garena.android.vodka.q
                @Override // java.lang.Runnable
                public final void run() {
                    VodkaSDK.h(VodkaSDK.this, str, interfaceC0786b);
                }
            });
        } else {
            O8.a.h("login failed: accountId is empty", new Object[0]);
            notifyInitCallback(interfaceC0786b, ErrorCode.INVALID_PARAMETER.getCode(), "accountId is empty");
        }
    }

    public void micControl(boolean z5) {
        O8.a.a("VodkaSdk MicControl: microphone enable=%s", new Object[]{Boolean.valueOf(z5)});
        ChannelState i5 = this.roomSession.i();
        ChannelState channelState = ChannelState.CHANNEL_STATE_JOINED;
        if (i5 == channelState || isReconnectInProgress()) {
            this.userMicrophoneEnabled = z5;
        }
        if (this.roomSession.i() != channelState) {
            O8.a.h("Channel is not connected, cannot micControl to %s", new Object[]{Boolean.valueOf(z5)});
        } else {
            O8.a.a("Set microphone enabled: %b", new Object[]{Boolean.valueOf(z5)});
            applyMicrophoneStateToPeerConnection(z5, null);
        }
    }

    public void muteUser(List<String> list, boolean z5, InterfaceC0787c interfaceC0787c) {
        if (this.roomSession.i() != ChannelState.CHANNEL_STATE_JOINED) {
            O8.a.h("Channel is not connected, cannot mute/unmute users", new Object[0]);
            notifyMuteUserCallback(interfaceC0787c, false, "Channel is not connected");
            return;
        }
        N2.m mVar = this.signalingClient;
        if (mVar == null) {
            O8.a.h("Signaling client is null, cannot mute/unmute users", new Object[0]);
            notifyMuteUserCallback(interfaceC0787c, false, "Signaling client is unavailable");
            return;
        }
        try {
            this.pendingMuteUserCallback = interfaceC0787c;
            if (z5 ? mVar.M(list) : mVar.C0(list)) {
                return;
            }
            this.pendingMuteUserCallback = null;
            notifyMuteUserCallback(interfaceC0787c, false, "Failed to send mute request");
        } catch (RuntimeException e5) {
            this.pendingMuteUserCallback = null;
            O8.a.i(e5, "Failed to send mute/unmute request", new Object[0]);
            notifyMuteUserCallback(interfaceC0787c, false, "Failed to send mute request");
        }
    }

    @Override // M2.I
    public void onAddRemoteStream(MediaStream mediaStream) {
    }

    @Override // M2.I
    public void onIceCandidate(IceCandidate iceCandidate) {
        if (iceCandidate == null) {
            O8.a.h("Ignore null local ICE candidate", new Object[0]);
            return;
        }
        N2.m mVar = this.signalingClient;
        if (mVar == null) {
            O8.a.h("Signaling client is null, cannot send ICE candidate", new Object[0]);
        } else {
            mVar.i0(iceCandidate);
        }
    }

    @Override // M2.I
    public void onIceRestartSdpSetSuccess(final SessionDescription sessionDescription) {
        if (sessionDescription == null || TextUtils.isEmpty(sessionDescription.description)) {
            handleIceRestartFailure("ICE restart SDP is empty after set success");
        } else {
            P2.o.g(new Runnable() { // from class: com.garena.android.vodka.h
                @Override // java.lang.Runnable
                public final void run() {
                    VodkaSDK.q(VodkaSDK.this, sessionDescription);
                }
            });
        }
    }

    @Override // M2.I
    public void onLocalSdpCreateFailure(String str) {
        this.signalingCallback.n(ErrorCode.JOIN_CHANNEL_LOCAL_SDP_CREATE_FAILED, "Failed to create local SDP: " + str);
    }

    @Override // M2.I
    public void onLocalSdpSetFailure(String str) {
        this.signalingCallback.n(ErrorCode.JOIN_CHANNEL_LOCAL_SDP_SET_FAILED, "Failed to set local SDP: " + str);
    }

    @Override // M2.I
    public void onLocalSdpSetSuccess(SessionDescription sessionDescription) {
        boolean z5;
        if (sessionDescription == null || TextUtils.isEmpty(sessionDescription.description)) {
            this.signalingCallback.n(ErrorCode.JOIN_CHANNEL_LOCAL_SDP_SET_FAILED, "Local SDP is empty after set success");
            return;
        }
        synchronized (this.joinGateLock) {
            try {
                z5 = this.isTcpReadyForJoin;
                if (!z5) {
                    this.pendingLocalSdp = sessionDescription;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z5) {
            O8.a.d("[JoinTiming] parallel-join: offer set, waiting for TCP", new Object[0]);
        } else {
            O8.a.d("[JoinTiming] parallel-join: offer set, TCP was already ready — sending immediately", new Object[0]);
            dispatchJoinRoomMessage(sessionDescription);
        }
    }

    @Override // M2.I
    public void onRemoveRemoteStream() {
    }

    @Override // M2.I
    public void onSignalingSpeakingStart() {
        N2.m mVar = this.signalingClient;
        if (mVar != null) {
            mVar.y0(true, this.roomSession.t());
        }
    }

    @Override // M2.I
    public void onSignalingSpeakingStop() {
        N2.m mVar = this.signalingClient;
        if (mVar != null) {
            mVar.y0(false, this.roomSession.t());
        }
    }

    @Override // M2.I
    public void onSpeakingStart() {
        final InterfaceC0785a f5 = this.roomSession.f();
        if (f5 != null) {
            P2.o.f(new Runnable() { // from class: com.garena.android.vodka.r
                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC0785a.this.onSpeakingStart();
                }
            });
        }
    }

    @Override // M2.I
    public void onSpeakingStop() {
        final InterfaceC0785a f5 = this.roomSession.f();
        if (f5 != null) {
            P2.o.f(new Runnable() { // from class: com.garena.android.vodka.u
                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC0785a.this.onSpeakingStop();
                }
            });
        }
    }

    @Override // M2.I
    public void onStatusChanged(PeerConnection.IceConnectionState iceConnectionState) {
        O8.a.d("WebRTC status changed: %s", new Object[]{iceConnectionState});
        this.latestIceConnectionState = iceConnectionState;
        if (iceConnectionState == PeerConnection.IceConnectionState.CONNECTED) {
            onIceConnected();
            onConnectSuccess();
            return;
        }
        if (iceConnectionState == PeerConnection.IceConnectionState.COMPLETED) {
            onIceConnected();
            return;
        }
        if (iceConnectionState == PeerConnection.IceConnectionState.FAILED) {
            if (startIceRecoveryImmediately()) {
                return;
            }
            cancelIceDisconnectedRecovery();
            handleIceTerminalState(iceConnectionState);
            return;
        }
        if (iceConnectionState == PeerConnection.IceConnectionState.DISCONNECTED) {
            O8.a.a("ICE DISCONNECTED is transient, schedule recovery watchdog.", new Object[0]);
            scheduleIceDisconnectedRecovery(getCurrentIceNetConfigs().getAudioIceDisconnectedGracePeriodMs());
        } else if (iceConnectionState == PeerConnection.IceConnectionState.CLOSED) {
            cancelIceDisconnectedRecovery();
            handleIceTerminalState(iceConnectionState);
        }
    }

    public int pauseChannel() {
        if (this.roomSession.i() != ChannelState.CHANNEL_STATE_JOINED) {
            O8.a.h("Channel is not connected, cannot pauseChannel", new Object[0]);
            BaseResult baseResult = new BaseResult(ErrorCode.INVALID_STATE.getCode(), "Channel is not connected, cannot pauseChannel");
            notifyPauseResumeResult(b.PAUSE, baseResult);
            return baseResult.getResultCode();
        }
        boolean isMicrophoneEnabled = isMicrophoneEnabled();
        if (isMicrophoneEnabled) {
            this.isMicrophonePaused = true;
            applyMicrophoneStateToPeerConnection(false, new c() { // from class: com.garena.android.vodka.m
                @Override // com.garena.android.vodka.VodkaSDK.c
                public final void a(BaseResult baseResult2) {
                    VodkaSDK.m(VodkaSDK.this, baseResult2);
                }
            });
        }
        if (isSpeakerphoneOn()) {
            setSpeakerphoneOn(false);
            this.isSpeakerphonePaused = true;
        }
        if (!isMicrophoneEnabled) {
            notifyPauseResumeResult(b.PAUSE, new BaseResult());
        }
        return 0;
    }

    @Override // M2.InterfaceC0272g
    public void reportMetrics(float f5, float f6, float f7, float f8) {
        N2.m mVar = this.signalingClient;
        if (mVar != null) {
            try {
                mVar.a0(f5, f6, f7, f8);
            } catch (RuntimeException e5) {
                O8.a.i(e5, "Failed to report metrics", new Object[0]);
            }
        }
    }

    public void reportUser(List<String> list) {
        if (this.roomSession.i() != ChannelState.CHANNEL_STATE_JOINED) {
            O8.a.h("Channel is not connected, cannot reportUser", new Object[0]);
            return;
        }
        N2.m mVar = this.signalingClient;
        if (mVar == null) {
            O8.a.h("Signaling client is null, cannot reportUser", new Object[0]);
            return;
        }
        try {
            mVar.d0(list);
        } catch (RuntimeException e5) {
            O8.a.i(e5, "Failed to report user", new Object[0]);
        }
    }

    public int resumeChannel() {
        if (this.roomSession.i() != ChannelState.CHANNEL_STATE_JOINED) {
            O8.a.h("Channel is not connected, cannot resumeChannel", new Object[0]);
            BaseResult baseResult = new BaseResult(ErrorCode.INVALID_STATE.getCode(), "Channel is not connected, cannot resumeChannel");
            notifyPauseResumeResult(b.RESUME, baseResult);
            return baseResult.getResultCode();
        }
        boolean z5 = this.isMicrophonePaused;
        if (z5) {
            this.isMicrophonePaused = false;
            applyMicrophoneStateToPeerConnection(true, new c() { // from class: com.garena.android.vodka.x
                @Override // com.garena.android.vodka.VodkaSDK.c
                public final void a(BaseResult baseResult2) {
                    VodkaSDK.j(VodkaSDK.this, baseResult2);
                }
            });
        }
        if (!z5 && this.isSpeakerphonePaused) {
            setSpeakerphoneOn(true);
            this.isSpeakerphonePaused = false;
        }
        if (!z5) {
            notifyPauseResumeResult(b.RESUME, new BaseResult());
        }
        return 0;
    }

    public void setPlayVolume(float f5) {
        if (isInvalidVolumeGain(f5)) {
            O8.a.h("Invalid play volume: %s", new Object[]{Float.valueOf(f5)});
            return;
        }
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null) {
            webRTCEngine.r2(f5);
        }
    }

    public void setReleaseMicWhenMute(boolean z5) {
        O8.a.a("setReleaseMicWhenMute: %s", new Object[]{Boolean.valueOf(z5)});
    }

    public void setSpeakerphoneOn(boolean z5) {
        O8.a.a("Set speakerphone on: %b", new Object[]{Boolean.valueOf(z5)});
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null) {
            webRTCEngine.o2(!z5);
        }
        N2.m mVar = this.signalingClient;
        if (mVar != null) {
            try {
                mVar.o0(!z5);
            } catch (RuntimeException e5) {
                O8.a.i(e5, "Failed to send speaker mute state", new Object[0]);
            }
        }
    }

    public void setUserVolume(String str, float f5) {
        if (TextUtils.isEmpty(str)) {
            O8.a.h("Invalid user volume target: userId is empty", new Object[0]);
            return;
        }
        if (isInvalidVolumeGain(f5)) {
            O8.a.h("Invalid user volume for %s: %s", new Object[]{str, Float.valueOf(f5)});
            return;
        }
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null) {
            webRTCEngine.p2(str, f5);
        }
    }

    public void setVoiceReceivers(List<String> list, boolean z5) {
        if (this.roomSession.i() != ChannelState.CHANNEL_STATE_JOINED) {
            if (!isReconnectInProgress()) {
                O8.a.h("Channel is not connected, cannot setVoiceReceivers", new Object[0]);
                return;
            } else {
                this.roomSession.O(list, z5);
                O8.a.d("Channel is reconnecting, defer setVoiceReceivers until rejoining completes", new Object[0]);
                return;
            }
        }
        O8.a.a("setVoiceReceivers() called with: userIds = [" + list + "], isAll = [" + z5 + "]", new Object[0]);
        if (this.signalingClient == null) {
            O8.a.h("Signaling client is null, cannot setVoiceReceivers", new Object[0]);
            return;
        }
        List t5 = this.roomSession.t();
        this.roomSession.O(list, z5);
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null && webRTCEngine.v1()) {
            ArrayList arrayList = new ArrayList(t5);
            arrayList.removeAll(this.roomSession.t());
            if (!arrayList.isEmpty()) {
                this.signalingClient.y0(false, arrayList);
            }
        }
        this.signalingClient.r0(list, z5);
    }

    public boolean uploadPcmDumpFiles(InterfaceC0788d interfaceC0788d) {
        String p5 = this.roomSession.p();
        if (TextUtils.isEmpty(p5)) {
            O8.a.h("getReportUrls empty", new Object[0]);
            notifyPcmDumpUploadStatus(interfaceC0788d, InterfaceC0788d.a.FAILED, "Report URL is empty");
            return false;
        }
        WebRTCEngine webRTCEngine = this.webRTCEngine;
        if (webRTCEngine != null) {
            return webRTCEngine.C2(this.roomSession.m(), p5, this.roomSession.e(), interfaceC0788d);
        }
        O8.a.h("WebRTCEngine is null, cannot upload PCM dump files", new Object[0]);
        notifyPcmDumpUploadStatus(interfaceC0788d, InterfaceC0788d.a.FAILED, "VodkaSDK not initialized");
        return false;
    }

    private void notifyChannelError(final int i5, final String str) {
        final InterfaceC0785a f5 = this.roomSession.f();
        if (f5 != null) {
            P2.o.f(new Runnable() { // from class: com.garena.android.vodka.B
                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC0785a.this.onError(i5, str);
                }
            });
        }
    }
}
