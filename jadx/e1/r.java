package e1;

import com.beetalk.sdk.networking.model.CommonResponse;
import kotlin.Metadata;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class r {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(CommonResponse commonResponse) {
        if (commonResponse.c()) {
            return "Success";
        }
        throw C1462a.f18382a.a(commonResponse);
    }
}
