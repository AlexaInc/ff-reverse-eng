package com.FF.voiceengine;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AudioPlayer {
    private static final int DEFAULT_BYTES_PER_SAMPLE = 2;
    private static final int DEFAULT_CHANNEL_NUM = 2;
    private static final int DEFAULT_MODE = 1;
    private static final int DEFAULT_SAMPLE_RATE = 44100;
    private static final int DEFAULT_STREAM_TYPE = 3;
    private static final java.lang.String TAG = "FFVoiceAudioPlayer";
    private static android.media.AudioTrack mAudioTrack = null;
    private static int mBytesPerSample = 0;
    private static int mChannelNum = 0;
    public static java.nio.ByteBuffer mInBuffer = null;
    private static int mInitStatus = 100;
    private static boolean mIsLoopExit;
    private static boolean mIsPlayerStarted;
    private static int mMinBufferSize;
    private static int mMode;
    private static int mPlayStatus;
    private static java.lang.Thread mPlayerThread;
    private static int mSamplerate;
    private static int mStreamType;
    private static int usageAttribute;
    private static final int DEFAULT_USAGE = getDefaultUsageAttribute();
    private static int audioRecordSessionID = -1;
    private static boolean mIsStreamVoice = true;

    private static class AudioPlayerRunnable implements java.lang.Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                int i9 = (((com.FF.voiceengine.AudioPlayer.mSamplerate * com.FF.voiceengine.AudioPlayer.mChannelNum) * com.FF.voiceengine.AudioPlayer.mBytesPerSample) / 100) * 2;
                while (!com.FF.voiceengine.AudioPlayer.mIsLoopExit && !java.lang.Thread.interrupted()) {
                    int unused = com.FF.voiceengine.AudioPlayer.mMinBufferSize;
                    if (com.FF.voiceengine.AudioPlayer.mInBuffer == null) {
                        com.FF.voiceengine.AudioPlayer.mInBuffer = java.nio.ByteBuffer.allocateDirect(i9);
                    }
                    int i10 = 0;
                    java.util.Arrays.fill(com.FF.voiceengine.AudioPlayer.mInBuffer.array(), (byte) 0);
                    com.FF.voiceengine.AudioPlayer.mInBuffer.clear();
                    com.FF.voiceengine.AudioPlayer.OnAudioPlayerRefresh(com.FF.voiceengine.AudioPlayer.mInBuffer, com.FF.voiceengine.AudioPlayer.mSamplerate, com.FF.voiceengine.AudioPlayer.mChannelNum, com.FF.voiceengine.AudioPlayer.mBytesPerSample);
                    if (com.FF.voiceengine.AudioPlayer.mAudioTrack != null) {
                        try {
                            android.media.AudioTrack audioTrack = com.FF.voiceengine.AudioPlayer.mAudioTrack;
                            java.nio.ByteBuffer byteBuffer = com.FF.voiceengine.AudioPlayer.mInBuffer;
                            i10 = audioTrack.write(byteBuffer, byteBuffer.capacity(), 0);
                        } catch (java.lang.NoSuchMethodError unused2) {
                            com.FF.voiceengine.AudioPlayer.mAudioTrack.write(com.FF.voiceengine.AudioPlayer.mInBuffer.array(), 0, i9);
                        }
                        if (i10 == -3) {
                            com.FF.voiceengine.NativeEngine.WriteLog(10, com.FF.voiceengine.AudioPlayer.TAG, "Error ERROR_INVALID_OPERATION");
                            com.FF.voiceengine.AudioPlayer.mPlayStatus = -3;
                        } else if (i10 == -2) {
                            com.FF.voiceengine.NativeEngine.WriteLog(10, com.FF.voiceengine.AudioPlayer.TAG, "Error ERROR_BAD_VALUE");
                            com.FF.voiceengine.AudioPlayer.mPlayStatus = -2;
                        } else {
                            com.FF.voiceengine.AudioPlayer.mPlayStatus = com.FF.voiceengine.AudioPlayer.mAudioTrack.getPlayState();
                        }
                    }
                }
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
                com.FF.voiceengine.NativeEngine.WriteLog(10, com.FF.voiceengine.AudioPlayer.TAG, "AudioPlayer thread exit!");
            }
        }

        private AudioPlayerRunnable() {
        }
    }

    public static void OnAudioPlayer(int i9) {
        com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "AudioRecorder : " + i9);
        if (i9 != 0) {
            startPlayer();
        } else {
            stopPlayer();
        }
    }

    public static void OnAudioPlayerRefresh(java.nio.ByteBuffer byteBuffer, int i9, int i10, int i11) {
        com.FF.voiceengine.NativeEngine.AudioPlayerBufRefresh(byteBuffer, i9, i10, i11);
    }

    @android.annotation.TargetApi(21)
    private static android.media.AudioTrack createAudioTrackOnLollipopOrHigher(int i9, int i10, int i11, int i12) {
        com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "createAudioTrackOnLollipopOrHigher");
        int nativeOutputSampleRate = android.media.AudioTrack.getNativeOutputSampleRate(0);
        com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "nativeOutputSampleRate: " + nativeOutputSampleRate);
        if (i9 != nativeOutputSampleRate) {
            com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "Unable to use fast mode since requested sample rate is not native,native rate:" + nativeOutputSampleRate);
        }
        int defaultUsageAttribute = getDefaultUsageAttribute();
        usageAttribute = defaultUsageAttribute;
        if (defaultUsageAttribute != DEFAULT_USAGE) {
            com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "A non default usage attribute is used: " + usageAttribute);
        }
        int i13 = 1;
        int i14 = 2;
        if (mStreamType == 0) {
            i13 = 2;
            i14 = 1;
        }
        android.media.AudioAttributes build = new android.media.AudioAttributes.Builder().setUsage(i13).setContentType(i14).build();
        android.media.AudioFormat build2 = new android.media.AudioFormat.Builder().setEncoding(i12).setSampleRate(i9).setChannelMask(i10).build();
        int i15 = mMode;
        int i16 = audioRecordSessionID;
        return new android.media.AudioTrack(build, build2, i11, i15, i16 == -1 ? 0 : i16);
    }

    private static int getDefaultUsageAttribute() {
        return getDefaultUsageAttributeOnLollipopOrHigher();
    }

    @android.annotation.TargetApi(21)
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

    public static void setAudioRecordSessionID(int i9) {
        audioRecordSessionID = i9;
        if (mIsPlayerStarted) {
            OnAudioPlayer(0);
            initPlayer(mSamplerate, mChannelNum, mBytesPerSample, mIsStreamVoice);
            OnAudioPlayer(1);
        }
    }

    public static boolean startPlayer() {
        int i9;
        android.media.AudioTrack audioTrack = mAudioTrack;
        if (audioTrack == null || (i9 = mInitStatus) == -2 || i9 == 0) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "Player cannot be started because initial fail !");
            mInBuffer = null;
            android.media.AudioTrack audioTrack2 = mAudioTrack;
            if (audioTrack2 != null) {
                audioTrack2.release();
            }
            return false;
        }
        if (mIsPlayerStarted) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "Player already started !");
            return false;
        }
        audioTrack.play();
        mIsLoopExit = false;
        java.lang.Thread thread = new java.lang.Thread(new com.FF.voiceengine.AudioPlayer.AudioPlayerRunnable());
        mPlayerThread = thread;
        thread.start();
        mIsPlayerStarted = true;
        com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "Start audio player success !");
        return true;
    }

    public static void stopPlayer() {
        if (mIsPlayerStarted) {
            mIsLoopExit = true;
            try {
                mPlayerThread.interrupt();
                mPlayerThread.join(5000L);
            } catch (java.lang.InterruptedException e9) {
                e9.printStackTrace();
            }
            android.media.AudioTrack audioTrack = mAudioTrack;
            if (audioTrack != null) {
                if (audioTrack.getPlayState() == 3) {
                    mAudioTrack.stop();
                }
                mAudioTrack.release();
            }
            mIsPlayerStarted = false;
            mInBuffer = null;
            com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "Stop audio player success !");
        }
    }

    @android.annotation.TargetApi(9)
    public static void initPlayer(int i9, int i10, int i11, boolean z9) {
        mStreamType = 3;
        mSamplerate = i9;
        mChannelNum = i10;
        mBytesPerSample = i11;
        mMode = 1;
        mIsStreamVoice = z9;
        if (z9) {
            mStreamType = 0;
            com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "## player set voice stream:STREAM_VOICE_CALL");
        } else {
            mStreamType = 3;
            com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "## player set voice stream:STREAM_MUSIC");
        }
        int i12 = 4;
        if (i10 != 1 && i10 == 2) {
            i12 = 12;
        }
        int i13 = i11 != 1 ? 2 : 3;
        int minBufferSize = android.media.AudioTrack.getMinBufferSize(mSamplerate, i12, i13);
        mMinBufferSize = minBufferSize;
        if (minBufferSize == -2) {
            com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "Invalid parameter !");
            mInitStatus = -2;
            return;
        }
        com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "getMinBufferSize = " + mMinBufferSize + " bytes samplerate:" + mSamplerate);
        try {
            android.media.AudioTrack createAudioTrackOnLollipopOrHigher = createAudioTrackOnLollipopOrHigher(mSamplerate, i12, mMinBufferSize, i13);
            mAudioTrack = createAudioTrackOnLollipopOrHigher;
            if (createAudioTrackOnLollipopOrHigher != null && createAudioTrackOnLollipopOrHigher.getState() == 0) {
                com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "AudioPlayer initialize fail !");
                mInitStatus = 0;
                mAudioTrack.release();
            } else {
                int i14 = (((mSamplerate * mChannelNum) * mBytesPerSample) / 100) * 2;
                if (i14 > mMinBufferSize) {
                    com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "Error play buffer overflow!");
                }
                mInBuffer = java.nio.ByteBuffer.allocateDirect(i14);
            }
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "AudioPlayer initialize fail !");
            mInitStatus = 0;
            android.media.AudioTrack audioTrack = mAudioTrack;
            if (audioTrack != null) {
                audioTrack.release();
            }
        }
    }
}
