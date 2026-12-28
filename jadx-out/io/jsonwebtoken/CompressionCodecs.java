package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class CompressionCodecs {
    public static final io.jsonwebtoken.CompressionCodec DEFLATE = (io.jsonwebtoken.CompressionCodec) io.jsonwebtoken.lang.Classes.newInstance("io.jsonwebtoken.impl.compression.DeflateCompressionCodec");
    public static final io.jsonwebtoken.CompressionCodec GZIP = (io.jsonwebtoken.CompressionCodec) io.jsonwebtoken.lang.Classes.newInstance("io.jsonwebtoken.impl.compression.GzipCompressionCodec");

    private CompressionCodecs() {
    }
}
