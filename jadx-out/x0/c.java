package x0;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class c {

    static class a {

        /* renamed from: a, reason: collision with root package name */
        long f32131a;

        /* renamed from: b, reason: collision with root package name */
        long f32132b;

        a() {
        }
    }

    static long a(java.io.RandomAccessFile randomAccessFile, x0.c.a aVar) {
        java.util.zip.CRC32 crc32 = new java.util.zip.CRC32();
        long j9 = aVar.f32132b;
        randomAccessFile.seek(aVar.f32131a);
        byte[] bArr = new byte[16384];
        int read = randomAccessFile.read(bArr, 0, (int) java.lang.Math.min(16384L, j9));
        while (read != -1) {
            crc32.update(bArr, 0, read);
            j9 -= read;
            if (j9 == 0) {
                break;
            }
            read = randomAccessFile.read(bArr, 0, (int) java.lang.Math.min(16384L, j9));
        }
        return crc32.getValue();
    }

    static x0.c.a b(java.io.RandomAccessFile randomAccessFile) {
        long length = randomAccessFile.length();
        long j9 = length - 22;
        if (j9 < 0) {
            throw new java.util.zip.ZipException("File too short to be a zip file: " + randomAccessFile.length());
        }
        long j10 = length - 65558;
        long j11 = j10 >= 0 ? j10 : 0L;
        int reverseBytes = java.lang.Integer.reverseBytes(101010256);
        do {
            randomAccessFile.seek(j9);
            if (randomAccessFile.readInt() == reverseBytes) {
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                x0.c.a aVar = new x0.c.a();
                aVar.f32132b = java.lang.Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                aVar.f32131a = java.lang.Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                return aVar;
            }
            j9--;
        } while (j9 >= j11);
        throw new java.util.zip.ZipException("End Of Central Directory signature not found");
    }

    static long c(java.io.File file) {
        java.io.RandomAccessFile randomAccessFile = new java.io.RandomAccessFile(file, "r");
        try {
            return a(randomAccessFile, b(randomAccessFile));
        } finally {
            randomAccessFile.close();
        }
    }
}
