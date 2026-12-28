package j3;

import com.FF.voiceengine.FFVoiceConst;
import j3.C1616a;

/* renamed from: j3.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1620e {

    /* renamed from: a, reason: collision with root package name */
    static final AbstractC1620e f19463a = a().f(10485760).d(200).b(FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER).c(604800000).e(81920).a();

    /* renamed from: j3.e$a */
    static abstract class a {
        a() {
        }

        abstract AbstractC1620e a();

        abstract a b(int i5);

        abstract a c(long j5);

        abstract a d(int i5);

        abstract a e(int i5);

        abstract a f(long j5);
    }

    AbstractC1620e() {
    }

    static a a() {
        return new C1616a.b();
    }

    abstract int b();

    abstract long c();

    abstract int d();

    abstract int e();

    abstract long f();
}
