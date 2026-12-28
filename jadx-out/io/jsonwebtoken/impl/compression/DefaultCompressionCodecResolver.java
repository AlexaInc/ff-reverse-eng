package io.jsonwebtoken.impl.compression;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DefaultCompressionCodecResolver implements io.jsonwebtoken.CompressionCodecResolver {
    private static final java.lang.String MISSING_COMPRESSION_MESSAGE = "Unable to find an implementation for compression algorithm [%s] using java.util.ServiceLoader. Ensure you include a backing implementation .jar in the classpath, for example jjwt-impl.jar, or your own .jar for custom implementations.";
    private final java.util.Map<java.lang.String, io.jsonwebtoken.CompressionCodec> codecs;

    public DefaultCompressionCodecResolver() {
        java.util.HashMap hashMap = new java.util.HashMap();
        for (io.jsonwebtoken.CompressionCodec compressionCodec : io.jsonwebtoken.impl.lang.Services.loadAll(io.jsonwebtoken.CompressionCodec.class)) {
            hashMap.put(compressionCodec.getAlgorithmName().toUpperCase(), compressionCodec);
        }
        io.jsonwebtoken.CompressionCodec compressionCodec2 = io.jsonwebtoken.CompressionCodecs.DEFLATE;
        hashMap.put(compressionCodec2.getAlgorithmName().toUpperCase(), compressionCodec2);
        io.jsonwebtoken.CompressionCodec compressionCodec3 = io.jsonwebtoken.CompressionCodecs.GZIP;
        hashMap.put(compressionCodec3.getAlgorithmName().toUpperCase(), compressionCodec3);
        this.codecs = j$.util.DesugarCollections.unmodifiableMap(hashMap);
    }

    private io.jsonwebtoken.CompressionCodec byName(java.lang.String str) {
        io.jsonwebtoken.lang.Assert.hasText(str, "'name' must not be empty");
        io.jsonwebtoken.CompressionCodec compressionCodec = this.codecs.get(str.toUpperCase());
        if (compressionCodec != null) {
            return compressionCodec;
        }
        throw new io.jsonwebtoken.CompressionException(java.lang.String.format(MISSING_COMPRESSION_MESSAGE, str));
    }

    private java.lang.String getAlgorithmFromHeader(io.jsonwebtoken.Header header) {
        io.jsonwebtoken.lang.Assert.notNull(header, "header cannot be null.");
        return header.getCompressionAlgorithm();
    }

    @Override // io.jsonwebtoken.CompressionCodecResolver
    public io.jsonwebtoken.CompressionCodec resolveCompressionCodec(io.jsonwebtoken.Header header) {
        java.lang.String algorithmFromHeader = getAlgorithmFromHeader(header);
        if (io.jsonwebtoken.lang.Strings.hasText(algorithmFromHeader)) {
            return byName(algorithmFromHeader);
        }
        return null;
    }
}
