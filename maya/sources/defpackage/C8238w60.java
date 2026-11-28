package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.focus.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;

/* renamed from: w60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8238w60 {
    public final /* synthetic */ C1466Oc0 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ I62 f;
    public final /* synthetic */ InterfaceC1367Nd1 g;
    public final /* synthetic */ InterfaceC0543Ff0 h;
    public final /* synthetic */ C2663Zp1 i;
    public final /* synthetic */ C2663Zp1 j;

    public C8238w60(C1466Oc0 c1466Oc0, boolean z, String str, String str2, String str3, I62 i62, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC0543Ff0 interfaceC0543Ff0, C2663Zp1 c2663Zp1, C2663Zp1 c2663Zp12) {
        this.a = c1466Oc0;
        this.b = z;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = i62;
        this.g = interfaceC1367Nd1;
        this.h = interfaceC0543Ff0;
        this.i = c2663Zp1;
        this.j = c2663Zp12;
    }

    public final void a(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, C3816eQ1 c3816eQ1, boolean z2, InterfaceC5352kY1 interfaceC5352kY1, long j, float f, float f2, C0794Hq c0794Hq, C5802mM c5802mM, TO to, int i, int i2) {
        int i3;
        int i4;
        boolean z3;
        int i5;
        float f3;
        InterfaceC5352kY1 interfaceC5352kY12;
        long j2;
        float f4;
        C0794Hq c0794Hq2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        C3816eQ1 c3816eQ12;
        int i6;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        C3816eQ1 c3816eQ13;
        boolean z4;
        InterfaceC5352kY1 interfaceC5352kY13;
        long j3;
        float f5;
        float f6;
        C0794Hq c0794Hq3;
        to.d0(720925481);
        if ((i & 6) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i7 = i3 | 384;
        if ((i & 3072) == 0) {
            i7 = i3 | 1408;
        }
        int i8 = i7 | 24576;
        if ((196608 & i) == 0) {
            i8 = 90112 | i7;
        }
        if ((1572864 & i) == 0) {
            i8 |= 524288;
        }
        int i9 = i8 | 918552576;
        if ((i2 & 6) == 0) {
            i4 = i2 | (to.i(c5802mM) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= to.g(this) ? 32 : 16;
        }
        if ((306783379 & i9) == 306783378 && (i4 & 19) == 18 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            c3816eQ13 = c3816eQ1;
            z4 = z2;
            interfaceC5352kY13 = interfaceC5352kY1;
            j3 = j;
            f5 = f;
            f6 = f2;
            c0794Hq3 = c0794Hq;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                C3816eQ1 d = FY2.d(0, to, 0, 1);
                float f7 = Q81.a;
                InterfaceC5352kY1 a = AbstractC6352oY1.a(AbstractC5502l91.b, to);
                long d2 = AbstractC4798iL.d(37, to);
                z3 = true;
                i5 = i9 & (-4135937);
                f3 = Q81.a;
                interfaceC5352kY12 = a;
                j2 = d2;
                f4 = Q81.b;
                c0794Hq2 = null;
                interfaceC0216Cb12 = c9113zb1;
                c3816eQ12 = d;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                c3816eQ12 = c3816eQ1;
                z3 = z2;
                interfaceC5352kY12 = interfaceC5352kY1;
                j2 = j;
                f3 = f;
                f4 = f2;
                c0794Hq2 = c0794Hq;
                i5 = i9 & (-4135937);
            }
            to.s();
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = AbstractC6217o03.g(C0589Fq2.a, UG.Y);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            View view = (View) to.l(AndroidCompositionLocals_androidKt.f);
            PW pw = (PW) to.l(AbstractC3560dP.f);
            WeakHashMap weakHashMap = C6273oE2.v;
            int i10 = C0555Fi0.h(to).f.e().b;
            to.b0(321499814);
            if (z) {
                Object Q2 = to.Q();
                if (Q2 == obj) {
                    Q2 = new XH(interfaceC1367Nd1, 12);
                    to.l0(Q2);
                }
                B60.b(view, pw, (InterfaceC0439Ef0) Q2, to, 384);
            }
            to.r(false);
            Object Q3 = to.Q();
            if (Q3 == obj) {
                Q3 = new C1783Rd1(Boolean.FALSE);
                to.l0(Q3);
            }
            C1783Rd1 c1783Rd1 = (C1783Rd1) Q3;
            c1783Rd1.c.setValue(Boolean.valueOf(z));
            if (((Boolean) c1783Rd1.b.getValue()).booleanValue() || ((Boolean) c1783Rd1.c.getValue()).booleanValue()) {
                Object Q4 = to.Q();
                if (Q4 == obj) {
                    Q4 = AbstractC6217o03.g(new C0269Co2(C0269Co2.b), C7562tO2.d0);
                    to.l0(Q4);
                }
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q4;
                boolean g = to.g(pw) | to.e(i10);
                Object Q5 = to.Q();
                if (g || Q5 == obj) {
                    Q5 = new C7488t60(pw, i10, interfaceC1367Nd1, new C7225s3(interfaceC1367Nd12, 13));
                    to.l0(Q5);
                }
                C7488t60 c7488t60 = (C7488t60) Q5;
                C7238s60 c7238s60 = C7238s60.a;
                String str = ((M81) this.g.getValue()).a;
                Object obj2 = (AccessibilityManager) ((Context) to.l(AndroidCompositionLocals_androidKt.b)).getSystemService("accessibility");
                boolean h = to.h(true) | to.h(true);
                Object Q6 = to.Q();
                if (h || Q6 == obj) {
                    Q6 = new HJ0(true, true);
                    to.l0(Q6);
                }
                HJ0 hj0 = (HJ0) Q6;
                InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AbstractC7048rL0.a);
                boolean g2 = to.g(hj0) | to.i(obj2);
                Object Q7 = to.Q();
                if (g2 || Q7 == obj) {
                    Q7 = new C1(0, hj0, obj2);
                    to.l0(Q7);
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q7;
                boolean g3 = to.g(hj0) | to.i(obj2);
                Object Q8 = to.Q();
                if (g3 || Q8 == obj) {
                    i6 = 0;
                    Q8 = new D1(0, hj0, obj2);
                    to.l0(Q8);
                } else {
                    i6 = 0;
                }
                NQ2.a(interfaceC9036zI0, interfaceC0543Ff0, (InterfaceC0439Ef0) Q8, to, i6);
                int i11 = !((Boolean) hj0.getValue()).booleanValue() ? 393248 : 393216;
                if (TX2.b(str, "PrimaryEditable") || (TX2.b(str, "SecondaryEditable") && !((Boolean) hj0.getValue()).booleanValue())) {
                    i11 |= 8;
                }
                AbstractC2293Wb.a(c7488t60, interfaceC0439Ef0, new C3005bB1(i11, true, true, true, true, false), AbstractC1416Np2.o(-1082380263, to, new C6739q60(this, interfaceC0216Cb12, z3, c1783Rd1, interfaceC1367Nd12, c3816eQ12, interfaceC5352kY12, j2, f3, f4, c0794Hq2, c5802mM)), to, (i5 & 112) | 3072, 0);
            }
            interfaceC0216Cb13 = interfaceC0216Cb12;
            c3816eQ13 = c3816eQ12;
            z4 = z3;
            interfaceC5352kY13 = interfaceC5352kY12;
            j3 = j2;
            f5 = f3;
            f6 = f4;
            c0794Hq3 = c0794Hq2;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6988r60(this, z, interfaceC0439Ef0, interfaceC0216Cb13, c3816eQ13, z4, interfaceC5352kY13, j3, f5, f6, c0794Hq3, c5802mM, i, i2);
        }
    }

    public final InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1) {
        InterfaceC0216Cb1 a = a.a(interfaceC0216Cb1, this.a);
        C9113zb1 c9113zb1 = C9113zb1.b;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.g;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.h;
        boolean z = this.b;
        C2824aT c2824aT = new C2824aT(interfaceC1367Nd1, interfaceC0543Ff0, z, 2);
        return a.k(AbstractC6832qT1.b(AbstractC8372wd2.a(c9113zb1, c2824aT, new C8988z60(c2824aT, null)), false, new A60(z, this.c, this.d, this.e, c2824aT, this.f)));
    }
}
