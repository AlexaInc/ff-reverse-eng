package U3;

import android.os.Parcel;
import android.os.Parcelable;
import com.FF.voiceengine.FFVoiceConst;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.Contents;
import h4.AbstractBinderC1569q;
import h4.S;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d extends AbstractBinderC1569q implements e {
    public d() {
        super("com.google.android.gms.games.internal.IGamesCallbacks");
    }

    @Override // h4.AbstractBinderC1569q
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 == 6001) {
            parcel.readString();
            S.b(parcel);
        } else if (i5 == 6002) {
            parcel.readString();
            S.b(parcel);
        } else if (i5 == 12011) {
            DataHolder dataHolder = (DataHolder) S.a(parcel, DataHolder.CREATOR);
            S.b(parcel);
            J0(dataHolder);
        } else if (i5 == 12012) {
            int readInt = parcel.readInt();
            String readString = parcel.readString();
            S.b(parcel);
            K(readInt, readString);
        } else if (i5 == 13001) {
            S.b(parcel);
        } else if (i5 == 13002) {
            parcel.readInt();
            S.b(parcel);
        } else if (i5 == 19001) {
            parcel.readInt();
            S.b(parcel);
        } else if (i5 != 19002) {
            switch (i5) {
                case 5001:
                    parcel.readInt();
                    parcel.readString();
                    S.b(parcel);
                    break;
                case 5002:
                    DataHolder dataHolder2 = (DataHolder) S.a(parcel, DataHolder.CREATOR);
                    S.b(parcel);
                    H1(dataHolder2);
                    break;
                case 5003:
                    int readInt2 = parcel.readInt();
                    String readString2 = parcel.readString();
                    S.b(parcel);
                    p0(readInt2, readString2);
                    break;
                case 5004:
                    DataHolder dataHolder3 = (DataHolder) S.a(parcel, DataHolder.CREATOR);
                    S.b(parcel);
                    m0(dataHolder3);
                    break;
                case 5005:
                    Parcelable.Creator<DataHolder> creator = DataHolder.CREATOR;
                    DataHolder dataHolder4 = (DataHolder) S.a(parcel, creator);
                    DataHolder dataHolder5 = (DataHolder) S.a(parcel, creator);
                    S.b(parcel);
                    w0(dataHolder4, dataHolder5);
                    break;
                case 5006:
                    DataHolder dataHolder6 = (DataHolder) S.a(parcel, DataHolder.CREATOR);
                    S.b(parcel);
                    X0(dataHolder6);
                    break;
                case 5007:
                    DataHolder dataHolder7 = (DataHolder) S.a(parcel, DataHolder.CREATOR);
                    S.b(parcel);
                    H(dataHolder7);
                    break;
                case 5008:
                    DataHolder dataHolder8 = (DataHolder) S.a(parcel, DataHolder.CREATOR);
                    S.b(parcel);
                    U0(dataHolder8);
                    break;
                case 5009:
                    S.b(parcel);
                    break;
                case 5010:
                    S.b(parcel);
                    break;
                case 5011:
                    S.b(parcel);
                    break;
                default:
                    switch (i5) {
                        case 5016:
                            m();
                            break;
                        case 5017:
                            S.b(parcel);
                            break;
                        case 5018:
                            S.b(parcel);
                            break;
                        case 5019:
                            S.b(parcel);
                            break;
                        case 5020:
                            parcel.readInt();
                            parcel.readString();
                            S.b(parcel);
                            break;
                        case 5021:
                            S.b(parcel);
                            break;
                        case 5022:
                            S.b(parcel);
                            break;
                        case 5023:
                            S.b(parcel);
                            break;
                        case 5024:
                            S.b(parcel);
                            break;
                        case 5025:
                            S.b(parcel);
                            break;
                        case 5026:
                            parcel.createStringArray();
                            S.b(parcel);
                            break;
                        case 5027:
                            parcel.createStringArray();
                            S.b(parcel);
                            break;
                        case 5028:
                            parcel.createStringArray();
                            S.b(parcel);
                            break;
                        case 5029:
                            parcel.createStringArray();
                            S.b(parcel);
                            break;
                        case 5030:
                            parcel.createStringArray();
                            S.b(parcel);
                            break;
                        case 5031:
                            parcel.createStringArray();
                            S.b(parcel);
                            break;
                        case 5032:
                            S.b(parcel);
                            break;
                        case 5033:
                            parcel.readInt();
                            parcel.readInt();
                            parcel.readString();
                            S.b(parcel);
                            break;
                        case 5034:
                            parcel.readInt();
                            parcel.readString();
                            S.e(parcel);
                            S.b(parcel);
                            break;
                        case 5035:
                            S.b(parcel);
                            break;
                        case 5036:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 5037:
                            S.b(parcel);
                            break;
                        case 5038:
                            S.b(parcel);
                            break;
                        case 5039:
                            S.b(parcel);
                            break;
                        case 5040:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 9001:
                            S.b(parcel);
                            break;
                        case 11001:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 12001:
                            DataHolder dataHolder9 = (DataHolder) S.a(parcel, DataHolder.CREATOR);
                            S.b(parcel);
                            Q(dataHolder9);
                            break;
                        case 14001:
                            S.b(parcel);
                            break;
                        case 15001:
                            DataHolder dataHolder10 = (DataHolder) S.a(parcel, DataHolder.CREATOR);
                            S.b(parcel);
                            O(dataHolder10);
                            break;
                        case 17002:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 19008:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 19009:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 19010:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 20001:
                            S.b(parcel);
                            break;
                        case 20002:
                            S.b(parcel);
                            break;
                        case 20003:
                            S.b(parcel);
                            break;
                        case 20004:
                            S.b(parcel);
                            break;
                        case 20005:
                            S.b(parcel);
                            break;
                        case 20006:
                            S.b(parcel);
                            break;
                        case 20007:
                            S.b(parcel);
                            break;
                        case 20008:
                            S.b(parcel);
                            break;
                        case 20009:
                            S.b(parcel);
                            break;
                        case 20012:
                            S.b(parcel);
                            break;
                        case 20019:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 20020:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 23001:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 23002:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 23003:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 23004:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 23005:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 24002:
                            S.e(parcel);
                            S.b(parcel);
                            break;
                        case 25002:
                            parcel.readString();
                            S.b(parcel);
                            break;
                        case 25003:
                            Status status = (Status) S.a(parcel, Status.CREATOR);
                            String readString3 = parcel.readString();
                            S.b(parcel);
                            B0(status, readString3);
                            break;
                        case 25004:
                            S.b(parcel);
                            break;
                        case 25005:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        case 25006:
                            parcel.readInt();
                            S.b(parcel);
                            break;
                        default:
                            switch (i5) {
                                case 8001:
                                    DataHolder dataHolder11 = (DataHolder) S.a(parcel, DataHolder.CREATOR);
                                    S.b(parcel);
                                    v(dataHolder11);
                                    break;
                                case 8002:
                                    parcel.readInt();
                                    S.b(parcel);
                                    break;
                                case 8003:
                                    S.b(parcel);
                                    break;
                                case 8004:
                                    S.b(parcel);
                                    break;
                                case 8005:
                                    S.b(parcel);
                                    break;
                                case 8006:
                                    S.b(parcel);
                                    break;
                                case 8007:
                                    parcel.readInt();
                                    parcel.readString();
                                    S.b(parcel);
                                    break;
                                case 8008:
                                    S.b(parcel);
                                    break;
                                case 8009:
                                    parcel.readString();
                                    S.b(parcel);
                                    break;
                                case 8010:
                                    parcel.readString();
                                    S.b(parcel);
                                    break;
                                default:
                                    switch (i5) {
                                        case FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_DEFAULT_SERVER /* 10001 */:
                                            S.b(parcel);
                                            break;
                                        case 10002:
                                            parcel.readString();
                                            S.b(parcel);
                                            break;
                                        case 10003:
                                            S.b(parcel);
                                            break;
                                        case 10004:
                                            S.b(parcel);
                                            break;
                                        case 10005:
                                            parcel.readInt();
                                            S.b(parcel);
                                            break;
                                        case 10006:
                                            S.b(parcel);
                                            break;
                                        default:
                                            switch (i5) {
                                                case 12004:
                                                    DataHolder dataHolder12 = (DataHolder) S.a(parcel, DataHolder.CREATOR);
                                                    Contents contents = (Contents) S.a(parcel, Contents.CREATOR);
                                                    S.b(parcel);
                                                    a0(dataHolder12, contents);
                                                    break;
                                                case 12005:
                                                    DataHolder dataHolder13 = (DataHolder) S.a(parcel, DataHolder.CREATOR);
                                                    S.b(parcel);
                                                    K0(dataHolder13);
                                                    break;
                                                case 12006:
                                                    S.b(parcel);
                                                    break;
                                                case 12007:
                                                    S.b(parcel);
                                                    break;
                                                case 12008:
                                                    S.b(parcel);
                                                    break;
                                                default:
                                                    switch (i5) {
                                                        case 12014:
                                                            S.b(parcel);
                                                            break;
                                                        case 12015:
                                                            parcel.readInt();
                                                            S.b(parcel);
                                                            break;
                                                        case 12016:
                                                            S.b(parcel);
                                                            break;
                                                        case 12017:
                                                            DataHolder dataHolder14 = (DataHolder) S.a(parcel, DataHolder.CREATOR);
                                                            String readString4 = parcel.readString();
                                                            Parcelable.Creator<Contents> creator2 = Contents.CREATOR;
                                                            Contents contents2 = (Contents) S.a(parcel, creator2);
                                                            Contents contents3 = (Contents) S.a(parcel, creator2);
                                                            Contents contents4 = (Contents) S.a(parcel, creator2);
                                                            S.b(parcel);
                                                            y1(dataHolder14, readString4, contents2, contents3, contents4);
                                                            break;
                                                        default:
                                                            return false;
                                                    }
                                            }
                                    }
                            }
                    }
            }
        } else {
            parcel.readInt();
            S.e(parcel);
            S.b(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
