package com.appff.haptic;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FFHapticUtils extends com.appff.haptic.base.ApiInfo {
    private static final int ACT_SAMPLE_RATE_24K = 1;
    private static final int ACT_SAMPLE_RATE_48K = 0;
    private static final int MAX_SCALE = 100;
    private static final int MAX_STRENGTH_VALUE = 255;
    private static final java.lang.String SUFFIX_ACT = ".act";
    private static final java.lang.String TAG = "FFHapticUtils";
    private static final java.util.concurrent.ExecutorService mExcutor = java.util.concurrent.Executors.newSingleThreadExecutor();

    @android.annotation.SuppressLint({"StaticFieldLeak"})
    private static com.appff.haptic.FFHapticUtils sInstance;
    private java.lang.Class clazzVibrationEffect;
    private android.content.Context mContext;
    private com.appff.haptic.base.c mNonFFLoopThread;
    private android.os.Vibrator vibrator;
    private boolean mFFEnable = true;
    private boolean mFFApiSupport = false;
    private boolean mHapticPlayerApiSupport = false;
    private android.os.MemoryFile mf = null;
    private final int mFFMajorVersion = 0;
    private final boolean DEBUG = true;

    @android.annotation.SuppressLint({"PrivateApi"})
    private FFHapticUtils() {
        try {
            this.clazzVibrationEffect = java.lang.Class.forName("android.os.RichTapVibrationEffect");
        } catch (java.lang.ClassNotFoundException unused) {
            android.util.Log.i(TAG, "failed to reflect class: ...VibrationEffect!");
        }
        if (this.clazzVibrationEffect == null) {
            try {
                this.clazzVibrationEffect = java.lang.Class.forName("android.os.VibrationEffect");
            } catch (java.lang.ClassNotFoundException unused2) {
                android.util.Log.i(TAG, "failed to reflect class:VibrationEffect!");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void freeSharedMemory() {
        if (this.mf != null) {
            android.util.Log.d(TAG, "freeSharedMemory, length:" + this.mf.length());
            this.mf.close();
            this.mf = null;
        }
    }

    public static com.appff.haptic.FFHapticUtils getInstance() {
        if (sInstance == null) {
            synchronized (com.appff.haptic.FFHapticUtils.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new com.appff.haptic.FFHapticUtils();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRTPStreamDuration(byte[] bArr) {
        float f9;
        float f10;
        byte b9 = bArr[5];
        byte[] bArr2 = new byte[4];
        java.lang.System.arraycopy(bArr, 8, bArr2, 0, 4);
        int byteArrayToLong = (int) com.appff.haptic.base.Utils.byteArrayToLong(bArr2);
        if (b9 == 0) {
            f9 = byteArrayToLong * 1.0f;
            f10 = 48.0f;
        } else {
            if (b9 != 1) {
                android.util.Log.e(TAG, "RTP sampleRate is invalid");
                return -1;
            }
            f9 = byteArrayToLong * 1.0f;
            f10 = 24.0f;
        }
        int i9 = (int) ((f9 / f10) + 0.5d);
        android.util.Log.d(TAG, "from byte,RTP data duration(ms) = " + i9 + ", sampleRate:" + ((int) b9) + ", dataLength:" + java.util.Arrays.toString(bArr2));
        return i9;
    }

    private void playEnvelopeOnNonFF(int i9, int i10) {
        android.os.VibrationEffect createOneShot;
        android.util.Log.w(TAG, "The system doesn't integrate FF software");
        if (!this.mFFEnable) {
            this.vibrator.cancel();
            this.mNonFFLoopThread.b();
        }
        if (android.os.Build.VERSION.SDK_INT < 26) {
            this.vibrator.vibrate(i9);
            return;
        }
        android.os.Vibrator vibrator = this.vibrator;
        createOneShot = android.os.VibrationEffect.createOneShot(i9, java.lang.Math.max(1, java.lang.Math.min(i10, 255)));
        vibrator.vibrate(createOneShot);
    }

    private void playExtPreBakedOnNonFF(int i9, int i10) {
        android.os.VibrationEffect createOneShot;
        android.os.Vibrator vibrator = this.vibrator;
        if (vibrator == null) {
            android.util.Log.e(TAG, "Please call the init method");
            return;
        }
        if (!this.mFFEnable) {
            vibrator.cancel();
            this.mNonFFLoopThread.b();
        }
        if (android.os.Build.VERSION.SDK_INT < 26) {
            this.vibrator.vibrate(i9);
            return;
        }
        android.os.Vibrator vibrator2 = this.vibrator;
        createOneShot = android.os.VibrationEffect.createOneShot(i9, java.lang.Math.max(1, java.lang.Math.min(i10, 255)));
        vibrator2.vibrate(createOneShot);
    }

    private void playHePatternOnNonFF(java.lang.String str, int i9) {
        android.util.Log.w(TAG, "The system doesn't integrate FF software");
        com.appff.haptic.base.d.a(this.mContext).b(str, 1, 0, i9, 0);
    }

    private void playStreamOnNonFF(java.lang.String str, int i9) {
        java.io.FileInputStream fileInputStream;
        float f9;
        float f10;
        android.os.VibrationEffect createWaveform;
        android.util.Log.w(TAG, "The system doesn't integrate FF software");
        java.io.FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new java.io.FileInputStream(str);
                } catch (java.lang.Throwable th) {
                    th = th;
                }
            } catch (java.lang.Exception e9) {
                e = e9;
            }
        } catch (java.io.IOException e10) {
            e10.printStackTrace();
        }
        try {
            fileInputStream.read(new byte[5]);
            int read = fileInputStream.read();
            fileInputStream.read(new byte[2]);
            byte[] bArr = new byte[4];
            fileInputStream.read(bArr);
            int byteArrayToLong = (int) com.appff.haptic.base.Utils.byteArrayToLong(bArr);
            android.util.Log.d(TAG, "data point number = " + byteArrayToLong);
            byte[] bArr2 = new byte[4];
            fileInputStream.read(bArr2);
            int byteArrayToLong2 = (int) com.appff.haptic.base.Utils.byteArrayToLong(bArr2);
            if (byteArrayToLong2 == 0) {
                fileInputStream.close();
                return;
            }
            android.util.Log.d(TAG, "google sin count = " + byteArrayToLong2);
            fileInputStream.read(new byte[16]);
            long[] jArr = new long[byteArrayToLong2];
            int[] iArr = new int[byteArrayToLong2];
            fileInputStream.read(new byte[byteArrayToLong]);
            byte[] bArr3 = new byte[4];
            fileInputStream.read(bArr3);
            if (com.appff.haptic.base.Utils.byteArrayToLong(bArr3) != 538968870) {
                fileInputStream.close();
                return;
            }
            for (int i10 = 0; i10 < byteArrayToLong2; i10++) {
                byte[] bArr4 = new byte[2];
                fileInputStream.read(bArr4);
                android.util.Log.d(TAG, "time[" + i10 + "] = " + com.appff.haptic.base.Utils.byteArrayToLong(bArr4));
                jArr[i10] = com.appff.haptic.base.Utils.byteArrayToLong(bArr4);
                byte[] bArr5 = new byte[2];
                fileInputStream.read(bArr5);
                android.util.Log.d(TAG, "amplitude[" + i10 + "] = " + com.appff.haptic.base.Utils.byteArrayToLong(bArr5));
                iArr[i10] = (int) ((com.appff.haptic.base.Utils.byteArrayToLong(bArr5) * ((long) i9)) / 255);
            }
            if (read == 0) {
                f9 = byteArrayToLong * 1.0f;
                f10 = 48.0f;
            } else if (read != 1) {
                android.util.Log.e(TAG, "rtp sampleRate is invalid");
                fileInputStream.close();
                return;
            } else {
                f9 = byteArrayToLong * 1.0f;
                f10 = 24.0f;
            }
            android.util.Log.d(TAG, "rtp data duration(ms) = " + ((int) ((f9 / f10) + 0.5d)));
            if (!this.mFFEnable) {
                this.vibrator.cancel();
                this.mNonFFLoopThread.b();
            }
            if (android.os.Build.VERSION.SDK_INT >= 26) {
                android.os.Vibrator vibrator = this.vibrator;
                createWaveform = android.os.VibrationEffect.createWaveform(jArr, iArr, -1);
                vibrator.vibrate(createWaveform);
            } else {
                this.vibrator.vibrate(jArr, -1);
            }
            fileInputStream.close();
        } catch (java.lang.Exception e11) {
            e = e11;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (java.io.IOException e12) {
                    e12.printStackTrace();
                }
            }
            throw th;
        }
    }

    public com.appff.haptic.FFHapticUtils init(android.content.Context context) {
        if (context == null) {
            throw new java.lang.IllegalArgumentException("context shouldn't be null");
        }
        android.util.Log.d(TAG, "init ,version:" + com.appff.haptic.base.ApiInfo.VERSION_NAME + " versionCode:" + com.appff.haptic.base.ApiInfo.VERSION_CODE);
        this.vibrator = (android.os.Vibrator) context.getSystemService("vibrator");
        this.mContext = context;
        useNonFF(false);
        return sInstance;
    }

    public boolean isNonFFMode() {
        return (supportFF() && this.mFFEnable) ? false : true;
    }

    public void playEnvelope(int[] iArr, float[] fArr, int[] iArr2, boolean z9) {
        playEnvelope(iArr, fArr, iArr2, z9, 255);
    }

    public void playExtPreBaked(int i9, int i10) {
        boolean z9;
        if (this.vibrator == null) {
            android.util.Log.e(TAG, "Please call the init method");
            return;
        }
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException("Wrong parameter effect is null!");
        }
        if (i10 < 1 || i10 > 100) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {strength=" + i10 + "}, which should be between 1 and 100 included!");
        }
        if (!this.mFFEnable || (!(z9 = this.mFFApiSupport) && this.mHapticPlayerApiSupport)) {
            playExtPreBakedOnNonFF(65, (i10 * 255) / 100);
            return;
        }
        if (!z9) {
            android.util.Log.e(TAG, "FF is enabled ,no api support playExtPreBaked");
            return;
        }
        try {
            if (android.os.Build.VERSION.SDK_INT >= 26) {
                mExcutor.execute(new com.appff.haptic.b(this, i9, i10));
            } else {
                android.util.Log.e(TAG, "The system is low than 26,does not support FF!!");
            }
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
            android.util.Log.w(TAG, "The system doesn't integrate FF software");
        }
    }

    public void playExtPreBakedForHe(int i9, int i10) {
        if (i9 < 0 || i9 > 100) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {intensity:" + i9 + "}, which should be between [1, 100]!");
        }
        if (i10 < 0 || i10 > 100) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {freq:" + i10 + "}, which should be between [1, 100]!");
        }
        if (!this.mFFEnable) {
            playExtPreBakedOnNonFF(com.appff.haptic.base.d.a(i9, i10), i9);
            return;
        }
        if (this.mFFApiSupport) {
            mExcutor.execute(new com.appff.haptic.d(this, i9, i10));
        } else if (this.mHapticPlayerApiSupport) {
            com.appff.haptic.l.a(com.appff.haptic.base.Utils.getTransientJsonString(i9, i10), 1);
        } else {
            android.util.Log.e(TAG, "FF is enabled ,no api support playExtPreBakedForHe");
        }
    }

    public void playOneShot(long j9, int i9) {
        android.os.VibrationEffect createOneShot;
        if (this.vibrator == null) {
            android.util.Log.e(TAG, "Please call the init method");
            return;
        }
        android.util.Log.d(TAG, "playOneShot amplitude:" + i9);
        if (!this.mFFEnable) {
            this.vibrator.cancel();
            this.mNonFFLoopThread.b();
        }
        if (android.os.Build.VERSION.SDK_INT < 26) {
            this.vibrator.vibrate(j9);
            return;
        }
        android.os.Vibrator vibrator = this.vibrator;
        createOneShot = android.os.VibrationEffect.createOneShot(j9, i9);
        vibrator.vibrate(createOneShot);
    }

    public void playPattern(java.io.File file, int i9) {
        playPattern(file, i9, 255);
    }

    public void playRTPStream(java.lang.String str) {
        playRTPStream(str, 255);
    }

    public void playWaveform(long[] jArr, int i9) {
        android.os.VibrationEffect createWaveform;
        android.os.Vibrator vibrator = this.vibrator;
        if (vibrator == null) {
            android.util.Log.e(TAG, "Please call the init method");
            return;
        }
        if (!this.mFFEnable) {
            vibrator.cancel();
            this.mNonFFLoopThread.b();
        }
        if (android.os.Build.VERSION.SDK_INT < 26) {
            this.vibrator.vibrate(jArr, i9);
            return;
        }
        android.os.Vibrator vibrator2 = this.vibrator;
        createWaveform = android.os.VibrationEffect.createWaveform(jArr, i9);
        vibrator2.vibrate(createWaveform);
    }

    public void quit() {
        com.appff.haptic.base.c cVar;
        freeSharedMemory();
        sInstance = null;
        this.mContext = null;
        if (!isNonFFMode() || (cVar = this.mNonFFLoopThread) == null) {
            return;
        }
        cVar.c();
        this.mNonFFLoopThread = null;
    }

    public void sendLoopParameter(int i9, int i10) {
        if (i9 < 1 || i9 > 255) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {amplitude: " + i9 + "}, which should be [1, 255]!");
        }
        if (i10 < 0 || i10 > 1000) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {interval: " + i10 + "}, which should be [0, 1000]!");
        }
        if (!this.mFFEnable) {
            this.mNonFFLoopThread.b(new com.appff.haptic.base.b(null, -1, i10, i9, -1));
        } else if (this.mFFApiSupport) {
            mExcutor.execute(new com.appff.haptic.k(this, i10, i9));
        } else if (this.mHapticPlayerApiSupport) {
            com.appff.haptic.l.a(i10, i9, 0);
        } else {
            android.util.Log.e(TAG, "no api support sendLoopParameter(amplitude, interval) ");
        }
    }

    public void stop() {
        android.util.Log.d(TAG, "stop");
        if (!this.mFFEnable) {
            com.appff.haptic.base.c cVar = this.mNonFFLoopThread;
            if (cVar != null) {
                cVar.b();
            }
        } else if (this.mFFApiSupport) {
            android.content.Context context = this.mContext;
            if (context != null) {
                com.appff.haptic.base.d.a(context).a();
            }
        } else if (this.mHapticPlayerApiSupport) {
            com.appff.haptic.l.b();
        }
        android.os.Vibrator vibrator = this.vibrator;
        if (vibrator != null) {
            vibrator.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean supportFF() {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appff.haptic.FFHapticUtils.supportFF():boolean");
    }

    public boolean supportHapticPlayer() {
        boolean a9 = com.appff.haptic.l.a();
        android.util.Log.d(TAG, "support haptic player:" + a9);
        return a9;
    }

    public void useNonFF(boolean z9) {
        boolean z10;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("useNonFF start nonFF = ");
        sb.append(!this.mFFEnable);
        android.util.Log.d(TAG, sb.toString());
        if (supportFF()) {
            z10 = !z9;
        } else {
            android.util.Log.w(TAG, "the system doesn't integrate FF software");
            z10 = false;
        }
        this.mFFEnable = z10;
        if (!isNonFFMode()) {
            com.appff.haptic.base.c cVar = this.mNonFFLoopThread;
            if (cVar != null) {
                cVar.c();
                this.mNonFFLoopThread = null;
            }
        } else if (this.mNonFFLoopThread == null) {
            com.appff.haptic.base.c cVar2 = new com.appff.haptic.base.c(this.mContext);
            this.mNonFFLoopThread = cVar2;
            cVar2.start();
        }
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        sb2.append("useNonFF end nonFF = ");
        sb2.append(!this.mFFEnable);
        android.util.Log.d(TAG, sb2.toString());
    }

    public void playEnvelope(int[] iArr, float[] fArr, int[] iArr2, boolean z9, int i9) {
        if (this.vibrator == null) {
            android.util.Log.e(TAG, "Please call the init method");
            return;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if (iArr[i10] < 0) {
                throw new java.lang.IllegalArgumentException("relative time can not be negative");
            }
            if (fArr[i10] < 0.0f) {
                throw new java.lang.IllegalArgumentException("scale can not be negative");
            }
            if (iArr2[i10] < 0) {
                throw new java.lang.IllegalArgumentException("freq must be positive");
            }
        }
        if (i9 < -1 || i9 == 0 || i9 > 255) {
            throw new java.lang.IllegalArgumentException("amplitude must either be DEFAULT_AMPLITUDE, or between 1 and 255 inclusive (amplitude=" + i9 + ")");
        }
        int[] iArr3 = new int[fArr.length];
        int[] copyOfRange = java.util.Arrays.copyOfRange(iArr, 0, 4);
        int i11 = copyOfRange[3];
        if (!this.mFFEnable || (!this.mFFApiSupport && this.mHapticPlayerApiSupport)) {
            playEnvelopeOnNonFF(i11, (int) (java.lang.Math.max(fArr[1], fArr[2]) * i9));
            return;
        }
        for (int i12 = 0; i12 < fArr.length; i12++) {
            iArr3[i12] = (int) (fArr[i12] * 100.0f);
        }
        int[] copyOfRange2 = java.util.Arrays.copyOfRange(iArr2, 0, 4);
        if (!this.mFFApiSupport) {
            android.util.Log.e(TAG, "FF is enabled ,no api support playExtPreBakedForHe");
            return;
        }
        try {
            if (android.os.Build.VERSION.SDK_INT >= 26) {
                mExcutor.execute(new com.appff.haptic.e(this, copyOfRange, iArr3, copyOfRange2, z9, i9));
            } else {
                android.util.Log.e(TAG, "The system is low than 26,does not support FF!!");
            }
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
            android.util.Log.w(TAG, "The system doesn't integrate FF software");
        }
    }

    public void playPattern(java.io.File file, int i9, int i10) {
        java.lang.String str;
        if (this.vibrator == null) {
            android.util.Log.e(TAG, "Please call the init method");
            return;
        }
        if (i9 < 1) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {loop: " + i9 + "} less than 1!");
        }
        if (!com.appff.haptic.base.Utils.validatePath(file.getPath(), com.appff.haptic.base.Utils.SUFFIX_HE)) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {patternFile: " + file.getPath() + "} doesn't exist or has wrong file format!");
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        try {
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(file)));
            while (true) {
                java.lang.String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else {
                    sb.append(readLine);
                }
            }
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
        }
        if (!com.appff.haptic.base.Utils.fileMatchSuffix(file.getPath(), com.appff.haptic.base.Utils.SUFFIX_HE)) {
            str = "Input file is not he format!!";
        } else if (!this.mFFEnable) {
            stop();
            this.mNonFFLoopThread.a(new com.appff.haptic.base.b(sb.toString(), i9, 0, i10, 0));
            return;
        } else if (this.mFFApiSupport) {
            mExcutor.execute(new com.appff.haptic.g(this, sb, i9, i10));
            return;
        } else {
            if (this.mHapticPlayerApiSupport) {
                com.appff.haptic.l.a(file, i9, 0, i10, 0);
                return;
            }
            str = "no api support playPattern";
        }
        android.util.Log.e(TAG, str);
    }

    public void playRTPStream(java.lang.String str, int i9) {
        boolean z9;
        if (this.vibrator == null) {
            android.util.Log.e(TAG, "Please call the init method");
            return;
        }
        if (!com.appff.haptic.base.Utils.validatePath(str, SUFFIX_ACT)) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {filePath: " + str + "} doesn't exist or has illegal format!");
        }
        if (!this.mFFEnable || (!(z9 = this.mFFApiSupport) && this.mHapticPlayerApiSupport)) {
            playStreamOnNonFF(str, i9);
        } else if (z9) {
            mExcutor.execute(new com.appff.haptic.f(this, str, i9));
        } else {
            android.util.Log.d(TAG, "FF is enabled ,use haptic player api ,but haven't api support playRTPStream");
        }
    }

    public void playWaveform(long[] jArr, int[] iArr, int i9) {
        android.os.VibrationEffect createWaveform;
        android.os.Vibrator vibrator = this.vibrator;
        if (vibrator == null) {
            android.util.Log.e(TAG, "Please call the init method");
            return;
        }
        if (!this.mFFEnable) {
            vibrator.cancel();
            this.mNonFFLoopThread.b();
        }
        if (android.os.Build.VERSION.SDK_INT < 26) {
            this.vibrator.vibrate(jArr, i9);
            return;
        }
        android.os.Vibrator vibrator2 = this.vibrator;
        createWaveform = android.os.VibrationEffect.createWaveform(jArr, iArr, i9);
        vibrator2.vibrate(createWaveform);
    }

    public void sendLoopParameter(int i9, int i10, int i11) {
        if (i9 < 1 || i9 > 255) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {amplitude: " + i9 + "}, which should be [1, 255]!");
        }
        if (i10 < 0 || i10 > 1000) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {interval: " + i10 + "}, which should be [0, 1000]!");
        }
        if (!this.mFFEnable) {
            this.mNonFFLoopThread.b(new com.appff.haptic.base.b(null, -1, i10, i9, i11));
        } else if (this.mFFApiSupport) {
            mExcutor.execute(new com.appff.haptic.c(this, i10, i9, i11));
        } else if (this.mHapticPlayerApiSupport) {
            com.appff.haptic.l.a(i10, i9, i11);
        } else {
            android.util.Log.e(TAG, "no api support sendLoopParameter(amplitude, interval, freq)");
        }
    }

    public void playPattern(java.io.File file, int i9, int i10, int i11, int i12) {
        java.lang.String str;
        if (this.vibrator == null) {
            android.util.Log.e(TAG, "Please call the init method");
            return;
        }
        if (i9 < 1) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {loop: " + i9 + "} less than 1!");
        }
        if (!com.appff.haptic.base.Utils.validatePath(file.getPath(), com.appff.haptic.base.Utils.SUFFIX_HE)) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {patternFile: " + file.getPath() + "} doesn't exist or has wrong file format!");
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        try {
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(file)));
            while (true) {
                java.lang.String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else {
                    sb.append(readLine);
                }
            }
        } catch (java.lang.Exception e9) {
            e9.printStackTrace();
        }
        if (!com.appff.haptic.base.Utils.fileMatchSuffix(file.getPath(), com.appff.haptic.base.Utils.SUFFIX_HE)) {
            str = "Input file is not he format!!";
        } else if (!this.mFFEnable) {
            stop();
            this.mNonFFLoopThread.a(new com.appff.haptic.base.b(sb.toString(), i9, i10, i11, i12));
            return;
        } else if (this.mFFApiSupport) {
            mExcutor.execute(new com.appff.haptic.h(this, sb, i9, i10, i11, i12));
            return;
        } else {
            if (this.mHapticPlayerApiSupport) {
                com.appff.haptic.l.a(file, i9, i10, i11, i12);
                return;
            }
            str = "no api support playPattern(patternFile, loop, interval, amplitude, freq)";
        }
        android.util.Log.e(TAG, str);
    }

    public void playPattern(java.lang.String str, int i9) {
        playPattern(str, i9, 255);
    }

    public void playPattern(java.lang.String str, int i9, int i10) {
        if (str == null || str.isEmpty()) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {string: " + str + "} is null!");
        }
        if (i9 < 1) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {loop: " + i9 + "} less than 1!");
        }
        if (!this.mFFEnable) {
            stop();
            this.mNonFFLoopThread.a(new com.appff.haptic.base.b(str, i9, 0, i10, 0));
        } else if (this.mFFApiSupport) {
            mExcutor.execute(new com.appff.haptic.i(this, str, i9, i10));
        } else if (this.mHapticPlayerApiSupport) {
            com.appff.haptic.l.a(str, i9, 0, i10, 0);
        } else {
            android.util.Log.e(TAG, "no api support playPattern(string, loop, amplitude)");
        }
    }

    public void playPattern(java.lang.String str, int i9, int i10, int i11, int i12) {
        if (str == null || str.isEmpty()) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {string: " + str + "} is null!");
        }
        if (i9 < 1) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {loop: " + i9 + "} less than 1!");
        }
        if (i10 < 0 || i10 > 1000) {
            throw new java.lang.IllegalArgumentException("Wrong parameter {interval: " + i10 + "} less than 0, or greater than 1000!");
        }
        if (!this.mFFEnable) {
            stop();
            this.mNonFFLoopThread.a(new com.appff.haptic.base.b(str, i9, i10, i11, i12));
        } else if (this.mFFApiSupport) {
            mExcutor.execute(new com.appff.haptic.j(this, str, i9, i10, i11, i12));
        } else if (this.mHapticPlayerApiSupport) {
            com.appff.haptic.l.a(str, i9, i10, i11, i12);
        } else {
            android.util.Log.e(TAG, "no api support playPattern(string, loop, interval, amplitude, freq)");
        }
    }
}
