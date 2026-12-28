package com.FF.voiceengine;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AudioRecorder {
    private static java.lang.String AudioName = null;
    private static java.lang.String AudioRecordError = null;
    private static final boolean DEBUG = false;
    private static final int DEFAULT_BYTES_PER_SAMPLE = 2;
    private static final int DEFAULT_CHANNEL_NUM = 2;
    private static final int DEFAULT_SAMPLE_RATE = 44100;
    private static final int DEFAULT_SOURCE = 1;
    private static final java.lang.String TAG = "FFVoiceAudioRecorder";
    private static boolean isReleased = true;
    private static android.media.AudioRecord mAudioRecord = null;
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
    public static java.nio.ByteBuffer mOutBuffer = null;
    private static int mRecordStatus = 0;
    private static java.lang.Thread mRecorderThread = null;
    private static int mSamplerate = 0;
    private static int mTypeSpeech = 1;
    private static boolean needChangeMode;
    private static boolean pauseRecord;
    private static int readBufSize;

    private static class AudioRecorderRunnable implements java.lang.Runnable {
        @Override // java.lang.Runnable
        public void run() {
            while (!com.FF.voiceengine.AudioRecorder.mIsLoopExit && !java.lang.Thread.interrupted()) {
                try {
                    if (com.FF.voiceengine.AudioRecorder.mInitSuceed) {
                        int unused = com.FF.voiceengine.AudioRecorder.readBufSize;
                        int unused2 = com.FF.voiceengine.AudioRecorder.mMinBufferSize;
                    }
                    if (com.FF.voiceengine.AudioRecorder.mInitSuceed) {
                        if (com.FF.voiceengine.AudioRecorder.mOutBuffer == null) {
                            com.FF.voiceengine.AudioRecorder.mOutBuffer = java.nio.ByteBuffer.allocateDirect((((com.FF.voiceengine.AudioRecorder.mSamplerate * com.FF.voiceengine.AudioRecorder.mChannelNum) * com.FF.voiceengine.AudioRecorder.mBytesPerSample) / 100) * 2);
                        }
                        android.media.AudioRecord audioRecord = com.FF.voiceengine.AudioRecorder.mAudioRecord;
                        java.nio.ByteBuffer byteBuffer = com.FF.voiceengine.AudioRecorder.mOutBuffer;
                        int read = audioRecord.read(byteBuffer, byteBuffer.capacity());
                        if (read > 0) {
                            if (com.FF.voiceengine.AudioRecorder.mLoopCounter < 5) {
                                int unused3 = com.FF.voiceengine.AudioRecorder.mLoopCounter;
                            }
                            com.FF.voiceengine.AudioRecorder.OnAudioRecorderRefresh(com.FF.voiceengine.AudioRecorder.mOutBuffer, com.FF.voiceengine.AudioRecorder.mSamplerate, com.FF.voiceengine.AudioRecorder.mChannelNum, com.FF.voiceengine.AudioRecorder.mBytesPerSample);
                            com.FF.voiceengine.AudioRecorder.mRecordStatus = 3;
                        } else {
                            if (read == -3) {
                                com.FF.voiceengine.AudioRecorder.mInitStatus = read;
                                com.FF.voiceengine.AudioRecorder.AudioRecordError = "Error ERROR_INVALID_OPERATION";
                            } else if (read == -2) {
                                com.FF.voiceengine.AudioRecorder.mInitStatus = read;
                                com.FF.voiceengine.AudioRecorder.AudioRecordError = "Error ERROR_BAD_VALUE";
                            } else if (read == -1) {
                                com.FF.voiceengine.AudioRecorder.mInitStatus = read;
                                com.FF.voiceengine.AudioRecorder.AudioRecordError = "Error Other ERRORs";
                            } else if (read == 0) {
                                com.FF.voiceengine.AudioRecorder.mInitStatus = -5;
                                com.FF.voiceengine.AudioRecorder.AudioRecordError = "Error Record Size=0, maybe record right NOT be enabled in some special android phone!!";
                            }
                            if (read == 0) {
                                com.FF.voiceengine.AudioRecorder.mRecordStatus = -4;
                            }
                            com.FF.voiceengine.AudioRecorder.mRecordStatus = read;
                            java.util.Arrays.fill(com.FF.voiceengine.AudioRecorder.mOutBuffer.array(), (byte) 0);
                            com.FF.voiceengine.AudioRecorder.OnAudioRecorderRefresh(com.FF.voiceengine.AudioRecorder.mOutBuffer, com.FF.voiceengine.AudioRecorder.mSamplerate, com.FF.voiceengine.AudioRecorder.mChannelNum, com.FF.voiceengine.AudioRecorder.mBytesPerSample);
                            java.lang.Thread.sleep(20L);
                            if (com.FF.voiceengine.AudioRecorder.mLoopCounter < 5 && com.FF.voiceengine.AudioRecorder.mLoopCounter >= 0) {
                                com.FF.voiceengine.NativeEngine.WriteLog(10, com.FF.voiceengine.AudioRecorder.TAG, com.FF.voiceengine.AudioRecorder.AudioRecordError);
                            }
                        }
                        com.FF.voiceengine.AudioRecorder.mLoopCounter++;
                    } else {
                        if (com.FF.voiceengine.AudioRecorder.mOutBuffer == null) {
                            com.FF.voiceengine.AudioRecorder.mOutBuffer = java.nio.ByteBuffer.allocateDirect((((com.FF.voiceengine.AudioRecorder.mSamplerate * com.FF.voiceengine.AudioRecorder.mChannelNum) * com.FF.voiceengine.AudioRecorder.mBytesPerSample) / 100) * 2);
                        }
                        java.nio.ByteBuffer byteBuffer2 = com.FF.voiceengine.AudioRecorder.mOutBuffer;
                        if (byteBuffer2 != null) {
                            java.util.Arrays.fill(byteBuffer2.array(), (byte) 0);
                            com.FF.voiceengine.AudioRecorder.OnAudioRecorderRefresh(com.FF.voiceengine.AudioRecorder.mOutBuffer, com.FF.voiceengine.AudioRecorder.mSamplerate, com.FF.voiceengine.AudioRecorder.mChannelNum, com.FF.voiceengine.AudioRecorder.mBytesPerSample);
                        }
                        java.lang.Thread.sleep(20L);
                    }
                } catch (java.lang.Throwable th) {
                    th.printStackTrace();
                    com.FF.voiceengine.NativeEngine.WriteLog(10, com.FF.voiceengine.AudioRecorder.TAG, "Recorder thread exit!");
                    return;
                }
            }
            com.FF.voiceengine.NativeEngine.WriteLog(40, com.FF.voiceengine.AudioRecorder.TAG, "Recorder thread exit!");
        }

        private AudioRecorderRunnable() {
        }
    }

    public static void OnAudioRecorder(int i9) {
        try {
            if (i9 != 0) {
                startRecorder();
            } else {
                stopRecorder();
                mInitSuceed = false;
            }
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void OnAudioRecorderRefresh(java.nio.ByteBuffer byteBuffer, int i9, int i10, int i11) {
        try {
            com.FF.voiceengine.NativeEngine.AudioRecorderBufRefresh(byteBuffer, i9, i10, i11);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    public static void OnAudioRecorderTmp(int i9) {
        try {
            com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "enter OnAudioRecorderTmp : " + i9);
            if (!mInitSuceed) {
                com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "OnAudioRecorderTmp return because already stop avsessionMgr");
                return;
            }
            if (i9 != 0) {
                if (pauseRecord) {
                    if (com.FF.voiceengine.AudioMgr.hasChangedCoutum()) {
                        needChangeMode = true;
                        com.FF.voiceengine.AudioMgr.restoreOldMode();
                    } else {
                        needChangeMode = false;
                    }
                    com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "delay  150ms");
                    new java.util.Timer().schedule(new java.util.TimerTask() { // from class: com.FF.voiceengine.AudioRecorder.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            try {
                                if (com.FF.voiceengine.AudioRecorder.pauseRecord) {
                                    com.FF.voiceengine.AudioRecorder.startRecorder();
                                }
                            } catch (java.lang.Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    }, 150L);
                }
            } else if (mIsRecorderStarted) {
                stopRecorder();
                pauseRecord = true;
            }
            com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "leave OnAudioRecorderTmp : " + i9);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
        }
    }

    @android.annotation.TargetApi(com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON)
    private static android.media.AudioRecord createAudioRecordOnMarshmallowOrHigher(int i9, int i10, int i11, int i12) {
        android.media.AudioRecord.Builder audioSource;
        android.media.AudioRecord.Builder audioFormat;
        android.media.AudioRecord.Builder bufferSizeInBytes;
        android.media.AudioRecord build;
        com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "createAudioRecordOnMarshmallowOrHigher audioSource:" + i9);
        audioSource = com.FF.voiceengine.p.a().setAudioSource(i9);
        audioFormat = audioSource.setAudioFormat(new android.media.AudioFormat.Builder().setEncoding(2).setSampleRate(i10).setChannelMask(i11).build());
        bufferSizeInBytes = audioFormat.setBufferSizeInBytes(i12);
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
            com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "Recorder already started !");
            return false;
        }
        if (mInitSuceed) {
            if (isReleased) {
                initWithLatestParm();
            }
            mAudioRecord.startRecording();
        } else {
            com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "Recorder not init successed.");
            com.FF.voiceengine.NativeEngine.WriteLog(10, TAG, "Output mute data");
        }
        mIsLoopExit = false;
        java.lang.Thread thread = new java.lang.Thread(new com.FF.voiceengine.AudioRecorder.AudioRecorderRunnable());
        mRecorderThread = thread;
        thread.start();
        mIsRecorderStarted = true;
        com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "Start audio recorder success !");
        return true;
    }

    public static void stopRecorder() {
        if (mIsRecorderStarted) {
            mIsLoopExit = true;
            try {
                mRecorderThread.interrupt();
                mRecorderThread.join(5000L);
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
            }
            if (mInitSuceed && mAudioRecord.getRecordingState() == 3) {
                try {
                    mAudioRecord.stop();
                    mAudioRecord.release();
                } catch (java.lang.Throwable th2) {
                    th2.printStackTrace();
                }
            }
            isReleased = true;
            mIsRecorderStarted = false;
            mOutBuffer = null;
            com.FF.voiceengine.NativeEngine.WriteLog(40, TAG, "Stop audio recorder success !");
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
