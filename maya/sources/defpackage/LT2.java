package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import java.util.List;

/* loaded from: classes.dex */
public abstract class LT2 {
    public static final void a(int i, TO to) {
        to.d0(-352775339);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            R03.b(null, false, 0.0f, 0.0f, null, JN.a, to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 7);
        }
    }

    public static final void b(String str, String str2, TO to, int i) {
        int i2;
        to.d0(980516892);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C1589Ph.a.a();
            AbstractC6028nG.f(a.q(d.d(C9113zb1.b, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), AbstractC6304oM1.b(18), HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(636229160, to, new C8902yl0(str, 3, str2)), to, 196614);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new EG0(i, 6, str, str2);
        }
    }

    public static final long c(C7032rH0 c7032rH0, WF1 wf1, WF1 wf12, int i) {
        long f = f(c7032rH0, wf1, i);
        if (C4904il2.b(f)) {
            return C4904il2.b;
        }
        long f2 = f(c7032rH0, wf12, i);
        if (C4904il2.b(f2)) {
            return C4904il2.b;
        }
        int i2 = (int) (f >> 32);
        int i3 = (int) (f2 & 4294967295L);
        return JO2.a(Math.min(i2, i2), Math.max(i3, i3));
    }

    public static final boolean d(C2332Wk2 c2332Wk2, int i) {
        int f = c2332Wk2.f(i);
        if (i == c2332Wk2.i(f) || i == c2332Wk2.e(f, false)) {
            if (c2332Wk2.j(i) == c2332Wk2.a(i)) {
                return false;
            }
        } else if (c2332Wk2.a(i) == c2332Wk2.a(i - 1)) {
            return false;
        }
        return true;
    }

    public static final int e(C2091Uc1 c2091Uc1, long j, InterfaceC5194jv2 interfaceC5194jv2) {
        float f = interfaceC5194jv2 != null ? interfaceC5194jv2.f() : 0.0f;
        int c = c2091Uc1.c(C7891ui1.f(j));
        if (C7891ui1.f(j) < c2091Uc1.d(c) - f || C7891ui1.f(j) > c2091Uc1.b(c) + f || C7891ui1.e(j) < (-f) || C7891ui1.e(j) > c2091Uc1.d + f) {
            return -1;
        }
        return c;
    }

    public static final long f(C7032rH0 c7032rH0, WF1 wf1, int i) {
        C2332Wk2 c2332Wk2;
        C2436Xk2 d = c7032rH0.d();
        C2091Uc1 c2091Uc1 = (d == null || (c2332Wk2 = d.a) == null) ? null : c2332Wk2.b;
        GD0 c = c7032rH0.c();
        return (c2091Uc1 == null || c == null) ? C4904il2.b : c2091Uc1.f(wf1.l(c.v(0L)), i, C1779Rc1.b0);
    }

    public static final boolean g(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean h(int i) {
        return Character.isWhitespace(i) || i == 160;
    }

    public static final boolean i(int i) {
        int type;
        return (!h(i) || (type = Character.getType(i)) == 14 || type == 13 || i == 10) ? false : true;
    }

    public static String j(String str, List list) {
        String g = AbstractC1815Rl1.g("Is phone pe '", str, "' naam ka koi app nahi mila.");
        String g2 = AbstractC1815Rl1.g("User se bolo: wo app khud ek baar khol ke dikha do. Jab wo screen pe aa jaye tab remember_app_name(spoken_name=\"", str, "\") chalao — main jo app samne hogi usko hamesha ke liye is naam se yaad rakh lungi, aur agli baar seedha khul jayegi.");
        return list.isEmpty() ? AbstractC3830eU.j(g, " Ho sakta hai us app ka asli naam ya package alag ho. ", g2) : AbstractC6454oy.g(AbstractC8232w42.h(g, " Milte-julte ye hain: ", SK.R(list, ", ", null, null, C2085Ub.c0, 30), ". Pehle user se pucho ki inme se koi hai kya — haan bole to remember_app_name(spoken_name=\"", str), "\", app=\"<naam>\") chalao aur khol do. Agar koi nahi hai, to ", g2);
    }
}
