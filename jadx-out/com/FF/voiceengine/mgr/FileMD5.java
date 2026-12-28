package com.FF.voiceengine.mgr;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FileMD5 {
    protected static char[] hexDigits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    protected static java.security.MessageDigest messageDigest;

    static {
        messageDigest = null;
        try {
            messageDigest = java.security.MessageDigest.getInstance("MD5");
        } catch (java.security.NoSuchAlgorithmException e9) {
            e9.printStackTrace();
        }
    }

    private static void appendHexPair(byte b9, java.lang.StringBuffer stringBuffer) {
        char[] cArr = hexDigits;
        char c9 = cArr[(b9 & 240) >> 4];
        char c10 = cArr[b9 & 15];
        stringBuffer.append(c9);
        stringBuffer.append(c10);
    }

    private static java.lang.String bufferToHex(byte[] bArr) {
        return bufferToHex(bArr, 0, bArr.length);
    }

    public static java.lang.String getFileMD5String(java.lang.String str) throws java.io.IOException {
        return getFileMD5String(new java.io.File(str));
    }

    public static void main(java.lang.String[] strArr) throws java.io.IOException {
        java.lang.System.currentTimeMillis();
        java.lang.System.currentTimeMillis();
    }

    private static java.lang.String bufferToHex(byte[] bArr, int i9, int i10) {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer(i10 * 2);
        int i11 = i10 + i9;
        while (i9 < i11) {
            appendHexPair(bArr[i9], stringBuffer);
            i9++;
        }
        return stringBuffer.toString();
    }

    public static java.lang.String getFileMD5String(java.io.File file) throws java.io.IOException {
        java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
        messageDigest.update(fileInputStream.getChannel().map(java.nio.channels.FileChannel.MapMode.READ_ONLY, 0L, file.length()));
        fileInputStream.close();
        return bufferToHex(messageDigest.digest());
    }
}
