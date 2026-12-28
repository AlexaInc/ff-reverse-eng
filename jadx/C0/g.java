package C0;

import C0.r;
import G0.h;
import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f210a;

    /* renamed from: b, reason: collision with root package name */
    public final String f211b;

    /* renamed from: c, reason: collision with root package name */
    public final h.c f212c;

    /* renamed from: d, reason: collision with root package name */
    public final r.e f213d;

    /* renamed from: e, reason: collision with root package name */
    public final List f214e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f215f;

    /* renamed from: g, reason: collision with root package name */
    public final r.d f216g;

    /* renamed from: h, reason: collision with root package name */
    public final Executor f217h;

    /* renamed from: i, reason: collision with root package name */
    public final Executor f218i;

    /* renamed from: j, reason: collision with root package name */
    public final Intent f219j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f220k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f221l;

    /* renamed from: m, reason: collision with root package name */
    private final Set f222m;

    /* renamed from: n, reason: collision with root package name */
    public final String f223n;

    /* renamed from: o, reason: collision with root package name */
    public final File f224o;

    /* renamed from: p, reason: collision with root package name */
    public final Callable f225p;

    /* renamed from: q, reason: collision with root package name */
    public final List f226q;

    /* renamed from: r, reason: collision with root package name */
    public final List f227r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f228s;

    public g(Context context, String str, h.c cVar, r.e eVar, List list, boolean z5, r.d dVar, Executor executor, Executor executor2, Intent intent, boolean z6, boolean z7, Set set, String str2, File file, Callable callable, r.f fVar, List list2, List list3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "sqliteOpenHelperFactory");
        Intrinsics.checkNotNullParameter(eVar, "migrationContainer");
        Intrinsics.checkNotNullParameter(dVar, "journalMode");
        Intrinsics.checkNotNullParameter(executor, "queryExecutor");
        Intrinsics.checkNotNullParameter(executor2, "transactionExecutor");
        Intrinsics.checkNotNullParameter(list2, "typeConverters");
        Intrinsics.checkNotNullParameter(list3, "autoMigrationSpecs");
        this.f210a = context;
        this.f211b = str;
        this.f212c = cVar;
        this.f213d = eVar;
        this.f214e = list;
        this.f215f = z5;
        this.f216g = dVar;
        this.f217h = executor;
        this.f218i = executor2;
        this.f219j = intent;
        this.f220k = z6;
        this.f221l = z7;
        this.f222m = set;
        this.f223n = str2;
        this.f224o = file;
        this.f225p = callable;
        this.f226q = list2;
        this.f227r = list3;
        this.f228s = intent != null;
    }

    public boolean a(int i5, int i6) {
        Set set;
        return (i5 <= i6 || !this.f221l) && this.f220k && ((set = this.f222m) == null || !set.contains(Integer.valueOf(i5)));
    }
}
