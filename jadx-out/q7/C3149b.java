package q7;

/* renamed from: q7.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3149b implements android.graphics.SurfaceTexture.OnFrameAvailableListener, android.media.MediaPlayer.OnPreparedListener, android.media.MediaPlayer.OnErrorListener, android.media.MediaPlayer.OnSeekCompleteListener, android.media.MediaPlayer.OnCompletionListener, android.media.MediaPlayer.OnInfoListener {

    /* renamed from: a, reason: collision with root package name */
    private android.content.Context f30312a;

    /* renamed from: b, reason: collision with root package name */
    private android.graphics.SurfaceTexture f30313b;

    /* renamed from: c, reason: collision with root package name */
    private q7.C3148a f30314c;

    /* renamed from: d, reason: collision with root package name */
    private android.media.MediaPlayer f30315d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f30316e;

    /* renamed from: f, reason: collision with root package name */
    private q7.C3149b.EnumC0379b f30317f;

    /* renamed from: g, reason: collision with root package name */
    private q7.C3149b.EnumC0379b f30318g;

    /* renamed from: h, reason: collision with root package name */
    private android.net.Uri f30319h;

    /* renamed from: i, reason: collision with root package name */
    private java.lang.String f30320i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f30321j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f30322k;

    /* renamed from: l, reason: collision with root package name */
    private n7.j f30323l;

    /* renamed from: q7.b$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30324a;

        static {
            int[] iArr = new int[q7.C3149b.EnumC0379b.values().length];
            f30324a = iArr;
            try {
                iArr[q7.C3149b.EnumC0379b.STARTED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f30324a[q7.C3149b.EnumC0379b.PLAYBACKCOMPLETED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f30324a[q7.C3149b.EnumC0379b.PREPARED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: q7.b$b, reason: collision with other inner class name */
    public enum EnumC0379b {
        IDLE,
        INITIALIZED,
        PREPARED,
        PREPARING,
        STARTED,
        STOPPED,
        PAUSED,
        PLAYBACKCOMPLETED,
        ERROR,
        END
    }

    public C3149b(android.content.Context context, n7.j jVar) {
        this.f30312a = context;
        this.f30323l = jVar;
        g();
    }

    private void g() {
        android.util.Log.d("VideoPlayer", "init");
        this.f30317f = q7.C3149b.EnumC0379b.IDLE;
        this.f30315d = null;
        this.f30321j = false;
        this.f30322k = false;
        this.f30316e = false;
        android.media.MediaPlayer mediaPlayer = new android.media.MediaPlayer();
        this.f30315d = mediaPlayer;
        mediaPlayer.setOnInfoListener(this);
        this.f30315d.setOnErrorListener(this);
        this.f30315d.setOnPreparedListener(this);
        this.f30315d.setOnCompletionListener(this);
        this.f30315d.setOnSeekCompleteListener(this);
        this.f30315d.setAudioStreamType(3);
    }

    public void a() {
        android.util.Log.d("VideoPlayer", "Close");
        this.f30316e = false;
        this.f30322k = false;
        this.f30323l = null;
        android.graphics.SurfaceTexture surfaceTexture = this.f30313b;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
            this.f30313b.release();
            this.f30313b = null;
        }
        android.media.MediaPlayer mediaPlayer = this.f30315d;
        if (mediaPlayer != null) {
            mediaPlayer.setOnPreparedListener(null);
            this.f30315d.setOnErrorListener(null);
            this.f30315d.setOnSeekCompleteListener(null);
            this.f30315d.setOnCompletionListener(null);
            this.f30315d.setOnInfoListener(null);
            this.f30315d.release();
            this.f30315d = null;
        }
        this.f30317f = q7.C3149b.EnumC0379b.END;
    }

    public void b(android.net.Uri uri, int i9, int i10, int i11) {
        android.util.Log.d("VideoPlayer", "Play");
        if (android.os.Build.VERSION.SDK_INT < 22) {
            throw new java.lang.RuntimeException("VERSION is Low");
        }
        if (this.f30315d == null) {
            throw new java.lang.RuntimeException("Media Player is not initialized");
        }
        if (this.f30317f != q7.C3149b.EnumC0379b.IDLE) {
            throw new java.lang.IllegalStateException("FullscreenVideoView Invalid State: " + this.f30317f);
        }
        android.util.Log.d("VideoPlayer", "setVideoURI ->" + p7.f.b(this.f30312a, uri).toString() + "  unityTextureId : " + i9 + "  width : " + i10 + " height ：" + i11);
        int d9 = p7.AbstractC3123b.d();
        android.graphics.SurfaceTexture surfaceTexture = new android.graphics.SurfaceTexture(d9);
        this.f30313b = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(i10, i11);
        this.f30313b.setOnFrameAvailableListener(this);
        this.f30314c = new q7.C3148a(i10, i11, i9, d9);
        this.f30315d.setSurface(new android.view.Surface(this.f30313b));
        this.f30319h = uri;
        this.f30315d.setDataSource(this.f30312a, uri);
        this.f30317f = q7.C3149b.EnumC0379b.INITIALIZED;
        k();
    }

    public void c(java.lang.String str, int i9, int i10, int i11) {
        android.util.Log.d("VideoPlayer", "Play");
        if (android.os.Build.VERSION.SDK_INT < 22) {
            throw new java.lang.RuntimeException("VERSION is Low");
        }
        if (this.f30315d == null) {
            throw new java.lang.RuntimeException("Media Player is not initialized");
        }
        if (this.f30317f != q7.C3149b.EnumC0379b.IDLE) {
            throw new java.lang.IllegalStateException("FullscreenVideoView Invalid State: " + this.f30317f);
        }
        android.util.Log.d("VideoPlayer", "setVideoPath ->" + str + "  unityTextureId : " + i9 + "  width : " + i10 + " height ：" + i11);
        int d9 = p7.AbstractC3123b.d();
        android.graphics.SurfaceTexture surfaceTexture = new android.graphics.SurfaceTexture(d9);
        this.f30313b = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(i10, i11);
        this.f30313b.setOnFrameAvailableListener(this);
        this.f30314c = new q7.C3148a(i10, i11, i9, d9);
        this.f30315d.setSurface(new android.view.Surface(this.f30313b));
        this.f30320i = str;
        this.f30315d.setDataSource(str);
        this.f30317f = q7.C3149b.EnumC0379b.INITIALIZED;
        k();
    }

    public int d() {
        android.media.MediaPlayer mediaPlayer = this.f30315d;
        if (mediaPlayer != null) {
            return mediaPlayer.getCurrentPosition();
        }
        throw new java.lang.RuntimeException("Media Player is not initialized");
    }

    public int e() {
        android.media.MediaPlayer mediaPlayer = this.f30315d;
        if (mediaPlayer != null) {
            return mediaPlayer.getDuration();
        }
        throw new java.lang.RuntimeException("Media Player is not initialized");
    }

    public q7.C3149b.EnumC0379b f() {
        return this.f30317f;
    }

    public boolean h() {
        android.media.MediaPlayer mediaPlayer = this.f30315d;
        if (mediaPlayer != null) {
            return mediaPlayer.isPlaying();
        }
        throw new java.lang.RuntimeException("Media Player is not initialized");
    }

    public boolean i() {
        return this.f30316e && this.f30322k;
    }

    public void j() {
        android.util.Log.d("VideoPlayer", "pause");
        android.media.MediaPlayer mediaPlayer = this.f30315d;
        if (mediaPlayer == null) {
            throw new java.lang.RuntimeException("Media Player is not initialized");
        }
        this.f30317f = q7.C3149b.EnumC0379b.PAUSED;
        mediaPlayer.pause();
    }

    protected void k() {
        android.util.Log.d("VideoPlayer", "prepare");
        this.f30317f = q7.C3149b.EnumC0379b.PREPARING;
        this.f30315d.prepareAsync();
    }

    public void l(int i9) {
        android.util.Log.d("VideoPlayer", "seekTo = " + i9);
        android.media.MediaPlayer mediaPlayer = this.f30315d;
        if (mediaPlayer == null) {
            throw new java.lang.RuntimeException("Media Player is not initialized");
        }
        if (mediaPlayer.getDuration() <= -1 || i9 > this.f30315d.getDuration()) {
            return;
        }
        this.f30318g = this.f30317f;
        j();
        this.f30315d.seekTo(i9);
    }

    public void m(boolean z9) {
        this.f30321j = z9;
    }

    public void n() {
        android.util.Log.d("VideoPlayer", "start");
        android.media.MediaPlayer mediaPlayer = this.f30315d;
        if (mediaPlayer == null) {
            throw new java.lang.RuntimeException("Media Player is not initialized");
        }
        this.f30317f = q7.C3149b.EnumC0379b.STARTED;
        mediaPlayer.setOnCompletionListener(this);
        this.f30315d.start();
    }

    public void o() {
        android.util.Log.d("VideoPlayer", "stop");
        android.media.MediaPlayer mediaPlayer = this.f30315d;
        if (mediaPlayer == null) {
            throw new java.lang.RuntimeException("Media Player is not initialized");
        }
        this.f30317f = q7.C3149b.EnumC0379b.STOPPED;
        mediaPlayer.stop();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(android.media.MediaPlayer mediaPlayer) {
        if (this.f30315d != null && this.f30317f != q7.C3149b.EnumC0379b.ERROR) {
            android.util.Log.d("VideoPlayer", "onCompletion");
            if (this.f30315d.isLooping()) {
                n();
            } else {
                this.f30317f = q7.C3149b.EnumC0379b.PLAYBACKCOMPLETED;
            }
        }
        n7.j jVar = this.f30323l;
        if (jVar != null) {
            java.lang.String str = this.f30320i;
            if (str != null) {
                jVar.OnVideoCompletion(str);
            } else {
                jVar.OnVideoCompletion(p7.f.b(this.f30312a, this.f30319h));
            }
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(android.media.MediaPlayer mediaPlayer, int i9, int i10) {
        android.util.Log.d("VideoPlayer", "onError called - " + i9 + " - " + i10);
        this.f30317f = q7.C3149b.EnumC0379b.ERROR;
        return false;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(android.graphics.SurfaceTexture surfaceTexture) {
        this.f30316e = true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(android.media.MediaPlayer mediaPlayer, int i9, int i10) {
        android.util.Log.d("VideoPlayer", "onInfo " + i9);
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(android.media.MediaPlayer mediaPlayer) {
        android.util.Log.d("VideoPlayer", "onPrepared called");
        this.f30322k = true;
        p();
        n7.j jVar = this.f30323l;
        if (jVar != null) {
            java.lang.String str = this.f30320i;
            if (str != null) {
                jVar.OnVideoPrepared(str);
            } else {
                jVar.OnVideoPrepared(p7.f.b(this.f30312a, this.f30319h));
            }
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(android.media.MediaPlayer mediaPlayer) {
        android.util.Log.d("VideoPlayer", "onSeekComplete");
        q7.C3149b.EnumC0379b enumC0379b = this.f30318g;
        if (enumC0379b != null) {
            int i9 = q7.C3149b.a.f30324a[enumC0379b.ordinal()];
            if (i9 == 1) {
                n();
            } else if (i9 == 2) {
                this.f30317f = q7.C3149b.EnumC0379b.PLAYBACKCOMPLETED;
            } else if (i9 == 3) {
                this.f30317f = q7.C3149b.EnumC0379b.PREPARED;
            }
        }
        n7.j jVar = this.f30323l;
        if (jVar != null) {
            java.lang.String str = this.f30320i;
            if (str != null) {
                jVar.OnVideoSeekComplete(str);
            } else {
                jVar.OnVideoSeekComplete(p7.f.b(this.f30312a, this.f30319h));
            }
        }
    }

    protected void p() {
        android.util.Log.d("VideoPlayer", "tryToPrepare");
        if (this.f30322k) {
            this.f30317f = q7.C3149b.EnumC0379b.PREPARED;
            if (this.f30321j) {
                n();
            }
            n7.j jVar = this.f30323l;
            if (jVar != null) {
                java.lang.String str = this.f30320i;
                if (str != null) {
                    jVar.OnVideoStared(str);
                } else {
                    jVar.OnVideoStared(p7.f.b(this.f30312a, this.f30319h));
                }
            }
        }
    }

    public void q() {
        this.f30316e = false;
        this.f30313b.updateTexImage();
        this.f30314c.a();
    }
}
