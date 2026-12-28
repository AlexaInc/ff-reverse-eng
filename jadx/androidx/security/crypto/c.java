package androidx.security.crypto;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final String f8287a;

    /* renamed from: b, reason: collision with root package name */
    private final KeyGenParameterSpec f8288b;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8289a;

        static {
            int[] iArr = new int[EnumC0128c.values().length];
            f8289a = iArr;
            try {
                iArr[EnumC0128c.AES256_GCM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        final String f8290a;

        /* renamed from: b, reason: collision with root package name */
        KeyGenParameterSpec f8291b;

        /* renamed from: c, reason: collision with root package name */
        EnumC0128c f8292c;

        /* renamed from: d, reason: collision with root package name */
        boolean f8293d;

        /* renamed from: e, reason: collision with root package name */
        int f8294e;

        /* renamed from: f, reason: collision with root package name */
        boolean f8295f;

        /* renamed from: g, reason: collision with root package name */
        final Context f8296g;

        static class a {

            /* renamed from: androidx.security.crypto.c$b$a$a, reason: collision with other inner class name */
            static class C0126a {
                static void a(KeyGenParameterSpec.Builder builder) {
                    builder.setIsStrongBoxBacked(true);
                }
            }

            /* renamed from: androidx.security.crypto.c$b$a$b, reason: collision with other inner class name */
            static class C0127b {
                static void a(KeyGenParameterSpec.Builder builder, int i5, int i6) {
                    builder.setUserAuthenticationParameters(i5, i6);
                }
            }

            static c a(b bVar) {
                EnumC0128c enumC0128c = bVar.f8292c;
                if (enumC0128c == null && bVar.f8291b == null) {
                    throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
                }
                if (enumC0128c == EnumC0128c.AES256_GCM) {
                    KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(bVar.f8290a, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256);
                    if (bVar.f8293d) {
                        keySize.setUserAuthenticationRequired(true);
                        if (Build.VERSION.SDK_INT >= 30) {
                            C0127b.a(keySize, bVar.f8294e, 3);
                        } else {
                            keySize.setUserAuthenticationValidityDurationSeconds(bVar.f8294e);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 28 && bVar.f8295f && bVar.f8296g.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore")) {
                        C0126a.a(keySize);
                    }
                    bVar.f8291b = keySize.build();
                }
                KeyGenParameterSpec keyGenParameterSpec = bVar.f8291b;
                if (keyGenParameterSpec != null) {
                    return new c(r.c(keyGenParameterSpec), bVar.f8291b);
                }
                throw new NullPointerException("KeyGenParameterSpec was null after build() check");
            }

            static String b(KeyGenParameterSpec keyGenParameterSpec) {
                return keyGenParameterSpec.getKeystoreAlias();
            }
        }

        public b(Context context) {
            this(context, "_androidx_security_master_key_");
        }

        public c a() {
            return Build.VERSION.SDK_INT >= 23 ? a.a(this) : new c(this.f8290a, null);
        }

        public b b(EnumC0128c enumC0128c) {
            if (a.f8289a[enumC0128c.ordinal()] != 1) {
                throw new IllegalArgumentException("Unsupported scheme: " + enumC0128c);
            }
            if (Build.VERSION.SDK_INT >= 23 && this.f8291b != null) {
                throw new IllegalArgumentException("KeyScheme set after setting a KeyGenParamSpec");
            }
            this.f8292c = enumC0128c;
            return this;
        }

        public b(Context context, String str) {
            this.f8296g = context.getApplicationContext();
            this.f8290a = str;
        }
    }

    /* renamed from: androidx.security.crypto.c$c, reason: collision with other inner class name */
    public enum EnumC0128c {
        AES256_GCM
    }

    c(String str, Object obj) {
        this.f8287a = str;
        if (Build.VERSION.SDK_INT >= 23) {
            this.f8288b = androidx.security.crypto.b.a(obj);
        } else {
            this.f8288b = null;
        }
    }

    String a() {
        return this.f8287a;
    }

    public boolean b() {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.containsAlias(this.f8287a);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
            return false;
        }
    }

    public String toString() {
        return "MasterKey{keyAlias=" + this.f8287a + ", isKeyStoreBacked=" + b() + "}";
    }
}
