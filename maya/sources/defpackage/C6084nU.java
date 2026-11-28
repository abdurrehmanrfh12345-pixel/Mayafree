package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* renamed from: nU, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6084nU {
    public final InterfaceC4258gB1 a;
    public final C4526hF2 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public C0669Gk2 j;
    public C2332Wk2 k;
    public InterfaceC8641xi1 l;
    public WF1 n;
    public WF1 o;
    public final Object c = new Object();
    public InterfaceC0543Ff0 m = BR.W;
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();
    public final float[] q = C4329gT0.a();
    public final Matrix r = new Matrix();

    public C6084nU(InterfaceC4258gB1 interfaceC4258gB1, C4526hF2 c4526hF2) {
        this.a = interfaceC4258gB1;
        this.b = c4526hF2;
    }

    public final void a() {
        C4526hF2 c4526hF2;
        EnumC6546pK1 enumC6546pK1;
        CursorAnchorInfo.Builder builder;
        C4526hF2 c4526hF22 = this.b;
        if (((InputMethodManager) ((InterfaceC6021nE0) c4526hF22.P).getValue()).isActive((View) c4526hF22.O)) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.m;
            float[] fArr = this.q;
            interfaceC0543Ff0.l(new C4329gT0(fArr));
            C4105fa c4105fa = (C4105fa) this.a;
            c4105fa.z();
            C4329gT0.g(fArr, c4105fa.C0);
            float e = C7891ui1.e(c4105fa.G0);
            float f = C7891ui1.f(c4105fa.G0);
            float[] fArr2 = c4105fa.B0;
            C4329gT0.d(fArr2);
            C4329gT0.h(e, f, 0.0f, fArr2);
            AbstractC9107za.g(fArr, fArr2);
            Matrix matrix = this.r;
            JS2.e(matrix, fArr);
            C0669Gk2 c0669Gk2 = this.j;
            InterfaceC8641xi1 interfaceC8641xi1 = this.l;
            C2332Wk2 c2332Wk2 = this.k;
            WF1 wf1 = this.n;
            WF1 wf12 = this.o;
            boolean z = this.f;
            boolean z2 = this.g;
            boolean z3 = this.h;
            boolean z4 = this.i;
            CursorAnchorInfo.Builder builder2 = this.p;
            builder2.reset();
            builder2.setMatrix(matrix);
            long j = c0669Gk2.b;
            int e2 = C4904il2.e(j);
            builder2.setSelectionRange(e2, C4904il2.d(j));
            EnumC6546pK1 enumC6546pK12 = EnumC6546pK1.O;
            if (!z || e2 < 0) {
                c4526hF2 = c4526hF22;
                enumC6546pK1 = enumC6546pK12;
                builder = builder2;
            } else {
                int g = interfaceC8641xi1.g(e2);
                WF1 c = c2332Wk2.c(g);
                float k = BU2.k(c.a, 0.0f, (int) (c2332Wk2.c >> 32));
                boolean k2 = AbstractC1416Np2.k(wf1, k, c.b);
                boolean k3 = AbstractC1416Np2.k(wf1, k, c.d);
                boolean z5 = c2332Wk2.a(g) == enumC6546pK12;
                int i = (k2 || k3) ? 1 : 0;
                if (!k2 || !k3) {
                    i |= 2;
                }
                int i2 = z5 ? i | 4 : i;
                float f2 = c.b;
                float f3 = c.d;
                enumC6546pK1 = enumC6546pK12;
                c4526hF2 = c4526hF22;
                builder = builder2;
                builder2.setInsertionMarkerLocation(k, f2, f3, f3, i2);
            }
            if (z2) {
                C4904il2 c4904il2 = c0669Gk2.c;
                int e3 = c4904il2 != null ? C4904il2.e(c4904il2.a) : -1;
                int d = c4904il2 != null ? C4904il2.d(c4904il2.a) : -1;
                if (e3 >= 0 && e3 < d) {
                    builder.setComposingText(e3, c0669Gk2.a.N.subSequence(e3, d));
                    int g2 = interfaceC8641xi1.g(e3);
                    int g3 = interfaceC8641xi1.g(d);
                    float[] fArr3 = new float[(g3 - g2) * 4];
                    c2332Wk2.b.a(JO2.a(g2, g3), fArr3);
                    while (e3 < d) {
                        int g4 = interfaceC8641xi1.g(e3);
                        int i3 = (g4 - g2) * 4;
                        float f4 = fArr3[i3];
                        float f5 = fArr3[i3 + 1];
                        int i4 = d;
                        float f6 = fArr3[i3 + 2];
                        float f7 = fArr3[i3 + 3];
                        int i5 = g2;
                        int i6 = (wf1.c <= f4 || f6 <= wf1.a || wf1.d <= f5 || f7 <= wf1.b) ? 0 : 1;
                        if (!AbstractC1416Np2.k(wf1, f4, f5) || !AbstractC1416Np2.k(wf1, f6, f7)) {
                            i6 |= 2;
                        }
                        if (c2332Wk2.a(g4) == enumC6546pK1) {
                            i6 |= 4;
                        }
                        builder.addCharacterBounds(e3, f4, f5, f6, f7, i6);
                        e3++;
                        d = i4;
                        g2 = i5;
                        fArr3 = fArr3;
                    }
                }
            }
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 33 && z3) {
                AbstractC5083jU.a(builder, wf12);
            }
            if (i7 >= 34 && z4) {
                AbstractC5584lU.a(builder, c2332Wk2, wf1);
            }
            CursorAnchorInfo build = builder.build();
            C4526hF2 c4526hF23 = c4526hF2;
            ((InputMethodManager) ((InterfaceC6021nE0) c4526hF23.P).getValue()).updateCursorAnchorInfo((View) c4526hF23.O, build);
            this.e = false;
        }
    }
}
