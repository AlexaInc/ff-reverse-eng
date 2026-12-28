package com.FF.voiceengine;

import android.annotation.TargetApi;
import android.media.AudioFormat;
import android.media.AudioRecord;
import com.FF.voiceengine.FFVoiceConst;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AudioRecorder {
    private static String AudioName = null;
    private static String AudioRecordError = null;
    private static final boolean DEBUG = false;
    private static final int DEFAULT_BYTES_PER_SAMPLE = 2;
    private static final int DEFAULT_CHANNEL_NUM = 2;
    private static final int DEFAULT_SAMPLE_RATE = 44100;
    private static final int DEFAULT_SOURCE = 1;
    private static final String TAG = "FFVoiceAudioRecorder";
    private static boolean isReleased = true;
    private static AudioRecord mAudioRecord = null;
    private static int mBytesPerSample = 0;
    private static int mChannelNum = 0;
    private static int mCounter = 1;
    private static int mInitStatus = 100;
    private static boolean mInitSuceed = false;
    private static boolean mIsLoopExit = false;
    private static boolean mIsRecorderStarted = false;
    private static int mLoopCounter = 1;
    private static int mMicSource = 0;
    private static int mMinBufferSize = 0;
    public static ByteBuffer mOutBuffer = null;
    private static int mRecordStatus = 0;
    private static Thread mRecorderThread = null;
    private static int mSamplerate = 0;
    private static int mTypeSpeech = 1;
    private static boolean needChangeMode;
    private static boolean pauseRecord;
    private static int readBufSize;

    private static class AudioRecorderRunnable implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            while (!AudioRecorder.mIsLoopExit && !Thread.interrupted()) {
                try {
                    if (AudioRecorder.mInitSuceed) {
                        int unused = AudioRecorder.readBufSize;
                        int unused2 = AudioRecorder.mMinBufferSize;
                    }
                    if (AudioRecorder.mInitSuceed) {
                        if (AudioRecorder.mOutBuffer == null) {
                            AudioRecorder.mOutBuffer = ByteBuffer.allocateDirect((((AudioRecorder.mSamplerate * AudioRecorder.mChannelNum) * AudioRecorder.mBytesPerSample) / 100) * 2);
                        }
                        AudioRecord audioRecord = AudioRecorder.mAudioRecord;
                        ByteBuffer byteBuffer = AudioRecorder.mOutBuffer;
                        int read = audioRecord.read(byteBuffer, byteBuffer.capacity());
                        if (read > 0) {
                            if (AudioRecorder.mLoopCounter < 5) {
                                int unused3 = AudioRecorder.mLoopCounter;
                            }
                            AudioRecorder.OnAudioRecorderRefresh(AudioRecorder.mOutBuffer, AudioRecorder.mSamplerate, AudioRecorder.mChannelNum, AudioRecorder.mBytesPerSample);
                            AudioRecorder.mRecordStatus = 3;
                        } else {
                            if (read == -3) {
                                AudioRecorder.mInitStatus = read;
                                AudioRecorder.AudioRecordError = "Error ERROR_INVALID_OPERATION";
                            } else if (read == -2) {
                                AudioRecorder.mInitStatus = read;
                                AudioRecorder.AudioRecordError = "Error ERROR_BAD_VALUE";
                            } else if (read == -1) {
                                AudioRecorder.mInitStatus = read;
                                AudioRecorder.AudioRecordError = "Error Other ERRORs";
                            } else if (read == 0) {
                                AudioRecorder.mInitStatus = -5;
                                AudioRecorder.AudioRecordError = "Error Record Size=0, maybe record right NOT be enabled in some special android phone!!";
                            }
                            if (read == 0) {
                                AudioRecorder.mRecordStatus = -4;
                            }
                            AudioRecorder.mRecordStatus = read;
                            Arrays.fill(AudioRecorder.mOutBuffer.array(), (byte) 0);
                            AudioRecorder.OnAudioRecorderRefresh(AudioRecorder.mOutBuffer, AudioRecorder.mSamplerate, AudioRecorder.mChannelNum, AudioRecorder.mBytesPerSample);
                            Thread.sleep(20L);
                            if (AudioRecorder.mLoopCounter < 5 && AudioRecorder.mLoopCounter >= 0) {
                                NativeEngine.WriteLog(10, AudioRecorder.TAG, AudioRecorder.AudioRecordError);
                            }
                        }
                        AudioRecorder.mLoopCounter++;
                    } else {
                        if (AudioRecorder.mOutBuffer == null) {
                            AudioRecorder.mOutBuffer = ByteBuffer.allocateDirect((((AudioRecorder.mSamplerate * AudioRecorder.mChannelNum) * AudioRecorder.mBytesPerSample) / 100) * 2);
                        }
                        ByteBuffer byteBuffer2 = AudioRecorder.mOutBuffer;
                        if (byteBuffer2 != null) {
                            Arrays.fill(byteBuffer2.array(), (byte) 0);
                            AudioRecorder.OnAudioRecorderRefresh(AudioRecorder.mOutBuffer, AudioRecorder.mSamplerate, AudioRecorder.mChannelNum, AudioRecorder.mBytesPerSample);
                        }
                        Thread.sleep(20L);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    NativeEngine.WriteLog(10, AudioRecorder.TAG, "Recorder thread exit!");
                    return;
                }
            }
            NativeEngine.WriteLog(40, AudioRecorder.TAG, "Recorder thread exit!");
        }

        private AudioRecorderRunnable() {
        }
    }

    public static void OnAudioRecorder(int i5) {
        try {
            if (i5 != 0) {
                startRecorder();
            } else {
                stopRecorder();
                mInitSuceed = false;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void OnAudioRecorderRefresh(ByteBuffer byteBuffer, int i5, int i6, int i7) {
        try {
            NativeEngine.AudioRecorderBufRefresh(byteBuffer, i5, i6, i7);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void OnAudioRecorderTmp(int i5) {
        try {
            NativeEngine.WriteLog(40, TAG, "enter OnAudioRecorderTmp : " + i5);
            if (!mInitSuceed) {
                NativeEngine.WriteLog(10, TAG, "OnAudioRecorderTmp return because already stop avsessionMgr");
                return;
            }
            if (i5 != 0) {
                if (pauseRecord) {
                    if (AudioMgr.hasChangedCoutum()) {
                        needChangeMode = true;
                        AudioMgr.restoreOldMode();
                    } else {
                        needChangeMode = false;
                    }
                    NativeEngine.WriteLog(10, TAG, "delay  150ms");
                    new Timer().schedule(new TimerTask() { // from class: com.FF.voiceengine.AudioRecorder.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            try {
                                if (AudioRecorder.pauseRecord) {
                                    AudioRecorder.startRecorder();
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    }, 150L);
                }
            } else if (mIsRecorderStarted) {
                stopRecorder();
                pauseRecord = true;
            }
            NativeEngine.WriteLog(40, TAG, "leave OnAudioRecorderTmp : " + i5);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @TargetApi(FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON)
    private static AudioRecord createAudioRecordOnMarshmallowOrHigher(int i5, int i6, int i7, int i8) {
        AudioRecord.Builder audioSource;
        AudioRecord.Builder audioFormat;
        AudioRecord.Builder bufferSizeInBytes;
        AudioRecord build;
        NativeEngine.WriteLog(40, TAG, "createAudioRecordOnMarshmallowOrHigher audioSource:" + i5);
        audioSource = p.a().setAudioSource(i5);
        audioFormat = audioSource.setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(i6).setChannelMask(i7).build());
        bufferSizeInBytes = audioFormat.setBufferSizeInBytes(i8);
        build = bufferSizeInBytes.build();
        return build;
    }

    public static int getRecorderInitStatus() {
        return mInitStatus;
    }

    public static int getRecorderStatus() {
        return mRecordStatus;
    }

    public static void initRecorder() {
        initRecorder(DEFAULT_SAMPLE_RATE, 2, 2, mTypeSpeech);
    }

    private static void initWithLatestParm() {
        initRecorder(mSamplerate, mChannelNum, mBytesPerSample, mTypeSpeech);
    }

    public static boolean isRecorderStarted() {
        return mIsRecorderStarted;
    }

    public static boolean startRecorder() {
        if (mIsRecorderStarted) {
            NativeEngine.WriteLog(10, TAG, "Recorder already started !");
            return false;
        }
        if (mInitSuceed) {
            if (isReleased) {
                initWithLatestParm();
            }
            mAudioRecord.startRecording();
        } else {
            NativeEngine.WriteLog(10, TAG, "Recorder not init successed.");
            NativeEngine.WriteLog(10, TAG, "Output mute data");
        }
        mIsLoopExit = false;
        Thread thread = new Thread(new AudioRecorderRunnable());
        mRecorderThread = thread;
        thread.start();
        mIsRecorderStarted = true;
        NativeEngine.WriteLog(40, TAG, "Start audio recorder success !");
        return true;
    }

    public static void stopRecorder() {
        if (mIsRecorderStarted) {
            mIsLoopExit = true;
            try {
                mRecorderThread.interrupt();
                mRecorderThread.join(5000L);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (mInitSuceed && mAudioRecord.getRecordingState() == 3) {
                try {
                    mAudioRecord.stop();
                    mAudioRecord.release();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
            isReleased = true;
            mIsRecorderStarted = false;
            mOutBuffer = null;
            NativeEngine.WriteLog(40, TAG, "Stop audio recorder success !");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000c, B:5:0x0010, B:7:0x0016, B:8:0x001d, B:11:0x0027, B:16:0x0031, B:17:0x003c, B:23:0x005e, B:25:0x0079, B:26:0x0084, B:28:0x00a9, B:29:0x00c3, B:31:0x00cb, B:32:0x00db, B:34:0x00df, B:36:0x00e5, B:42:0x00b6, B:45:0x0037), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000c, B:5:0x0010, B:7:0x0016, B:8:0x001d, B:11:0x0027, B:16:0x0031, B:17:0x003c, B:23:0x005e, B:25:0x0079, B:26:0x0084, B:28:0x00a9, B:29:0x00c3, B:31:0x00cb, B:32:0x00db, B:34:0x00df, B:36:0x00e5, B:42:0x00b6, B:45:0x0037), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cb A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000c, B:5:0x0010, B:7:0x0016, B:8:0x001d, B:11:0x0027, B:16:0x0031, B:17:0x003c, B:23:0x005e, B:25:0x0079, B:26:0x0084, B:28:0x00a9, B:29:0x00c3, B:31:0x00cb, B:32:0x00db, B:34:0x00df, B:36:0x00e5, B:42:0x00b6, B:45:0x0037), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x000c, B:5:0x0010, B:7:0x0016, B:8:0x001d, B:11:0x0027, B:16:0x0031, B:17:0x003c, B:23:0x005e, B:25:0x0079, B:26:0x0084, B:28:0x00a9, B:29:0x00c3, B:31:0x00cb, B:32:0x00db, B:34:0x00df, B:36:0x00e5, B:42:0x00b6, B:45:0x0037), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void initRecorder(int r16, int r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.FF.voiceengine.AudioRecorder.initRecorder(int, int, int, int):void");
    }
}
