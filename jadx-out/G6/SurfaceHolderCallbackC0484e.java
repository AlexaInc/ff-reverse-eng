package G6;

/* renamed from: G6.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class SurfaceHolderCallbackC0484e extends android.widget.FrameLayout implements android.media.MediaPlayer.OnBufferingUpdateListener, android.media.MediaPlayer.OnCompletionListener, android.media.MediaPlayer.OnPreparedListener, android.media.MediaPlayer.OnVideoSizeChangedListener, android.view.SurfaceHolder.Callback, android.widget.MediaController.MediaPlayerControl {

    /* renamed from: f1, reason: collision with root package name */
    public static final /* synthetic */ int f1136f1 = 0;

    /* renamed from: W0, reason: collision with root package name */
    public boolean f1137W0;

    /* renamed from: X0, reason: collision with root package name */
    public boolean f1138X0;

    /* renamed from: Y0, reason: collision with root package name */
    public int f1139Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public boolean f1140Z0;

    /* renamed from: a, reason: collision with root package name */
    public final android.content.Context f1141a;

    /* renamed from: a1, reason: collision with root package name */
    public int f1142a1;

    /* renamed from: b, reason: collision with root package name */
    public final android.view.SurfaceView f1143b;

    /* renamed from: b1, reason: collision with root package name */
    public boolean f1144b1;

    /* renamed from: c, reason: collision with root package name */
    public final android.view.SurfaceHolder f1145c;

    /* renamed from: c1, reason: collision with root package name */
    public final G6.InterfaceC0480a f1146c1;

    /* renamed from: d, reason: collision with root package name */
    public final java.lang.String f1147d;

    /* renamed from: d1, reason: collision with root package name */
    public G6.RunnableC0482c f1148d1;

    /* renamed from: e, reason: collision with root package name */
    public final int f1149e;

    /* renamed from: e1, reason: collision with root package name */
    public volatile int f1150e1;

    /* renamed from: f, reason: collision with root package name */
    public final int f1151f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1152g;

    /* renamed from: h, reason: collision with root package name */
    public final long f1153h;

    /* renamed from: i, reason: collision with root package name */
    public final long f1154i;

    /* renamed from: j, reason: collision with root package name */
    public final G6.SurfaceHolderCallbackC0484e f1155j;

    /* renamed from: k, reason: collision with root package name */
    public int f1156k;

    /* renamed from: l, reason: collision with root package name */
    public int f1157l;

    /* renamed from: v, reason: collision with root package name */
    public int f1158v;

    /* renamed from: w, reason: collision with root package name */
    public int f1159w;

    /* renamed from: x, reason: collision with root package name */
    public android.media.MediaPlayer f1160x;

    /* renamed from: y, reason: collision with root package name */
    public android.widget.MediaController f1161y;

    public SurfaceHolderCallbackC0484e(android.content.Context context, java.lang.String str, int i9, int i10, int i11, boolean z9, long j9, long j10, G6.InterfaceC0480a interfaceC0480a) {
        super(context);
        this.f1137W0 = false;
        this.f1138X0 = false;
        this.f1139Y0 = 0;
        this.f1140Z0 = false;
        this.f1142a1 = 0;
        this.f1144b1 = false;
        this.f1150e1 = 0;
        this.f1146c1 = interfaceC0480a;
        this.f1141a = context;
        this.f1155j = this;
        android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
        this.f1143b = surfaceView;
        android.view.SurfaceHolder holder = surfaceView.getHolder();
        this.f1145c = holder;
        holder.addCallback(this);
        setBackgroundColor(i9);
        addView(surfaceView);
        ((android.view.WindowManager) context.getSystemService("window")).getDefaultDisplay();
        this.f1147d = str;
        this.f1149e = i10;
        this.f1151f = i11;
        this.f1152g = z9;
        this.f1153h = j9;
        this.f1154i = j10;
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    public final void a(int i9) {
        this.f1150e1 = i9;
        G6.InterfaceC0480a interfaceC0480a = this.f1146c1;
        if (interfaceC0480a != null) {
            int i10 = this.f1150e1;
            G6.C0488i c0488i = (G6.C0488i) interfaceC0480a;
            c0488i.f1166a.f1175h.f1187e.lock();
            G6.s sVar = c0488i.f1166a.f1175h;
            sVar.f1189g = i10;
            if (i10 == 3 && sVar.f1191i) {
                sVar.a(new G6.RunnableC0486g(c0488i));
            }
            if (i10 != 0) {
                c0488i.f1166a.f1175h.f1186d.release();
            }
            c0488i.f1166a.f1175h.f1187e.unlock();
        }
    }

    public void b() {
        a(2);
    }

    public void c() {
        if (!this.f1140Z0) {
            pause();
        }
        d();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return true;
    }

    public void d() {
        G6.RunnableC0482c runnableC0482c = this.f1148d1;
        if (runnableC0482c != null) {
            runnableC0482c.f1131b = true;
            this.f1148d1 = null;
        }
        android.media.MediaPlayer mediaPlayer = this.f1160x;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.f1160x.release();
            this.f1160x = null;
        }
        this.f1158v = 0;
        this.f1159w = 0;
        this.f1138X0 = false;
        this.f1137W0 = false;
    }

    public boolean e(int i9, android.view.KeyEvent keyEvent) {
        if (i9 != 4 && (this.f1149e != 2 || i9 == 0 || keyEvent.isSystem())) {
            return false;
        }
        c();
        a(3);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        if (r7 <= r3) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        r2 = (int) (r6 * r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        r4 = (int) (r5 / r3);
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0049, code lost:
    
        if (r7 >= r3) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:
    
        if (r8 == 0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f() {
        /*
            r10 = this;
            android.media.MediaPlayer r0 = r10.f1160x
            if (r0 != 0) goto L5
            goto L5e
        L5:
            android.content.Context r0 = r10.f1141a
            java.lang.String r1 = "window"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.util.DisplayMetrics r1 = new android.util.DisplayMetrics
            r1.<init>()
            android.view.Display r0 = r0.getDefaultDisplay()
            r0.getMetrics(r1)
            int r0 = r1.widthPixels
            if (r0 <= 0) goto L27
            int r1 = r1.heightPixels
            if (r1 <= 0) goto L27
            r10.f1156k = r0
            r10.f1157l = r1
        L27:
            int r0 = r10.f1156k
            int r1 = r10.f1157l
            boolean r2 = r10.f1137W0
            if (r2 == 0) goto L57
            int r2 = r10.f1158v
            float r3 = (float) r2
            int r4 = r10.f1159w
            float r5 = (float) r4
            float r3 = r3 / r5
            float r5 = (float) r0
            float r6 = (float) r1
            float r7 = r5 / r6
            int r8 = r10.f1151f
            r9 = 1
            if (r8 != r9) goto L44
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 > 0) goto L4f
            goto L4b
        L44:
            r9 = 2
            if (r8 != r9) goto L54
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 < 0) goto L4f
        L4b:
            float r5 = r5 / r3
            int r4 = (int) r5
            r2 = r0
            goto L59
        L4f:
            float r6 = r6 * r3
            int r2 = (int) r6
        L52:
            r4 = r1
            goto L59
        L54:
            if (r8 != 0) goto L57
            goto L59
        L57:
            r2 = r0
            goto L52
        L59:
            if (r0 != r2) goto L5f
            if (r1 == r4) goto L5e
            goto L5f
        L5e:
            return
        L5f:
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r1 = 17
            r0.<init>(r2, r4, r1)
            G6.e r1 = r10.f1155j
            android.view.SurfaceView r2 = r10.f1143b
            r1.updateViewLayout(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: G6.SurfaceHolderCallbackC0484e.f():void");
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        android.media.MediaPlayer mediaPlayer = this.f1160x;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getAudioSessionId();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.f1152g) {
            return this.f1139Y0;
        }
        return 100;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        android.media.MediaPlayer mediaPlayer = this.f1160x;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getCurrentPosition();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        android.media.MediaPlayer mediaPlayer = this.f1160x;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getDuration();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        boolean z9 = this.f1138X0 && this.f1137W0;
        android.media.MediaPlayer mediaPlayer = this.f1160x;
        return mediaPlayer == null ? !z9 : mediaPlayer.isPlaying() || !z9;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(android.media.MediaPlayer mediaPlayer, int i9) {
        this.f1139Y0 = i9;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(android.media.MediaPlayer mediaPlayer) {
        c();
        a(3);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i9, android.view.KeyEvent keyEvent) {
        if (e(i9, keyEvent)) {
            return true;
        }
        android.widget.MediaController mediaController = this.f1161y;
        return mediaController != null ? mediaController.onKeyDown(i9, keyEvent) : super.onKeyDown(i9, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i9, android.view.KeyEvent keyEvent) {
        if (e(i9, keyEvent)) {
            return true;
        }
        android.widget.MediaController mediaController = this.f1161y;
        return mediaController != null ? mediaController.onKeyUp(i9, keyEvent) : super.onKeyUp(i9, keyEvent);
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(android.media.MediaPlayer mediaPlayer) {
        G6.RunnableC0482c runnableC0482c = this.f1148d1;
        if (runnableC0482c != null) {
            runnableC0482c.f1131b = true;
            this.f1148d1 = null;
        }
        int i9 = this.f1149e;
        if (i9 == 0 || i9 == 1) {
            android.widget.MediaController mediaController = new android.widget.MediaController(this.f1141a);
            this.f1161y = mediaController;
            mediaController.setMediaPlayer(this);
            this.f1161y.setAnchorView(this);
            this.f1161y.setEnabled(true);
            android.content.Context context = this.f1141a;
            if (context instanceof android.app.Activity) {
                this.f1161y.setSystemUiVisibility(((android.app.Activity) context).getWindow().getDecorView().getSystemUiVisibility());
            }
            this.f1161y.show();
        }
        this.f1138X0 = true;
        if (!this.f1137W0 || isPlaying()) {
            return;
        }
        a(1);
        f();
        if (this.f1140Z0) {
            return;
        }
        start();
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent motionEvent) {
        int action = motionEvent.getAction() & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
        if (this.f1149e != 2 || action != 0) {
            android.widget.MediaController mediaController = this.f1161y;
            return mediaController != null ? mediaController.onTouchEvent(motionEvent) : super.onTouchEvent(motionEvent);
        }
        c();
        a(3);
        return true;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(android.media.MediaPlayer mediaPlayer, int i9, int i10) {
        if (i9 == 0 || i10 == 0) {
            return;
        }
        this.f1137W0 = true;
        this.f1158v = i9;
        this.f1159w = i10;
        if (!this.f1138X0 || isPlaying()) {
            return;
        }
        a(1);
        f();
        if (this.f1140Z0) {
            return;
        }
        start();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        android.media.MediaPlayer mediaPlayer = this.f1160x;
        if (mediaPlayer == null) {
            return;
        }
        if (this.f1144b1) {
            this.f1142a1 = mediaPlayer.getCurrentPosition();
            this.f1160x.pause();
        }
        this.f1140Z0 = true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i9) {
        android.media.MediaPlayer mediaPlayer = this.f1160x;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.seekTo(i9);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void start() {
        android.media.MediaPlayer mediaPlayer = this.f1160x;
        if (mediaPlayer == null) {
            return;
        }
        if (this.f1144b1) {
            int i9 = this.f1142a1;
            if (i9 > 0) {
                mediaPlayer.seekTo(i9);
            }
            this.f1160x.start();
            this.f1142a1 = 0;
        }
        this.f1140Z0 = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(android.view.SurfaceHolder surfaceHolder, int i9, int i10, int i11) {
        if (this.f1156k == i10 && this.f1157l == i11) {
            return;
        }
        this.f1156k = i10;
        this.f1157l = i11;
        if (this.f1144b1) {
            f();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(android.view.SurfaceHolder surfaceHolder) {
        this.f1144b1 = true;
        boolean z9 = this.f1140Z0;
        android.media.MediaPlayer mediaPlayer = this.f1160x;
        if (z9) {
            if (mediaPlayer == null || this.f1142a1 <= 0) {
                return;
            }
            mediaPlayer.setDisplay(this.f1145c);
            this.f1160x.seekTo(this.f1142a1);
            return;
        }
        if (mediaPlayer != null) {
            mediaPlayer.setDisplay(this.f1145c);
            if (this.f1140Z0) {
                return;
            }
            int i9 = this.f1142a1;
            if (i9 > 0) {
                this.f1160x.seekTo(i9);
            }
            this.f1160x.start();
            this.f1142a1 = 0;
            return;
        }
        a(0);
        d();
        try {
            android.media.MediaPlayer mediaPlayer2 = new android.media.MediaPlayer();
            this.f1160x = mediaPlayer2;
            if (this.f1152g) {
                mediaPlayer2.setDataSource(this.f1141a, android.net.Uri.parse(this.f1147d));
            } else if (this.f1154i != 0) {
                java.io.FileInputStream fileInputStream = new java.io.FileInputStream(this.f1147d);
                this.f1160x.setDataSource(fileInputStream.getFD(), this.f1153h, this.f1154i);
                fileInputStream.close();
            } else {
                try {
                    android.content.res.AssetFileDescriptor openFd = getResources().getAssets().openFd(this.f1147d);
                    this.f1160x.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
                    openFd.close();
                } catch (java.io.IOException unused) {
                    java.io.FileInputStream fileInputStream2 = new java.io.FileInputStream(this.f1147d);
                    this.f1160x.setDataSource(fileInputStream2.getFD());
                    fileInputStream2.close();
                }
            }
            this.f1160x.setDisplay(this.f1145c);
            this.f1160x.setScreenOnWhilePlaying(true);
            this.f1160x.setOnBufferingUpdateListener(this);
            this.f1160x.setOnCompletionListener(this);
            this.f1160x.setOnPreparedListener(this);
            this.f1160x.setOnVideoSizeChangedListener(this);
            this.f1160x.setAudioAttributes(new android.media.AudioAttributes.Builder().setUsage(1).setContentType(3).build());
            this.f1160x.prepareAsync();
            this.f1148d1 = new G6.RunnableC0482c(this);
            new java.lang.Thread(this.f1148d1).start();
        } catch (java.lang.Exception unused2) {
            a(2);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(android.view.SurfaceHolder surfaceHolder) {
        this.f1144b1 = false;
    }
}
