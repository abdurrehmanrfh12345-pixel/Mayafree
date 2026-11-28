package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.View;
import androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0530Fc;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC3560dP;
import defpackage.AbstractC4244g8;
import defpackage.AbstractC4557hN1;
import defpackage.AbstractC7048rL0;
import defpackage.AbstractC7216s03;
import defpackage.B1;
import defpackage.C0842Ic;
import defpackage.C0946Jc;
import defpackage.C1050Kc;
import defpackage.C2085Ub;
import defpackage.C5174jq2;
import defpackage.C5276kF1;
import defpackage.C6060nO;
import defpackage.C6445ov2;
import defpackage.CP0;
import defpackage.EX2;
import defpackage.HD0;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC0751Hf0;
import defpackage.InterfaceC3431ct1;
import defpackage.InterfaceC4055fN1;
import defpackage.InterfaceC7057rN1;
import defpackage.InterfaceC9036zI0;
import defpackage.JO;
import defpackage.KO;
import defpackage.OO;
import defpackage.PW;
import defpackage.RO;
import defpackage.TO;
import defpackage.TX2;
import defpackage.UD0;
import defpackage.YQ2;

/* loaded from: classes.dex */
public abstract class a {
    public static final void a(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff02, TO to, int i) {
        int i2;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        to.d0(-1783766393);
        if ((i & 6) == 0) {
            i2 = (to.i(interfaceC0543Ff0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i3 & 147) == 146 && to.F()) {
            to.V();
            interfaceC0543Ff03 = interfaceC0543Ff02;
        } else {
            C2085Ub c2085Ub = C2085Ub.T;
            b(interfaceC0543Ff0, interfaceC0216Cb1, null, c2085Ub, c2085Ub, to, (i3 & 14) | 3072 | (i3 & 112) | ((i3 << 6) & 57344));
            interfaceC0543Ff03 = c2085Ub;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) interfaceC0543Ff0, (Object) interfaceC0216Cb1, (InterfaceC0751Hf0) interfaceC0543Ff03, i, 5);
        }
    }

    public static final void b(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0543Ff0 interfaceC0543Ff03, InterfaceC0543Ff0 interfaceC0543Ff04, TO to, int i) {
        int i2;
        InterfaceC7057rN1 interfaceC7057rN1;
        InterfaceC9036zI0 interfaceC9036zI0;
        InterfaceC3431ct1 interfaceC3431ct1;
        HD0 hd0;
        InterfaceC0543Ff0 interfaceC0543Ff05;
        to.d0(-180024211);
        if ((i & 6) == 0) {
            i2 = (to.i(interfaceC0543Ff0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= to.i(interfaceC0543Ff03) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= to.i(interfaceC0543Ff04) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && to.F()) {
            to.V();
            interfaceC0543Ff05 = interfaceC0543Ff02;
        } else {
            int i4 = to.P;
            InterfaceC0216Cb1 k = interfaceC0216Cb1.k(FocusGroupPropertiesElement.b);
            FocusTargetNode$FocusTargetElement focusTargetNode$FocusTargetElement = new AbstractC0840Ib1() { // from class: androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement
                public final boolean equals(Object obj) {
                    return obj == this;
                }

                public final int hashCode() {
                    return 1739042953;
                }

                @Override // defpackage.AbstractC0840Ib1
                public final AbstractC0112Bb1 m() {
                    return new AbstractC0112Bb1();
                }

                @Override // defpackage.AbstractC0840Ib1
                public final /* bridge */ /* synthetic */ void n(AbstractC0112Bb1 abstractC0112Bb1) {
                }
            };
            InterfaceC0216Cb1 h = CP0.h(to, k.k(focusTargetNode$FocusTargetElement).k(FocusTargetPropertiesElement.b).k(focusTargetNode$FocusTargetElement));
            PW pw = (PW) to.l(AbstractC3560dP.f);
            HD0 hd02 = (HD0) to.l(AbstractC3560dP.l);
            InterfaceC3431ct1 n = to.n();
            InterfaceC9036zI0 interfaceC9036zI02 = (InterfaceC9036zI0) to.l(AbstractC7048rL0.a);
            InterfaceC7057rN1 interfaceC7057rN12 = (InterfaceC7057rN1) to.l(AndroidCompositionLocals_androidKt.e);
            to.b0(608726777);
            int i5 = i3 & 14;
            int i6 = to.P;
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            RO d = AbstractC7216s03.d(to);
            InterfaceC4055fN1 interfaceC4055fN1 = (InterfaceC4055fN1) to.l(AbstractC4557hN1.a);
            View view = (View) to.l(AndroidCompositionLocals_androidKt.f);
            boolean i7 = to.i(context) | ((((i5 & 14) ^ 6) > 4 && to.g(interfaceC0543Ff0)) || (i5 & 6) == 4) | to.i(d) | to.i(interfaceC4055fN1) | to.e(i6) | to.i(view);
            Object Q = to.Q();
            if (i7 || Q == OO.a) {
                interfaceC7057rN1 = interfaceC7057rN12;
                interfaceC9036zI0 = interfaceC9036zI02;
                interfaceC3431ct1 = n;
                hd0 = hd02;
                Object c1050Kc = new C1050Kc(context, interfaceC0543Ff0, d, interfaceC4055fN1, i6, view);
                to.l0(c1050Kc);
                Q = c1050Kc;
            } else {
                interfaceC7057rN1 = interfaceC7057rN12;
                interfaceC9036zI0 = interfaceC9036zI02;
                interfaceC3431ct1 = n;
                hd0 = hd02;
            }
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
            if (!(to.a instanceof C5174jq2)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.W(null, 125, 1, null);
            to.q = true;
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            KO.f.getClass();
            YQ2.c(to, JO.e, interfaceC3431ct1);
            YQ2.c(to, C0842Ic.R, h);
            YQ2.c(to, C0842Ic.S, pw);
            YQ2.c(to, C0842Ic.T, interfaceC9036zI0);
            YQ2.c(to, C0842Ic.U, interfaceC7057rN1);
            YQ2.c(to, C0842Ic.V, hd0);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, C0842Ic.P, interfaceC0543Ff04);
            YQ2.c(to, C0842Ic.Q, interfaceC0543Ff03);
            to.r(true);
            to.r(false);
            interfaceC0543Ff05 = null;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0946Jc(interfaceC0543Ff0, interfaceC0216Cb1, interfaceC0543Ff05, interfaceC0543Ff03, interfaceC0543Ff04, i);
        }
    }

    public static final C6445ov2 c(UD0 ud0) {
        AbstractC0530Fc abstractC0530Fc = ud0.W;
        if (abstractC0530Fc != null) {
            return (C6445ov2) abstractC0530Fc;
        }
        EX2.f("Required value was null.");
        throw null;
    }
}
