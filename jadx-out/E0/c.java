package E0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {
    public static final void a(java.nio.channels.ReadableByteChannel input, java.nio.channels.FileChannel output) {
        java.nio.channels.ReadableByteChannel readableByteChannel;
        java.nio.channels.FileChannel fileChannel;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(output, "output");
        try {
        } catch (java.lang.Throwable th) {
            th = th;
            readableByteChannel = input;
            fileChannel = output;
        }
        try {
            if (android.os.Build.VERSION.SDK_INT <= 23) {
                readableByteChannel = input;
                fileChannel = output;
                java.io.InputStream newInputStream = java.nio.channels.Channels.newInputStream(readableByteChannel);
                java.io.OutputStream newOutputStream = java.nio.channels.Channels.newOutputStream(fileChannel);
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = newInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    } else {
                        newOutputStream.write(bArr, 0, read);
                    }
                }
            } else {
                readableByteChannel = input;
                fileChannel = output;
                fileChannel.transferFrom(readableByteChannel, 0L, Long.MAX_VALUE);
            }
            fileChannel.force(false);
            readableByteChannel.close();
            fileChannel.close();
        } catch (java.lang.Throwable th2) {
            th = th2;
            java.lang.Throwable th3 = th;
            readableByteChannel.close();
            fileChannel.close();
            throw th3;
        }
    }
}
