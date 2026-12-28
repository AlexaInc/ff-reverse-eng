package U3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d extends h4.AbstractBinderC2063q implements U3.e {
    public d() {
        super("com.google.android.gms.games.internal.IGamesCallbacks");
    }

    @Override // h4.AbstractBinderC2063q
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 == 6001) {
            parcel.readString();
            h4.S.b(parcel);
        } else if (i9 == 6002) {
            parcel.readString();
            h4.S.b(parcel);
        } else if (i9 == 12011) {
            com.google.android.gms.common.data.DataHolder dataHolder = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, com.google.android.gms.common.data.DataHolder.CREATOR);
            h4.S.b(parcel);
            J0(dataHolder);
        } else if (i9 == 12012) {
            int readInt = parcel.readInt();
            java.lang.String readString = parcel.readString();
            h4.S.b(parcel);
            K(readInt, readString);
        } else if (i9 == 13001) {
            h4.S.b(parcel);
        } else if (i9 == 13002) {
            parcel.readInt();
            h4.S.b(parcel);
        } else if (i9 == 19001) {
            parcel.readInt();
            h4.S.b(parcel);
        } else if (i9 != 19002) {
            switch (i9) {
                case 5001:
                    parcel.readInt();
                    parcel.readString();
                    h4.S.b(parcel);
                    break;
                case 5002:
                    com.google.android.gms.common.data.DataHolder dataHolder2 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, com.google.android.gms.common.data.DataHolder.CREATOR);
                    h4.S.b(parcel);
                    H1(dataHolder2);
                    break;
                case 5003:
                    int readInt2 = parcel.readInt();
                    java.lang.String readString2 = parcel.readString();
                    h4.S.b(parcel);
                    p0(readInt2, readString2);
                    break;
                case 5004:
                    com.google.android.gms.common.data.DataHolder dataHolder3 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, com.google.android.gms.common.data.DataHolder.CREATOR);
                    h4.S.b(parcel);
                    m0(dataHolder3);
                    break;
                case 5005:
                    android.os.Parcelable.Creator<com.google.android.gms.common.data.DataHolder> creator = com.google.android.gms.common.data.DataHolder.CREATOR;
                    com.google.android.gms.common.data.DataHolder dataHolder4 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, creator);
                    com.google.android.gms.common.data.DataHolder dataHolder5 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, creator);
                    h4.S.b(parcel);
                    w0(dataHolder4, dataHolder5);
                    break;
                case 5006:
                    com.google.android.gms.common.data.DataHolder dataHolder6 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, com.google.android.gms.common.data.DataHolder.CREATOR);
                    h4.S.b(parcel);
                    X0(dataHolder6);
                    break;
                case 5007:
                    com.google.android.gms.common.data.DataHolder dataHolder7 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, com.google.android.gms.common.data.DataHolder.CREATOR);
                    h4.S.b(parcel);
                    H(dataHolder7);
                    break;
                case 5008:
                    com.google.android.gms.common.data.DataHolder dataHolder8 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, com.google.android.gms.common.data.DataHolder.CREATOR);
                    h4.S.b(parcel);
                    U0(dataHolder8);
                    break;
                case 5009:
                    h4.S.b(parcel);
                    break;
                case 5010:
                    h4.S.b(parcel);
                    break;
                case 5011:
                    h4.S.b(parcel);
                    break;
                default:
                    switch (i9) {
                        case 5016:
                            m();
                            break;
                        case 5017:
                            h4.S.b(parcel);
                            break;
                        case 5018:
                            h4.S.b(parcel);
                            break;
                        case 5019:
                            h4.S.b(parcel);
                            break;
                        case 5020:
                            parcel.readInt();
                            parcel.readString();
                            h4.S.b(parcel);
                            break;
                        case 5021:
                            h4.S.b(parcel);
                            break;
                        case 5022:
                            h4.S.b(parcel);
                            break;
                        case 5023:
                            h4.S.b(parcel);
                            break;
                        case 5024:
                            h4.S.b(parcel);
                            break;
                        case 5025:
                            h4.S.b(parcel);
                            break;
                        case 5026:
                            parcel.createStringArray();
                            h4.S.b(parcel);
                            break;
                        case 5027:
                            parcel.createStringArray();
                            h4.S.b(parcel);
                            break;
                        case 5028:
                            parcel.createStringArray();
                            h4.S.b(parcel);
                            break;
                        case 5029:
                            parcel.createStringArray();
                            h4.S.b(parcel);
                            break;
                        case 5030:
                            parcel.createStringArray();
                            h4.S.b(parcel);
                            break;
                        case 5031:
                            parcel.createStringArray();
                            h4.S.b(parcel);
                            break;
                        case 5032:
                            h4.S.b(parcel);
                            break;
                        case 5033:
                            parcel.readInt();
                            parcel.readInt();
                            parcel.readString();
                            h4.S.b(parcel);
                            break;
                        case 5034:
                            parcel.readInt();
                            parcel.readString();
                            h4.S.e(parcel);
                            h4.S.b(parcel);
                            break;
                        case 5035:
                            h4.S.b(parcel);
                            break;
                        case 5036:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 5037:
                            h4.S.b(parcel);
                            break;
                        case 5038:
                            h4.S.b(parcel);
                            break;
                        case 5039:
                            h4.S.b(parcel);
                            break;
                        case 5040:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 9001:
                            h4.S.b(parcel);
                            break;
                        case 11001:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 12001:
                            com.google.android.gms.common.data.DataHolder dataHolder9 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, com.google.android.gms.common.data.DataHolder.CREATOR);
                            h4.S.b(parcel);
                            Q(dataHolder9);
                            break;
                        case 14001:
                            h4.S.b(parcel);
                            break;
                        case 15001:
                            com.google.android.gms.common.data.DataHolder dataHolder10 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, com.google.android.gms.common.data.DataHolder.CREATOR);
                            h4.S.b(parcel);
                            O(dataHolder10);
                            break;
                        case 17002:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 19008:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 19009:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 19010:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 20001:
                            h4.S.b(parcel);
                            break;
                        case 20002:
                            h4.S.b(parcel);
                            break;
                        case 20003:
                            h4.S.b(parcel);
                            break;
                        case 20004:
                            h4.S.b(parcel);
                            break;
                        case 20005:
                            h4.S.b(parcel);
                            break;
                        case 20006:
                            h4.S.b(parcel);
                            break;
                        case 20007:
                            h4.S.b(parcel);
                            break;
                        case 20008:
                            h4.S.b(parcel);
                            break;
                        case 20009:
                            h4.S.b(parcel);
                            break;
                        case 20012:
                            h4.S.b(parcel);
                            break;
                        case 20019:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 20020:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 23001:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 23002:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 23003:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 23004:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 23005:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 24002:
                            h4.S.e(parcel);
                            h4.S.b(parcel);
                            break;
                        case 25002:
                            parcel.readString();
                            h4.S.b(parcel);
                            break;
                        case 25003:
                            com.google.android.gms.common.api.Status status = (com.google.android.gms.common.api.Status) h4.S.a(parcel, com.google.android.gms.common.api.Status.CREATOR);
                            java.lang.String readString3 = parcel.readString();
                            h4.S.b(parcel);
                            B0(status, readString3);
                            break;
                        case 25004:
                            h4.S.b(parcel);
                            break;
                        case 25005:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        case 25006:
                            parcel.readInt();
                            h4.S.b(parcel);
                            break;
                        default:
                            switch (i9) {
                                case 8001:
                                    com.google.android.gms.common.data.DataHolder dataHolder11 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, com.google.android.gms.common.data.DataHolder.CREATOR);
                                    h4.S.b(parcel);
                                    v(dataHolder11);
                                    break;
                                case 8002:
                                    parcel.readInt();
                                    h4.S.b(parcel);
                                    break;
                                case 8003:
                                    h4.S.b(parcel);
                                    break;
                                case 8004:
                                    h4.S.b(parcel);
                                    break;
                                case 8005:
                                    h4.S.b(parcel);
                                    break;
                                case 8006:
                                    h4.S.b(parcel);
                                    break;
                                case 8007:
                                    parcel.readInt();
                                    parcel.readString();
                                    h4.S.b(parcel);
                                    break;
                                case 8008:
                                    h4.S.b(parcel);
                                    break;
                                case 8009:
                                    parcel.readString();
                                    h4.S.b(parcel);
                                    break;
                                case 8010:
                                    parcel.readString();
                                    h4.S.b(parcel);
                                    break;
                                default:
                                    switch (i9) {
                                        case com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_DEFAULT_SERVER /* 10001 */:
                                            h4.S.b(parcel);
                                            break;
                                        case 10002:
                                            parcel.readString();
                                            h4.S.b(parcel);
                                            break;
                                        case 10003:
                                            h4.S.b(parcel);
                                            break;
                                        case 10004:
                                            h4.S.b(parcel);
                                            break;
                                        case 10005:
                                            parcel.readInt();
                                            h4.S.b(parcel);
                                            break;
                                        case 10006:
                                            h4.S.b(parcel);
                                            break;
                                        default:
                                            switch (i9) {
                                                case 12004:
                                                    com.google.android.gms.common.data.DataHolder dataHolder12 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, com.google.android.gms.common.data.DataHolder.CREATOR);
                                                    com.google.android.gms.drive.Contents contents = (com.google.android.gms.drive.Contents) h4.S.a(parcel, com.google.android.gms.drive.Contents.CREATOR);
                                                    h4.S.b(parcel);
                                                    a0(dataHolder12, contents);
                                                    break;
                                                case 12005:
                                                    com.google.android.gms.common.data.DataHolder dataHolder13 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, com.google.android.gms.common.data.DataHolder.CREATOR);
                                                    h4.S.b(parcel);
                                                    K0(dataHolder13);
                                                    break;
                                                case 12006:
                                                    h4.S.b(parcel);
                                                    break;
                                                case 12007:
                                                    h4.S.b(parcel);
                                                    break;
                                                case 12008:
                                                    h4.S.b(parcel);
                                                    break;
                                                default:
                                                    switch (i9) {
                                                        case 12014:
                                                            h4.S.b(parcel);
                                                            break;
                                                        case 12015:
                                                            parcel.readInt();
                                                            h4.S.b(parcel);
                                                            break;
                                                        case 12016:
                                                            h4.S.b(parcel);
                                                            break;
                                                        case 12017:
                                                            com.google.android.gms.common.data.DataHolder dataHolder14 = (com.google.android.gms.common.data.DataHolder) h4.S.a(parcel, com.google.android.gms.common.data.DataHolder.CREATOR);
                                                            java.lang.String readString4 = parcel.readString();
                                                            android.os.Parcelable.Creator<com.google.android.gms.drive.Contents> creator2 = com.google.android.gms.drive.Contents.CREATOR;
                                                            com.google.android.gms.drive.Contents contents2 = (com.google.android.gms.drive.Contents) h4.S.a(parcel, creator2);
                                                            com.google.android.gms.drive.Contents contents3 = (com.google.android.gms.drive.Contents) h4.S.a(parcel, creator2);
                                                            com.google.android.gms.drive.Contents contents4 = (com.google.android.gms.drive.Contents) h4.S.a(parcel, creator2);
                                                            h4.S.b(parcel);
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
            h4.S.e(parcel);
            h4.S.b(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
