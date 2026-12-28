package n2;

import android.R;
import com.FF.voiceengine.FFVoiceConst;
import com.appff.haptic.base.Utils;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.C2234v;

/* renamed from: n2.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2231s {

    /* renamed from: a, reason: collision with root package name */
    public static final C2231s f22576a = new C2231s();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f22577b = new HashMap();

    /* renamed from: n2.s$a */
    public interface a {
        void a(boolean z5);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: n2.s$b */
    public static final class b {

        /* renamed from: b, reason: collision with root package name */
        public static final a f22586b;

        /* renamed from: m1, reason: collision with root package name */
        private static final /* synthetic */ b[] f22608m1;

        /* renamed from: n1, reason: collision with root package name */
        private static final /* synthetic */ y7.a f22609n1;

        /* renamed from: a, reason: collision with root package name */
        private final int f22614a;

        /* renamed from: c, reason: collision with root package name */
        public static final b f22588c = new b("Unknown", 0, -1);

        /* renamed from: d, reason: collision with root package name */
        public static final b f22590d = new b("Core", 1, 0);

        /* renamed from: e, reason: collision with root package name */
        public static final b f22592e = new b("AppEvents", 2, 65536);

        /* renamed from: f, reason: collision with root package name */
        public static final b f22594f = new b("CodelessEvents", 3, 65792);

        /* renamed from: g, reason: collision with root package name */
        public static final b f22596g = new b("CloudBridge", 4, 67584);

        /* renamed from: h, reason: collision with root package name */
        public static final b f22598h = new b("RestrictiveDataFiltering", 5, 66048);

        /* renamed from: i, reason: collision with root package name */
        public static final b f22600i = new b("AAM", 6, 66304);

        /* renamed from: j, reason: collision with root package name */
        public static final b f22602j = new b("PrivacyProtection", 7, 66560);

        /* renamed from: k, reason: collision with root package name */
        public static final b f22604k = new b("SuggestedEvents", 8, 66561);

        /* renamed from: l, reason: collision with root package name */
        public static final b f22606l = new b("IntelligentIntegrity", 9, 66562);

        /* renamed from: v, reason: collision with root package name */
        public static final b f22610v = new b("ModelRequest", 10, 66563);

        /* renamed from: w, reason: collision with root package name */
        public static final b f22611w = new b("ProtectedMode", 11, 66564);

        /* renamed from: x, reason: collision with root package name */
        public static final b f22612x = new b("MACARuleMatching", 12, 66565);

        /* renamed from: y, reason: collision with root package name */
        public static final b f22613y = new b("EventDeactivation", 13, 66816);

        /* renamed from: X, reason: collision with root package name */
        public static final b f22579X = new b("OnDeviceEventProcessing", 14, 67072);

        /* renamed from: Y, reason: collision with root package name */
        public static final b f22581Y = new b("OnDevicePostInstallEventProcessing", 15, 67073);

        /* renamed from: Z, reason: collision with root package name */
        public static final b f22583Z = new b("IapLogging", 16, 67328);

        /* renamed from: W0, reason: collision with root package name */
        public static final b f22578W0 = new b("IapLoggingLib2", 17, 67329);

        /* renamed from: X0, reason: collision with root package name */
        public static final b f22580X0 = new b("Instrument", 18, 131072);

        /* renamed from: Y0, reason: collision with root package name */
        public static final b f22582Y0 = new b("CrashReport", 19, 131328);

        /* renamed from: Z0, reason: collision with root package name */
        public static final b f22584Z0 = new b("CrashShield", 20, 131329);

        /* renamed from: a1, reason: collision with root package name */
        public static final b f22585a1 = new b("ThreadCheck", 21, 131330);

        /* renamed from: b1, reason: collision with root package name */
        public static final b f22587b1 = new b("ErrorReport", 22, 131584);

        /* renamed from: c1, reason: collision with root package name */
        public static final b f22589c1 = new b("AnrReport", 23, 131840);

        /* renamed from: d1, reason: collision with root package name */
        public static final b f22591d1 = new b("Monitoring", 24, 196608);

        /* renamed from: e1, reason: collision with root package name */
        public static final b f22593e1 = new b("ServiceUpdateCompliance", 25, 196864);

        /* renamed from: f1, reason: collision with root package name */
        public static final b f22595f1 = new b("Megatron", 26, 262144);

        /* renamed from: g1, reason: collision with root package name */
        public static final b f22597g1 = new b("Elora", 27, 327680);

        /* renamed from: h1, reason: collision with root package name */
        public static final b f22599h1 = new b("Login", 28, 16777216);

        /* renamed from: i1, reason: collision with root package name */
        public static final b f22601i1 = new b("ChromeCustomTabsPrefetching", 29, R.attr.theme);

        /* renamed from: j1, reason: collision with root package name */
        public static final b f22603j1 = new b("IgnoreAppSwitchToLoggedOut", 30, R.id.background);

        /* renamed from: k1, reason: collision with root package name */
        public static final b f22605k1 = new b("BypassAppSwitch", 31, R.style.Animation);

        /* renamed from: l1, reason: collision with root package name */
        public static final b f22607l1 = new b("Share", 32, 33554432);

        /* renamed from: n2.s$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b a(int i5) {
                for (b bVar : b.values()) {
                    if (bVar.f22614a == i5) {
                        return bVar;
                    }
                }
                return b.f22588c;
            }

            private a() {
            }
        }

        /* renamed from: n2.s$b$b, reason: collision with other inner class name */
        public /* synthetic */ class C0238b {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f22615a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.f22590d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.f22592e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.f22594f.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.f22598h.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.f22580X0.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[b.f22582Y0.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[b.f22584Z0.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[b.f22585a1.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[b.f22587b1.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[b.f22589c1.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[b.f22600i.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[b.f22596g.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[b.f22602j.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[b.f22604k.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[b.f22606l.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[b.f22611w.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[b.f22612x.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[b.f22610v.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[b.f22613y.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[b.f22579X.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[b.f22581Y.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr[b.f22583Z.ordinal()] = 22;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr[b.f22578W0.ordinal()] = 23;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr[b.f22591d1.ordinal()] = 24;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr[b.f22595f1.ordinal()] = 25;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr[b.f22597g1.ordinal()] = 26;
                } catch (NoSuchFieldError unused26) {
                }
                try {
                    iArr[b.f22593e1.ordinal()] = 27;
                } catch (NoSuchFieldError unused27) {
                }
                try {
                    iArr[b.f22599h1.ordinal()] = 28;
                } catch (NoSuchFieldError unused28) {
                }
                try {
                    iArr[b.f22601i1.ordinal()] = 29;
                } catch (NoSuchFieldError unused29) {
                }
                try {
                    iArr[b.f22603j1.ordinal()] = 30;
                } catch (NoSuchFieldError unused30) {
                }
                try {
                    iArr[b.f22605k1.ordinal()] = 31;
                } catch (NoSuchFieldError unused31) {
                }
                try {
                    iArr[b.f22607l1.ordinal()] = 32;
                } catch (NoSuchFieldError unused32) {
                }
                f22615a = iArr;
            }
        }

        static {
            b[] a5 = a();
            f22608m1 = a5;
            f22609n1 = y7.b.a(a5);
            f22586b = new a(null);
        }

        private b(String str, int i5, int i6) {
            this.f22614a = i6;
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{f22588c, f22590d, f22592e, f22594f, f22596g, f22598h, f22600i, f22602j, f22604k, f22606l, f22610v, f22611w, f22612x, f22613y, f22579X, f22581Y, f22583Z, f22578W0, f22580X0, f22582Y0, f22584Z0, f22585a1, f22587b1, f22589c1, f22591d1, f22593e1, f22595f1, f22597g1, f22599h1, f22601i1, f22603j1, f22605k1, f22607l1};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f22608m1.clone();
        }

        public final b c() {
            int i5 = this.f22614a;
            return (i5 & Utils.MAX_STRENGTH_VALUE) > 0 ? f22586b.a(i5 & (-256)) : (65280 & i5) > 0 ? f22586b.a(i5 & (-65536)) : (16711680 & i5) > 0 ? f22586b.a(i5 & (-16777216)) : f22586b.a(0);
        }

        public final String d() {
            return "FBSDKFeature" + this;
        }

        @Override // java.lang.Enum
        public String toString() {
            switch (C0238b.f22615a[ordinal()]) {
                case 1:
                    return "CoreKit";
                case 2:
                    return "AppEvents";
                case 3:
                    return "CodelessEvents";
                case 4:
                    return "RestrictiveDataFiltering";
                case 5:
                    return "Instrument";
                case 6:
                    return "CrashReport";
                case 7:
                    return "CrashShield";
                case 8:
                    return "ThreadCheck";
                case 9:
                    return "ErrorReport";
                case 10:
                    return "AnrReport";
                case 11:
                    return "AAM";
                case 12:
                    return "AppEventsCloudbridge";
                case 13:
                    return "PrivacyProtection";
                case 14:
                    return "SuggestedEvents";
                case 15:
                    return "IntelligentIntegrity";
                case 16:
                    return "ProtectedMode";
                case 17:
                    return "MACARuleMatching";
                case 18:
                    return "ModelRequest";
                case 19:
                    return "EventDeactivation";
                case 20:
                    return "OnDeviceEventProcessing";
                case 21:
                    return "OnDevicePostInstallEventProcessing";
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                    return "IAPLogging";
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                    return "IAPLoggingLib2";
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    return "Monitoring";
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    return "Megatron";
                case 26:
                    return "Elora";
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                    return "ServiceUpdateCompliance";
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                    return "LoginKit";
                case 29:
                    return "ChromeCustomTabsPrefetching";
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                    return "IgnoreAppSwitchToLoggedOut";
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                    return "BypassAppSwitch";
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                    return "ShareKit";
                default:
                    return "unknown";
            }
        }
    }

    /* renamed from: n2.s$c */
    public /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22616a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.f22598h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.f22580X0.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.f22582Y0.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.f22584Z0.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.f22585a1.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[b.f22587b1.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[b.f22589c1.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[b.f22600i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[b.f22596g.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[b.f22602j.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[b.f22604k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[b.f22606l.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[b.f22610v.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[b.f22613y.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[b.f22579X.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[b.f22581Y.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[b.f22583Z.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[b.f22578W0.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[b.f22611w.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[b.f22612x.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[b.f22601i1.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[b.f22591d1.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[b.f22603j1.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[b.f22605k1.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            f22616a = iArr;
        }
    }

    /* renamed from: n2.s$d */
    public static final class d implements C2234v.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f22617a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f22618b;

        d(a aVar, b bVar) {
            this.f22617a = aVar;
            this.f22618b = bVar;
        }

        @Override // n2.C2234v.a
        public void a() {
            this.f22617a.a(C2231s.g(this.f22618b));
        }
    }

    private C2231s() {
    }

    public static final void a(b bVar, a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "feature");
        Intrinsics.checkNotNullParameter(aVar, "callback");
        C2234v.h(new d(aVar, bVar));
    }

    private final boolean b(b bVar) {
        switch (c.f22616a[bVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                return false;
            default:
                return true;
        }
    }

    public static final void c(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "feature");
        com.facebook.e.l().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).edit().putString(bVar.d(), com.facebook.e.B()).apply();
    }

    public static final b d(String str) {
        Intrinsics.checkNotNullParameter(str, "className");
        f22576a.f();
        for (Map.Entry entry : f22577b.entrySet()) {
            b bVar = (b) entry.getKey();
            for (String str2 : (String[]) entry.getValue()) {
                if (StringsKt.J(str, str2, false, 2, (Object) null)) {
                    return bVar;
                }
            }
        }
        return b.f22588c;
    }

    private final boolean e(b bVar) {
        return C2234v.d(bVar.d(), com.facebook.e.m(), b(bVar));
    }

    private final synchronized void f() {
        Map map = f22577b;
        if (map.isEmpty()) {
            map.put(b.f22600i, new String[]{"com.facebook.appevents.aam."});
            map.put(b.f22594f, new String[]{"com.facebook.appevents.codeless."});
            map.put(b.f22596g, new String[]{"com.facebook.appevents.cloudbridge."});
            map.put(b.f22587b1, new String[]{"com.facebook.internal.instrument.errorreport."});
            map.put(b.f22589c1, new String[]{"com.facebook.internal.instrument.anrreport."});
            map.put(b.f22602j, new String[]{"com.facebook.appevents.ml."});
            map.put(b.f22604k, new String[]{"com.facebook.appevents.suggestedevents."});
            map.put(b.f22598h, new String[]{"com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager"});
            map.put(b.f22606l, new String[]{"com.facebook.appevents.integrity.IntegrityManager"});
            map.put(b.f22611w, new String[]{"com.facebook.appevents.integrity.ProtectedModeManager"});
            map.put(b.f22612x, new String[]{"com.facebook.appevents.integrity.MACARuleMatchingManager"});
            map.put(b.f22613y, new String[]{"com.facebook.appevents.eventdeactivation."});
            map.put(b.f22579X, new String[]{"com.facebook.appevents.ondeviceprocessing."});
            map.put(b.f22583Z, new String[]{"com.facebook.appevents.iap."});
            map.put(b.f22591d1, new String[]{"com.facebook.internal.logging.monitor"});
        }
    }

    public static final boolean g(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "feature");
        if (b.f22588c == bVar) {
            return false;
        }
        if (b.f22590d == bVar) {
            return true;
        }
        String string = com.facebook.e.l().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).getString(bVar.d(), null);
        if (string != null && Intrinsics.a(string, com.facebook.e.B())) {
            return false;
        }
        b c5 = bVar.c();
        return c5 == bVar ? f22576a.e(bVar) : g(c5) && f22576a.e(bVar);
    }
}
