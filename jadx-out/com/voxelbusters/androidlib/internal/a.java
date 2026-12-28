package com.voxelbusters.androidlib.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a implements n7.i {

    /* renamed from: b, reason: collision with root package name */
    private n7.e f23284b;

    /* renamed from: c, reason: collision with root package name */
    private n7.k f23285c;

    /* renamed from: d, reason: collision with root package name */
    private com.voxelbusters.androidlib.internal.ScreenRecordingService f23286d;

    /* renamed from: e, reason: collision with root package name */
    private android.content.Context f23287e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f23288f;

    /* renamed from: g, reason: collision with root package name */
    private int f23289g;

    /* renamed from: h, reason: collision with root package name */
    private android.content.Intent f23290h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f23291i;

    /* renamed from: j, reason: collision with root package name */
    private java.lang.String f23292j;

    /* renamed from: k, reason: collision with root package name */
    private java.lang.String f23293k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f23294l;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f23283a = "RecorderController";

    /* renamed from: m, reason: collision with root package name */
    private android.content.ServiceConnection f23295m = new com.voxelbusters.androidlib.internal.a.ServiceConnectionC0292a();

    /* renamed from: com.voxelbusters.androidlib.internal.a$a, reason: collision with other inner class name */
    class ServiceConnectionC0292a implements android.content.ServiceConnection {
        ServiceConnectionC0292a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
            android.util.Log.d("RecorderController", "On recording service connected!");
            com.voxelbusters.androidlib.internal.a.this.f23286d = ((com.voxelbusters.androidlib.internal.ScreenRecordingService.i) iBinder).a();
            java.lang.String str = com.voxelbusters.androidlib.internal.a.this.f23292j;
            if (str == null || str.equals("")) {
                str = p7.AbstractC3124c.m(com.voxelbusters.androidlib.internal.a.this.f23287e, false) + "/" + java.lang.System.currentTimeMillis() + ".mp4";
            }
            java.lang.String str2 = str;
            com.voxelbusters.androidlib.internal.a.this.f23286d.w(com.voxelbusters.androidlib.internal.a.this.f23284b, com.voxelbusters.androidlib.internal.a.this.f23285c, com.voxelbusters.androidlib.internal.a.this);
            com.voxelbusters.androidlib.internal.a.this.f23286d.A(-1, com.voxelbusters.androidlib.internal.a.this.f23290h, str2, com.voxelbusters.androidlib.internal.a.this.f23288f, com.voxelbusters.androidlib.internal.a.this.f23289g, com.voxelbusters.androidlib.internal.a.this.f23291i, com.voxelbusters.androidlib.internal.a.this.f23294l, com.voxelbusters.androidlib.internal.a.this.f23293k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(android.content.ComponentName componentName) {
            android.util.Log.d("RecorderController", "On recording service disconnected!");
            com.voxelbusters.androidlib.internal.a.this.f23286d = null;
        }
    }

    public a(android.content.Context context, n7.e eVar, n7.k kVar) {
        this.f23287e = context;
        this.f23284b = eVar;
        this.f23285c = kVar;
    }

    private void o() {
        android.util.Log.d("RecorderController", "Binding recording service...");
        this.f23287e.bindService(new android.content.Intent(this.f23287e, (java.lang.Class<?>) com.voxelbusters.androidlib.internal.ScreenRecordingService.class), this.f23295m, 1);
    }

    private void s() {
        android.util.Log.d("RecorderController", "Unbinding recording service...");
        this.f23287e.unbindService(this.f23295m);
        this.f23286d = null;
    }

    @Override // n7.i
    public void a() {
        android.util.Log.d("RecorderController", "Service Task Started!");
    }

    @Override // n7.i
    public void b() {
        android.util.Log.d("RecorderController", "Service Task ended!");
        com.voxelbusters.androidlib.internal.ScreenRecordingService screenRecordingService = this.f23286d;
        if (screenRecordingService != null) {
            this.f23292j = screenRecordingService.t();
            android.util.Log.d("RecorderController", "Recording is available at path : " + this.f23292j);
            s();
        }
    }

    public boolean p() {
        return this.f23286d != null;
    }

    public void q(java.lang.String str, boolean z9, int i9, android.content.Intent intent, boolean z10, boolean z11, java.lang.String str2) {
        this.f23292j = str;
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            this.f23287e.startForegroundService(new android.content.Intent(this.f23287e, (java.lang.Class<?>) com.voxelbusters.androidlib.internal.ScreenRecordingService.class));
        }
        this.f23294l = z11;
        this.f23288f = z9;
        this.f23289g = i9;
        this.f23290h = intent;
        this.f23291i = z10;
        this.f23293k = str2;
        o();
    }

    public void r() {
        com.voxelbusters.androidlib.internal.ScreenRecordingService screenRecordingService = this.f23286d;
        if (screenRecordingService != null) {
            screenRecordingService.B();
            return;
        }
        android.util.Log.d("RecorderController", "Screen recording service is null. This means you don't have any active recording yet!");
        n7.e eVar = this.f23284b;
        if (eVar != null) {
            eVar.onRecordingFailed("Screen recording service is null. This means you don't have any active recording yet!");
        }
    }
}
