package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class HFPStatus {

    /* renamed from: a, reason: collision with root package name */
    public final android.content.Context f22839a;

    /* renamed from: d, reason: collision with root package name */
    public final android.media.AudioManager f22842d;

    /* renamed from: b, reason: collision with root package name */
    public android.content.BroadcastReceiver f22840b = null;

    /* renamed from: c, reason: collision with root package name */
    public boolean f22841c = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f22843e = false;

    /* renamed from: f, reason: collision with root package name */
    public int f22844f = 1;

    public HFPStatus(android.content.Context context) {
        this.f22842d = null;
        this.f22839a = context;
        this.f22842d = (android.media.AudioManager) context.getSystemService(org.webrtc.MediaStreamTrack.AUDIO_TRACK_KIND);
        initHFPStatusJni();
    }

    private final native void deinitHFPStatusJni();

    private final native void initHFPStatusJni();

    public final void a() {
        if (this.f22843e) {
            this.f22843e = false;
            this.f22842d.stopBluetoothSco();
        }
    }

    public final void b() {
        clearHFPStat();
        deinitHFPStatusJni();
    }

    public void clearHFPStat() {
        android.content.BroadcastReceiver broadcastReceiver = this.f22840b;
        if (broadcastReceiver != null) {
            this.f22839a.unregisterReceiver(broadcastReceiver);
            this.f22840b = null;
        }
        this.f22844f = 1;
        a();
    }

    public boolean getHFPStat() {
        return this.f22844f == 2;
    }

    public void requestHFPStat() {
        clearHFPStat();
        android.content.BroadcastReceiver broadcastReceiver = new android.content.BroadcastReceiver() { // from class: com.unity3d.player.HFPStatus.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(android.content.Context context, android.content.Intent intent) {
                if (intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1) != 1) {
                    return;
                }
                com.unity3d.player.HFPStatus hFPStatus = com.unity3d.player.HFPStatus.this;
                hFPStatus.f22844f = 2;
                hFPStatus.a();
                com.unity3d.player.HFPStatus hFPStatus2 = com.unity3d.player.HFPStatus.this;
                if (hFPStatus2.f22841c) {
                    hFPStatus2.f22842d.setMode(3);
                }
            }
        };
        this.f22840b = broadcastReceiver;
        this.f22839a.registerReceiver(broadcastReceiver, new android.content.IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
        try {
            this.f22843e = true;
            this.f22842d.startBluetoothSco();
        } catch (java.lang.NullPointerException unused) {
            G6.w.a(5, "startBluetoothSco() failed. no bluetooth device connected.");
        }
    }

    public void setHFPRecordingStat(boolean z9) {
        this.f22841c = z9;
        if (z9) {
            return;
        }
        this.f22842d.setMode(0);
    }
}
