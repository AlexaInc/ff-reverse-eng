package com.vk.id.captcha.api;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class VKCaptchaKt {
    private static com.vk.id.captcha.a result;

    public static final void setResult(com.vk.id.captcha.a aVar) {
        java.lang.String lastDomain$captcha_release;
        java.lang.String lastRedirectUri$captcha_release;
        com.vk.id.captcha.api.listener.VKCaptchaResultListener captchaListener$captcha_release;
        if (aVar instanceof com.vk.id.captcha.a.d) {
            com.vk.id.captcha.a.d dVar = (com.vk.id.captcha.a.d) aVar;
            com.vk.id.captcha.api.data.VKCaptchaResult.Success success = new com.vk.id.captcha.api.data.VKCaptchaResult.Success(dVar.a(), dVar.b());
            com.vk.id.captcha.api.VKCaptcha vKCaptcha = com.vk.id.captcha.api.VKCaptcha.INSTANCE;
            com.vk.id.captcha.api.listener.VKCaptchaResultListener captchaListener$captcha_release2 = vKCaptcha.getCaptchaListener$captcha_release();
            if (captchaListener$captcha_release2 != null) {
                captchaListener$captcha_release2.onResult(success);
            }
            if (dVar.b() != null) {
                vKCaptcha.getCaptchaStorage$captcha_release().a(dVar.b(), dVar.a());
            }
        } else if (aVar instanceof com.vk.id.captcha.a.b) {
            com.vk.id.captcha.a.b bVar = (com.vk.id.captcha.a.b) aVar;
            com.vk.id.captcha.api.data.VKCaptchaResult.Error error = new com.vk.id.captcha.api.data.VKCaptchaResult.Error(bVar.a(), bVar.b());
            com.vk.id.captcha.api.listener.VKCaptchaResultListener captchaListener$captcha_release3 = com.vk.id.captcha.api.VKCaptcha.INSTANCE.getCaptchaListener$captcha_release();
            if (captchaListener$captcha_release3 != null) {
                captchaListener$captcha_release3.onResult(error);
            }
        } else if (aVar instanceof com.vk.id.captcha.a.C0283a) {
            com.vk.id.captcha.api.data.VKCaptchaResult.Error error2 = new com.vk.id.captcha.api.data.VKCaptchaResult.Error(new com.vk.id.captcha.api.data.VKCaptchaError.Cancelled(), null);
            com.vk.id.captcha.api.listener.VKCaptchaResultListener captchaListener$captcha_release4 = com.vk.id.captcha.api.VKCaptcha.INSTANCE.getCaptchaListener$captcha_release();
            if (captchaListener$captcha_release4 != null) {
                captchaListener$captcha_release4.onResult(error2);
            }
        } else if (kotlin.jvm.internal.Intrinsics.a(aVar, com.vk.id.captcha.a.c.INSTANCE)) {
            com.vk.id.captcha.api.VKCaptcha vKCaptcha2 = com.vk.id.captcha.api.VKCaptcha.INSTANCE;
            synchronized (vKCaptcha2) {
                lastDomain$captcha_release = vKCaptcha2.getLastDomain$captcha_release();
                lastRedirectUri$captcha_release = vKCaptcha2.getLastRedirectUri$captcha_release();
                captchaListener$captcha_release = vKCaptcha2.getCaptchaListener$captcha_release();
                kotlin.Unit unit = kotlin.Unit.f27331a;
            }
            if (lastDomain$captcha_release == null || lastRedirectUri$captcha_release == null || captchaListener$captcha_release == null) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder("Can not retry to open captcha because illegal state. domain is null:");
                sb.append(lastDomain$captcha_release == null);
                sb.append(", redirectUri is null:");
                sb.append(lastRedirectUri$captcha_release == null);
                sb.append(", captchaListener is null: ");
                sb.append(captchaListener$captcha_release == null);
                android.util.Log.e("VKCaptchaState", sb.toString());
                return;
            }
            vKCaptcha2.openCaptcha(lastDomain$captcha_release, lastRedirectUri$captcha_release, captchaListener$captcha_release);
        }
        result = aVar;
    }
}
