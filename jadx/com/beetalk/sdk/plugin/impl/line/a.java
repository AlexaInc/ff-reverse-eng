package com.beetalk.sdk.plugin.impl.line;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.s;
import com.beetalk.sdk.plugin.f;
import com.garena.pay.android.l;
import java.io.File;
import o1.C2254a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends com.beetalk.sdk.plugin.a<C2254a, f> {

    /* renamed from: com.beetalk.sdk.plugin.impl.line.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0159a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10540a;

        static {
            int[] iArr = new int[C2254a.b.values().length];
            f10540a = iArr;
            try {
                iArr[C2254a.b.TEXT_LINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10540a[C2254a.b.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10540a[C2254a.b.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean a() {
        return false;
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "line.share";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return null;
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean f(Activity activity, int i5, Intent intent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void b(Activity activity, C2254a c2254a) {
        if (c2254a == null) {
            g(activity, l.ERROR_IN_PARAMS.b().intValue());
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setPackage("jp.naver.line.android");
        int i5 = C0159a.f10540a[c2254a.f22687a.ordinal()];
        if (i5 == 1) {
            intent.setType("text/plain");
            String str = "";
            if (!TextUtils.isEmpty(c2254a.f22688b)) {
                str = "" + c2254a.f22688b;
            }
            if (!TextUtils.isEmpty(c2254a.f22689c)) {
                str = str + "\n" + c2254a.f22689c;
            }
            intent.putExtra("android.intent.extra.TEXT", str);
        } else if (i5 == 2) {
            intent.setType("image/*");
            Uri b5 = s.b(activity, new File(c2254a.f22690d));
            if (b5 == null) {
                g(activity, l.ERROR_IN_PARAMS.b().intValue());
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", b5);
        } else if (i5 == 3) {
            intent.setType("video/*");
            Uri b6 = s.b(activity, new File(c2254a.f22691e));
            if (b6 == null) {
                g(activity, l.ERROR_IN_PARAMS.b().intValue());
                return;
            }
            intent.putExtra("android.intent.extra.STREAM", b6);
        }
        try {
            activity.startActivity(intent);
            g(activity, l.SUCCESS.b().intValue());
        } catch (ActivityNotFoundException e5) {
            C0713k.b(e5);
            C0713k.a("line not installed", new Object[0]);
            g(activity, l.APP_NOT_INSTALLED.b().intValue());
        }
    }
}
