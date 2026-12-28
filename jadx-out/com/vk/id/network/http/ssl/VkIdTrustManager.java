package com.vk.id.network.http.ssl;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VkIdTrustManager implements javax.net.ssl.X509TrustManager {

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.network.http.ssl.VkIdTrustManager.Companion Companion = new com.vk.id.network.http.ssl.VkIdTrustManager.Companion(null);

    @org.jetbrains.annotations.NotNull
    private final java.util.Set<java.lang.String> certificatePins;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.logger.InternalVKIDLogger logger;

    @org.jetbrains.annotations.NotNull
    private final javax.net.ssl.X509TrustManager systemTrustManager;

    @kotlin.Metadata
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final java.lang.String getRUSSIAN_ROOT_CA_PEM() {
            return "-----BEGIN CERTIFICATE-----\nMIIFwjCCA6qgAwIBAgICEAAwDQYJKoZIhvcNAQELBQAwcDELMAkGA1UEBhMCUlUx\nPzA9BgNVBAoMNlRoZSBNaW5pc3RyeSBvZiBEaWdpdGFsIERldmVsb3BtZW50IGFu\nZCBDb21tdW5pY2F0aW9uczEgMB4GA1UEAwwXUnVzc2lhbiBUcnVzdGVkIFJvb3Qg\nQ0EwHhcNMjIwMzAxMjEwNDE1WhcNMzIwMjI3MjEwNDE1WjBwMQswCQYDVQQGEwJS\nVTE/MD0GA1UECgw2VGhlIE1pbmlzdHJ5IG9mIERpZ2l0YWwgRGV2ZWxvcG1lbnQg\nYW5kIENvbW11bmljYXRpb25zMSAwHgYDVQQDDBdSdXNzaWFuIFRydXN0ZWQgUm9v\ndCBDQTCCAiIwDQYJKoZIhvcNAQEBBQADggIPADCCAgoCggIBAMfFOZ8pUAL3+r2n\nqqE0Zp52selXsKGFYoG0GM5bwz1bSFtCt+AZQMhkWQheI3poZAToYJu69pHLKS6Q\nXBiwBC1cvzYmUYKMYZC7jE5YhEU2bSL0mX7NaMxMDmH2/NwuOVRj8OImVa5s1F4U\nzn4Kv3PFlDBjjSjXKVY9kmjUBsXQrIHeaqmUIsPIlNWUnimXS0I0abExqkbdrXbX\nYwCOXhOO2pDUx3ckmJlCMUGacUTnylyQW2VsJIyIGA8V0xzdaeUXg0VZ6ZmNUr5Y\nBer/EAOLPb8NYpsAhJe2mXjMB/J9HNsoFMBFJ0lLOT/+dQvjbdRZoOT8eqJpWnVD\nU+QL/qEZnz57N88OWM3rabJkRNdU/Z7x5SFIM9FrqtN8xewsiBWBI0K6XFuOBOTD\n4V08o4TzJ8+Ccq5XlCUW2L48pZNCYuBDfBh7FxkB7qDgGDiaftEkZZfApRg2E+M9\nG8wkNKTPLDc4wH0FDTijhgxR3Y4PiS1HL2Zhw7bD3CbslmEGgfnnZojNkJtcLeBH\nBLa52/dSwNU4WWLubaYSiAmA9IUMX1/RpfpxOxd4Ykmhz97oFbUaDJFipIggx5sX\nePAlkTdWnv+RWBxlJwMQ25oEHmRguNYf4Zr/Rxr9cS93Y+mdXIZaBEE0KS2iLRqa\nOiWBki9IMQU4phqPOBAaG7A+eP8PAgMBAAGjZjBkMB0GA1UdDgQWBBTh0YHlzlpf\nBKrS6badZrHF+qwshzAfBgNVHSMEGDAWgBTh0YHlzlpfBKrS6badZrHF+qwshzAS\nBgNVHRMBAf8ECDAGAQH/AgEEMA4GA1UdDwEB/wQEAwIBhjANBgkqhkiG9w0BAQsF\nAAOCAgEAALIY1wkilt/urfEVM5vKzr6utOeDWCUczmWX/RX4ljpRdgF+5fAIS4vH\ntmXkqpSCOVeWUrJV9QvZn6L227ZwuE15cWi8DCDal3Ue90WgAJJZMfTshN4OI8cq\nW9E4EG9wglbEtMnObHlms8F3CHmrw3k6KmUkWGoa+/ENmcVl68u/cMRl1JbW2bM+\n/3A+SAg2c6iPDlehczKx2oa95QW0SkPPWGuNA/CE8CpyANIhu9XFrj3RQ3EqeRcS\nAQQod1RNuHpfETLU/A2gMmvn/w/sx7TB3W5BPs6rprOA37tutPq9u6FTZOcG1Oqj\nC/B7yTqgI7rbyvox7DEXoX7rIiEqyNNUguTk/u3SZ4VXE2kmxdmSh3TQvybfbnXV\n4JbCZVaqiZraqc7oZMnRoWrXRG3ztbnbes/9qhRGI7PqXqeKJBztxRTEVj8ONs1d\nWN5szTwaPIvhkhO3CO5ErU2rVdUr89wKpNXbBODFKRtgxUT70YpmJ46VVaqdAhOZ\nD9EUUn4YaeLaS8AjSF/h7UkjOibNc4qVDiPP+rkehFWM66PVnP1Msh93tc+taIfC\nEYVMxjh8zNbFuoc7fzvvrFILLe7ifvEIUqSVIC/AzplM/Jxw7buXFeGP1qVCBEHq\n391d/9RAfaZ12zkwFsl+IKwE/OZxW8AHa9i1p4GO0YSNuczzEm4=\n-----END CERTIFICATE-----";
        }

        private Companion() {
        }
    }

    public VkIdTrustManager(@org.jetbrains.annotations.NotNull java.util.Set<java.lang.String> certificatePins) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(certificatePins, "certificatePins");
        this.certificatePins = certificatePins;
        this.logger = com.vk.id.logger.InternalVKIDLog.INSTANCE.createLoggerForTag("VkIdTrustManager");
        this.systemTrustManager = createTrustManagerWithRuCA();
    }

    private final void addPlatformTrustedCertificates(java.security.KeyStore keyStore) {
        try {
            java.security.cert.X509Certificate[] acceptedIssuers = createSystemTrustManager().getAcceptedIssuers();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(acceptedIssuers, "getAcceptedIssuers(...)");
            for (java.security.cert.X509Certificate x509Certificate : acceptedIssuers) {
                keyStore.setCertificateEntry(x509Certificate.getSubjectDN().toString(), x509Certificate);
            }
        } catch (java.security.KeyStoreException e9) {
            this.logger.error("Failed to add platform trusted certificates", e9);
            throw new java.io.IOException("Failed to add platform trusted certificates", e9);
        } catch (java.security.cert.CertificateException e10) {
            this.logger.error("Failed to add platform trusted certificates", e10);
            throw new java.io.IOException("Failed to add platform trusted certificates", e10);
        }
    }

    private final void checkCertificatePinning(java.security.cert.X509Certificate[] x509CertificateArr) throws java.security.cert.CertificateException {
        for (java.security.cert.X509Certificate x509Certificate : x509CertificateArr) {
            if (this.certificatePins.contains(computePublicKeyPin(x509Certificate))) {
                return;
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Certificate pinning failed.");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append("Certificate chain pins: ");
        for (java.security.cert.X509Certificate x509Certificate2 : x509CertificateArr) {
            sb.append("[" + computePublicKeyPin(x509Certificate2) + " (" + x509Certificate2.getSubjectDN() + ")] ");
        }
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        this.logger.error(sb2, null);
        throw new java.security.cert.CertificateException("Certificate pinning failed. None of the provided certificates match expected pins.");
    }

    private final java.lang.String computePublicKeyPin(java.security.cert.X509Certificate x509Certificate) {
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        if (encoded != null) {
            java.lang.String encodeToString = android.util.Base64.encodeToString(java.security.MessageDigest.getInstance("SHA-256").digest(encoded), 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(...)");
            return kotlin.text.StringsKt.j(encodeToString);
        }
        throw new java.security.cert.CertificateException("Failed to encode public key for certificate: " + x509Certificate.getSubjectDN());
    }

    private final javax.net.ssl.X509TrustManager createSystemTrustManager() {
        try {
            return getSystemTrustManager();
        } catch (java.lang.Exception e9) {
            this.logger.error("Failed to create system trust manager", e9);
            throw new java.io.IOException("Failed to create system trust manager", e9);
        }
    }

    private final javax.net.ssl.X509TrustManager createTrustManagerWithRuCA() {
        java.security.KeyStore keyStore = java.security.KeyStore.getInstance(java.security.KeyStore.getDefaultType());
        keyStore.load(null, null);
        kotlin.jvm.internal.Intrinsics.c(keyStore);
        addPlatformTrustedCertificates(keyStore);
        keyStore.setCertificateEntry("russian-root-ca", loadCertificate(Companion.getRUSSIAN_ROOT_CA_PEM()));
        javax.net.ssl.TrustManagerFactory trustManagerFactory = javax.net.ssl.TrustManagerFactory.getInstance(javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore);
        javax.net.ssl.TrustManager trustManager = trustManagerFactory.getTrustManagers()[0];
        kotlin.jvm.internal.Intrinsics.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        return (javax.net.ssl.X509TrustManager) trustManager;
    }

    private final javax.net.ssl.X509TrustManager getSystemTrustManager() {
        javax.net.ssl.TrustManagerFactory trustManagerFactory = javax.net.ssl.TrustManagerFactory.getInstance(javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((java.security.KeyStore) null);
        javax.net.ssl.TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        kotlin.jvm.internal.Intrinsics.c(trustManagers);
        if (!(trustManagers.length == 0)) {
            javax.net.ssl.TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof javax.net.ssl.X509TrustManager) {
                kotlin.jvm.internal.Intrinsics.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (javax.net.ssl.X509TrustManager) trustManager;
            }
        }
        throw new java.lang.IllegalArgumentException("No X509TrustManager found in system trust managers");
    }

    private final java.security.cert.X509Certificate loadCertificate(java.lang.String str) {
        java.security.cert.CertificateFactory certificateFactory = java.security.cert.CertificateFactory.getInstance("X.509");
        byte[] bytes = str.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        java.security.cert.Certificate generateCertificate = certificateFactory.generateCertificate(new java.io.ByteArrayInputStream(bytes));
        kotlin.jvm.internal.Intrinsics.d(generateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
        return (java.security.cert.X509Certificate) generateCertificate;
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(@org.jetbrains.annotations.NotNull java.security.cert.X509Certificate[] chain, @org.jetbrains.annotations.NotNull java.lang.String authType) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chain, "chain");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authType, "authType");
        this.systemTrustManager.checkClientTrusted(chain, authType);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(@org.jetbrains.annotations.NotNull java.security.cert.X509Certificate[] chain, @org.jetbrains.annotations.NotNull java.lang.String authType) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chain, "chain");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authType, "authType");
        try {
            try {
                checkCertificatePinning(chain);
            } catch (java.security.cert.CertificateException unused) {
                this.systemTrustManager.checkServerTrusted(chain, authType);
            }
        } catch (java.security.cert.CertificateException e9) {
            this.logger.error("System CA verification failed", e9);
            throw e9;
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    @org.jetbrains.annotations.NotNull
    public java.security.cert.X509Certificate[] getAcceptedIssuers() {
        java.security.cert.X509Certificate[] acceptedIssuers = this.systemTrustManager.getAcceptedIssuers();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(acceptedIssuers, "getAcceptedIssuers(...)");
        return acceptedIssuers;
    }
}
