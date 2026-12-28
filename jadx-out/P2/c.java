package P2;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {
    public static byte[] a(byte[] bArr) {
        javax.crypto.spec.SecretKeySpec secretKeySpec = new javax.crypto.spec.SecretKeySpec(com.garena.android.vodka.model.VodkaConst.DEFAULT_KEY.getBytes("UTF-8"), "AES");
        javax.crypto.spec.IvParameterSpec ivParameterSpec = new javax.crypto.spec.IvParameterSpec(com.garena.android.vodka.model.VodkaConst.TEST_KEY.getBytes("UTF-8"));
        javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr);
    }

    public static byte[] b(byte[] bArr) {
        javax.crypto.spec.SecretKeySpec secretKeySpec = new javax.crypto.spec.SecretKeySpec(com.garena.android.vodka.model.VodkaConst.DEFAULT_KEY.getBytes("UTF-8"), "AES");
        javax.crypto.spec.IvParameterSpec ivParameterSpec = new javax.crypto.spec.IvParameterSpec(com.garena.android.vodka.model.VodkaConst.TEST_KEY.getBytes("UTF-8"));
        javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr);
    }

    public static byte[] c(java.lang.String str) {
        return b(str.getBytes("UTF-8"));
    }
}
