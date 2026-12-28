package com.appff.haptic;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.MemoryFile;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import com.appff.haptic.base.ApiInfo;
import com.appff.haptic.base.Utils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FFHapticUtils extends ApiInfo {
    private static final int ACT_SAMPLE_RATE_24K = 1;
    private static final int ACT_SAMPLE_RATE_48K = 0;
    private static final int MAX_SCALE = 100;
    private static final int MAX_STRENGTH_VALUE = 255;
    private static final String SUFFIX_ACT = ".act";
    private static final String TAG = "FFHapticUtils";
    private static final ExecutorService mExcutor = Executors.newSingleThreadExecutor();

    @SuppressLint({"StaticFieldLeak"})
    private static FFHapticUtils sInstance;
    private Class clazzVibrationEffect;
    private Context mContext;
    private com.appff.haptic.base.c mNonFFLoopThread;
    private Vibrator vibrator;
    private boolean mFFEnable = true;
    private boolean mFFApiSupport = false;
    private boolean mHapticPlayerApiSupport = false;
    private MemoryFile mf = null;
    private final int mFFMajorVersion = 0;
    private final boolean DEBUG = true;

    @SuppressLint({"PrivateApi"})
    private FFHapticUtils() {
        try {
            this.clazzVibrationEffect = Class.forName("android.os.RichTapVibrationEffect");
        } catch (ClassNotFoundException unused) {
            Log.i(TAG, "failed to reflect class: ...VibrationEffect!");
        }
        if (this.clazzVibrationEffect == null) {
            try {
                this.clazzVibrationEffect = Class.forName("android.os.VibrationEffect");
            } catch (ClassNotFoundException unused2) {
                Log.i(TAG, "failed to reflect class:VibrationEffect!");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void freeSharedMemory() {
        if (this.mf != null) {
            Log.d(TAG, "freeSharedMemory, length:" + this.mf.length());
            this.mf.close();
            this.mf = null;
        }
    }

    public static FFHapticUtils getInstance() {
        if (sInstance == null) {
            synchronized (FFHapticUtils.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new FFHapticUtils();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRTPStreamDuration(byte[] bArr) {
        float f5;
        float f6;
        byte b5 = bArr[5];
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 8, bArr2, 0, 4);
        int byteArrayToLong = (int) Utils.byteArrayToLong(bArr2);
        if (b5 == 0) {
            f5 = byteArrayToLong * 1.0f;
            f6 = 48.0f;
        } else {
            if (b5 != 1) {
                Log.e(TAG, "RTP sampleRate is invalid");
                return -1;
            }
            f5 = byteArrayToLong * 1.0f;
            f6 = 24.0f;
        }
        int i5 = (int) ((f5 / f6) + 0.5d);
        Log.d(TAG, "from byte,RTP data duration(ms) = " + i5 + ", sampleRate:" + ((int) b5) + ", dataLength:" + Arrays.toString(bArr2));
        return i5;
    }

    private void playEnvelopeOnNonFF(int i5, int i6) {
        VibrationEffect createOneShot;
        Log.w(TAG, "The system doesn't integrate FF software");
        if (!this.mFFEnable) {
            this.vibrator.cancel();
            this.mNonFFLoopThread.b();
        }
        if (Build.VERSION.SDK_INT < 26) {
            this.vibrator.vibrate(i5);
            return;
        }
        Vibrator vibrator = this.vibrator;
        createOneShot = VibrationEffect.createOneShot(i5, Math.max(1, Math.min(i6, 255)));
        vibrator.vibrate(createOneShot);
    }

    private void playExtPreBakedOnNonFF(int i5, int i6) {
        VibrationEffect createOneShot;
        Vibrator vibrator = this.vibrator;
        if (vibrator == null) {
            Log.e(TAG, "Please call the init method");
            return;
        }
        if (!this.mFFEnable) {
            vibrator.cancel();
            this.mNonFFLoopThread.b();
        }
        if (Build.VERSION.SDK_INT < 26) {
            this.vibrator.vibrate(i5);
            return;
        }
        Vibrator vibrator2 = this.vibrator;
        createOneShot = VibrationEffect.createOneShot(i5, Math.max(1, Math.min(i6, 255)));
        vibrator2.vibrate(createOneShot);
    }

    private void playHePatternOnNonFF(String str, int i5) {
        Log.w(TAG, "The system doesn't integrate FF software");
        com.appff.haptic.base.d.a(this.mContext).b(str, 1, 0, i5, 0);
    }

    private void playStreamOnNonFF(String str, int i5) {
        FileInputStream fileInputStream;
        float f5;
        float f6;
        VibrationEffect createWaveform;
        Log.w(TAG, "The system doesn't integrate FF software");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(str);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e5) {
                e = e5;
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        }
        try {
            fileInputStream.read(new byte[5]);
            int read = fileInputStream.read();
            fileInputStream.read(new byte[2]);
            byte[] bArr = new byte[4];
            fileInputStream.read(bArr);
            int byteArrayToLong = (int) Utils.byteArrayToLong(bArr);
            Log.d(TAG, "data point number = " + byteArrayToLong);
            byte[] bArr2 = new byte[4];
            fileInputStream.read(bArr2);
            int byteArrayToLong2 = (int) Utils.byteArrayToLong(bArr2);
            if (byteArrayToLong2 == 0) {
                fileInputStream.close();
                return;
            }
            Log.d(TAG, "google sin count = " + byteArrayToLong2);
            fileInputStream.read(new byte[16]);
            long[] jArr = new long[byteArrayToLong2];
            int[] iArr = new int[byteArrayToLong2];
            fileInputStream.read(new byte[byteArrayToLong]);
            byte[] bArr3 = new byte[4];
            fileInputStream.read(bArr3);
            if (Utils.byteArrayToLong(bArr3) != 538968870) {
                fileInputStream.close();
                return;
            }
            for (int i6 = 0; i6 < byteArrayToLong2; i6++) {
                byte[] bArr4 = new byte[2];
                fileInputStream.read(bArr4);
                Log.d(TAG, "time[" + i6 + "] = " + Utils.byteArrayToLong(bArr4));
                jArr[i6] = Utils.byteArrayToLong(bArr4);
                byte[] bArr5 = new byte[2];
                fileInputStream.read(bArr5);
                Log.d(TAG, "amplitude[" + i6 + "] = " + Utils.byteArrayToLong(bArr5));
                iArr[i6] = (int) ((Utils.byteArrayToLong(bArr5) * ((long) i5)) / 255);
            }
            if (read == 0) {
                f5 = byteArrayToLong * 1.0f;
                f6 = 48.0f;
            } else if (read != 1) {
                Log.e(TAG, "rtp sampleRate is invalid");
                fileInputStream.close();
                return;
            } else {
                f5 = byteArrayToLong * 1.0f;
                f6 = 24.0f;
            }
            Log.d(TAG, "rtp data duration(ms) = " + ((int) ((f5 / f6) + 0.5d)));
            if (!this.mFFEnable) {
                this.vibrator.cancel();
                this.mNonFFLoopThread.b();
            }
            if (Build.VERSION.SDK_INT >= 26) {
                Vibrator vibrator = this.vibrator;
                createWaveform = VibrationEffect.createWaveform(jArr, iArr, -1);
                vibrator.vibrate(createWaveform);
            } else {
                this.vibrator.vibrate(jArr, -1);
            }
            fileInputStream.close();
        } catch (Exception e7) {
            e = e7;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
            throw th;
        }
    }

    public FFHapticUtils init(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context shouldn't be null");
        }
        Log.d(TAG, "init ,version:" + ApiInfo.VERSION_NAME + " versionCode:" + ApiInfo.VERSION_CODE);
        this.vibrator = (Vibrator) context.getSystemService("vibrator");
        this.mContext = context;
        useNonFF(false);
        return sInstance;
    }

    public boolean isNonFFMode() {
        return (supportFF() && this.mFFEnable) ? false : true;
    }

    public void playEnvelope(int[] iArr, float[] fArr, int[] iArr2, boolean z5) {
        playEnvelope(iArr, fArr, iArr2, z5, 255);
    }

    public void playExtPreBaked(int i5, int i6) {
        boolean z5;
        if (this.vibrator == null) {
            Log.e(TAG, "Please call the init method");
            return;
        }
        if (i5 < 0) {
            throw new IllegalArgumentException("Wrong parameter effect is null!");
        }
        if (i6 < 1 || i6 > 100) {
            throw new IllegalArgumentException("Wrong parameter {strength=" + i6 + "}, which should be between 1 and 100 included!");
        }
        if (!this.mFFEnable || (!(z5 = this.mFFApiSupport) && this.mHapticPlayerApiSupport)) {
            playExtPreBakedOnNonFF(65, (i6 * 255) / 100);
            return;
        }
        if (!z5) {
            Log.e(TAG, "FF is enabled ,no api support playExtPreBaked");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                mExcutor.execute(new b(this, i5, i6));
            } else {
                Log.e(TAG, "The system is low than 26,does not support FF!!");
            }
        } catch (Exception e5) {
            e5.printStackTrace();
            Log.w(TAG, "The system doesn't integrate FF software");
        }
    }

    public void playExtPreBakedForHe(int i5, int i6) {
        if (i5 < 0 || i5 > 100) {
            throw new IllegalArgumentException("Wrong parameter {intensity:" + i5 + "}, which should be between [1, 100]!");
        }
        if (i6 < 0 || i6 > 100) {
            throw new IllegalArgumentException("Wrong parameter {freq:" + i6 + "}, which should be between [1, 100]!");
        }
        if (!this.mFFEnable) {
            playExtPreBakedOnNonFF(com.appff.haptic.base.d.a(i5, i6), i5);
            return;
        }
        if (this.mFFApiSupport) {
            mExcutor.execute(new d(this, i5, i6));
        } else if (this.mHapticPlayerApiSupport) {
            l.a(Utils.getTransientJsonString(i5, i6), 1);
        } else {
            Log.e(TAG, "FF is enabled ,no api support playExtPreBakedForHe");
        }
    }

    public void playOneShot(long j5, int i5) {
        VibrationEffect createOneShot;
        if (this.vibrator == null) {
            Log.e(TAG, "Please call the init method");
            return;
        }
        Log.d(TAG, "playOneShot amplitude:" + i5);
        if (!this.mFFEnable) {
            this.vibrator.cancel();
            this.mNonFFLoopThread.b();
        }
        if (Build.VERSION.SDK_INT < 26) {
            this.vibrator.vibrate(j5);
            return;
        }
        Vibrator vibrator = this.vibrator;
        createOneShot = VibrationEffect.createOneShot(j5, i5);
        vibrator.vibrate(createOneShot);
    }

    public void playPattern(File file, int i5) {
        playPattern(file, i5, 255);
    }

    public void playRTPStream(String str) {
        playRTPStream(str, 255);
    }

    public void playWaveform(long[] jArr, int i5) {
        VibrationEffect createWaveform;
        Vibrator vibrator = this.vibrator;
        if (vibrator == null) {
            Log.e(TAG, "Please call the init method");
            return;
        }
        if (!this.mFFEnable) {
            vibrator.cancel();
            this.mNonFFLoopThread.b();
        }
        if (Build.VERSION.SDK_INT < 26) {
            this.vibrator.vibrate(jArr, i5);
            return;
        }
        Vibrator vibrator2 = this.vibrator;
        createWaveform = VibrationEffect.createWaveform(jArr, i5);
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

    public void sendLoopParameter(int i5, int i6) {
        if (i5 < 1 || i5 > 255) {
            throw new IllegalArgumentException("Wrong parameter {amplitude: " + i5 + "}, which should be [1, 255]!");
        }
        if (i6 < 0 || i6 > 1000) {
            throw new IllegalArgumentException("Wrong parameter {interval: " + i6 + "}, which should be [0, 1000]!");
        }
        if (!this.mFFEnable) {
            this.mNonFFLoopThread.b(new com.appff.haptic.base.b(null, -1, i6, i5, -1));
        } else if (this.mFFApiSupport) {
            mExcutor.execute(new k(this, i6, i5));
        } else if (this.mHapticPlayerApiSupport) {
            l.a(i6, i5, 0);
        } else {
            Log.e(TAG, "no api support sendLoopParameter(amplitude, interval) ");
        }
    }

    public void stop() {
        Log.d(TAG, "stop");
        if (!this.mFFEnable) {
            com.appff.haptic.base.c cVar = this.mNonFFLoopThread;
            if (cVar != null) {
                cVar.b();
            }
        } else if (this.mFFApiSupport) {
            Context context = this.mContext;
            if (context != null) {
                com.appff.haptic.base.d.a(context).a();
            }
        } else if (this.mHapticPlayerApiSupport) {
            l.b();
        }
        Vibrator vibrator = this.vibrator;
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
        boolean a5 = l.a();
        Log.d(TAG, "support haptic player:" + a5);
        return a5;
    }

    public void useNonFF(boolean z5) {
        boolean z6;
        StringBuilder sb = new StringBuilder();
        sb.append("useNonFF start nonFF = ");
        sb.append(!this.mFFEnable);
        Log.d(TAG, sb.toString());
        if (supportFF()) {
            z6 = !z5;
        } else {
            Log.w(TAG, "the system doesn't integrate FF software");
            z6 = false;
        }
        this.mFFEnable = z6;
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
        StringBuilder sb2 = new StringBuilder();
        sb2.append("useNonFF end nonFF = ");
        sb2.append(!this.mFFEnable);
        Log.d(TAG, sb2.toString());
    }

    public void playEnvelope(int[] iArr, float[] fArr, int[] iArr2, boolean z5, int i5) {
        if (this.vibrator == null) {
            Log.e(TAG, "Please call the init method");
            return;
        }
        for (int i6 = 0; i6 < 4; i6++) {
            if (iArr[i6] < 0) {
                throw new IllegalArgumentException("relative time can not be negative");
            }
            if (fArr[i6] < 0.0f) {
                throw new IllegalArgumentException("scale can not be negative");
            }
            if (iArr2[i6] < 0) {
                throw new IllegalArgumentException("freq must be positive");
            }
        }
        if (i5 < -1 || i5 == 0 || i5 > 255) {
            throw new IllegalArgumentException("amplitude must either be DEFAULT_AMPLITUDE, or between 1 and 255 inclusive (amplitude=" + i5 + ")");
        }
        int[] iArr3 = new int[fArr.length];
        int[] copyOfRange = Arrays.copyOfRange(iArr, 0, 4);
        int i7 = copyOfRange[3];
        if (!this.mFFEnable || (!this.mFFApiSupport && this.mHapticPlayerApiSupport)) {
            playEnvelopeOnNonFF(i7, (int) (Math.max(fArr[1], fArr[2]) * i5));
            return;
        }
        for (int i8 = 0; i8 < fArr.length; i8++) {
            iArr3[i8] = (int) (fArr[i8] * 100.0f);
        }
        int[] copyOfRange2 = Arrays.copyOfRange(iArr2, 0, 4);
        if (!this.mFFApiSupport) {
            Log.e(TAG, "FF is enabled ,no api support playExtPreBakedForHe");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                mExcutor.execute(new e(this, copyOfRange, iArr3, copyOfRange2, z5, i5));
            } else {
                Log.e(TAG, "The system is low than 26,does not support FF!!");
            }
        } catch (Exception e5) {
            e5.printStackTrace();
            Log.w(TAG, "The system doesn't integrate FF software");
        }
    }

    public void playPattern(File file, int i5, int i6) {
        String str;
        if (this.vibrator == null) {
            Log.e(TAG, "Please call the init method");
            return;
        }
        if (i5 < 1) {
            throw new IllegalArgumentException("Wrong parameter {loop: " + i5 + "} less than 1!");
        }
        if (!Utils.validatePath(file.getPath(), Utils.SUFFIX_HE)) {
            throw new IllegalArgumentException("Wrong parameter {patternFile: " + file.getPath() + "} doesn't exist or has wrong file format!");
        }
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else {
                    sb.append(readLine);
                }
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        if (!Utils.fileMatchSuffix(file.getPath(), Utils.SUFFIX_HE)) {
            str = "Input file is not he format!!";
        } else if (!this.mFFEnable) {
            stop();
            this.mNonFFLoopThread.a(new com.appff.haptic.base.b(sb.toString(), i5, 0, i6, 0));
            return;
        } else if (this.mFFApiSupport) {
            mExcutor.execute(new g(this, sb, i5, i6));
            return;
        } else {
            if (this.mHapticPlayerApiSupport) {
                l.a(file, i5, 0, i6, 0);
                return;
            }
            str = "no api support playPattern";
        }
        Log.e(TAG, str);
    }

    public void playRTPStream(String str, int i5) {
        boolean z5;
        if (this.vibrator == null) {
            Log.e(TAG, "Please call the init method");
            return;
        }
        if (!Utils.validatePath(str, SUFFIX_ACT)) {
            throw new IllegalArgumentException("Wrong parameter {filePath: " + str + "} doesn't exist or has illegal format!");
        }
        if (!this.mFFEnable || (!(z5 = this.mFFApiSupport) && this.mHapticPlayerApiSupport)) {
            playStreamOnNonFF(str, i5);
        } else if (z5) {
            mExcutor.execute(new f(this, str, i5));
        } else {
            Log.d(TAG, "FF is enabled ,use haptic player api ,but haven't api support playRTPStream");
        }
    }

    public void playWaveform(long[] jArr, int[] iArr, int i5) {
        VibrationEffect createWaveform;
        Vibrator vibrator = this.vibrator;
        if (vibrator == null) {
            Log.e(TAG, "Please call the init method");
            return;
        }
        if (!this.mFFEnable) {
            vibrator.cancel();
            this.mNonFFLoopThread.b();
        }
        if (Build.VERSION.SDK_INT < 26) {
            this.vibrator.vibrate(jArr, i5);
            return;
        }
        Vibrator vibrator2 = this.vibrator;
        createWaveform = VibrationEffect.createWaveform(jArr, iArr, i5);
        vibrator2.vibrate(createWaveform);
    }

    public void sendLoopParameter(int i5, int i6, int i7) {
        if (i5 < 1 || i5 > 255) {
            throw new IllegalArgumentException("Wrong parameter {amplitude: " + i5 + "}, which should be [1, 255]!");
        }
        if (i6 < 0 || i6 > 1000) {
            throw new IllegalArgumentException("Wrong parameter {interval: " + i6 + "}, which should be [0, 1000]!");
        }
        if (!this.mFFEnable) {
            this.mNonFFLoopThread.b(new com.appff.haptic.base.b(null, -1, i6, i5, i7));
        } else if (this.mFFApiSupport) {
            mExcutor.execute(new c(this, i6, i5, i7));
        } else if (this.mHapticPlayerApiSupport) {
            l.a(i6, i5, i7);
        } else {
            Log.e(TAG, "no api support sendLoopParameter(amplitude, interval, freq)");
        }
    }

    public void playPattern(File file, int i5, int i6, int i7, int i8) {
        String str;
        if (this.vibrator == null) {
            Log.e(TAG, "Please call the init method");
            return;
        }
        if (i5 < 1) {
            throw new IllegalArgumentException("Wrong parameter {loop: " + i5 + "} less than 1!");
        }
        if (!Utils.validatePath(file.getPath(), Utils.SUFFIX_HE)) {
            throw new IllegalArgumentException("Wrong parameter {patternFile: " + file.getPath() + "} doesn't exist or has wrong file format!");
        }
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else {
                    sb.append(readLine);
                }
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        if (!Utils.fileMatchSuffix(file.getPath(), Utils.SUFFIX_HE)) {
            str = "Input file is not he format!!";
        } else if (!this.mFFEnable) {
            stop();
            this.mNonFFLoopThread.a(new com.appff.haptic.base.b(sb.toString(), i5, i6, i7, i8));
            return;
        } else if (this.mFFApiSupport) {
            mExcutor.execute(new h(this, sb, i5, i6, i7, i8));
            return;
        } else {
            if (this.mHapticPlayerApiSupport) {
                l.a(file, i5, i6, i7, i8);
                return;
            }
            str = "no api support playPattern(patternFile, loop, interval, amplitude, freq)";
        }
        Log.e(TAG, str);
    }

    public void playPattern(String str, int i5) {
        playPattern(str, i5, 255);
    }

    public void playPattern(String str, int i5, int i6) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Wrong parameter {string: " + str + "} is null!");
        }
        if (i5 < 1) {
            throw new IllegalArgumentException("Wrong parameter {loop: " + i5 + "} less than 1!");
        }
        if (!this.mFFEnable) {
            stop();
            this.mNonFFLoopThread.a(new com.appff.haptic.base.b(str, i5, 0, i6, 0));
        } else if (this.mFFApiSupport) {
            mExcutor.execute(new i(this, str, i5, i6));
        } else if (this.mHapticPlayerApiSupport) {
            l.a(str, i5, 0, i6, 0);
        } else {
            Log.e(TAG, "no api support playPattern(string, loop, amplitude)");
        }
    }

    public void playPattern(String str, int i5, int i6, int i7, int i8) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Wrong parameter {string: " + str + "} is null!");
        }
        if (i5 < 1) {
            throw new IllegalArgumentException("Wrong parameter {loop: " + i5 + "} less than 1!");
        }
        if (i6 < 0 || i6 > 1000) {
            throw new IllegalArgumentException("Wrong parameter {interval: " + i6 + "} less than 0, or greater than 1000!");
        }
        if (!this.mFFEnable) {
            stop();
            this.mNonFFLoopThread.a(new com.appff.haptic.base.b(str, i5, i6, i7, i8));
        } else if (this.mFFApiSupport) {
            mExcutor.execute(new j(this, str, i5, i6, i7, i8));
        } else if (this.mHapticPlayerApiSupport) {
            l.a(str, i5, i6, i7, i8);
        } else {
            Log.e(TAG, "no api support playPattern(string, loop, interval, amplitude, freq)");
        }
    }
}
