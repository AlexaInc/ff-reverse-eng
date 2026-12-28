package com.FF.voiceengine;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AudioPlayer {
    private static final int DEFAULT_BYTES_PER_SAMPLE = 2;
    private static final int DEFAULT_CHANNEL_NUM = 2;
    private static final int DEFAULT_MODE = 1;
    private static final int DEFAULT_SAMPLE_RATE = 44100;
    private static final int DEFAULT_STREAM_TYPE = 3;
    private static final String TAG = "FFVoiceAudioPlayer";
    private static AudioTrack mAudioTrack = null;
    private static int mBytesPerSample = 0;
    private static int mChannelNum = 0;
    public static ByteBuffer mInBuffer = null;
    private static int mInitStatus = 100;
    private static boolean mIsLoopExit;
    private static boolean mIsPlayerStarted;
    private static int mMinBufferSize;
    private static int mMode;
    private static int mPlayStatus;
    private static Thread mPlayerThread;
    private static int mSamplerate;
    private static int mStreamType;
    private static int usageAttribute;
    private static final int DEFAULT_USAGE = getDefaultUsageAttribute();
    private static int audioRecordSessionID = -1;
    private static boolean mIsStreamVoice = true;

    private static class AudioPlayerRunnable implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                int i5 = (((AudioPlayer.mSamplerate * AudioPlayer.mChannelNum) * AudioPlayer.mBytesPerSample) / 100) * 2;
                while (!AudioPlayer.mIsLoopExit && !Thread.interrupted()) {
                    int unused = AudioPlayer.mMinBufferSize;
                    if (AudioPlayer.mInBuffer == null) {
                        AudioPlayer.mInBuffer = ByteBuffer.allocateDirect(i5);
                    }
                    int i6 = 0;
                    Arrays.fill(AudioPlayer.mInBuffer.array(), (byte) 0);
                    AudioPlayer.mInBuffer.clear();
                    AudioPlayer.OnAudioPlayerRefresh(AudioPlayer.mInBuffer, AudioPlayer.mSamplerate, AudioPlayer.mChannelNum, AudioPlayer.mBytesPerSample);
                    if (AudioPlayer.mAudioTrack != null) {
                        try {
                            AudioTrack audioTrack = AudioPlayer.mAudioTrack;
                            ByteBuffer byteBuffer = AudioPlayer.mInBuffer;
                            i6 = audioTrack.write(byteBuffer, byteBuffer.capacity(), 0);
                        } catch (NoSuchMethodError unused2) {
                            AudioPlayer.mAudioTrack.write(AudioPlayer.mInBuffer.array(), 0, i5);
                        }
                        if (i6 == -3) {
                            NativeEngine.WriteLog(10, AudioPlayer.TAG, "Error ERROR_INVALID_OPERATION");
                            AudioPlayer.mPlayStatus = -3;
                        } else if (i6 == -2) {
                            NativeEngine.WriteLog(10, AudioPlayer.TAG, "Error ERROR_BAD_VALUE");
                            AudioPlayer.mPlayStatus = -2;
                        } else {
                            AudioPlayer.mPlayStatus = AudioPlayer.mAudioTrack.getPlayState();
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                NativeEngine.WriteLog(10, AudioPlayer.TAG, "AudioPlayer thread exit!");
            }
        }

        private AudioPlayerRunnable() {
        }
    }

    public static void OnAudioPlayer(int i5) {
        NativeEngine.WriteLog(40, TAG, "AudioRecorder : " + i5);
        if (i5 != 0) {
            startPlayer();
        } else {
            stopPlayer();
        }
    }

    public static void OnAudioPlayerRefresh(ByteBuffer byteBuffer, int i5, int i6, int i7) {
        NativeEngine.AudioPlayerBufRefresh(byteBuffer, i5, i6, i7);
    }

    @TargetApi(21)
    private static AudioTrack createAudioTrackOnLollipopOrHigher(int i5, int i6, int i7, int i8) {
        NativeEngine.WriteLog(40, TAG, "createAudioTrackOnLollipopOrHigher");
        int nativeOutputSampleRate = AudioTrack.getNativeOutputSampleRate(0);
        NativeEngine.WriteLog(40, TAG, "nativeOutputSampleRate: " + nativeOutputSampleRate);
        if (i5 != nativeOutputSampleRate) {
            NativeEngine.WriteLog(40, TAG, "Unable to use fast mode since requested sample rate is not native,native rate:" + nativeOutputSampleRate);
        }
        int defaultUsageAttribute = getDefaultUsageAttribute();
        usageAttribute = defaultUsageAttribute;
        if (defaultUsageAttribute != DEFAULT_USAGE) {
            NativeEngine.WriteLog(40, TAG, "A non default usage attribute is used: " + usageAttribute);
        }
        int i9 = 1;
        int i10 = 2;
        if (mStreamType == 0) {
            i9 = 2;
            i10 = 1;
        }
        AudioAttributes build = new AudioAttributes.Builder().setUsage(i9).setContentType(i10).build();
        AudioFormat build2 = new AudioFormat.Builder().setEncoding(i8).setSampleRate(i5).setChannelMask(i6).build();
        int i11 = mMode;
        int i12 = audioRecordSessionID;
        return new AudioTrack(build, build2, i7, i11, i12 == -1 ? 0 : i12);
    }

    private static int getDefaultUsageAttribute() {
        return getDefaultUsageAttributeOnLollipopOrHigher();
    }

    @TargetApi(21)
    private static int getDefaultUsageAttributeOnLollipopOrHigher() {
        return mStreamType == 3 ? 1 : 2;
    }

    public static int getPlayerInitStatus() {
        return mInitStatus;
    }

    public static int getPlayerStatus() {
        return mPlayStatus;
    }

    public static void initPlayer() {
        initPlayer(DEFAULT_SAMPLE_RATE, 2, 2, false);
    }

    public static boolean isPlayerStarted() {
        return mIsPlayerStarted;
    }

    public static void setAudioRecordSessionID(int i5) {
        audioRecordSessionID = i5;
        if (mIsPlayerStarted) {
            OnAudioPlayer(0);
            initPlayer(mSamplerate, mChannelNum, mBytesPerSample, mIsStreamVoice);
            OnAudioPlayer(1);
        }
    }

    public static boolean startPlayer() {
        int i5;
        AudioTrack audioTrack = mAudioTrack;
        if (audioTrack == null || (i5 = mInitStatus) == -2 || i5 == 0) {
            NativeEngine.WriteLog(10, TAG, "Player cannot be started because initial fail !");
            mInBuffer = null;
            AudioTrack audioTrack2 = mAudioTrack;
            if (audioTrack2 != null) {
                audioTrack2.release();
            }
            return false;
        }
        if (mIsPlayerStarted) {
            NativeEngine.WriteLog(10, TAG, "Player already started !");
            return false;
        }
        audioTrack.play();
        mIsLoopExit = false;
        Thread thread = new Thread(new AudioPlayerRunnable());
        mPlayerThread = thread;
        thread.start();
        mIsPlayerStarted = true;
        NativeEngine.WriteLog(40, TAG, "Start audio player success !");
        return true;
    }

    public static void stopPlayer() {
        if (mIsPlayerStarted) {
            mIsLoopExit = true;
            try {
                mPlayerThread.interrupt();
                mPlayerThread.join(5000L);
            } catch (InterruptedException e5) {
                e5.printStackTrace();
            }
            AudioTrack audioTrack = mAudioTrack;
            if (audioTrack != null) {
                if (audioTrack.getPlayState() == 3) {
                    mAudioTrack.stop();
                }
                mAudioTrack.release();
            }
            mIsPlayerStarted = false;
            mInBuffer = null;
            NativeEngine.WriteLog(40, TAG, "Stop audio player success !");
        }
    }

    @TargetApi(9)
    public static void initPlayer(int i5, int i6, int i7, boolean z5) {
        mStreamType = 3;
        mSamplerate = i5;
        mChannelNum = i6;
        mBytesPerSample = i7;
        mMode = 1;
        mIsStreamVoice = z5;
        if (z5) {
            mStreamType = 0;
            NativeEngine.WriteLog(40, TAG, "## player set voice stream:STREAM_VOICE_CALL");
        } else {
            mStreamType = 3;
            NativeEngine.WriteLog(40, TAG, "## player set voice stream:STREAM_MUSIC");
        }
        int i8 = 4;
        if (i6 != 1 && i6 == 2) {
            i8 = 12;
        }
        int i9 = i7 != 1 ? 2 : 3;
        int minBufferSize = AudioTrack.getMinBufferSize(mSamplerate, i8, i9);
        mMinBufferSize = minBufferSize;
        if (minBufferSize == -2) {
            NativeEngine.WriteLog(10, TAG, "Invalid parameter !");
            mInitStatus = -2;
            return;
        }
        NativeEngine.WriteLog(40, TAG, "getMinBufferSize = " + mMinBufferSize + " bytes samplerate:" + mSamplerate);
        try {
            AudioTrack createAudioTrackOnLollipopOrHigher = createAudioTrackOnLollipopOrHigher(mSamplerate, i8, mMinBufferSize, i9);
            mAudioTrack = createAudioTrackOnLollipopOrHigher;
            if (createAudioTrackOnLollipopOrHigher != null && createAudioTrackOnLollipopOrHigher.getState() == 0) {
                NativeEngine.WriteLog(10, TAG, "AudioPlayer initialize fail !");
                mInitStatus = 0;
                mAudioTrack.release();
            } else {
                int i10 = (((mSamplerate * mChannelNum) * mBytesPerSample) / 100) * 2;
                if (i10 > mMinBufferSize) {
                    NativeEngine.WriteLog(10, TAG, "Error play buffer overflow!");
                }
                mInBuffer = ByteBuffer.allocateDirect(i10);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            NativeEngine.WriteLog(10, TAG, "AudioPlayer initialize fail !");
            mInitStatus = 0;
            AudioTrack audioTrack = mAudioTrack;
            if (audioTrack != null) {
                audioTrack.release();
            }
        }
    }
}
