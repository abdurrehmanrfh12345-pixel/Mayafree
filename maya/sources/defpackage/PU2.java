package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* loaded from: classes.dex */
public abstract class PU2 {
    public static final void a(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        to.d0(-361453782);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            z2 = z;
        } else if ((i & 6) == 0) {
            z2 = z;
            i3 = i | (to.h(z) ? 4 : 2);
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.g(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && to.F()) {
            to.V();
            z3 = z2;
        } else {
            z3 = i4 == 0 ? z2 : true;
            InterfaceC1367Nd1 m = AbstractC6217o03.m(interfaceC0439Ef0, to);
            to.c0(-971159753);
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = new C8409wn(m, z3);
                to.l0(Q);
            }
            C8409wn c8409wn = (C8409wn) Q;
            to.r(false);
            to.c0(-971159481);
            boolean g = to.g(c8409wn) | to.h(z3);
            Object Q2 = to.Q();
            if (g || Q2 == obj) {
                Q2 = new C7909un(c8409wn, z3);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC6793qJ2.i((InterfaceC0439Ef0) Q2, to);
            C4061fP c4061fP = AbstractC7298sL0.a;
            to.c0(-2068013981);
            InterfaceC3892ej1 interfaceC3892ej1 = (InterfaceC3892ej1) to.l(AbstractC7298sL0.a);
            to.c0(1680121597);
            if (interfaceC3892ej1 == null) {
                interfaceC3892ej1 = (InterfaceC3892ej1) XT1.g(XT1.j(XT1.h((View) to.l(AndroidCompositionLocals_androidKt.f), C7686tt2.V), C7686tt2.W));
            }
            to.r(false);
            if (interfaceC3892ej1 == null) {
                Object obj2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
                while (true) {
                    if (!(obj2 instanceof ContextWrapper)) {
                        obj2 = null;
                        break;
                    } else if (obj2 instanceof InterfaceC3892ej1) {
                        break;
                    } else {
                        obj2 = ((ContextWrapper) obj2).getBaseContext();
                    }
                }
                interfaceC3892ej1 = (InterfaceC3892ej1) obj2;
            }
            to.r(false);
            if (interfaceC3892ej1 == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString());
            }
            Object a = interfaceC3892ej1.a();
            Object obj3 = (InterfaceC9036zI0) to.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            to.c0(-971159120);
            boolean g2 = to.g(a) | to.g(obj3) | to.g(c8409wn);
            Object Q3 = to.Q();
            if (g2 || Q3 == obj) {
                Object a1 = new A1(a, obj3, c8409wn, 4, false);
                to.l0(a1);
                Q3 = a1;
            }
            to.r(false);
            AbstractC6793qJ2.c(obj3, a, (InterfaceC0543Ff0) Q3, to);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8159vn(z3, interfaceC0439Ef0, i, i2, 0);
        }
    }

    public static C4109fb b(int i, int i2, int i3) {
        C4298gL1 c4298gL1 = C6048nL.c;
        HS2.j(i3);
        return new C4109fb(AbstractC1885Sd.b(i, i2, i3, true, c4298gL1));
    }

    public static final ExtractedText c(C0669Gk2 c0669Gk2) {
        ExtractedText extractedText = new ExtractedText();
        String str = c0669Gk2.a.N;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = c0669Gk2.b;
        extractedText.selectionStart = C4904il2.e(j);
        extractedText.selectionEnd = C4904il2.d(j);
        extractedText.flags = !AbstractC1564Pa2.y(c0669Gk2.a.N, '\n') ? 1 : 0;
        return extractedText;
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
