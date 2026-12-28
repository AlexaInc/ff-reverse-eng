package b1;

import P0.AbstractC0299u;
import Y0.C;
import Y0.i;
import Y0.k;
import Y0.p;
import Y0.w;
import Y0.z;
import android.os.Build;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: b1.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0552b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f8925a;

    static {
        String i5 = AbstractC0299u.i("DiagnosticsWrkr");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f8925a = i5;
    }

    private static final String c(w wVar, String str, Integer num, String str2) {
        return '\n' + wVar.f3458a + "\t " + wVar.f3460c + "\t " + num + "\t " + wVar.f3459b.name() + "\t " + str + "\t " + str2 + '\t';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(p pVar, C c5, k kVar, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n Id \t Class Name\t " + (Build.VERSION.SDK_INT >= 23 ? "Job Id" : "Alarm Id") + "\t State\t Unique Name\t Tags\t");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            i d5 = kVar.d(z.a(wVar));
            sb.append(c(wVar, CollectionsKt.V(pVar.b(wVar.f3458a), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), d5 != null ? Integer.valueOf(d5.f3433c) : null, CollectionsKt.V(c5.a(wVar.f3458a), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
