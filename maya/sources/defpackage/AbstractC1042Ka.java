package defpackage;

import androidx.compose.foundation.layout.d;

/* renamed from: Ka, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1042Ka {
    public static final float a;
    public static final float b;

    static {
        float f = 25;
        a = f;
        b = (f * 2.0f) / 2.4142137f;
    }

    public static final void a(InterfaceC9141zi1 interfaceC9141zi1, InterfaceC0216Cb1 interfaceC0216Cb1, long j, TO to, int i) {
        int i2;
        int i3;
        to.d0(1776202187);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? to.g(interfaceC9141zi1) : to.i(interfaceC9141zi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                i3 = i2 & (-897);
                j = 9205357640488583168L;
            } else {
                to.V();
                i3 = i2 & (-897);
            }
            to.s();
            int i4 = i3 & 14;
            boolean z = i4 == 4 || ((i3 & 8) != 0 && to.i(interfaceC9141zi1));
            Object Q = to.Q();
            if (z || Q == OO.a) {
                Q = new I(interfaceC9141zi1, 7);
                to.l0(Q);
            }
            VS2.c(interfaceC9141zi1, C7363sb1.P, AbstractC1416Np2.o(-1653527038, to, new C0626Ga(j, AbstractC6832qT1.b(interfaceC0216Cb1, false, (InterfaceC0543Ff0) Q), 0)), to, i4 | 432);
        }
        long j2 = j;
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0730Ha(interfaceC9141zi1, interfaceC0216Cb1, j2, i, 0);
        }
    }

    public static final void b(InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i, int i2) {
        int i3;
        to.d0(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i3 & 3) == 2 && to.F()) {
            to.V();
        } else {
            if (i4 != 0) {
                interfaceC0216Cb1 = C9113zb1.b;
            }
            AbstractC8216w03.a(to, CP0.a(d.m(interfaceC0216Cb1, b, a), F1.Q));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0834Ia(interfaceC0216Cb1, i, i2, 0);
        }
    }
}
