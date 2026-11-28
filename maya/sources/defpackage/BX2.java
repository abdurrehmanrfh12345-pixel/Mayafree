package defpackage;

import androidx.compose.foundation.BorderModifierNodeElement;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class BX2 {
    public static final C2945ax0 a(C3696dx0 c3696dx0, float f, float f2, C2690Zw0 c2690Zw0, String str, TO to, int i, int i2) {
        return b(c3696dx0, Float.valueOf(f), Float.valueOf(f2), AbstractC7936ut2.a, c2690Zw0, (i2 & 8) != 0 ? "FloatAnimation" : str, to, (i & 1022) | 32768 | ((i << 3) & 458752), 0);
    }

    public static final C2945ax0 b(C3696dx0 c3696dx0, Number number, Number number2, C0897Ip2 c0897Ip2, C2690Zw0 c2690Zw0, String str, TO to, int i, int i2) {
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = new C2945ax0(c3696dx0, number, number2, c0897Ip2, c2690Zw0);
            to.l0(Q);
        }
        C2945ax0 c2945ax0 = (C2945ax0) Q;
        boolean z = true;
        boolean z2 = ((((i & 112) ^ 48) > 32 && to.i(number)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && to.i(number2)) || (i & 384) == 256);
        if ((((57344 & i) ^ 24576) <= 16384 || !to.i(c2690Zw0)) && (i & 24576) != 16384) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object Q2 = to.Q();
        if (z3 || Q2 == c0767Hj0) {
            Q2 = new C6246o8(number, c2945ax0, number2, c2690Zw0, 20);
            to.l0(Q2);
        }
        AbstractC6793qJ2.i((InterfaceC0439Ef0) Q2, to);
        boolean i3 = to.i(c3696dx0);
        Object Q3 = to.Q();
        if (i3 || Q3 == c0767Hj0) {
            Q3 = new C80(7, c3696dx0, c2945ax0);
            to.l0(Q3);
        }
        AbstractC6793qJ2.b(c2945ax0, (InterfaceC0543Ff0) Q3, to);
        return c2945ax0;
    }

    public static final InterfaceC0216Cb1 c(float f, long j, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1) {
        return interfaceC0216Cb1.k(new BorderModifierNodeElement(f, new L62(j), interfaceC5352kY1));
    }

    public static String d(String str, String str2) {
        return AbstractC3830eU.k("msg\u0001", AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), "\u0001", AbstractC1564Pa2.s0(str2).toString());
    }

    public static final C3696dx0 e(int i, TO to, String str) {
        Object Q = to.Q();
        if (Q == OO.a) {
            Q = new C3696dx0();
            to.l0(Q);
        }
        C3696dx0 c3696dx0 = (C3696dx0) Q;
        c3696dx0.a(0, to);
        return c3696dx0;
    }

    public static final long f(float f, long j) {
        return AbstractC7583tU.a(Math.max(0.0f, AbstractC4579hT.b(j) - f), Math.max(0.0f, AbstractC4579hT.c(j) - f));
    }
}
