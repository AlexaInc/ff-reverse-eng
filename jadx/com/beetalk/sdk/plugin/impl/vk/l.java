package com.beetalk.sdk.plugin.impl.vk;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.webkit.URLUtil;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.vk.id.vksdksupport.WithVKIDTokenKt;
import g2.o;
import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import s7.p;
import s7.q;
import w1.C2434a;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l {
    public static final int c() {
        return Color.parseColor("#0077FF");
    }

    public static final SpannableString d(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0077FF")), 0, str.length(), 17);
        return spannableString;
    }

    public static final Bitmap e(Uri uri) {
        Object b5;
        Bitmap bitmap;
        ImageDecoder.Source createSource;
        Intrinsics.checkNotNullParameter(uri, "uri");
        ContentResolver contentResolver = X.M().getContentResolver();
        try {
            p.a aVar = p.b;
            if (Build.VERSION.SDK_INT >= 28) {
                createSource = ImageDecoder.createSource(contentResolver, uri);
                bitmap = ImageDecoder.decodeBitmap(createSource);
            } else {
                bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri);
            }
            b5 = p.b(bitmap);
        } catch (Throwable th) {
            p.a aVar2 = p.b;
            b5 = p.b(q.a(th));
        }
        if (p.d(b5) != null) {
            C0713k.i("decode uri to bitmap failed, " + uri, new Object[0]);
        }
        if (p.f(b5)) {
            b5 = null;
        }
        return (Bitmap) b5;
    }

    public static final Bitmap f(Uri uri) {
        Object b5;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String uri2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
        if (!URLUtil.isNetworkUrl(uri2)) {
            return e(uri);
        }
        try {
            p.a aVar = p.b;
            InputStream openStream = new URL(uri2).openStream();
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(openStream);
                C7.b.a(openStream, (Throwable) null);
                b5 = p.b(decodeStream);
            } finally {
            }
        } catch (Throwable th) {
            p.a aVar2 = p.b;
            b5 = p.b(q.a(th));
        }
        if (p.d(b5) != null) {
            C0713k.i("failed to load " + uri, new Object[0]);
        }
        return (Bitmap) (p.f(b5) ? null : b5);
    }

    public static final void g(final com.beetalk.sdk.plugin.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "onSuccess");
        o.f18891j.j(new Callable() { // from class: com.beetalk.sdk.plugin.impl.vk.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C2434a h5;
                h5 = l.h();
                return h5;
            }
        }).k(new g2.f() { // from class: com.beetalk.sdk.plugin.impl.vk.k
            @Override // g2.f
            public final Object a(o oVar) {
                Unit i5;
                i5 = l.i(com.beetalk.sdk.plugin.b.this, oVar);
                return i5;
            }
        }, o.f18894m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2434a h() {
        return (C2434a) H6.i.j(WithVKIDTokenKt.withVKIDToken$default(new com.beetalk.sdk.plugin.impl.vk.share.api.a(), (Function0) null, 1, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(com.beetalk.sdk.plugin.b bVar, o oVar) {
        C2434a c2434a;
        Intrinsics.checkNotNullParameter(bVar, "$onSuccess");
        Intrinsics.checkNotNullParameter(oVar, "it");
        if (!oVar.u() && (c2434a = (C2434a) oVar.r()) != null) {
            bVar.onPluginResult(c2434a);
        }
        return Unit.a;
    }
}
