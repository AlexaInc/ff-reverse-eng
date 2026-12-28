package e1;

import com.beetalk.sdk.networking.model.CommonResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* renamed from: e1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1462a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1462a f18382a = new C1462a();

    private C1462a() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final W2.b a(CommonResponse commonResponse) {
        com.garena.pay.android.l lVar;
        Intrinsics.checkNotNullParameter(commonResponse, "response");
        String b5 = commonResponse.b();
        switch (b5.hashCode()) {
            case -2117277537:
                if (b5.equals("error_app_not_configured")) {
                    lVar = com.garena.pay.android.l.APP_NOT_CONFIGURED;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case -2088847001:
                if (b5.equals("error_account_not_swapped")) {
                    lVar = com.garena.pay.android.l.ACCOUNT_SECURITY_NOT_SWAPPED;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case -1772187886:
                if (b5.equals("error_delete_request")) {
                    lVar = com.garena.pay.android.l.DELETE_REQUEST_FAILED;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case -1602742639:
                if (b5.equals("error_unmatched_email")) {
                    lVar = com.garena.pay.android.l.UNMATCHED_MOBILE_OR_EMAIL;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case -1172553854:
                if (b5.equals("error_too_many_requests")) {
                    lVar = com.garena.pay.android.l.REQUEST_EXCEEDS_LIMIT;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case -817608446:
                if (b5.equals("error_token")) {
                    lVar = com.garena.pay.android.l.ERROR_TOKEN_SESSION;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case -610623917:
                if (b5.equals("error_account_swapped")) {
                    lVar = com.garena.pay.android.l.ACCOUNT_SECURITY_ALREADY_SWAPPED;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case -191302841:
                if (b5.equals("error_login_fail_limit")) {
                    lVar = com.garena.pay.android.l.ERROR_LOGIN_FAIL_LIMIT;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case -96835661:
                if (b5.equals("error_binded")) {
                    lVar = com.garena.pay.android.l.USER_BOUND;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case -70218365:
                if (b5.equals("error_mobile_used")) {
                    lVar = com.garena.pay.android.l.MOBILE_OR_EMAIL_USED;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case -26629865:
                if (b5.equals("error_email_used")) {
                    lVar = com.garena.pay.android.l.MOBILE_OR_EMAIL_USED;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 296700829:
                if (b5.equals("error_params")) {
                    lVar = com.garena.pay.android.l.ERROR_IN_PARAMS;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 301404038:
                if (b5.equals("error_unmatched_password")) {
                    lVar = com.garena.pay.android.l.UNMATCHED_PASSWORD;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 386302298:
                if (b5.equals("error_server")) {
                    lVar = com.garena.pay.android.l.GOP_ERROR_SERVER;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 972718356:
                if (b5.equals("error_unsupported_platform")) {
                    lVar = com.garena.pay.android.l.UNSUPPORTED_API;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 977381715:
                if (b5.equals("error_invalid_region")) {
                    lVar = com.garena.pay.android.l.INVALID_REGION;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 1168802739:
                if (b5.equals("error_no_first_bind")) {
                    lVar = com.garena.pay.android.l.BINDING_INFO_NOT_FOUND;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 1203358051:
                if (b5.equals("error_create_request")) {
                    lVar = com.garena.pay.android.l.CREATE_REQUEST_FAILED;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 1408405095:
                if (b5.equals("error_verifier_token")) {
                    lVar = com.garena.pay.android.l.INVALID_VERIFIER_TOKEN;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 1444926031:
                if (b5.equals("error_identity_token")) {
                    lVar = com.garena.pay.android.l.INVALID_IDENTITY_TOKEN;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 1598180756:
                if (b5.equals("error_ongoing_request")) {
                    lVar = com.garena.pay.android.l.ONGOING_REQUEST_EXISTS;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 1738003019:
                if (b5.equals("error_send_otp")) {
                    lVar = com.garena.pay.android.l.SEND_OTP_FAILED;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 1850543265:
                if (b5.equals("error_no_binding_found")) {
                    lVar = com.garena.pay.android.l.BINDING_INFO_NOT_FOUND;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 1916924156:
                if (b5.equals("error_verify_otp")) {
                    lVar = com.garena.pay.android.l.VERIFY_OTP_FAILED;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 2085495885:
                if (b5.equals("error_unmatched_mobile")) {
                    lVar = com.garena.pay.android.l.UNMATCHED_MOBILE_OR_EMAIL;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            case 2145448895:
                if (b5.equals("error_invalid_mobile_no")) {
                    lVar = com.garena.pay.android.l.INVALID_MOBILE_NUMBER;
                    break;
                }
                lVar = com.garena.pay.android.l.ERROR;
                break;
            default:
                lVar = com.garena.pay.android.l.ERROR;
                break;
        }
        return new W2.b(lVar);
    }
}
