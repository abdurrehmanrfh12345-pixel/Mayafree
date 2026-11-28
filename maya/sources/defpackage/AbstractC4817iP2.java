package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.lang.reflect.Method;
import java.util.Set;

/* renamed from: iP2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4817iP2 {
    public static final C7720u12 a = new Object();
    public static final C7970v12 b = new Object();

    public static final void a(EnumC8263wC1 enumC8263wC1, String str, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-1235575677);
        if ((i & 14) == 0) {
            i2 = i | (to.g(enumC8263wC1) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            if (d(enumC8263wC1, to)) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C2440Xl2(enumC8263wC1, str, c9113zb1, i, 0);
                    return;
                }
                return;
            }
            EnumC2336Wl2 f = f(to);
            EnumC2336Wl2 c = AbstractC1508Om2.c(enumC8263wC1);
            to.b0(634985047);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 f2 = LZ2.f(c9113zb1, AbstractC6304oM1.b(C1589Ph.b().O * 18));
            to.b0(634989924);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new C2544Yl2(interfaceC1367Nd1, 0);
                to.l0(Q2);
            }
            to.r(false);
            float f3 = 4;
            InterfaceC0216Cb1 o = a.o(androidx.compose.foundation.a.e(f2, false, null, null, (InterfaceC0439Ef0) Q2, 7), 0.0f, f3, 1);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, b2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            String e = e(c, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            long j = C1589Ph.c().q;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(e, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), false), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65528);
            AbstractC8216w03.a(to, d.p(c9113zb1, f3));
            C1854Rv0 w = M03.w();
            c1589Ph.a();
            AbstractC0699Gs0.a(w, null, d.l(c9113zb1, 14), C1589Ph.c().k, to, 432, 0);
            to.r(true);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                to.b0(635018053);
                Object Q3 = to.Q();
                if (Q3 == c0767Hj0) {
                    Q3 = new C2544Yl2(interfaceC1367Nd1, 1);
                    to.l0(Q3);
                }
                to.r(false);
                AbstractC4072fR2.a(str, c, f, (InterfaceC0439Ef0) Q3, to, ((i3 >> 3) & 14) | 3072);
            }
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C2440Xl2(enumC8263wC1, str, interfaceC0216Cb12, i, 1);
        }
    }

    public static final void b(String str, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        C1727Qp1 c1727Qp1;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-1090740045);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (((i2 | 48) & 91) == 18 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            EnumC2336Wl2 b2 = AbstractC1508Om2.b(str);
            to.b0(25707272);
            if (b2 == EnumC2336Wl2.N) {
                String g = p13.g(R.string.settings_voice_tier_free, to);
                C1589Ph.a.a();
                c1727Qp1 = new C1727Qp1(g, new ZK(C1589Ph.c().n));
            } else if (b2 == EnumC2336Wl2.O) {
                C1589Ph.a.a();
                c1727Qp1 = new C1727Qp1("PRO", new ZK(C1589Ph.c().k));
            } else {
                if (b2 != EnumC2336Wl2.P) {
                    throw new RuntimeException();
                }
                C1589Ph.a.a();
                c1727Qp1 = new C1727Qp1("PRO MAX", new ZK(C1589Ph.c().m));
            }
            to.r(false);
            String str2 = (String) c1727Qp1.N;
            long j = ((ZK) c1727Qp1.O).a;
            C6655pl2 D = C1779Rc1.D();
            float f = 18;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 b3 = androidx.compose.foundation.a.b(LZ2.f(c9113zb1, AbstractC6304oM1.b(C1589Ph.b().O * f)), ZK.b(0.13f, j), PO2.a);
            long b4 = ZK.b(0.35f, j);
            c1589Ph.a();
            AbstractC2020Tk2.b(str2, a.n(BX2.c(1, b4, b3, AbstractC6304oM1.b(C1589Ph.b().O * f)), 7, 2), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to, 0, 0, 65528);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1706Qk0(str, interfaceC0216Cb12, i, 6);
        }
    }

    public static void c(Throwable th, Throwable th2) {
        if (th != th2) {
            Integer num = AbstractC1350Mz0.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = AbstractC7697tw1.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static final boolean d(EnumC8263wC1 enumC8263wC1, TO to) {
        to.b0(1819779851);
        Set set = AbstractC1508Om2.a;
        boolean a2 = AbstractC1508Om2.a(f(to), enumC8263wC1);
        to.r(false);
        return a2;
    }

    public static final String e(EnumC2336Wl2 enumC2336Wl2, TO to) {
        String str;
        to.b0(-339778008);
        C6675pq2 g = g(to);
        int ordinal = enumC2336Wl2.ordinal();
        if (ordinal == 0) {
            str = "";
        } else if (ordinal == 1) {
            str = g.a(new Object[0], R.string.settings_voice_upsell_lock_licensed);
        } else {
            if (ordinal != 2) {
                throw new RuntimeException();
            }
            str = g.a(new Object[0], R.string.settings_voice_upsell_lock_promax);
        }
        to.r(false);
        return str;
    }

    public static final EnumC2336Wl2 f(TO to) {
        to.b0(457241315);
        EnumC2336Wl2 enumC2336Wl2 = (EnumC2336Wl2) AbstractC6217o03.b(C4536hI0.w.r((Context) to.l(AndroidCompositionLocals_androidKt.b)).p, to).getValue();
        to.r(false);
        return enumC2336Wl2;
    }

    public static final C6675pq2 g(TO to) {
        to.b0(-1319583084);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-1101832652);
        boolean g = to.g(context);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            Q = new C6675pq2(context);
            to.l0(Q);
        }
        C6675pq2 c6675pq2 = (C6675pq2) Q;
        to.r(false);
        to.r(false);
        return c6675pq2;
    }
}
