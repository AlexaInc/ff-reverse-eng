package r4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.FF.voiceengine.FFVoiceConst;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzai;
import com.google.android.gms.measurement.internal.zzap;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzpc;
import com.google.android.gms.measurement.internal.zzqb;
import com.google.android.gms.measurement.internal.zzr;
import java.util.List;

/* renamed from: r4.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractBinderC2330e extends com.google.android.gms.internal.measurement.P implements InterfaceC2331f {
    public AbstractBinderC2330e() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        InterfaceC2337l interfaceC2337l = null;
        InterfaceC2334i interfaceC2334i = null;
        switch (i5) {
            case 1:
                zzbh zzbhVar = (zzbh) com.google.android.gms.internal.measurement.Q.a(parcel, zzbh.CREATOR);
                zzr zzrVar = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                t(zzbhVar, zzrVar);
                parcel2.writeNoException();
                return true;
            case 2:
                zzqb zzqbVar = (zzqb) com.google.android.gms.internal.measurement.Q.a(parcel, zzqb.CREATOR);
                zzr zzrVar2 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                V0(zzqbVar, zzrVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
            default:
                return false;
            case 4:
                zzr zzrVar3 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                D0(zzrVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                zzbh zzbhVar2 = (zzbh) com.google.android.gms.internal.measurement.Q.a(parcel, zzbh.CREATOR);
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                com.google.android.gms.internal.measurement.Q.c(parcel);
                k0(zzbhVar2, readString, readString2);
                parcel2.writeNoException();
                return true;
            case 6:
                zzr zzrVar4 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                x0(zzrVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                zzr zzrVar5 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                boolean f5 = com.google.android.gms.internal.measurement.Q.f(parcel);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                List B5 = B(zzrVar5, f5);
                parcel2.writeNoException();
                parcel2.writeTypedList(B5);
                return true;
            case 9:
                zzbh zzbhVar3 = (zzbh) com.google.android.gms.internal.measurement.Q.a(parcel, zzbh.CREATOR);
                String readString3 = parcel.readString();
                com.google.android.gms.internal.measurement.Q.c(parcel);
                byte[] R02 = R0(zzbhVar3, readString3);
                parcel2.writeNoException();
                parcel2.writeByteArray(R02);
                return true;
            case 10:
                long readLong = parcel.readLong();
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                com.google.android.gms.internal.measurement.Q.c(parcel);
                I1(readLong, readString4, readString5, readString6);
                parcel2.writeNoException();
                return true;
            case 11:
                zzr zzrVar6 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                String I02 = I0(zzrVar6);
                parcel2.writeNoException();
                parcel2.writeString(I02);
                return true;
            case 12:
                zzai zzaiVar = (zzai) com.google.android.gms.internal.measurement.Q.a(parcel, zzai.CREATOR);
                zzr zzrVar7 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                S0(zzaiVar, zzrVar7);
                parcel2.writeNoException();
                return true;
            case 13:
                zzai zzaiVar2 = (zzai) com.google.android.gms.internal.measurement.Q.a(parcel, zzai.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                O0(zzaiVar2);
                parcel2.writeNoException();
                return true;
            case 14:
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                boolean f6 = com.google.android.gms.internal.measurement.Q.f(parcel);
                zzr zzrVar8 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                List C5 = C(readString7, readString8, f6, zzrVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(C5);
                return true;
            case 15:
                String readString9 = parcel.readString();
                String readString10 = parcel.readString();
                String readString11 = parcel.readString();
                boolean f7 = com.google.android.gms.internal.measurement.Q.f(parcel);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                List z02 = z0(readString9, readString10, readString11, f7);
                parcel2.writeNoException();
                parcel2.writeTypedList(z02);
                return true;
            case 16:
                String readString12 = parcel.readString();
                String readString13 = parcel.readString();
                zzr zzrVar9 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                List F12 = F1(readString12, readString13, zzrVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(F12);
                return true;
            case 17:
                String readString14 = parcel.readString();
                String readString15 = parcel.readString();
                String readString16 = parcel.readString();
                com.google.android.gms.internal.measurement.Q.c(parcel);
                List c02 = c0(readString14, readString15, readString16);
                parcel2.writeNoException();
                parcel2.writeTypedList(c02);
                return true;
            case 18:
                zzr zzrVar10 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                q(zzrVar10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) com.google.android.gms.internal.measurement.Q.a(parcel, Bundle.CREATOR);
                zzr zzrVar11 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                P(bundle, zzrVar11);
                parcel2.writeNoException();
                return true;
            case 20:
                zzr zzrVar12 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                E1(zzrVar12);
                parcel2.writeNoException();
                return true;
            case 21:
                zzr zzrVar13 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                zzap B12 = B1(zzrVar13);
                parcel2.writeNoException();
                if (B12 == null) {
                    parcel2.writeInt(0);
                } else {
                    parcel2.writeInt(1);
                    B12.writeToParcel(parcel2, 1);
                }
                return true;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                zzr zzrVar14 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                Bundle bundle2 = (Bundle) com.google.android.gms.internal.measurement.Q.a(parcel, Bundle.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                List r02 = r0(zzrVar14, bundle2);
                parcel2.writeNoException();
                parcel2.writeTypedList(r02);
                return true;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                zzr zzrVar15 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                a1(zzrVar15);
                parcel2.writeNoException();
                return true;
            case 26:
                zzr zzrVar16 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                e0(zzrVar16);
                parcel2.writeNoException();
                return true;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                zzr zzrVar17 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                p1(zzrVar17);
                parcel2.writeNoException();
                return true;
            case 29:
                zzr zzrVar18 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                zzpc zzpcVar = (zzpc) com.google.android.gms.internal.measurement.Q.a(parcel, zzpc.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    interfaceC2337l = queryLocalInterface instanceof InterfaceC2337l ? (InterfaceC2337l) queryLocalInterface : new C2335j(readStrongBinder);
                }
                com.google.android.gms.internal.measurement.Q.c(parcel);
                N(zzrVar18, zzpcVar, interfaceC2337l);
                parcel2.writeNoException();
                return true;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                zzr zzrVar19 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                zzag zzagVar = (zzag) com.google.android.gms.internal.measurement.Q.a(parcel, zzag.CREATOR);
                com.google.android.gms.internal.measurement.Q.c(parcel);
                s1(zzrVar19, zzagVar);
                parcel2.writeNoException();
                return true;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                zzr zzrVar20 = (zzr) com.google.android.gms.internal.measurement.Q.a(parcel, zzr.CREATOR);
                Bundle bundle3 = (Bundle) com.google.android.gms.internal.measurement.Q.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    interfaceC2334i = queryLocalInterface2 instanceof InterfaceC2334i ? (InterfaceC2334i) queryLocalInterface2 : new C2332g(readStrongBinder2);
                }
                com.google.android.gms.internal.measurement.Q.c(parcel);
                g0(zzrVar20, bundle3, interfaceC2334i);
                parcel2.writeNoException();
                return true;
        }
    }
}
