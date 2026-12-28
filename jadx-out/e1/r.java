package e1;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class r {
    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String b(com.beetalk.sdk.networking.model.CommonResponse commonResponse) {
        if (commonResponse.c()) {
            return "Success";
        }
        throw e1.C1923a.f23427a.a(commonResponse);
    }
}
