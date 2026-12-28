package P2;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import protocommon.Common;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class k {
    public static Common.RTCSessionDescription a(Common.EVoiceService.SDP sdp, String str, boolean z5) {
        Common.RTCSessionDescription.Builder type = Common.RTCSessionDescription.newBuilder().setType(sdp);
        if (str == null || str.isEmpty()) {
            return type.setSdp("").setSdpIsCompressed(false).build();
        }
        if (!z5) {
            return type.setSdp(str).setSdpIsCompressed(false).build();
        }
        try {
            String encodeToString = Base64.encodeToString(c(str), 2);
            if (encodeToString.length() < str.length()) {
                return type.setSdp(encodeToString).setSdpIsCompressed(true).build();
            }
        } catch (LinkageError | RuntimeException e5) {
            O8.a.f("SdpCompressionUtil").p(e5, "Failed to compress SDP, fallback to plain text", new Object[0]);
        }
        return type.setSdp(str).setSdpIsCompressed(false).build();
    }

    public static String b(Common.RTCSessionDescription rTCSessionDescription) {
        if (rTCSessionDescription == null) {
            return "";
        }
        String sdp = rTCSessionDescription.getSdp();
        if (sdp == null || sdp.isEmpty() || !rTCSessionDescription.getSdpIsCompressed()) {
            return sdp == null ? "" : sdp;
        }
        try {
            return d(Base64.decode(sdp, 2));
        } catch (LinkageError | RuntimeException e5) {
            throw new IllegalArgumentException("Failed to decode compressed SDP", e5);
        }
    }

    private static byte[] c(String str) {
        int deflate;
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        Deflater deflater = new Deflater(-1);
        deflater.setInput(bytes);
        deflater.finish();
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bytes.length);
                try {
                    byte[] bArr = new byte[1024];
                    while (!deflater.finished() && (deflate = deflater.deflate(bArr)) > 0) {
                        byteArrayOutputStream.write(bArr, 0, deflate);
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e5) {
                throw new IllegalStateException("Failed to compress SDP", e5);
            }
        } finally {
            deflater.end();
        }
    }

    private static String d(byte[] bArr) {
        Inflater inflater = new Inflater();
        inflater.setInput(bArr);
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length * 2);
                try {
                    byte[] bArr2 = new byte[1024];
                    while (!inflater.finished()) {
                        int inflate = inflater.inflate(bArr2);
                        if (inflate > 0) {
                            byteArrayOutputStream.write(bArr2, 0, inflate);
                        } else if (inflater.needsInput() || inflater.needsDictionary()) {
                            throw new IllegalArgumentException("Compressed SDP stream ended unexpectedly");
                        }
                    }
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream2;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (DataFormatException e5) {
                throw new IllegalArgumentException("Compressed SDP is not valid zlib data", e5);
            } catch (Exception e6) {
                throw new IllegalStateException("Failed to decompress SDP", e6);
            }
        } finally {
            inflater.end();
        }
    }
}
