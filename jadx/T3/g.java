package T3;

import com.FF.voiceengine.FFVoiceConst;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import w3.C2438a;
import z3.AbstractC2536a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class g {
    public static void a(TaskCompletionSource taskCompletionSource, int i5) {
        int i6;
        Status a5 = w.a(i5);
        int K22 = a5.K2();
        if (K22 == 1) {
            i6 = 8;
        } else if (K22 == 2) {
            i6 = 26502;
        } else if (K22 == 3) {
            i6 = 26503;
        } else if (K22 == 4) {
            i6 = 26504;
        } else if (K22 == 5) {
            i6 = 26505;
        } else if (K22 != 6) {
            if (K22 != 7) {
                if (K22 == 1500) {
                    i6 = 26540;
                } else if (K22 != 1501) {
                    switch (K22) {
                        case 7:
                            break;
                        case 8:
                            i6 = 26508;
                            break;
                        case 9:
                            i6 = 26509;
                            break;
                        case 500:
                            i6 = 26520;
                            break;
                        case 9000:
                            i6 = 26620;
                            break;
                        case 9001:
                            i6 = 26621;
                            break;
                        case 9002:
                            i6 = 26622;
                            break;
                        case 9003:
                            i6 = 26623;
                            break;
                        case 9004:
                            i6 = 26624;
                            break;
                        case 9006:
                            i6 = 26625;
                            break;
                        case 9009:
                            i6 = 26626;
                            break;
                        case 9010:
                            i6 = 26627;
                            break;
                        case 9011:
                            i6 = 26628;
                            break;
                        case 9012:
                            i6 = 26629;
                            break;
                        case 9016:
                            i6 = 26630;
                            break;
                        case 9017:
                            i6 = 26631;
                            break;
                        case 9018:
                            i6 = 26632;
                            break;
                        case 9200:
                            i6 = 26650;
                            break;
                        case 9202:
                            i6 = 26652;
                            break;
                        case FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER /* 10000 */:
                            i6 = 26700;
                            break;
                        case FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_DEFAULT_SERVER /* 10001 */:
                            i6 = 26701;
                            break;
                        case 10002:
                            i6 = 26702;
                            break;
                        case 10003:
                            i6 = 26703;
                            break;
                        case 10004:
                            i6 = 26704;
                            break;
                        default:
                            switch (K22) {
                                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF /* 1000 */:
                                    i6 = 26530;
                                    break;
                                case 1001:
                                    i6 = 26531;
                                    break;
                                case 1002:
                                    i6 = 26532;
                                    break;
                                case 1003:
                                    i6 = 26533;
                                    break;
                                case 1004:
                                    i6 = 26534;
                                    break;
                                case 1005:
                                    i6 = 26535;
                                    break;
                                case 1006:
                                    i6 = 26536;
                                    break;
                                default:
                                    switch (K22) {
                                        case 2000:
                                            i6 = 26550;
                                            break;
                                        case 2001:
                                            i6 = 26551;
                                            break;
                                        case 2002:
                                            i6 = 26552;
                                            break;
                                        default:
                                            switch (K22) {
                                                case 3000:
                                                    i6 = 26560;
                                                    break;
                                                case 3001:
                                                    i6 = 26561;
                                                    break;
                                                case 3002:
                                                    i6 = 26562;
                                                    break;
                                                case 3003:
                                                    i6 = 26563;
                                                    break;
                                                default:
                                                    switch (K22) {
                                                        case 4000:
                                                            i6 = 26570;
                                                            break;
                                                        case 4001:
                                                            i6 = 26571;
                                                            break;
                                                        case 4002:
                                                            i6 = 26572;
                                                            break;
                                                        case 4003:
                                                            i6 = 26573;
                                                            break;
                                                        case 4004:
                                                            i6 = 26574;
                                                            break;
                                                        case 4005:
                                                            i6 = 26575;
                                                            break;
                                                        case 4006:
                                                            i6 = 26576;
                                                            break;
                                                        default:
                                                            switch (K22) {
                                                                case 6000:
                                                                    i6 = 26580;
                                                                    break;
                                                                case 6001:
                                                                    i6 = 26581;
                                                                    break;
                                                                case 6002:
                                                                    i6 = 26582;
                                                                    break;
                                                                case 6003:
                                                                    i6 = 26583;
                                                                    break;
                                                                case 6004:
                                                                    i6 = 26584;
                                                                    break;
                                                                default:
                                                                    switch (K22) {
                                                                        case 6500:
                                                                            i6 = 26590;
                                                                            break;
                                                                        case 6501:
                                                                            i6 = 26591;
                                                                            break;
                                                                        case 6502:
                                                                            i6 = 26592;
                                                                            break;
                                                                        case 6503:
                                                                            i6 = 26593;
                                                                            break;
                                                                        case 6504:
                                                                            i6 = 26594;
                                                                            break;
                                                                        case 6505:
                                                                            i6 = 26595;
                                                                            break;
                                                                        case 6506:
                                                                            i6 = 26596;
                                                                            break;
                                                                        case 6507:
                                                                            i6 = 26597;
                                                                            break;
                                                                        default:
                                                                            switch (K22) {
                                                                                case 7000:
                                                                                    i6 = 26600;
                                                                                    break;
                                                                                case 7001:
                                                                                    i6 = 26601;
                                                                                    break;
                                                                                case 7002:
                                                                                    i6 = 26602;
                                                                                    break;
                                                                                case 7003:
                                                                                    i6 = 26603;
                                                                                    break;
                                                                                case 7004:
                                                                                    i6 = 26604;
                                                                                    break;
                                                                                case 7005:
                                                                                    i6 = 26605;
                                                                                    break;
                                                                                case 7006:
                                                                                    i6 = 26606;
                                                                                    break;
                                                                                case 7007:
                                                                                    i6 = 26607;
                                                                                    break;
                                                                                default:
                                                                                    switch (K22) {
                                                                                        case 8000:
                                                                                            i6 = 26610;
                                                                                            break;
                                                                                        case 8001:
                                                                                            i6 = 26611;
                                                                                            break;
                                                                                        case 8002:
                                                                                            i6 = 26612;
                                                                                            break;
                                                                                        case 8003:
                                                                                            i6 = 26613;
                                                                                            break;
                                                                                        default:
                                                                                            i6 = K22;
                                                                                            break;
                                                                                    }
                                                                            }
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
                } else {
                    i6 = 26541;
                }
            }
            i6 = 26507;
        } else {
            i6 = 26506;
        }
        if (i6 != a5.K2()) {
            if (!w.b(a5.K2()).equals(a5.L2())) {
                switch (K22) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                        break;
                    case 9:
                    default:
                        a5 = new Status(i6, a5.L2(), a5.J2());
                        break;
                }
            } else {
                a5 = e.c(i6, a5.J2());
            }
        }
        taskCompletionSource.b(AbstractC2536a.a(a5));
    }

    public static void b(TaskCompletionSource taskCompletionSource, SecurityException securityException) {
        if (taskCompletionSource != null) {
            taskCompletionSource.d(new C2438a(e.b(4)));
        }
    }
}
