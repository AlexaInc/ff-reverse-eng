package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.FF.voiceengine.FFVoiceConst;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e {

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f5619d = {0, 4, 8};

    /* renamed from: e, reason: collision with root package name */
    private static SparseIntArray f5620e;

    /* renamed from: a, reason: collision with root package name */
    private HashMap f5621a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private boolean f5622b = true;

    /* renamed from: c, reason: collision with root package name */
    private HashMap f5623c = new HashMap();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        int f5624a;

        /* renamed from: b, reason: collision with root package name */
        public final d f5625b = new d();

        /* renamed from: c, reason: collision with root package name */
        public final c f5626c = new c();

        /* renamed from: d, reason: collision with root package name */
        public final b f5627d = new b();

        /* renamed from: e, reason: collision with root package name */
        public final C0091e f5628e = new C0091e();

        /* renamed from: f, reason: collision with root package name */
        public HashMap f5629f = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        public void d(int i5, ConstraintLayout.b bVar) {
            this.f5624a = i5;
            b bVar2 = this.f5627d;
            bVar2.f5671h = bVar.f5533d;
            bVar2.f5673i = bVar.f5535e;
            bVar2.f5675j = bVar.f5537f;
            bVar2.f5677k = bVar.f5539g;
            bVar2.f5678l = bVar.f5541h;
            bVar2.f5679m = bVar.f5543i;
            bVar2.f5680n = bVar.f5545j;
            bVar2.f5681o = bVar.f5547k;
            bVar2.f5682p = bVar.f5549l;
            bVar2.f5683q = bVar.f5557p;
            bVar2.f5684r = bVar.f5558q;
            bVar2.f5685s = bVar.f5559r;
            bVar2.f5686t = bVar.f5560s;
            bVar2.f5687u = bVar.f5567z;
            bVar2.f5688v = bVar.f5501A;
            bVar2.f5689w = bVar.f5502B;
            bVar2.f5690x = bVar.f5551m;
            bVar2.f5691y = bVar.f5553n;
            bVar2.f5692z = bVar.f5555o;
            bVar2.f5631A = bVar.f5517Q;
            bVar2.f5632B = bVar.f5518R;
            bVar2.f5633C = bVar.f5519S;
            bVar2.f5669g = bVar.f5531c;
            bVar2.f5665e = bVar.f5527a;
            bVar2.f5667f = bVar.f5529b;
            bVar2.f5661c = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f5663d = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.f5634D = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.f5635E = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.f5636F = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.f5637G = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.f5646P = bVar.f5506F;
            bVar2.f5647Q = bVar.f5505E;
            bVar2.f5649S = bVar.f5508H;
            bVar2.f5648R = bVar.f5507G;
            bVar2.f5672h0 = bVar.f5520T;
            bVar2.f5674i0 = bVar.f5521U;
            bVar2.f5650T = bVar.f5509I;
            bVar2.f5651U = bVar.f5510J;
            bVar2.f5652V = bVar.f5513M;
            bVar2.f5653W = bVar.f5514N;
            bVar2.f5654X = bVar.f5511K;
            bVar2.f5655Y = bVar.f5512L;
            bVar2.f5656Z = bVar.f5515O;
            bVar2.f5658a0 = bVar.f5516P;
            bVar2.f5670g0 = bVar.f5522V;
            bVar2.f5641K = bVar.f5562u;
            bVar2.f5643M = bVar.f5564w;
            bVar2.f5640J = bVar.f5561t;
            bVar2.f5642L = bVar.f5563v;
            bVar2.f5645O = bVar.f5565x;
            bVar2.f5644N = bVar.f5566y;
            bVar2.f5638H = bVar.getMarginEnd();
            this.f5627d.f5639I = bVar.getMarginStart();
        }

        public void b(ConstraintLayout.b bVar) {
            b bVar2 = this.f5627d;
            bVar.f5533d = bVar2.f5671h;
            bVar.f5535e = bVar2.f5673i;
            bVar.f5537f = bVar2.f5675j;
            bVar.f5539g = bVar2.f5677k;
            bVar.f5541h = bVar2.f5678l;
            bVar.f5543i = bVar2.f5679m;
            bVar.f5545j = bVar2.f5680n;
            bVar.f5547k = bVar2.f5681o;
            bVar.f5549l = bVar2.f5682p;
            bVar.f5557p = bVar2.f5683q;
            bVar.f5558q = bVar2.f5684r;
            bVar.f5559r = bVar2.f5685s;
            bVar.f5560s = bVar2.f5686t;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.f5634D;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.f5635E;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.f5636F;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.f5637G;
            bVar.f5565x = bVar2.f5645O;
            bVar.f5566y = bVar2.f5644N;
            bVar.f5562u = bVar2.f5641K;
            bVar.f5564w = bVar2.f5643M;
            bVar.f5567z = bVar2.f5687u;
            bVar.f5501A = bVar2.f5688v;
            bVar.f5551m = bVar2.f5690x;
            bVar.f5553n = bVar2.f5691y;
            bVar.f5555o = bVar2.f5692z;
            bVar.f5502B = bVar2.f5689w;
            bVar.f5517Q = bVar2.f5631A;
            bVar.f5518R = bVar2.f5632B;
            bVar.f5506F = bVar2.f5646P;
            bVar.f5505E = bVar2.f5647Q;
            bVar.f5508H = bVar2.f5649S;
            bVar.f5507G = bVar2.f5648R;
            bVar.f5520T = bVar2.f5672h0;
            bVar.f5521U = bVar2.f5674i0;
            bVar.f5509I = bVar2.f5650T;
            bVar.f5510J = bVar2.f5651U;
            bVar.f5513M = bVar2.f5652V;
            bVar.f5514N = bVar2.f5653W;
            bVar.f5511K = bVar2.f5654X;
            bVar.f5512L = bVar2.f5655Y;
            bVar.f5515O = bVar2.f5656Z;
            bVar.f5516P = bVar2.f5658a0;
            bVar.f5519S = bVar2.f5633C;
            bVar.f5531c = bVar2.f5669g;
            bVar.f5527a = bVar2.f5665e;
            bVar.f5529b = bVar2.f5667f;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f5661c;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f5663d;
            String str = bVar2.f5670g0;
            if (str != null) {
                bVar.f5522V = str;
            }
            bVar.setMarginStart(bVar2.f5639I);
            bVar.setMarginEnd(this.f5627d.f5638H);
            bVar.a();
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f5627d.a(this.f5627d);
            aVar.f5626c.a(this.f5626c);
            aVar.f5625b.a(this.f5625b);
            aVar.f5628e.a(this.f5628e);
            aVar.f5624a = this.f5624a;
            return aVar;
        }
    }

    public static class b {

        /* renamed from: k0, reason: collision with root package name */
        private static SparseIntArray f5630k0;

        /* renamed from: c, reason: collision with root package name */
        public int f5661c;

        /* renamed from: d, reason: collision with root package name */
        public int f5663d;

        /* renamed from: e0, reason: collision with root package name */
        public int[] f5666e0;

        /* renamed from: f0, reason: collision with root package name */
        public String f5668f0;

        /* renamed from: g0, reason: collision with root package name */
        public String f5670g0;

        /* renamed from: a, reason: collision with root package name */
        public boolean f5657a = false;

        /* renamed from: b, reason: collision with root package name */
        public boolean f5659b = false;

        /* renamed from: e, reason: collision with root package name */
        public int f5665e = -1;

        /* renamed from: f, reason: collision with root package name */
        public int f5667f = -1;

        /* renamed from: g, reason: collision with root package name */
        public float f5669g = -1.0f;

        /* renamed from: h, reason: collision with root package name */
        public int f5671h = -1;

        /* renamed from: i, reason: collision with root package name */
        public int f5673i = -1;

        /* renamed from: j, reason: collision with root package name */
        public int f5675j = -1;

        /* renamed from: k, reason: collision with root package name */
        public int f5677k = -1;

        /* renamed from: l, reason: collision with root package name */
        public int f5678l = -1;

        /* renamed from: m, reason: collision with root package name */
        public int f5679m = -1;

        /* renamed from: n, reason: collision with root package name */
        public int f5680n = -1;

        /* renamed from: o, reason: collision with root package name */
        public int f5681o = -1;

        /* renamed from: p, reason: collision with root package name */
        public int f5682p = -1;

        /* renamed from: q, reason: collision with root package name */
        public int f5683q = -1;

        /* renamed from: r, reason: collision with root package name */
        public int f5684r = -1;

        /* renamed from: s, reason: collision with root package name */
        public int f5685s = -1;

        /* renamed from: t, reason: collision with root package name */
        public int f5686t = -1;

        /* renamed from: u, reason: collision with root package name */
        public float f5687u = 0.5f;

        /* renamed from: v, reason: collision with root package name */
        public float f5688v = 0.5f;

        /* renamed from: w, reason: collision with root package name */
        public String f5689w = null;

        /* renamed from: x, reason: collision with root package name */
        public int f5690x = -1;

        /* renamed from: y, reason: collision with root package name */
        public int f5691y = 0;

        /* renamed from: z, reason: collision with root package name */
        public float f5692z = 0.0f;

        /* renamed from: A, reason: collision with root package name */
        public int f5631A = -1;

        /* renamed from: B, reason: collision with root package name */
        public int f5632B = -1;

        /* renamed from: C, reason: collision with root package name */
        public int f5633C = -1;

        /* renamed from: D, reason: collision with root package name */
        public int f5634D = -1;

        /* renamed from: E, reason: collision with root package name */
        public int f5635E = -1;

        /* renamed from: F, reason: collision with root package name */
        public int f5636F = -1;

        /* renamed from: G, reason: collision with root package name */
        public int f5637G = -1;

        /* renamed from: H, reason: collision with root package name */
        public int f5638H = -1;

        /* renamed from: I, reason: collision with root package name */
        public int f5639I = -1;

        /* renamed from: J, reason: collision with root package name */
        public int f5640J = -1;

        /* renamed from: K, reason: collision with root package name */
        public int f5641K = -1;

        /* renamed from: L, reason: collision with root package name */
        public int f5642L = -1;

        /* renamed from: M, reason: collision with root package name */
        public int f5643M = -1;

        /* renamed from: N, reason: collision with root package name */
        public int f5644N = -1;

        /* renamed from: O, reason: collision with root package name */
        public int f5645O = -1;

        /* renamed from: P, reason: collision with root package name */
        public float f5646P = -1.0f;

        /* renamed from: Q, reason: collision with root package name */
        public float f5647Q = -1.0f;

        /* renamed from: R, reason: collision with root package name */
        public int f5648R = 0;

        /* renamed from: S, reason: collision with root package name */
        public int f5649S = 0;

        /* renamed from: T, reason: collision with root package name */
        public int f5650T = 0;

        /* renamed from: U, reason: collision with root package name */
        public int f5651U = 0;

        /* renamed from: V, reason: collision with root package name */
        public int f5652V = -1;

        /* renamed from: W, reason: collision with root package name */
        public int f5653W = -1;

        /* renamed from: X, reason: collision with root package name */
        public int f5654X = -1;

        /* renamed from: Y, reason: collision with root package name */
        public int f5655Y = -1;

        /* renamed from: Z, reason: collision with root package name */
        public float f5656Z = 1.0f;

        /* renamed from: a0, reason: collision with root package name */
        public float f5658a0 = 1.0f;

        /* renamed from: b0, reason: collision with root package name */
        public int f5660b0 = -1;

        /* renamed from: c0, reason: collision with root package name */
        public int f5662c0 = 0;

        /* renamed from: d0, reason: collision with root package name */
        public int f5664d0 = -1;

        /* renamed from: h0, reason: collision with root package name */
        public boolean f5672h0 = false;

        /* renamed from: i0, reason: collision with root package name */
        public boolean f5674i0 = false;

        /* renamed from: j0, reason: collision with root package name */
        public boolean f5676j0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5630k0 = sparseIntArray;
            sparseIntArray.append(i.f5826R3, 24);
            f5630k0.append(i.f5832S3, 25);
            f5630k0.append(i.f5844U3, 28);
            f5630k0.append(i.f5850V3, 29);
            f5630k0.append(i.f5880a4, 35);
            f5630k0.append(i.f5874Z3, 34);
            f5630k0.append(i.f5736C3, 4);
            f5630k0.append(i.f5730B3, 3);
            f5630k0.append(i.f6029z3, 1);
            f5630k0.append(i.f5910f4, 6);
            f5630k0.append(i.f5916g4, 7);
            f5630k0.append(i.f5778J3, 17);
            f5630k0.append(i.f5784K3, 18);
            f5630k0.append(i.f5790L3, 19);
            f5630k0.append(i.f5939k3, 26);
            f5630k0.append(i.f5856W3, 31);
            f5630k0.append(i.f5862X3, 32);
            f5630k0.append(i.f5772I3, 10);
            f5630k0.append(i.f5766H3, 9);
            f5630k0.append(i.f5934j4, 13);
            f5630k0.append(i.f5952m4, 16);
            f5630k0.append(i.f5940k4, 14);
            f5630k0.append(i.f5922h4, 11);
            f5630k0.append(i.f5946l4, 15);
            f5630k0.append(i.f5928i4, 12);
            f5630k0.append(i.f5898d4, 38);
            f5630k0.append(i.f5814P3, 37);
            f5630k0.append(i.f5808O3, 39);
            f5630k0.append(i.f5892c4, 40);
            f5630k0.append(i.f5802N3, 20);
            f5630k0.append(i.f5886b4, 36);
            f5630k0.append(i.f5760G3, 5);
            f5630k0.append(i.f5820Q3, 76);
            f5630k0.append(i.f5868Y3, 76);
            f5630k0.append(i.f5838T3, 76);
            f5630k0.append(i.f5724A3, 76);
            f5630k0.append(i.f6023y3, 76);
            f5630k0.append(i.f5957n3, 23);
            f5630k0.append(i.f5969p3, 27);
            f5630k0.append(i.f5981r3, 30);
            f5630k0.append(i.f5987s3, 8);
            f5630k0.append(i.f5963o3, 33);
            f5630k0.append(i.f5975q3, 2);
            f5630k0.append(i.f5945l3, 22);
            f5630k0.append(i.f5951m3, 21);
            f5630k0.append(i.f5742D3, 61);
            f5630k0.append(i.f5754F3, 62);
            f5630k0.append(i.f5748E3, 63);
            f5630k0.append(i.f5904e4, 69);
            f5630k0.append(i.f5796M3, 70);
            f5630k0.append(i.f6011w3, 71);
            f5630k0.append(i.f5999u3, 72);
            f5630k0.append(i.f6005v3, 73);
            f5630k0.append(i.f6017x3, 74);
            f5630k0.append(i.f5993t3, 75);
        }

        public void a(b bVar) {
            this.f5657a = bVar.f5657a;
            this.f5661c = bVar.f5661c;
            this.f5659b = bVar.f5659b;
            this.f5663d = bVar.f5663d;
            this.f5665e = bVar.f5665e;
            this.f5667f = bVar.f5667f;
            this.f5669g = bVar.f5669g;
            this.f5671h = bVar.f5671h;
            this.f5673i = bVar.f5673i;
            this.f5675j = bVar.f5675j;
            this.f5677k = bVar.f5677k;
            this.f5678l = bVar.f5678l;
            this.f5679m = bVar.f5679m;
            this.f5680n = bVar.f5680n;
            this.f5681o = bVar.f5681o;
            this.f5682p = bVar.f5682p;
            this.f5683q = bVar.f5683q;
            this.f5684r = bVar.f5684r;
            this.f5685s = bVar.f5685s;
            this.f5686t = bVar.f5686t;
            this.f5687u = bVar.f5687u;
            this.f5688v = bVar.f5688v;
            this.f5689w = bVar.f5689w;
            this.f5690x = bVar.f5690x;
            this.f5691y = bVar.f5691y;
            this.f5692z = bVar.f5692z;
            this.f5631A = bVar.f5631A;
            this.f5632B = bVar.f5632B;
            this.f5633C = bVar.f5633C;
            this.f5634D = bVar.f5634D;
            this.f5635E = bVar.f5635E;
            this.f5636F = bVar.f5636F;
            this.f5637G = bVar.f5637G;
            this.f5638H = bVar.f5638H;
            this.f5639I = bVar.f5639I;
            this.f5640J = bVar.f5640J;
            this.f5641K = bVar.f5641K;
            this.f5642L = bVar.f5642L;
            this.f5643M = bVar.f5643M;
            this.f5644N = bVar.f5644N;
            this.f5645O = bVar.f5645O;
            this.f5646P = bVar.f5646P;
            this.f5647Q = bVar.f5647Q;
            this.f5648R = bVar.f5648R;
            this.f5649S = bVar.f5649S;
            this.f5650T = bVar.f5650T;
            this.f5651U = bVar.f5651U;
            this.f5652V = bVar.f5652V;
            this.f5653W = bVar.f5653W;
            this.f5654X = bVar.f5654X;
            this.f5655Y = bVar.f5655Y;
            this.f5656Z = bVar.f5656Z;
            this.f5658a0 = bVar.f5658a0;
            this.f5660b0 = bVar.f5660b0;
            this.f5662c0 = bVar.f5662c0;
            this.f5664d0 = bVar.f5664d0;
            this.f5670g0 = bVar.f5670g0;
            int[] iArr = bVar.f5666e0;
            if (iArr != null) {
                this.f5666e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f5666e0 = null;
            }
            this.f5668f0 = bVar.f5668f0;
            this.f5672h0 = bVar.f5672h0;
            this.f5674i0 = bVar.f5674i0;
            this.f5676j0 = bVar.f5676j0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f5933j3);
            this.f5659b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = obtainStyledAttributes.getIndex(i5);
                int i6 = f5630k0.get(index);
                if (i6 == 80) {
                    this.f5672h0 = obtainStyledAttributes.getBoolean(index, this.f5672h0);
                } else if (i6 != 81) {
                    switch (i6) {
                        case 1:
                            this.f5682p = e.m(obtainStyledAttributes, index, this.f5682p);
                            break;
                        case 2:
                            this.f5637G = obtainStyledAttributes.getDimensionPixelSize(index, this.f5637G);
                            break;
                        case 3:
                            this.f5681o = e.m(obtainStyledAttributes, index, this.f5681o);
                            break;
                        case 4:
                            this.f5680n = e.m(obtainStyledAttributes, index, this.f5680n);
                            break;
                        case 5:
                            this.f5689w = obtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.f5631A = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5631A);
                            break;
                        case 7:
                            this.f5632B = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5632B);
                            break;
                        case 8:
                            this.f5638H = obtainStyledAttributes.getDimensionPixelSize(index, this.f5638H);
                            break;
                        case 9:
                            this.f5686t = e.m(obtainStyledAttributes, index, this.f5686t);
                            break;
                        case 10:
                            this.f5685s = e.m(obtainStyledAttributes, index, this.f5685s);
                            break;
                        case 11:
                            this.f5643M = obtainStyledAttributes.getDimensionPixelSize(index, this.f5643M);
                            break;
                        case 12:
                            this.f5644N = obtainStyledAttributes.getDimensionPixelSize(index, this.f5644N);
                            break;
                        case 13:
                            this.f5640J = obtainStyledAttributes.getDimensionPixelSize(index, this.f5640J);
                            break;
                        case 14:
                            this.f5642L = obtainStyledAttributes.getDimensionPixelSize(index, this.f5642L);
                            break;
                        case 15:
                            this.f5645O = obtainStyledAttributes.getDimensionPixelSize(index, this.f5645O);
                            break;
                        case 16:
                            this.f5641K = obtainStyledAttributes.getDimensionPixelSize(index, this.f5641K);
                            break;
                        case 17:
                            this.f5665e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5665e);
                            break;
                        case 18:
                            this.f5667f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5667f);
                            break;
                        case 19:
                            this.f5669g = obtainStyledAttributes.getFloat(index, this.f5669g);
                            break;
                        case 20:
                            this.f5687u = obtainStyledAttributes.getFloat(index, this.f5687u);
                            break;
                        case 21:
                            this.f5663d = obtainStyledAttributes.getLayoutDimension(index, this.f5663d);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                            this.f5661c = obtainStyledAttributes.getLayoutDimension(index, this.f5661c);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                            this.f5634D = obtainStyledAttributes.getDimensionPixelSize(index, this.f5634D);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                            this.f5671h = e.m(obtainStyledAttributes, index, this.f5671h);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                            this.f5673i = e.m(obtainStyledAttributes, index, this.f5673i);
                            break;
                        case 26:
                            this.f5633C = obtainStyledAttributes.getInt(index, this.f5633C);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                            this.f5635E = obtainStyledAttributes.getDimensionPixelSize(index, this.f5635E);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                            this.f5675j = e.m(obtainStyledAttributes, index, this.f5675j);
                            break;
                        case 29:
                            this.f5677k = e.m(obtainStyledAttributes, index, this.f5677k);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                            this.f5639I = obtainStyledAttributes.getDimensionPixelSize(index, this.f5639I);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                            this.f5683q = e.m(obtainStyledAttributes, index, this.f5683q);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                            this.f5684r = e.m(obtainStyledAttributes, index, this.f5684r);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                            this.f5636F = obtainStyledAttributes.getDimensionPixelSize(index, this.f5636F);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                            this.f5679m = e.m(obtainStyledAttributes, index, this.f5679m);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                            this.f5678l = e.m(obtainStyledAttributes, index, this.f5678l);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                            this.f5688v = obtainStyledAttributes.getFloat(index, this.f5688v);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                            this.f5647Q = obtainStyledAttributes.getFloat(index, this.f5647Q);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                            this.f5646P = obtainStyledAttributes.getFloat(index, this.f5646P);
                            break;
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                            this.f5648R = obtainStyledAttributes.getInt(index, this.f5648R);
                            break;
                        case 40:
                            this.f5649S = obtainStyledAttributes.getInt(index, this.f5649S);
                            break;
                        default:
                            switch (i6) {
                                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                                    this.f5650T = obtainStyledAttributes.getInt(index, this.f5650T);
                                    break;
                                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                                    this.f5651U = obtainStyledAttributes.getInt(index, this.f5651U);
                                    break;
                                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                                    this.f5652V = obtainStyledAttributes.getDimensionPixelSize(index, this.f5652V);
                                    break;
                                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                                    this.f5653W = obtainStyledAttributes.getDimensionPixelSize(index, this.f5653W);
                                    break;
                                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                                    this.f5654X = obtainStyledAttributes.getDimensionPixelSize(index, this.f5654X);
                                    break;
                                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                                    this.f5655Y = obtainStyledAttributes.getDimensionPixelSize(index, this.f5655Y);
                                    break;
                                default:
                                    switch (i6) {
                                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                                            this.f5690x = e.m(obtainStyledAttributes, index, this.f5690x);
                                            break;
                                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                                            this.f5691y = obtainStyledAttributes.getDimensionPixelSize(index, this.f5691y);
                                            break;
                                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                                            this.f5692z = obtainStyledAttributes.getFloat(index, this.f5692z);
                                            break;
                                        default:
                                            switch (i6) {
                                                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_OFF /* 69 */:
                                                    this.f5656Z = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_RESET /* 70 */:
                                                    this.f5658a0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EFFECT_PLAY_COMPLETE /* 71 */:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.f5660b0 = obtainStyledAttributes.getInt(index, this.f5660b0);
                                                    break;
                                                case 73:
                                                    this.f5662c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f5662c0);
                                                    break;
                                                case 74:
                                                    this.f5668f0 = obtainStyledAttributes.getString(index);
                                                    break;
                                                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SWITCH_OUTPUT /* 75 */:
                                                    this.f5676j0 = obtainStyledAttributes.getBoolean(index, this.f5676j0);
                                                    break;
                                                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_CHECK_DEVICE_MUTE_RESULT /* 76 */:
                                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f5630k0.get(index));
                                                    break;
                                                case 77:
                                                    this.f5670g0 = obtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f5630k0.get(index));
                                                    break;
                                            }
                                    }
                            }
                    }
                } else {
                    this.f5674i0 = obtainStyledAttributes.getBoolean(index, this.f5674i0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* renamed from: h, reason: collision with root package name */
        private static SparseIntArray f5693h;

        /* renamed from: a, reason: collision with root package name */
        public boolean f5694a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f5695b = -1;

        /* renamed from: c, reason: collision with root package name */
        public String f5696c = null;

        /* renamed from: d, reason: collision with root package name */
        public int f5697d = -1;

        /* renamed from: e, reason: collision with root package name */
        public int f5698e = 0;

        /* renamed from: f, reason: collision with root package name */
        public float f5699f = Float.NaN;

        /* renamed from: g, reason: collision with root package name */
        public float f5700g = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5693h = sparseIntArray;
            sparseIntArray.append(i.f6018x4, 1);
            f5693h.append(i.f6030z4, 2);
            f5693h.append(i.f5725A4, 3);
            f5693h.append(i.f6012w4, 4);
            f5693h.append(i.f6006v4, 5);
            f5693h.append(i.f6024y4, 6);
        }

        public void a(c cVar) {
            this.f5694a = cVar.f5694a;
            this.f5695b = cVar.f5695b;
            this.f5696c = cVar.f5696c;
            this.f5697d = cVar.f5697d;
            this.f5698e = cVar.f5698e;
            this.f5700g = cVar.f5700g;
            this.f5699f = cVar.f5699f;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f6000u4);
            this.f5694a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = obtainStyledAttributes.getIndex(i5);
                switch (f5693h.get(index)) {
                    case 1:
                        this.f5700g = obtainStyledAttributes.getFloat(index, this.f5700g);
                        break;
                    case 2:
                        this.f5697d = obtainStyledAttributes.getInt(index, this.f5697d);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            this.f5696c = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            this.f5696c = D.a.f332c[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        this.f5698e = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f5695b = e.m(obtainStyledAttributes, index, this.f5695b);
                        break;
                    case 6:
                        this.f5699f = obtainStyledAttributes.getFloat(index, this.f5699f);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public boolean f5701a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f5702b = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f5703c = 0;

        /* renamed from: d, reason: collision with root package name */
        public float f5704d = 1.0f;

        /* renamed from: e, reason: collision with root package name */
        public float f5705e = Float.NaN;

        public void a(d dVar) {
            this.f5701a = dVar.f5701a;
            this.f5702b = dVar.f5702b;
            this.f5704d = dVar.f5704d;
            this.f5705e = dVar.f5705e;
            this.f5703c = dVar.f5703c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f5779J4);
            this.f5701a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = obtainStyledAttributes.getIndex(i5);
                if (index == i.f5791L4) {
                    this.f5704d = obtainStyledAttributes.getFloat(index, this.f5704d);
                } else if (index == i.f5785K4) {
                    this.f5702b = obtainStyledAttributes.getInt(index, this.f5702b);
                    this.f5702b = e.f5619d[this.f5702b];
                } else if (index == i.f5803N4) {
                    this.f5703c = obtainStyledAttributes.getInt(index, this.f5703c);
                } else if (index == i.f5797M4) {
                    this.f5705e = obtainStyledAttributes.getFloat(index, this.f5705e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.e$e, reason: collision with other inner class name */
    public static class C0091e {

        /* renamed from: n, reason: collision with root package name */
        private static SparseIntArray f5706n;

        /* renamed from: a, reason: collision with root package name */
        public boolean f5707a = false;

        /* renamed from: b, reason: collision with root package name */
        public float f5708b = 0.0f;

        /* renamed from: c, reason: collision with root package name */
        public float f5709c = 0.0f;

        /* renamed from: d, reason: collision with root package name */
        public float f5710d = 0.0f;

        /* renamed from: e, reason: collision with root package name */
        public float f5711e = 1.0f;

        /* renamed from: f, reason: collision with root package name */
        public float f5712f = 1.0f;

        /* renamed from: g, reason: collision with root package name */
        public float f5713g = Float.NaN;

        /* renamed from: h, reason: collision with root package name */
        public float f5714h = Float.NaN;

        /* renamed from: i, reason: collision with root package name */
        public float f5715i = 0.0f;

        /* renamed from: j, reason: collision with root package name */
        public float f5716j = 0.0f;

        /* renamed from: k, reason: collision with root package name */
        public float f5717k = 0.0f;

        /* renamed from: l, reason: collision with root package name */
        public boolean f5718l = false;

        /* renamed from: m, reason: collision with root package name */
        public float f5719m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5706n = sparseIntArray;
            sparseIntArray.append(i.h5, 1);
            f5706n.append(i.i5, 2);
            f5706n.append(i.j5, 3);
            f5706n.append(i.f5, 4);
            f5706n.append(i.g5, 5);
            f5706n.append(i.b5, 6);
            f5706n.append(i.c5, 7);
            f5706n.append(i.d5, 8);
            f5706n.append(i.e5, 9);
            f5706n.append(i.k5, 10);
            f5706n.append(i.l5, 11);
        }

        public void a(C0091e c0091e) {
            this.f5707a = c0091e.f5707a;
            this.f5708b = c0091e.f5708b;
            this.f5709c = c0091e.f5709c;
            this.f5710d = c0091e.f5710d;
            this.f5711e = c0091e.f5711e;
            this.f5712f = c0091e.f5712f;
            this.f5713g = c0091e.f5713g;
            this.f5714h = c0091e.f5714h;
            this.f5715i = c0091e.f5715i;
            this.f5716j = c0091e.f5716j;
            this.f5717k = c0091e.f5717k;
            this.f5718l = c0091e.f5718l;
            this.f5719m = c0091e.f5719m;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.a5);
            this.f5707a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = obtainStyledAttributes.getIndex(i5);
                switch (f5706n.get(index)) {
                    case 1:
                        this.f5708b = obtainStyledAttributes.getFloat(index, this.f5708b);
                        break;
                    case 2:
                        this.f5709c = obtainStyledAttributes.getFloat(index, this.f5709c);
                        break;
                    case 3:
                        this.f5710d = obtainStyledAttributes.getFloat(index, this.f5710d);
                        break;
                    case 4:
                        this.f5711e = obtainStyledAttributes.getFloat(index, this.f5711e);
                        break;
                    case 5:
                        this.f5712f = obtainStyledAttributes.getFloat(index, this.f5712f);
                        break;
                    case 6:
                        this.f5713g = obtainStyledAttributes.getDimension(index, this.f5713g);
                        break;
                    case 7:
                        this.f5714h = obtainStyledAttributes.getDimension(index, this.f5714h);
                        break;
                    case 8:
                        this.f5715i = obtainStyledAttributes.getDimension(index, this.f5715i);
                        break;
                    case 9:
                        this.f5716j = obtainStyledAttributes.getDimension(index, this.f5716j);
                        break;
                    case 10:
                        this.f5717k = obtainStyledAttributes.getDimension(index, this.f5717k);
                        break;
                    case 11:
                        this.f5718l = true;
                        this.f5719m = obtainStyledAttributes.getDimension(index, this.f5719m);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f5620e = sparseIntArray;
        sparseIntArray.append(i.f5996u0, 25);
        f5620e.append(i.f6002v0, 26);
        f5620e.append(i.f6014x0, 29);
        f5620e.append(i.f6020y0, 30);
        f5620e.append(i.f5745E0, 36);
        f5620e.append(i.f5739D0, 35);
        f5620e.append(i.f5888c0, 4);
        f5620e.append(i.f5882b0, 3);
        f5620e.append(i.f5870Z, 1);
        f5620e.append(i.f5793M0, 6);
        f5620e.append(i.f5799N0, 7);
        f5620e.append(i.f5930j0, 17);
        f5620e.append(i.f5936k0, 18);
        f5620e.append(i.f5942l0, 19);
        f5620e.append(i.f5983s, 27);
        f5620e.append(i.f6026z0, 32);
        f5620e.append(i.f5721A0, 33);
        f5620e.append(i.f5924i0, 10);
        f5620e.append(i.f5918h0, 9);
        f5620e.append(i.f5817Q0, 13);
        f5620e.append(i.f5835T0, 16);
        f5620e.append(i.f5823R0, 14);
        f5620e.append(i.f5805O0, 11);
        f5620e.append(i.f5829S0, 15);
        f5620e.append(i.f5811P0, 12);
        f5620e.append(i.f5763H0, 40);
        f5620e.append(i.f5984s0, 39);
        f5620e.append(i.f5978r0, 41);
        f5620e.append(i.f5757G0, 42);
        f5620e.append(i.f5972q0, 20);
        f5620e.append(i.f5751F0, 37);
        f5620e.append(i.f5912g0, 5);
        f5620e.append(i.f5990t0, 82);
        f5620e.append(i.f5733C0, 82);
        f5620e.append(i.f6008w0, 82);
        f5620e.append(i.f5876a0, 82);
        f5620e.append(i.f5864Y, 82);
        f5620e.append(i.f6013x, 24);
        f5620e.append(i.f6025z, 28);
        f5620e.append(i.f5786L, 31);
        f5620e.append(i.f5792M, 8);
        f5620e.append(i.f6019y, 34);
        f5620e.append(i.f5720A, 2);
        f5620e.append(i.f6001v, 23);
        f5620e.append(i.f6007w, 21);
        f5620e.append(i.f5995u, 22);
        f5620e.append(i.f5726B, 43);
        f5620e.append(i.f5804O, 44);
        f5620e.append(i.f5774J, 45);
        f5620e.append(i.f5780K, 46);
        f5620e.append(i.f5768I, 60);
        f5620e.append(i.f5756G, 47);
        f5620e.append(i.f5762H, 48);
        f5620e.append(i.f5732C, 49);
        f5620e.append(i.f5738D, 50);
        f5620e.append(i.f5744E, 51);
        f5620e.append(i.f5750F, 52);
        f5620e.append(i.f5798N, 53);
        f5620e.append(i.f5769I0, 54);
        f5620e.append(i.f5948m0, 55);
        f5620e.append(i.f5775J0, 56);
        f5620e.append(i.f5954n0, 57);
        f5620e.append(i.f5781K0, 58);
        f5620e.append(i.f5960o0, 59);
        f5620e.append(i.f5894d0, 61);
        f5620e.append(i.f5906f0, 62);
        f5620e.append(i.f5900e0, 63);
        f5620e.append(i.f5810P, 64);
        f5620e.append(i.f5859X0, 65);
        f5620e.append(i.f5846V, 66);
        f5620e.append(i.f5865Y0, 67);
        f5620e.append(i.f5847V0, 79);
        f5620e.append(i.f5989t, 38);
        f5620e.append(i.f5841U0, 68);
        f5620e.append(i.f5787L0, 69);
        f5620e.append(i.f5966p0, 70);
        f5620e.append(i.f5834T, 71);
        f5620e.append(i.f5822R, 72);
        f5620e.append(i.f5828S, 73);
        f5620e.append(i.f5840U, 74);
        f5620e.append(i.f5816Q, 75);
        f5620e.append(i.f5853W0, 76);
        f5620e.append(i.f5727B0, 77);
        f5620e.append(i.f5871Z0, 78);
        f5620e.append(i.f5858X, 80);
        f5620e.append(i.f5852W, 81);
    }

    private int[] h(View view, String str) {
        int i5;
        Object f5;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i6 = 0;
        int i7 = 0;
        while (i6 < split.length) {
            String trim = split[i6].trim();
            try {
                i5 = h.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i5 = 0;
            }
            if (i5 == 0) {
                i5 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i5 == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (f5 = ((ConstraintLayout) view.getParent()).f(0, trim)) != null && (f5 instanceof Integer)) {
                i5 = ((Integer) f5).intValue();
            }
            iArr[i7] = i5;
            i6++;
            i7++;
        }
        return i7 != split.length ? Arrays.copyOf(iArr, i7) : iArr;
    }

    private a i(Context context, AttributeSet attributeSet) {
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f5977r);
        n(context, aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private a j(int i5) {
        if (!this.f5623c.containsKey(Integer.valueOf(i5))) {
            this.f5623c.put(Integer.valueOf(i5), new a());
        }
        return (a) this.f5623c.get(Integer.valueOf(i5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(TypedArray typedArray, int i5, int i6) {
        int resourceId = typedArray.getResourceId(i5, i6);
        return resourceId == -1 ? typedArray.getInt(i5, -1) : resourceId;
    }

    private void n(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i5 = 0; i5 < indexCount; i5++) {
            int index = typedArray.getIndex(i5);
            if (index != i.f5989t && i.f5786L != index && i.f5792M != index) {
                aVar.f5626c.f5694a = true;
                aVar.f5627d.f5659b = true;
                aVar.f5625b.f5701a = true;
                aVar.f5628e.f5707a = true;
            }
            switch (f5620e.get(index)) {
                case 1:
                    b bVar = aVar.f5627d;
                    bVar.f5682p = m(typedArray, index, bVar.f5682p);
                    break;
                case 2:
                    b bVar2 = aVar.f5627d;
                    bVar2.f5637G = typedArray.getDimensionPixelSize(index, bVar2.f5637G);
                    break;
                case 3:
                    b bVar3 = aVar.f5627d;
                    bVar3.f5681o = m(typedArray, index, bVar3.f5681o);
                    break;
                case 4:
                    b bVar4 = aVar.f5627d;
                    bVar4.f5680n = m(typedArray, index, bVar4.f5680n);
                    break;
                case 5:
                    aVar.f5627d.f5689w = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f5627d;
                    bVar5.f5631A = typedArray.getDimensionPixelOffset(index, bVar5.f5631A);
                    break;
                case 7:
                    b bVar6 = aVar.f5627d;
                    bVar6.f5632B = typedArray.getDimensionPixelOffset(index, bVar6.f5632B);
                    break;
                case 8:
                    b bVar7 = aVar.f5627d;
                    bVar7.f5638H = typedArray.getDimensionPixelSize(index, bVar7.f5638H);
                    break;
                case 9:
                    b bVar8 = aVar.f5627d;
                    bVar8.f5686t = m(typedArray, index, bVar8.f5686t);
                    break;
                case 10:
                    b bVar9 = aVar.f5627d;
                    bVar9.f5685s = m(typedArray, index, bVar9.f5685s);
                    break;
                case 11:
                    b bVar10 = aVar.f5627d;
                    bVar10.f5643M = typedArray.getDimensionPixelSize(index, bVar10.f5643M);
                    break;
                case 12:
                    b bVar11 = aVar.f5627d;
                    bVar11.f5644N = typedArray.getDimensionPixelSize(index, bVar11.f5644N);
                    break;
                case 13:
                    b bVar12 = aVar.f5627d;
                    bVar12.f5640J = typedArray.getDimensionPixelSize(index, bVar12.f5640J);
                    break;
                case 14:
                    b bVar13 = aVar.f5627d;
                    bVar13.f5642L = typedArray.getDimensionPixelSize(index, bVar13.f5642L);
                    break;
                case 15:
                    b bVar14 = aVar.f5627d;
                    bVar14.f5645O = typedArray.getDimensionPixelSize(index, bVar14.f5645O);
                    break;
                case 16:
                    b bVar15 = aVar.f5627d;
                    bVar15.f5641K = typedArray.getDimensionPixelSize(index, bVar15.f5641K);
                    break;
                case 17:
                    b bVar16 = aVar.f5627d;
                    bVar16.f5665e = typedArray.getDimensionPixelOffset(index, bVar16.f5665e);
                    break;
                case 18:
                    b bVar17 = aVar.f5627d;
                    bVar17.f5667f = typedArray.getDimensionPixelOffset(index, bVar17.f5667f);
                    break;
                case 19:
                    b bVar18 = aVar.f5627d;
                    bVar18.f5669g = typedArray.getFloat(index, bVar18.f5669g);
                    break;
                case 20:
                    b bVar19 = aVar.f5627d;
                    bVar19.f5687u = typedArray.getFloat(index, bVar19.f5687u);
                    break;
                case 21:
                    b bVar20 = aVar.f5627d;
                    bVar20.f5663d = typedArray.getLayoutDimension(index, bVar20.f5663d);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                    d dVar = aVar.f5625b;
                    dVar.f5702b = typedArray.getInt(index, dVar.f5702b);
                    d dVar2 = aVar.f5625b;
                    dVar2.f5702b = f5619d[dVar2.f5702b];
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                    b bVar21 = aVar.f5627d;
                    bVar21.f5661c = typedArray.getLayoutDimension(index, bVar21.f5661c);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    b bVar22 = aVar.f5627d;
                    bVar22.f5634D = typedArray.getDimensionPixelSize(index, bVar22.f5634D);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    b bVar23 = aVar.f5627d;
                    bVar23.f5671h = m(typedArray, index, bVar23.f5671h);
                    break;
                case 26:
                    b bVar24 = aVar.f5627d;
                    bVar24.f5673i = m(typedArray, index, bVar24.f5673i);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                    b bVar25 = aVar.f5627d;
                    bVar25.f5633C = typedArray.getInt(index, bVar25.f5633C);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                    b bVar26 = aVar.f5627d;
                    bVar26.f5635E = typedArray.getDimensionPixelSize(index, bVar26.f5635E);
                    break;
                case 29:
                    b bVar27 = aVar.f5627d;
                    bVar27.f5675j = m(typedArray, index, bVar27.f5675j);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                    b bVar28 = aVar.f5627d;
                    bVar28.f5677k = m(typedArray, index, bVar28.f5677k);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                    b bVar29 = aVar.f5627d;
                    bVar29.f5639I = typedArray.getDimensionPixelSize(index, bVar29.f5639I);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                    b bVar30 = aVar.f5627d;
                    bVar30.f5683q = m(typedArray, index, bVar30.f5683q);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                    b bVar31 = aVar.f5627d;
                    bVar31.f5684r = m(typedArray, index, bVar31.f5684r);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                    b bVar32 = aVar.f5627d;
                    bVar32.f5636F = typedArray.getDimensionPixelSize(index, bVar32.f5636F);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                    b bVar33 = aVar.f5627d;
                    bVar33.f5679m = m(typedArray, index, bVar33.f5679m);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                    b bVar34 = aVar.f5627d;
                    bVar34.f5678l = m(typedArray, index, bVar34.f5678l);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                    b bVar35 = aVar.f5627d;
                    bVar35.f5688v = typedArray.getFloat(index, bVar35.f5688v);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                    aVar.f5624a = typedArray.getResourceId(index, aVar.f5624a);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                    b bVar36 = aVar.f5627d;
                    bVar36.f5647Q = typedArray.getFloat(index, bVar36.f5647Q);
                    break;
                case 40:
                    b bVar37 = aVar.f5627d;
                    bVar37.f5646P = typedArray.getFloat(index, bVar37.f5646P);
                    break;
                case 41:
                    b bVar38 = aVar.f5627d;
                    bVar38.f5648R = typedArray.getInt(index, bVar38.f5648R);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                    b bVar39 = aVar.f5627d;
                    bVar39.f5649S = typedArray.getInt(index, bVar39.f5649S);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                    d dVar3 = aVar.f5625b;
                    dVar3.f5704d = typedArray.getFloat(index, dVar3.f5704d);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                    C0091e c0091e = aVar.f5628e;
                    c0091e.f5718l = true;
                    c0091e.f5719m = typedArray.getDimension(index, c0091e.f5719m);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                    C0091e c0091e2 = aVar.f5628e;
                    c0091e2.f5709c = typedArray.getFloat(index, c0091e2.f5709c);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                    C0091e c0091e3 = aVar.f5628e;
                    c0091e3.f5710d = typedArray.getFloat(index, c0091e3.f5710d);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                    C0091e c0091e4 = aVar.f5628e;
                    c0091e4.f5711e = typedArray.getFloat(index, c0091e4.f5711e);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                    C0091e c0091e5 = aVar.f5628e;
                    c0091e5.f5712f = typedArray.getFloat(index, c0091e5.f5712f);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                    C0091e c0091e6 = aVar.f5628e;
                    c0091e6.f5713g = typedArray.getDimension(index, c0091e6.f5713g);
                    break;
                case 50:
                    C0091e c0091e7 = aVar.f5628e;
                    c0091e7.f5714h = typedArray.getDimension(index, c0091e7.f5714h);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                    C0091e c0091e8 = aVar.f5628e;
                    c0091e8.f5715i = typedArray.getDimension(index, c0091e8.f5715i);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                    C0091e c0091e9 = aVar.f5628e;
                    c0091e9.f5716j = typedArray.getDimension(index, c0091e9.f5716j);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                    C0091e c0091e10 = aVar.f5628e;
                    c0091e10.f5717k = typedArray.getDimension(index, c0091e10.f5717k);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                    b bVar40 = aVar.f5627d;
                    bVar40.f5650T = typedArray.getInt(index, bVar40.f5650T);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                    b bVar41 = aVar.f5627d;
                    bVar41.f5651U = typedArray.getInt(index, bVar41.f5651U);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                    b bVar42 = aVar.f5627d;
                    bVar42.f5652V = typedArray.getDimensionPixelSize(index, bVar42.f5652V);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                    b bVar43 = aVar.f5627d;
                    bVar43.f5653W = typedArray.getDimensionPixelSize(index, bVar43.f5653W);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                    b bVar44 = aVar.f5627d;
                    bVar44.f5654X = typedArray.getDimensionPixelSize(index, bVar44.f5654X);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                    b bVar45 = aVar.f5627d;
                    bVar45.f5655Y = typedArray.getDimensionPixelSize(index, bVar45.f5655Y);
                    break;
                case 60:
                    C0091e c0091e11 = aVar.f5628e;
                    c0091e11.f5708b = typedArray.getFloat(index, c0091e11.f5708b);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                    b bVar46 = aVar.f5627d;
                    bVar46.f5690x = m(typedArray, index, bVar46.f5690x);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                    b bVar47 = aVar.f5627d;
                    bVar47.f5691y = typedArray.getDimensionPixelSize(index, bVar47.f5691y);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                    b bVar48 = aVar.f5627d;
                    bVar48.f5692z = typedArray.getFloat(index, bVar48.f5692z);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                    c cVar = aVar.f5626c;
                    cVar.f5695b = m(typedArray, index, cVar.f5695b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f5626c.f5696c = typedArray.getString(index);
                        break;
                    } else {
                        aVar.f5626c.f5696c = D.a.f332c[typedArray.getInteger(index, 0)];
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                    aVar.f5626c.f5698e = typedArray.getInt(index, 0);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                    c cVar2 = aVar.f5626c;
                    cVar2.f5700g = typedArray.getFloat(index, cVar2.f5700g);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    d dVar4 = aVar.f5625b;
                    dVar4.f5705e = typedArray.getFloat(index, dVar4.f5705e);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_OFF /* 69 */:
                    aVar.f5627d.f5656Z = typedArray.getFloat(index, 1.0f);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_RESET /* 70 */:
                    aVar.f5627d.f5658a0 = typedArray.getFloat(index, 1.0f);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EFFECT_PLAY_COMPLETE /* 71 */:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f5627d;
                    bVar49.f5660b0 = typedArray.getInt(index, bVar49.f5660b0);
                    break;
                case 73:
                    b bVar50 = aVar.f5627d;
                    bVar50.f5662c0 = typedArray.getDimensionPixelSize(index, bVar50.f5662c0);
                    break;
                case 74:
                    aVar.f5627d.f5668f0 = typedArray.getString(index);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SWITCH_OUTPUT /* 75 */:
                    b bVar51 = aVar.f5627d;
                    bVar51.f5676j0 = typedArray.getBoolean(index, bVar51.f5676j0);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_CHECK_DEVICE_MUTE_RESULT /* 76 */:
                    c cVar3 = aVar.f5626c;
                    cVar3.f5697d = typedArray.getInt(index, cVar3.f5697d);
                    break;
                case 77:
                    aVar.f5627d.f5670g0 = typedArray.getString(index);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_REPORT_AUDIO /* 78 */:
                    d dVar5 = aVar.f5625b;
                    dVar5.f5703c = typedArray.getInt(index, dVar5.f5703c);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SEND_REPORT_REQ_ACK /* 79 */:
                    c cVar4 = aVar.f5626c;
                    cVar4.f5699f = typedArray.getFloat(index, cVar4.f5699f);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_REPORT_AUDIO_SERVER_NOTIFY /* 80 */:
                    b bVar52 = aVar.f5627d;
                    bVar52.f5672h0 = typedArray.getBoolean(index, bVar52.f5672h0);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_REPORT_AUDIO_MASK_NOTIFY /* 81 */:
                    b bVar53 = aVar.f5627d;
                    bVar53.f5674i0 = typedArray.getBoolean(index, bVar53.f5674i0);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_REPORT_USER_AUDIO_FAILED /* 82 */:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f5620e.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f5620e.get(index));
                    break;
            }
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    void d(ConstraintLayout constraintLayout, boolean z5) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f5623c.keySet());
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = constraintLayout.getChildAt(i5);
            int id = childAt.getId();
            if (!this.f5623c.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + E.a.a(childAt));
            } else {
                if (this.f5622b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f5623c.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = (a) this.f5623c.get(Integer.valueOf(id));
                        if (childAt instanceof androidx.constraintlayout.widget.a) {
                            aVar.f5627d.f5664d0 = 1;
                        }
                        int i6 = aVar.f5627d.f5664d0;
                        if (i6 != -1 && i6 == 1) {
                            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                            aVar2.setId(id);
                            aVar2.setType(aVar.f5627d.f5660b0);
                            aVar2.setMargin(aVar.f5627d.f5662c0);
                            aVar2.setAllowsGoneWidget(aVar.f5627d.f5676j0);
                            b bVar = aVar.f5627d;
                            int[] iArr = bVar.f5666e0;
                            if (iArr != null) {
                                aVar2.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f5668f0;
                                if (str != null) {
                                    bVar.f5666e0 = h(aVar2, str);
                                    aVar2.setReferencedIds(aVar.f5627d.f5666e0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        aVar.b(bVar2);
                        if (z5) {
                            androidx.constraintlayout.widget.b.c(childAt, aVar.f5629f);
                        }
                        childAt.setLayoutParams(bVar2);
                        d dVar = aVar.f5625b;
                        if (dVar.f5703c == 0) {
                            childAt.setVisibility(dVar.f5702b);
                        }
                        childAt.setAlpha(aVar.f5625b.f5704d);
                        childAt.setRotation(aVar.f5628e.f5708b);
                        childAt.setRotationX(aVar.f5628e.f5709c);
                        childAt.setRotationY(aVar.f5628e.f5710d);
                        childAt.setScaleX(aVar.f5628e.f5711e);
                        childAt.setScaleY(aVar.f5628e.f5712f);
                        if (!Float.isNaN(aVar.f5628e.f5713g)) {
                            childAt.setPivotX(aVar.f5628e.f5713g);
                        }
                        if (!Float.isNaN(aVar.f5628e.f5714h)) {
                            childAt.setPivotY(aVar.f5628e.f5714h);
                        }
                        childAt.setTranslationX(aVar.f5628e.f5715i);
                        childAt.setTranslationY(aVar.f5628e.f5716j);
                        childAt.setTranslationZ(aVar.f5628e.f5717k);
                        C0091e c0091e = aVar.f5628e;
                        if (c0091e.f5718l) {
                            childAt.setElevation(c0091e.f5719m);
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            a aVar3 = (a) this.f5623c.get(num);
            int i7 = aVar3.f5627d.f5664d0;
            if (i7 != -1 && i7 == 1) {
                androidx.constraintlayout.widget.a aVar4 = new androidx.constraintlayout.widget.a(constraintLayout.getContext());
                aVar4.setId(num.intValue());
                b bVar3 = aVar3.f5627d;
                int[] iArr2 = bVar3.f5666e0;
                if (iArr2 != null) {
                    aVar4.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar3.f5668f0;
                    if (str2 != null) {
                        bVar3.f5666e0 = h(aVar4, str2);
                        aVar4.setReferencedIds(aVar3.f5627d.f5666e0);
                    }
                }
                aVar4.setType(aVar3.f5627d.f5660b0);
                aVar4.setMargin(aVar3.f5627d.f5662c0);
                ConstraintLayout.b generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                aVar4.m();
                aVar3.b(generateDefaultLayoutParams);
                constraintLayout.addView(aVar4, generateDefaultLayoutParams);
            }
            if (aVar3.f5627d.f5657a) {
                View gVar = new g(constraintLayout.getContext());
                gVar.setId(num.intValue());
                ConstraintLayout.b generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                aVar3.b(generateDefaultLayoutParams2);
                constraintLayout.addView(gVar, generateDefaultLayoutParams2);
            }
        }
    }

    public void e(Context context, int i5) {
        f((ConstraintLayout) LayoutInflater.from(context).inflate(i5, (ViewGroup) null));
    }

    public void f(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f5623c.clear();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = constraintLayout.getChildAt(i5);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f5622b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f5623c.containsKey(Integer.valueOf(id))) {
                this.f5623c.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f5623c.get(Integer.valueOf(id));
            aVar.f5629f = androidx.constraintlayout.widget.b.a(this.f5621a, childAt);
            aVar.d(id, bVar);
            aVar.f5625b.f5702b = childAt.getVisibility();
            aVar.f5625b.f5704d = childAt.getAlpha();
            aVar.f5628e.f5708b = childAt.getRotation();
            aVar.f5628e.f5709c = childAt.getRotationX();
            aVar.f5628e.f5710d = childAt.getRotationY();
            aVar.f5628e.f5711e = childAt.getScaleX();
            aVar.f5628e.f5712f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                C0091e c0091e = aVar.f5628e;
                c0091e.f5713g = pivotX;
                c0091e.f5714h = pivotY;
            }
            aVar.f5628e.f5715i = childAt.getTranslationX();
            aVar.f5628e.f5716j = childAt.getTranslationY();
            aVar.f5628e.f5717k = childAt.getTranslationZ();
            C0091e c0091e2 = aVar.f5628e;
            if (c0091e2.f5718l) {
                c0091e2.f5719m = childAt.getElevation();
            }
            if (childAt instanceof androidx.constraintlayout.widget.a) {
                androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                aVar.f5627d.f5676j0 = aVar2.n();
                aVar.f5627d.f5666e0 = aVar2.getReferencedIds();
                aVar.f5627d.f5660b0 = aVar2.getType();
                aVar.f5627d.f5662c0 = aVar2.getMargin();
            }
        }
    }

    public void g(int i5, int i6, int i7, float f5) {
        b bVar = j(i5).f5627d;
        bVar.f5690x = i6;
        bVar.f5691y = i7;
        bVar.f5692z = f5;
    }

    public void k(Context context, int i5) {
        XmlResourceParser xml = context.getResources().getXml(i5);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a i6 = i(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        i6.f5627d.f5657a = true;
                    }
                    this.f5623c.put(Integer.valueOf(i6.f5624a), i6);
                }
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        } catch (XmlPullParserException e6) {
            e6.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x017e, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l(android.content.Context r9, org.xmlpull.v1.XmlPullParser r10) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.e.l(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }
}
