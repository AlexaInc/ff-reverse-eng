package m6;

/* renamed from: m6.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C2954a extends javax.net.ssl.SSLSocketFactory {

    /* renamed from: e, reason: collision with root package name */
    private static final java.lang.String[] f28892e = {"RC4", "DES", "PSK", "_DHE_"};

    /* renamed from: a, reason: collision with root package name */
    private final javax.net.ssl.SSLSocketFactory f28893a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f28894b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Class f28895c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.reflect.Method f28896d;

    /* renamed from: m6.a$b */
    private static class b extends javax.net.ssl.SSLSocket implements java.lang.AutoCloseable {

        /* renamed from: a, reason: collision with root package name */
        protected final javax.net.ssl.SSLSocket f28897a;

        b(javax.net.ssl.SSLSocket sSLSocket) {
            this.f28897a = sSLSocket;
        }

        @Override // javax.net.ssl.SSLSocket
        public void addHandshakeCompletedListener(javax.net.ssl.HandshakeCompletedListener handshakeCompletedListener) {
            this.f28897a.addHandshakeCompletedListener(handshakeCompletedListener);
        }

        @Override // java.net.Socket
        public void bind(java.net.SocketAddress socketAddress) {
            this.f28897a.bind(socketAddress);
        }

        @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            this.f28897a.close();
        }

        @Override // java.net.Socket
        public void connect(java.net.SocketAddress socketAddress) {
            this.f28897a.connect(socketAddress);
        }

        public boolean equals(java.lang.Object obj) {
            return this.f28897a.equals(obj);
        }

        @Override // java.net.Socket
        public java.nio.channels.SocketChannel getChannel() {
            return this.f28897a.getChannel();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getEnableSessionCreation() {
            return this.f28897a.getEnableSessionCreation();
        }

        @Override // javax.net.ssl.SSLSocket
        public java.lang.String[] getEnabledCipherSuites() {
            return this.f28897a.getEnabledCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocket
        public java.lang.String[] getEnabledProtocols() {
            return this.f28897a.getEnabledProtocols();
        }

        @Override // java.net.Socket
        public java.net.InetAddress getInetAddress() {
            return this.f28897a.getInetAddress();
        }

        @Override // java.net.Socket
        public java.io.InputStream getInputStream() {
            return this.f28897a.getInputStream();
        }

        @Override // java.net.Socket
        public boolean getKeepAlive() {
            return this.f28897a.getKeepAlive();
        }

        @Override // java.net.Socket
        public java.net.InetAddress getLocalAddress() {
            return this.f28897a.getLocalAddress();
        }

        @Override // java.net.Socket
        public int getLocalPort() {
            return this.f28897a.getLocalPort();
        }

        @Override // java.net.Socket
        public java.net.SocketAddress getLocalSocketAddress() {
            return this.f28897a.getLocalSocketAddress();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getNeedClientAuth() {
            return this.f28897a.getNeedClientAuth();
        }

        @Override // java.net.Socket
        public boolean getOOBInline() {
            return this.f28897a.getOOBInline();
        }

        @Override // java.net.Socket
        public java.io.OutputStream getOutputStream() {
            return this.f28897a.getOutputStream();
        }

        @Override // java.net.Socket
        public int getPort() {
            return this.f28897a.getPort();
        }

        @Override // java.net.Socket
        public synchronized int getReceiveBufferSize() {
            return this.f28897a.getReceiveBufferSize();
        }

        @Override // java.net.Socket
        public java.net.SocketAddress getRemoteSocketAddress() {
            return this.f28897a.getRemoteSocketAddress();
        }

        @Override // java.net.Socket
        public boolean getReuseAddress() {
            return this.f28897a.getReuseAddress();
        }

        @Override // java.net.Socket
        public synchronized int getSendBufferSize() {
            return this.f28897a.getSendBufferSize();
        }

        @Override // javax.net.ssl.SSLSocket
        public javax.net.ssl.SSLSession getSession() {
            return this.f28897a.getSession();
        }

        @Override // java.net.Socket
        public int getSoLinger() {
            return this.f28897a.getSoLinger();
        }

        @Override // java.net.Socket
        public synchronized int getSoTimeout() {
            return this.f28897a.getSoTimeout();
        }

        @Override // javax.net.ssl.SSLSocket
        public java.lang.String[] getSupportedCipherSuites() {
            return this.f28897a.getSupportedCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocket
        public java.lang.String[] getSupportedProtocols() {
            return this.f28897a.getSupportedProtocols();
        }

        @Override // java.net.Socket
        public boolean getTcpNoDelay() {
            return this.f28897a.getTcpNoDelay();
        }

        @Override // java.net.Socket
        public int getTrafficClass() {
            return this.f28897a.getTrafficClass();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getUseClientMode() {
            return this.f28897a.getUseClientMode();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getWantClientAuth() {
            return this.f28897a.getWantClientAuth();
        }

        @Override // java.net.Socket
        public boolean isBound() {
            return this.f28897a.isBound();
        }

        @Override // java.net.Socket
        public boolean isClosed() {
            return this.f28897a.isClosed();
        }

        @Override // java.net.Socket
        public boolean isConnected() {
            return this.f28897a.isConnected();
        }

        @Override // java.net.Socket
        public boolean isInputShutdown() {
            return this.f28897a.isInputShutdown();
        }

        @Override // java.net.Socket
        public boolean isOutputShutdown() {
            return this.f28897a.isOutputShutdown();
        }

        @Override // javax.net.ssl.SSLSocket
        public void removeHandshakeCompletedListener(javax.net.ssl.HandshakeCompletedListener handshakeCompletedListener) {
            this.f28897a.removeHandshakeCompletedListener(handshakeCompletedListener);
        }

        @Override // java.net.Socket
        public void sendUrgentData(int i9) {
            this.f28897a.sendUrgentData(i9);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setEnableSessionCreation(boolean z9) {
            this.f28897a.setEnableSessionCreation(z9);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setEnabledCipherSuites(java.lang.String[] strArr) {
            this.f28897a.setEnabledCipherSuites(strArr);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setEnabledProtocols(java.lang.String[] strArr) {
            this.f28897a.setEnabledProtocols(strArr);
        }

        @Override // java.net.Socket
        public void setKeepAlive(boolean z9) {
            this.f28897a.setKeepAlive(z9);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setNeedClientAuth(boolean z9) {
            this.f28897a.setNeedClientAuth(z9);
        }

        @Override // java.net.Socket
        public void setOOBInline(boolean z9) {
            this.f28897a.setOOBInline(z9);
        }

        @Override // java.net.Socket
        public void setPerformancePreferences(int i9, int i10, int i11) {
            this.f28897a.setPerformancePreferences(i9, i10, i11);
        }

        @Override // java.net.Socket
        public synchronized void setReceiveBufferSize(int i9) {
            this.f28897a.setReceiveBufferSize(i9);
        }

        @Override // java.net.Socket
        public void setReuseAddress(boolean z9) {
            this.f28897a.setReuseAddress(z9);
        }

        @Override // java.net.Socket
        public synchronized void setSendBufferSize(int i9) {
            this.f28897a.setSendBufferSize(i9);
        }

        @Override // java.net.Socket
        public void setSoLinger(boolean z9, int i9) {
            this.f28897a.setSoLinger(z9, i9);
        }

        @Override // java.net.Socket
        public synchronized void setSoTimeout(int i9) {
            this.f28897a.setSoTimeout(i9);
        }

        @Override // java.net.Socket
        public void setTcpNoDelay(boolean z9) {
            this.f28897a.setTcpNoDelay(z9);
        }

        @Override // java.net.Socket
        public void setTrafficClass(int i9) {
            this.f28897a.setTrafficClass(i9);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setUseClientMode(boolean z9) {
            this.f28897a.setUseClientMode(z9);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setWantClientAuth(boolean z9) {
            this.f28897a.setWantClientAuth(z9);
        }

        @Override // java.net.Socket
        public void shutdownInput() {
            this.f28897a.shutdownInput();
        }

        @Override // java.net.Socket
        public void shutdownOutput() {
            this.f28897a.shutdownOutput();
        }

        @Override // javax.net.ssl.SSLSocket
        public void startHandshake() {
            this.f28897a.startHandshake();
        }

        @Override // javax.net.ssl.SSLSocket, java.net.Socket
        public java.lang.String toString() {
            return this.f28897a.toString();
        }

        @Override // java.net.Socket
        public void connect(java.net.SocketAddress socketAddress, int i9) {
            this.f28897a.connect(socketAddress, i9);
        }
    }

    /* renamed from: m6.a$c */
    private static class c extends m6.C2954a.b {
        @Override // m6.C2954a.b, javax.net.ssl.SSLSocket
        public void setEnabledProtocols(java.lang.String[] strArr) {
            if (strArr != null && strArr.length == 1 && "SSLv3".equals(strArr[0])) {
                java.util.ArrayList arrayList = new java.util.ArrayList(java.util.Arrays.asList(this.f28897a.getEnabledProtocols()));
                if (arrayList.size() > 1) {
                    arrayList.remove("SSLv3");
                }
                strArr = (java.lang.String[]) arrayList.toArray(new java.lang.String[arrayList.size()]);
            }
            super.setEnabledProtocols(strArr);
        }

        private c(javax.net.ssl.SSLSocket sSLSocket) {
            super(sSLSocket);
        }
    }

    public C2954a(javax.net.ssl.SSLSocketFactory sSLSocketFactory) {
        this(sSLSocketFactory, true);
    }

    private static java.lang.String[] a() {
        return new java.lang.String[]{"TLSv1.2"};
    }

    private void b() {
        try {
            try {
                this.f28895c = java.lang.Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            } catch (java.lang.ClassNotFoundException unused) {
                this.f28895c = java.lang.Class.forName("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            }
            this.f28896d = this.f28895c.getMethod("setHostname", java.lang.String.class);
        } catch (java.lang.ClassNotFoundException | java.lang.NoSuchMethodException unused2) {
        }
    }

    private static java.lang.String[] c(java.lang.String[] strArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList(java.util.Arrays.asList(strArr));
        for (java.lang.String str : strArr) {
            for (java.lang.String str2 : f28892e) {
                if (str.contains(str2)) {
                    arrayList.remove(str);
                }
            }
        }
        return (java.lang.String[]) arrayList.toArray(new java.lang.String[arrayList.size()]);
    }

    private void d(java.net.Socket socket, java.lang.String str) {
        java.lang.reflect.Method method;
        if (!this.f28895c.isInstance(socket) || (method = this.f28896d) == null) {
            return;
        }
        try {
            method.invoke(socket, str);
        } catch (java.lang.IllegalAccessException e9) {
            throw new java.lang.RuntimeException(e9);
        } catch (java.lang.reflect.InvocationTargetException e10) {
            throw new java.lang.RuntimeException(e10);
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public java.net.Socket createSocket(java.net.Socket socket, java.lang.String str, int i9, boolean z9) {
        java.net.Socket createSocket = this.f28893a.createSocket(socket, str, i9, z9);
        d(createSocket, str);
        return e(createSocket);
    }

    public java.net.Socket e(java.net.Socket socket) {
        if (!(socket instanceof javax.net.ssl.SSLSocket)) {
            return socket;
        }
        javax.net.ssl.SSLSocket sSLSocket = (javax.net.ssl.SSLSocket) socket;
        sSLSocket.setEnabledProtocols(a());
        if (this.f28894b) {
            sSLSocket.setEnabledCipherSuites(c(sSLSocket.getEnabledCipherSuites()));
        }
        return new m6.C2954a.c(sSLSocket);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public java.lang.String[] getDefaultCipherSuites() {
        return this.f28894b ? c(this.f28893a.getDefaultCipherSuites()) : this.f28893a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public java.lang.String[] getSupportedCipherSuites() {
        return this.f28894b ? c(this.f28893a.getSupportedCipherSuites()) : this.f28893a.getSupportedCipherSuites();
    }

    public C2954a(javax.net.ssl.SSLSocketFactory sSLSocketFactory, boolean z9) {
        this.f28893a = sSLSocketFactory;
        this.f28894b = z9;
        b();
    }

    @Override // javax.net.SocketFactory
    public java.net.Socket createSocket(java.lang.String str, int i9) {
        java.net.Socket createSocket = this.f28893a.createSocket(str, i9);
        d(createSocket, str);
        return e(createSocket);
    }

    @Override // javax.net.SocketFactory
    public java.net.Socket createSocket(java.net.InetAddress inetAddress, int i9) {
        return e(this.f28893a.createSocket(inetAddress, i9));
    }

    @Override // javax.net.SocketFactory
    public java.net.Socket createSocket(java.net.InetAddress inetAddress, int i9, java.net.InetAddress inetAddress2, int i10) {
        return e(this.f28893a.createSocket(inetAddress, i9, inetAddress2, i10));
    }

    @Override // javax.net.SocketFactory
    public java.net.Socket createSocket(java.lang.String str, int i9, java.net.InetAddress inetAddress, int i10) {
        java.net.Socket createSocket = this.f28893a.createSocket(str, i9, inetAddress, i10);
        d(createSocket, str);
        return e(createSocket);
    }

    @Override // javax.net.SocketFactory
    public java.net.Socket createSocket() {
        return e(this.f28893a.createSocket());
    }
}
