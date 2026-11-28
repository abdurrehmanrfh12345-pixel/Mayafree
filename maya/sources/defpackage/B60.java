package defpackage;

import android.content.res.Configuration;
import android.view.View;
import androidx.compose.ui.layout.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public abstract class B60 {
    public static final float a = 16;

    public static final void a(boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, C5802mM c5802mM, TO to, int i) {
        int i2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        int i3;
        int i4;
        Object obj;
        int i5;
        PW pw;
        View view;
        C9113zb1 c9113zb1;
        int i6;
        Throwable th;
        C1466Oc0 c1466Oc0;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(2067579792);
        if ((i & 6) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        int i7 = i2 | 384;
        if ((i & 3072) == 0) {
            i7 |= to.i(c5802mM) ? 2048 : 1024;
        }
        int i8 = i7;
        if ((i8 & 1171) == 1170 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb12 = C9113zb1.b;
            Object obj2 = (Configuration) to.l(AndroidCompositionLocals_androidKt.a);
            View view2 = (View) to.l(AndroidCompositionLocals_androidKt.f);
            PW pw2 = (PW) to.l(AbstractC3560dP.f);
            int T = pw2.T(W81.a);
            Object Q = to.Q();
            Object obj3 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == obj3) {
                Q = AbstractC6217o03.g(null, c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q;
            Object Q2 = to.Q();
            if (Q2 == obj3) {
                Q2 = AbstractC5717m03.i(0);
                to.l0(Q2);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) Q2;
            Object Q3 = to.Q();
            if (Q3 == obj3) {
                Q3 = AbstractC5717m03.i(0);
                to.l0(Q3);
            }
            C2663Zp1 c2663Zp12 = (C2663Zp1) Q3;
            Object Q4 = to.Q();
            if (Q4 == obj3) {
                Q4 = new C1466Oc0();
                to.l0(Q4);
            }
            C1466Oc0 c1466Oc02 = (C1466Oc0) Q4;
            I62 i62 = (I62) to.l(AbstractC3560dP.n);
            String d = AbstractC6890qi.d(R.string.m3c_dropdown_menu_expanded, to);
            String d2 = AbstractC6890qi.d(R.string.m3c_dropdown_menu_collapsed, to);
            String d3 = AbstractC6890qi.d(R.string.m3c_dropdown_menu_toggle, to);
            Object Q5 = to.Q();
            if (Q5 == obj3) {
                Q5 = AbstractC6217o03.g(new M81(), c7562tO2);
                to.l0(Q5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q5;
            int i9 = i8 & 14;
            int i10 = i8 & 112;
            boolean g = (i9 == 4) | (i10 == 32) | to.g(obj2) | to.g(view2) | to.g(pw2);
            Object Q6 = to.Q();
            if (g || Q6 == obj3) {
                interfaceC1367Nd1 = interfaceC1367Nd12;
                i3 = i10;
                i4 = i9;
                obj = obj3;
                i5 = T;
                pw = pw2;
                view = view2;
                c9113zb1 = c9113zb12;
                i6 = i8;
                th = null;
                c1466Oc0 = c1466Oc02;
                Object c8238w60 = new C8238w60(c1466Oc02, z, d, d2, d3, i62, interfaceC1367Nd13, interfaceC0543Ff0, c2663Zp1, c2663Zp12);
                to.l0(c8238w60);
                Q6 = c8238w60;
            } else {
                i4 = i9;
                i5 = T;
                pw = pw2;
                view = view2;
                c9113zb1 = c9113zb12;
                i6 = i8;
                c1466Oc0 = c1466Oc02;
                i3 = i10;
                interfaceC1367Nd1 = interfaceC1367Nd12;
                th = null;
                obj = obj3;
            }
            C8238w60 c8238w602 = (C8238w60) Q6;
            boolean i11 = to.i(view) | to.e(i5);
            Object Q7 = to.Q();
            if (i11 || Q7 == obj) {
                Q7 = new C7297sL(view, i5, interfaceC1367Nd1, c2663Zp1, c2663Zp12, 1);
                to.l0(Q7);
            }
            C9113zb1 c9113zb13 = c9113zb1;
            InterfaceC0216Cb1 d4 = a.d(c9113zb13, (InterfaceC0543Ff0) Q7);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i12 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d4);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw th;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i12))) {
                AbstractC4244g8.n(i12, to, i12, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            View view3 = view;
            c5802mM.i(c8238w602, to, Integer.valueOf((i6 >> 6) & 112));
            to.r(true);
            to.b0(426363998);
            int i13 = i5;
            if (z) {
                boolean i14 = to.i(view3) | to.e(i13);
                Object Q8 = to.Q();
                if (i14 || Q8 == obj) {
                    Q8 = new C7738u60(view3, i13, interfaceC1367Nd1, c2663Zp12);
                    to.l0(Q8);
                }
                b(view3, pw, (InterfaceC0439Ef0) Q8, to, 0);
            }
            to.r(false);
            int i15 = i4;
            boolean z2 = i15 == 4;
            Object Q9 = to.Q();
            if (z2 || Q9 == obj) {
                Q9 = new C7909un(z, c1466Oc0, 1);
                to.l0(Q9);
            }
            AbstractC6793qJ2.i((InterfaceC0439Ef0) Q9, to);
            boolean z3 = i3 == 32;
            Object Q10 = to.Q();
            if (z3 || Q10 == obj) {
                Q10 = new C4475h3(5, interfaceC0543Ff0);
                to.l0(Q10);
            }
            PU2.a(z, (InterfaceC0439Ef0) Q10, to, i15, 0);
            interfaceC0216Cb12 = c9113zb13;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(z, interfaceC0543Ff0, interfaceC0216Cb12, c5802mM, i, 4);
        }
    }

    public static final void b(View view, PW pw, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(-1319522472);
        if ((i & 6) == 0) {
            i2 = (to.i(view) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(pw) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            boolean i3 = ((i2 & 896) == 256) | to.i(view);
            Object Q = to.Q();
            if (i3 || Q == OO.a) {
                Q = new C1(27, view, interfaceC0439Ef0);
                to.l0(Q);
            }
            AbstractC6793qJ2.c(view, pw, (InterfaceC0543Ff0) Q, to);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) view, (Object) pw, (Object) interfaceC0439Ef0, i, 18);
        }
    }

    public static final int c(int i, WF1 wf1, WF1 wf12) {
        int e;
        float f = i;
        float f2 = wf1.b;
        float f3 = f2 + f;
        float f4 = wf1.d;
        float f5 = f4 - f;
        float f6 = wf12.b;
        if (f6 <= f4) {
            float f7 = wf12.d;
            if (f7 >= f2) {
                e = AbstractC4078fT0.e(Math.max(f6 - f3, f5 - f7));
                return Math.max(e, 0);
            }
        }
        e = AbstractC4078fT0.e(f5 - f3);
        return Math.max(e, 0);
    }
}
