package io.jsonwebtoken.impl;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes3.dex */
public class DefaultTextCodecFactory implements io.jsonwebtoken.impl.TextCodecFactory {
    protected java.lang.String getSystemProperty(java.lang.String str) {
        return java.lang.System.getProperty(str);
    }

    @Override // io.jsonwebtoken.impl.TextCodecFactory
    public io.jsonwebtoken.impl.TextCodec getTextCodec() {
        return isAndroid() ? new io.jsonwebtoken.impl.AndroidBase64Codec() : new io.jsonwebtoken.impl.Base64Codec();
    }

    protected boolean isAndroid() {
        java.lang.String systemProperty = getSystemProperty("java.vm.name");
        if (systemProperty != null) {
            return systemProperty.toLowerCase().contains("dalvik");
        }
        java.lang.String systemProperty2 = getSystemProperty("java.vm.vendor");
        if (systemProperty2 != null) {
            return systemProperty2.toLowerCase().contains("android");
        }
        return false;
    }
}
