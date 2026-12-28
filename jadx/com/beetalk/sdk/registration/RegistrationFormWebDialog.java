package com.beetalk.sdk.registration;

import Z7.v;
import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.widget.a;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import y1.C2509b;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RegistrationFormWebDialog extends DialogFragment {

    /* renamed from: e, reason: collision with root package name */
    public static final a f10657e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private b f10658a;

    /* renamed from: c, reason: collision with root package name */
    private Params f10660c;

    /* renamed from: b, reason: collision with root package name */
    private final com.beetalk.sdk.helper.z f10659b = new com.beetalk.sdk.helper.z();

    /* renamed from: d, reason: collision with root package name */
    private int f10661d = -1;

    @Metadata
    private static final class Params implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Params> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        private final String f10662a;

        /* renamed from: b, reason: collision with root package name */
        private final String f10663b;

        /* renamed from: c, reason: collision with root package name */
        private final String f10664c;

        /* renamed from: d, reason: collision with root package name */
        private final String f10665d;

        @Metadata
        public static final class a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Params createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Params(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Params[] newArray(int i5) {
                return new Params[i5];
            }
        }

        public Params(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "url");
            Intrinsics.checkNotNullParameter(str2, "gameRequirementJson");
            Intrinsics.checkNotNullParameter(str3, "accessToken");
            Intrinsics.checkNotNullParameter(str4, "policyRegion");
            this.f10662a = str;
            this.f10663b = str2;
            this.f10664c = str3;
            this.f10665d = str4;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final String i() {
            return this.f10664c;
        }

        public final String l() {
            return this.f10663b;
        }

        public final String m() {
            return this.f10665d;
        }

        public final String n() {
            return this.f10662a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.f10662a);
            parcel.writeString(this.f10663b);
            parcel.writeString(this.f10664c);
            parcel.writeString(this.f10665d);
        }
    }

    @Metadata
    public static final class UserInteractionResult implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<UserInteractionResult> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        private final boolean f10666a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f10667b;

        /* renamed from: c, reason: collision with root package name */
        private final String f10668c;

        @Metadata
        public static final class a implements Parcelable.Creator<UserInteractionResult> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UserInteractionResult createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new UserInteractionResult(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final UserInteractionResult[] newArray(int i5) {
                return new UserInteractionResult[i5];
            }
        }

        public UserInteractionResult() {
            this(false, false, null, 7, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final String i() {
            return this.f10668c;
        }

        public final boolean l() {
            return this.f10667b;
        }

        public final boolean m() {
            return this.f10666a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeInt(this.f10666a ? 1 : 0);
            parcel.writeInt(this.f10667b ? 1 : 0);
            parcel.writeString(this.f10668c);
        }

        public UserInteractionResult(boolean z5, boolean z6, @NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "errMsg");
            this.f10666a = z5;
            this.f10667b = z6;
            this.f10668c = str;
        }

        public /* synthetic */ UserInteractionResult(boolean z5, boolean z6, String str, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? false : z5, (i5 & 2) != 0 ? false : z6, (i5 & 4) != 0 ? "" : str);
        }
    }

    @Metadata
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ RegistrationFormWebDialog b(a aVar, Activity activity, String str, com.beetalk.sdk.networking.p pVar, Map map, int i5, Object obj) {
            if ((i5 & 8) != 0) {
                map = null;
            }
            return aVar.a(activity, str, pVar, map);
        }

        public final RegistrationFormWebDialog a(Activity activity, String str, com.beetalk.sdk.networking.p pVar, Map map) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(str, "accessToken");
            Intrinsics.checkNotNullParameter(pVar, "gameRequirementWithRawJson");
            if (activity.isFinishing() || activity.isDestroyed()) {
                return null;
            }
            C2509b c2509b = (C2509b) pVar.b();
            String a5 = pVar.a();
            String j5 = c2509b.j();
            String upperCase = StringsKt.M0(c2509b.d()).toString().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            String locale = com.beetalk.sdk.helper.A.d().toString();
            Intrinsics.checkNotNullExpressionValue(locale, "toString(...)");
            if (com.beetalk.sdk.exts.m.a(j5, str, upperCase, locale)) {
                C0713k.c("Contains invalid param, url: '" + j5 + "', accessToken: '" + str + "', region: '" + upperCase + "', locale: '" + locale + "' policyRegion: '" + upperCase + "'", new Object[0]);
                return null;
            }
            Z7.v f5 = Z7.v.k.f(StringsKt.O0(j5, new char[]{'/'}));
            v.a k5 = f5 != null ? f5.k() : null;
            if (k5 == null) {
                C0713k.c("Invalid url, parse failed: " + j5, new Object[0]);
                return null;
            }
            Pair[] pairArr = {s7.u.a("access_token", str), s7.u.a("region", upperCase), s7.u.a("app_id", String.valueOf(com.beetalk.sdk.helper.t.f(X.M()))), s7.u.a("locale", locale)};
            for (int i5 = 0; i5 < 4; i5++) {
                Pair pair = pairArr[i5];
                k5.b((String) pair.c(), (String) pair.d());
            }
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    k5.b((String) entry.getKey(), (String) entry.getValue());
                }
            }
            RegistrationFormWebDialog registrationFormWebDialog = new RegistrationFormWebDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("extra_url", new Params(k5.c().toString(), a5, str, upperCase));
            registrationFormWebDialog.setArguments(bundle);
            registrationFormWebDialog.show(activity.getFragmentManager(), "UserRegistrationDialog");
            return registrationFormWebDialog;
        }

        private a() {
        }
    }

    @Metadata
    public interface b {
        void a();

        void b(UserInteractionResult userInteractionResult);

        void c(int i5);
    }

    @Metadata
    static final class c extends G7.n implements Function1<UserInteractionResult, Unit> {
        c() {
            super(1);
        }

        public final void a(UserInteractionResult userInteractionResult) {
            Intrinsics.checkNotNullParameter(userInteractionResult, "it");
            b bVar = RegistrationFormWebDialog.this.f10658a;
            if (bVar != null) {
                bVar.b(userInteractionResult);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((UserInteractionResult) obj);
            return Unit.a;
        }
    }

    private final void d(Window window) {
        WindowInsetsController windowInsetsController;
        WindowInsetsController windowInsetsController2;
        int systemBars;
        window.addFlags(16777216);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = i5 >= 30 ? 3 : 1;
            window.setAttributes(attributes);
        }
        View peekDecorView = window.peekDecorView();
        if (peekDecorView == null) {
            return;
        }
        if (i5 < 30) {
            peekDecorView.setSystemUiVisibility(5894);
            return;
        }
        window.setDecorFitsSystemWindows(false);
        windowInsetsController = peekDecorView.getWindowInsetsController();
        if (windowInsetsController != null) {
            systemBars = WindowInsets.Type.systemBars();
            windowInsetsController.hide(systemBars);
        }
        windowInsetsController2 = peekDecorView.getWindowInsetsController();
        if (windowInsetsController2 == null) {
            return;
        }
        windowInsetsController2.setSystemBarsBehavior(2);
    }

    private final com.beetalk.sdk.widget.a e() {
        Window window;
        Activity activity = getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        com.beetalk.sdk.widget.a aVar = new com.beetalk.sdk.widget.a(activity);
        aVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        aVar.setBackgroundColor(0);
        aVar.getSettings().setUserAgentString(aVar.getSettings().getUserAgentString() + "; " + com.beetalk.sdk.networking.t.f10446a.a().c());
        com.beetalk.sdk.exts.o.a(aVar, new E1.a(aVar));
        Params params = this.f10660c;
        Params params2 = null;
        if (params == null) {
            Intrinsics.q("params");
            params = null;
        }
        String l5 = params.l();
        Params params3 = this.f10660c;
        if (params3 == null) {
            Intrinsics.q("params");
            params3 = null;
        }
        String i5 = params3.i();
        Params params4 = this.f10660c;
        if (params4 == null) {
            Intrinsics.q("params");
            params4 = null;
        }
        C0751p c0751p = new C0751p(aVar, l5, i5, params4.m(), new c());
        this.f10659b.b(c0751p);
        com.beetalk.sdk.exts.o.a(aVar, c0751p);
        aVar.b(new a.c() { // from class: com.beetalk.sdk.registration.v
            @Override // com.beetalk.sdk.widget.a.c
            public final void a() {
                RegistrationFormWebDialog.f(RegistrationFormWebDialog.this);
            }
        });
        Params params5 = this.f10660c;
        if (params5 == null) {
            Intrinsics.q("params");
        } else {
            params2 = params5;
        }
        aVar.loadUrl(params2.n());
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            com.beetalk.sdk.helper.t.a(window, aVar);
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(RegistrationFormWebDialog registrationFormWebDialog) {
        Intrinsics.checkNotNullParameter(registrationFormWebDialog, "this$0");
        registrationFormWebDialog.f10661d = 0;
        registrationFormWebDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(RegistrationFormWebDialog registrationFormWebDialog, Window window, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(registrationFormWebDialog, "this$0");
        Intrinsics.checkNotNullParameter(window, "$window");
        registrationFormWebDialog.d(window);
        b bVar = registrationFormWebDialog.f10658a;
        if (bVar != null) {
            bVar.a();
        }
        C0713k.i("RegistrationFormDialog show", new Object[0]);
    }

    @Override // android.app.DialogFragment
    public void dismissAllowingStateLoss() {
        b bVar = this.f10658a;
        if (bVar != null) {
            bVar.b(new UserInteractionResult(false, false, null, 6, null));
        }
        super.dismissAllowingStateLoss();
    }

    public final RegistrationFormWebDialog h(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        this.f10658a = bVar;
        return this;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f10661d = 1;
        b bVar = this.f10658a;
        if (bVar != null) {
            bVar.b(new UserInteractionResult(false, false, null, 6, null));
        }
        super.onCancel(dialogInterface);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        Object obj;
        Object parcelable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Intrinsics.checkNotNullExpressionValue(arguments, "getArguments(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = arguments.getParcelable("extra_url", Params.class);
            obj = (Parcelable) parcelable;
        } else {
            Parcelable parcelable2 = arguments.getParcelable("extra_url");
            if (!(parcelable2 instanceof Params)) {
                parcelable2 = null;
            }
            obj = (Params) parcelable2;
        }
        Intrinsics.c(obj);
        this.f10660c = (Params) obj;
        setCancelable(false);
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        final Window window = onCreateDialog.getWindow();
        Intrinsics.c(window);
        onCreateDialog.setCanceledOnTouchOutside(false);
        onCreateDialog.requestWindowFeature(1);
        window.setGravity(17);
        d(window);
        window.setDimAmount(0.6f);
        window.setWindowAnimations(0);
        window.setBackgroundDrawable(new ColorDrawable(0));
        onCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.beetalk.sdk.registration.u
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                RegistrationFormWebDialog.g(RegistrationFormWebDialog.this, window, dialogInterface);
            }
        });
        Intrinsics.checkNotNullExpressionValue(onCreateDialog, "apply(...)");
        return onCreateDialog;
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getActivity());
        frameLayout.addView(e());
        return frameLayout;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        this.f10659b.a();
        super.onDestroy();
        this.f10658a = null;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (this.f10661d == -1) {
            this.f10661d = 0;
        }
        b bVar = this.f10658a;
        if (bVar != null) {
            bVar.c(this.f10661d);
        }
        this.f10658a = null;
        C0713k.i("RegistrationFormDialog dismiss, closeType: " + this.f10661d, new Object[0]);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -1);
        d(window);
    }
}
