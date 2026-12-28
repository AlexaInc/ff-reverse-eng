package N2;

import Z7.B;
import Z7.C;
import Z7.D;
import Z7.x;
import com.garena.android.vodka.model.ErrorCode;
import com.garena.android.vodka.model.LoginResponseData;
import com.garena.android.vodka.model.LoginResponseResult;
import com.garena.android.vodka.model.VodkaConfig;
import com.garena.android.vodka.model.VodkaLogLevel;
import com.garena.android.vodka.model.VodkaNetConfigs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import protocommon.Common;
import protohttp.Http;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final VodkaConfig f1619a;

    /* renamed from: b, reason: collision with root package name */
    private final String f1620b;

    /* renamed from: c, reason: collision with root package name */
    private final VodkaNetConfigs f1621c = new VodkaNetConfigs();

    public c(VodkaConfig vodkaConfig, String str) {
        this.f1619a = vodkaConfig;
        this.f1620b = str;
    }

    private B a(byte[] bArr) {
        return new B.a().l(this.f1619a.getServerUrl()).e("X-GA", "v1 1").e("VodkaSDKVersion", this.f1620b).h(C.f(bArr, x.g("application/octet-stream"))).b();
    }

    private Common.SDK.ParamFilterValue b(Common.SDK.EParamFilterType eParamFilterType, String str) {
        return Common.SDK.ParamFilterValue.newBuilder().setParamFilterType(eParamFilterType).setValue(str).build();
    }

    private List c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(b(Common.SDK.EParamFilterType.EParamFilterType_REGION, this.f1619a.getRegion()));
        arrayList.add(b(Common.SDK.EParamFilterType.EParamFilterType_SYSTEM_VERSION, P2.l.a()));
        arrayList.add(b(Common.SDK.EParamFilterType.EParamFilterType_CPU_ARC, P2.l.b()));
        arrayList.add(b(Common.SDK.EParamFilterType.EParamFilterType_CPU_CHIP, P2.l.c()));
        arrayList.add(b(Common.SDK.EParamFilterType.EParamFilterType_PHONE_COMPANY, P2.l.f()));
        arrayList.add(b(Common.SDK.EParamFilterType.EParamFilterType_PHONE_MODEL, P2.l.g()));
        arrayList.add(b(Common.SDK.EParamFilterType.EParamFilterType_DEVICE_ID, P2.l.d().replace(' ', '_')));
        arrayList.add(b(Common.SDK.EParamFilterType.EParamFilterType_SDK_VERSION, this.f1620b));
        arrayList.add(b(Common.SDK.EParamFilterType.EParamFilterType_SDK_PLATFORM, P2.l.h()));
        arrayList.add(b(Common.SDK.EParamFilterType.EParamFilterType_GRAPHIC_QUALITY, String.valueOf(this.f1619a.getGraphicQuality())));
        arrayList.add(b(Common.SDK.EParamFilterType.EParamFilterType_CPU_COUNT, String.valueOf(P2.l.e())));
        arrayList.add(b(Common.SDK.EParamFilterType.EParamFilterType_MEMORY_CAPACITY, String.valueOf(P2.l.i())));
        return arrayList;
    }

    private String d(List list, Common.SDK.EParamFilterType eParamFilterType) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Common.SDK.ParamFilterValue paramFilterValue = (Common.SDK.ParamFilterValue) it.next();
            if (paramFilterValue.getParamFilterType() == eParamFilterType) {
                return paramFilterValue.getValue();
            }
        }
        return "";
    }

    private boolean e() {
        VodkaConfig vodkaConfig = this.f1619a;
        return vodkaConfig != null && VodkaLogLevel.Companion.normalize(vodkaConfig.getLogLevel()) <= VodkaLogLevel.Debug.getValue();
    }

    private boolean f() {
        return this.f1621c.getLogLevel() <= VodkaLogLevel.Debug.getValue();
    }

    private static String h(Exception exc) {
        String localizedMessage = exc.getLocalizedMessage();
        if (localizedMessage == null) {
            return exc.getClass().getSimpleName();
        }
        return exc.getClass().getSimpleName() + ": " + P2.f.q(localizedMessage);
    }

    public LoginResponseResult g(String str) {
        char c5;
        char c6;
        LoginResponseResult loginResponseResult;
        LoginResponseResult loginResponseResult2;
        String region = this.f1619a.getRegion();
        try {
            Http.CSMajorLoginReq.Builder newBuilder = Http.CSMajorLoginReq.newBuilder();
            newBuilder.setAppKey(this.f1619a.getAppKey());
            newBuilder.setAppSecret(this.f1619a.getAppSecret());
            newBuilder.setServerId(this.f1619a.getServerId());
            newBuilder.setAccountId(str);
            newBuilder.setRegion(region);
            List c7 = c();
            newBuilder.addAllFilterValues(c7);
            Http.CSMajorLoginReq build = newBuilder.build();
            if (e()) {
                c6 = 3;
                c5 = 0;
                try {
                    O8.a.a("MajorLogin Request: appKey=%s, appSecret=%s, accountId=%s, region=%s, serverId=%d, filterValueCount=%d, graphicQuality=%s, cpuCount=%s, memoryCapacityGb=%s", new Object[]{build.getAppKey(), P2.f.n(build.getAppSecret()), build.getAccountId(), build.getRegion(), Integer.valueOf(build.getServerId()), Integer.valueOf(build.getFilterValuesCount()), d(c7, Common.SDK.EParamFilterType.EParamFilterType_GRAPHIC_QUALITY), d(c7, Common.SDK.EParamFilterType.EParamFilterType_CPU_COUNT), d(c7, Common.SDK.EParamFilterType.EParamFilterType_MEMORY_CAPACITY)});
                } catch (Exception e5) {
                    e = e5;
                    Object[] objArr = new Object[1];
                    objArr[c5] = h(e);
                    O8.a.b("MajorLogin request failed: %s", objArr);
                    return new LoginResponseResult(ErrorCode.MAJOR_LOGIN_FAILED, e.getLocalizedMessage());
                }
            } else {
                c6 = 3;
                c5 = 0;
            }
            B a5 = a(P2.c.b(build.toByteArray()));
            long currentTimeMillis = System.currentTimeMillis();
            D c8 = e.c(a5);
            try {
                if (e()) {
                    Object[] objArr2 = new Object[1];
                    objArr2[c5] = P2.f.q(c8.toString());
                    O8.a.a("MajorLogin Response: %s", objArr2);
                }
                if (c8.m()) {
                    if (c8.a() == null) {
                        loginResponseResult2 = new LoginResponseResult(ErrorCode.MAJOR_LOGIN_FAILED, "Response body is null", null, c8.e(), System.currentTimeMillis() - currentTimeMillis);
                    } else {
                        Http.CSMajorLoginResp parseFrom = Http.CSMajorLoginResp.parseFrom(P2.c.a(c8.a().b()));
                        if (e()) {
                            String n5 = P2.f.n(parseFrom.getToken());
                            String q5 = P2.f.q(parseFrom.getVoiceServiceAddress());
                            Integer valueOf = Integer.valueOf(parseFrom.getServerTimestamp());
                            Integer valueOf2 = Integer.valueOf(parseFrom.getValuesCount());
                            Object[] objArr3 = new Object[4];
                            objArr3[c5] = n5;
                            objArr3[1] = q5;
                            objArr3[2] = valueOf;
                            objArr3[c6] = valueOf2;
                            O8.a.a("MajorLogin Success: token=%s, voiceServiceAddress=%s, serverTimestamp=%d, valueCount=%d", objArr3);
                        }
                        this.f1621c.updateData(parseFrom);
                        String[] split = parseFrom.getVoiceServiceAddress().split(":");
                        if (split.length != 2) {
                            loginResponseResult2 = new LoginResponseResult(ErrorCode.INVALID_PARAMETER, "Invalid server address format. Expected format: <IP>:<Port>", null, c8.e(), System.currentTimeMillis() - currentTimeMillis);
                        } else {
                            String token = parseFrom.getToken();
                            String str2 = split[c5];
                            int parseInt = Integer.parseInt(split[1]);
                            String q6 = P2.f.q(str2);
                            Integer valueOf3 = Integer.valueOf(parseInt);
                            Object[] objArr4 = new Object[2];
                            objArr4[c5] = q6;
                            objArr4[1] = valueOf3;
                            O8.a.d("Vodka init successful, signaling service address: %s, port: %d", objArr4);
                            if (f()) {
                                Object[] objArr5 = new Object[1];
                                objArr5[c5] = P2.f.q(this.f1621c.toString());
                                O8.a.a("Vodka init net configs: %s", objArr5);
                            }
                            loginResponseResult = new LoginResponseResult(ErrorCode.SUCCESS, "suc", new LoginResponseData(str2, parseInt, token, this.f1621c), c8.e(), System.currentTimeMillis() - currentTimeMillis);
                        }
                    }
                    c8.close();
                    return loginResponseResult2;
                }
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                loginResponseResult = new LoginResponseResult(ErrorCode.INVALID_PARAMETER, "Request failed: " + c8.e() + " - " + c8.n(), null, c8.e(), currentTimeMillis2);
                c8.close();
                return loginResponseResult;
            } finally {
            }
        } catch (Exception e6) {
            e = e6;
            c5 = 0;
        }
    }
}
