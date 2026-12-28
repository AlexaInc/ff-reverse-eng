package com.beetalk.sdk.deviceId;

import G7.G;
import G7.n;
import android.media.MediaDrm;
import android.os.Build;
import com.beetalk.sdk.helper.A;
import java.util.Arrays;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h implements AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final UUID f10220a;

    /* renamed from: b, reason: collision with root package name */
    private final MediaDrm f10221b;

    @Metadata
    static final class a extends n implements Function1<Byte, CharSequence> {

        /* renamed from: b, reason: collision with root package name */
        public static final a f10222b = new a();

        a() {
            super(1);
        }

        public final CharSequence a(byte b5) {
            G g5 = G.a;
            String format = String.format(A.d(), "%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b5 & 255)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).byteValue());
        }
    }

    public h() {
        MediaDrm mediaDrm;
        UUID fromString = UUID.fromString("edef8ba9-79d6-4ace-a3c8-27dcd51d21ed");
        this.f10220a = fromString;
        try {
            mediaDrm = new MediaDrm(fromString);
        } catch (Exception unused) {
            mediaDrm = null;
        }
        this.f10221b = mediaDrm;
    }

    private final String a(byte[] bArr) {
        return j.K(bArr, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, a.f10222b, 30, (Object) null);
    }

    private final MediaDrm b() {
        return this.f10221b;
    }

    public final String c() {
        byte[] bArr;
        try {
            MediaDrm b5 = b();
            if (b5 == null || (bArr = b5.getPropertyByteArray("deviceUniqueId")) == null) {
                bArr = new byte[0];
            }
            return bArr.length == 0 ? "" : a(bArr);
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (Build.VERSION.SDK_INT >= 28) {
            MediaDrm b5 = b();
            if (b5 != null) {
                b5.release();
                return;
            }
            return;
        }
        MediaDrm b6 = b();
        if (b6 != null) {
            b6.release();
        }
    }

    public final String d() {
        try {
            MediaDrm b5 = b();
            String propertyString = b5 != null ? b5.getPropertyString("vendor") : null;
            return propertyString == null ? "" : propertyString;
        } catch (Exception unused) {
            return "";
        }
    }
}
