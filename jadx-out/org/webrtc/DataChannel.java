package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DataChannel {
    private volatile long nativeDataChannel;
    private long nativeObserver;

    public static class Buffer {
        public final boolean binary;
        public final java.nio.ByteBuffer data;

        @org.webrtc.CalledByNative("Buffer")
        public Buffer(java.nio.ByteBuffer byteBuffer, boolean z9) {
            this.data = byteBuffer;
            this.binary = z9;
        }
    }

    public static class Init {
        public boolean negotiated;
        public boolean ordered = true;
        public int maxRetransmitTimeMs = -1;
        public int maxRetransmits = -1;
        public java.lang.String protocol = "";
        public int id = -1;

        @org.webrtc.CalledByNative("Init")
        int getId() {
            return this.id;
        }

        @org.webrtc.CalledByNative("Init")
        int getMaxRetransmitTimeMs() {
            return this.maxRetransmitTimeMs;
        }

        @org.webrtc.CalledByNative("Init")
        int getMaxRetransmits() {
            return this.maxRetransmits;
        }

        @org.webrtc.CalledByNative("Init")
        boolean getNegotiated() {
            return this.negotiated;
        }

        @org.webrtc.CalledByNative("Init")
        boolean getOrdered() {
            return this.ordered;
        }

        @org.webrtc.CalledByNative("Init")
        java.lang.String getProtocol() {
            return this.protocol;
        }
    }

    public interface Observer {
        @org.webrtc.CalledByNative("Observer")
        void onBufferedAmountChange(long j9);

        @org.webrtc.CalledByNative("Observer")
        void onMessage(org.webrtc.DataChannel.Buffer buffer);

        @org.webrtc.CalledByNative("Observer")
        void onStateChange();
    }

    public enum State {
        CONNECTING,
        OPEN,
        CLOSING,
        CLOSED;

        @org.webrtc.CalledByNative("State")
        static org.webrtc.DataChannel.State fromNativeIndex(int i9) {
            return values()[i9];
        }
    }

    @org.webrtc.CalledByNative
    public DataChannel(long j9) {
        this.nativeDataChannel = j9;
    }

    private void checkDataChannelExists() {
        if (this.nativeDataChannel == 0) {
            throw new java.lang.IllegalStateException("DataChannel has been disposed.");
        }
    }

    private native long nativeBufferedAmount();

    private native void nativeClose();

    private native int nativeId();

    private native java.lang.String nativeLabel();

    private native long nativeRegisterObserver(org.webrtc.DataChannel.Observer observer);

    private native boolean nativeSend(byte[] bArr, boolean z9);

    private native org.webrtc.DataChannel.State nativeState();

    private native void nativeUnregisterObserver(long j9);

    public long bufferedAmount() {
        checkDataChannelExists();
        return nativeBufferedAmount();
    }

    public void close() {
        checkDataChannelExists();
        nativeClose();
    }

    public synchronized void dispose() {
        long j9 = this.nativeDataChannel;
        if (j9 == 0) {
            return;
        }
        this.nativeDataChannel = 0L;
        org.webrtc.JniCommon.nativeReleaseRef(j9);
    }

    @org.webrtc.CalledByNative
    synchronized long getNativeDataChannel() {
        return this.nativeDataChannel;
    }

    public int id() {
        checkDataChannelExists();
        return nativeId();
    }

    public java.lang.String label() {
        checkDataChannelExists();
        return nativeLabel();
    }

    public void registerObserver(org.webrtc.DataChannel.Observer observer) {
        checkDataChannelExists();
        long j9 = this.nativeObserver;
        if (j9 != 0) {
            nativeUnregisterObserver(j9);
        }
        this.nativeObserver = nativeRegisterObserver(observer);
    }

    public boolean send(org.webrtc.DataChannel.Buffer buffer) {
        checkDataChannelExists();
        byte[] bArr = new byte[buffer.data.remaining()];
        buffer.data.get(bArr);
        return nativeSend(bArr, buffer.binary);
    }

    public org.webrtc.DataChannel.State state() {
        checkDataChannelExists();
        return nativeState();
    }

    public void unregisterObserver() {
        checkDataChannelExists();
        nativeUnregisterObserver(this.nativeObserver);
        this.nativeObserver = 0L;
    }
}
