package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: ev1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3940ev1 {
    public static final float a = 68;

    public static final void a(C1854Rv0 c1854Rv0, String str, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 b;
        long j;
        to.d0(100613173);
        if ((i & 14) == 0) {
            i2 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.e(LZ2.f(c9113zb1, AbstractC6304oM1.b(16)), false, null, null, interfaceC0439Ef0, 7), 10, 6);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, a2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n2);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 f = LZ2.f(d.l(c9113zb1, 48), AbstractC6304oM1.a);
            if (JZ2.i()) {
                b = JZ2.g(c9113zb1, EnumC6528pG.Q, 999);
            } else {
                C1589Ph.a.a();
                b = androidx.compose.foundation.a.b(c9113zb1, C1589Ph.c().i, PO2.a);
            }
            InterfaceC0216Cb1 k = f.k(b);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i5 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, k);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, e);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            if (JZ2.i()) {
                j = AbstractC2772aG.c();
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().k;
            }
            AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 24), j, to, (i3 & 14) | 432, 0);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, 4));
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, (i3 >> 3) & 14, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2475Xu1(c1854Rv0, str, interfaceC0439Ef0, i, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x02b5, code lost:
    
        if (r4 == r3) goto L94;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(boolean z, InterfaceC0959Jf0 interfaceC0959Jf0, boolean z2, TO to, int i) {
        int i2;
        EnumC2163Uu1 enumC2163Uu1;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        boolean z3;
        float f;
        C0767Hj0 c0767Hj0;
        C9113zb1 c9113zb1;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        boolean z4;
        boolean z5;
        boolean z6;
        C0767Hj0 c0767Hj02;
        InterfaceC1367Nd1 interfaceC1367Nd16;
        EnumC2163Uu1 enumC2163Uu12;
        InterfaceC1367Nd1 interfaceC1367Nd17;
        InterfaceC1367Nd1 interfaceC1367Nd18;
        InterfaceC1367Nd1 interfaceC1367Nd19;
        C9113zb1 c9113zb12;
        C0767Hj0 c0767Hj03;
        boolean z7;
        to.d0(115205884);
        if ((i & 14) == 0) {
            i2 = i | (to.h(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
            z6 = z2;
        } else {
            to.b0(-251238499);
            Object Q = to.Q();
            C0767Hj0 c0767Hj04 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == c0767Hj04) {
                Q = AbstractC6217o03.g(EnumC2163Uu1.P, c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(-251236404, to, false);
            if (k == c0767Hj04) {
                k = AbstractC6217o03.g("", c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-251234804, to, false);
            if (k2 == c0767Hj04) {
                k2 = AbstractC6217o03.g("", c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-251233073, to, false);
            if (k3 == c0767Hj04) {
                k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-251231328, to, false);
            if (k4 == c0767Hj04) {
                k4 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) k4;
            to.r(false);
            C9113zb1 c9113zb13 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb13, 1.0f);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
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
            YQ2.c(to, JO.f, a2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            EnumC2163Uu1 enumC2163Uu13 = (EnumC2163Uu1) interfaceC1367Nd110.getValue();
            EnumC2163Uu1 enumC2163Uu14 = EnumC2163Uu1.P;
            String g = p13.g((enumC2163Uu13 != enumC2163Uu14 || c(interfaceC1367Nd113)) ? ((EnumC2163Uu1) interfaceC1367Nd110.getValue()) == enumC2163Uu14 ? R.string.settings_safety_applock_new_pin_again : !c(interfaceC1367Nd113) ? R.string.settings_safety_applock_new_password : R.string.settings_safety_applock_new_password_again : R.string.settings_safety_applock_new_pin, to);
            C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, C3370ce0.T, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I, to, 196608, 0, 64986);
            String g2 = p13.g(((EnumC2163Uu1) AbstractC4244g8.i(c9113zb13, (float) 4, to, interfaceC1367Nd110)) == enumC2163Uu14 ? R.string.settings_safety_applock_new_pin_rule : R.string.settings_safety_applock_new_password_rule, to);
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65018);
            float f2 = 14;
            if (((EnumC2163Uu1) AbstractC4244g8.i(c9113zb13, f2, to, interfaceC1367Nd110)) == enumC2163Uu14) {
                to.b0(1837860419);
                e((c(interfaceC1367Nd113) ? (String) interfaceC1367Nd112.getValue() : (String) interfaceC1367Nd111.getValue()).length(), ((Boolean) interfaceC1367Nd113.getValue()).booleanValue() ? ((String) interfaceC1367Nd111.getValue()).length() : 6, ((EnumC2267Vu1) interfaceC1367Nd114.getValue()) != null, to, 0);
                EnumC2267Vu1 enumC2267Vu1 = (EnumC2267Vu1) AbstractC4244g8.i(c9113zb13, 10, to, interfaceC1367Nd114);
                to.b0(-910539965);
                if (enumC2267Vu1 != null) {
                    g(enumC2267Vu1, to, 0);
                }
                to.r(false);
                AbstractC8216w03.a(to, d.f(c9113zb13, 12));
                boolean z8 = !z;
                to.b0(-910534990);
                boolean z9 = (i3 & 112) == 32;
                Object Q2 = to.Q();
                if (z9) {
                    c0767Hj02 = c0767Hj04;
                } else {
                    c0767Hj02 = c0767Hj04;
                }
                Q2 = new C5926mr(interfaceC1367Nd114, interfaceC1367Nd113, interfaceC1367Nd111, interfaceC1367Nd112, interfaceC0959Jf0, interfaceC1367Nd110, 4);
                to.l0(Q2);
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q2;
                Object k5 = AbstractC2628Zg2.k(-910523878, to, false);
                if (k5 == c0767Hj02) {
                    interfaceC1367Nd16 = interfaceC1367Nd114;
                    enumC2163Uu12 = enumC2163Uu14;
                    interfaceC1367Nd17 = interfaceC1367Nd113;
                    interfaceC1367Nd18 = interfaceC1367Nd111;
                    interfaceC1367Nd19 = interfaceC1367Nd112;
                    k5 = new C3381ch(interfaceC1367Nd17, interfaceC1367Nd19, interfaceC1367Nd18, 1);
                    to.l0(k5);
                } else {
                    interfaceC1367Nd16 = interfaceC1367Nd114;
                    enumC2163Uu12 = enumC2163Uu14;
                    interfaceC1367Nd17 = interfaceC1367Nd113;
                    interfaceC1367Nd18 = interfaceC1367Nd111;
                    interfaceC1367Nd19 = interfaceC1367Nd112;
                }
                to.r(false);
                C0767Hj0 c0767Hj05 = c0767Hj02;
                interfaceC1367Nd12 = interfaceC1367Nd17;
                interfaceC1367Nd14 = interfaceC1367Nd19;
                enumC2163Uu1 = enumC2163Uu12;
                f(z8, interfaceC0543Ff0, (InterfaceC0439Ef0) k5, null, to, 384, 8);
                if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                    interfaceC1367Nd13 = interfaceC1367Nd18;
                    c9113zb12 = c9113zb13;
                    interfaceC1367Nd1 = interfaceC1367Nd110;
                    c0767Hj03 = c0767Hj05;
                    z7 = false;
                } else {
                    AbstractC8216w03.a(to, d.f(c9113zb13, f2));
                    boolean z10 = !z && ((String) interfaceC1367Nd18.getValue()).length() >= 4;
                    InterfaceC0216Cb1 d2 = d.d(c9113zb13, 0.86f);
                    to.b0(-910517251);
                    Object Q3 = to.Q();
                    if (Q3 == c0767Hj05) {
                        Q3 = new C2579Yu1(interfaceC1367Nd18, interfaceC1367Nd110, interfaceC1367Nd16, interfaceC1367Nd12, 0);
                        to.l0(Q3);
                    }
                    to.r(false);
                    interfaceC1367Nd13 = interfaceC1367Nd18;
                    c0767Hj03 = c0767Hj05;
                    z7 = false;
                    c9113zb12 = c9113zb13;
                    interfaceC1367Nd1 = interfaceC1367Nd110;
                    AbstractC6028nG.c((InterfaceC0439Ef0) Q3, d2, z10, null, null, null, null, null, null, GN.b, to, 805306422, 504);
                }
                to.r(z7);
                z4 = z7;
                interfaceC1367Nd15 = interfaceC1367Nd16;
                c0767Hj0 = c0767Hj03;
                c9113zb1 = c9113zb12;
            } else {
                enumC2163Uu1 = enumC2163Uu14;
                interfaceC1367Nd1 = interfaceC1367Nd110;
                interfaceC1367Nd12 = interfaceC1367Nd113;
                interfaceC1367Nd13 = interfaceC1367Nd111;
                interfaceC1367Nd14 = interfaceC1367Nd112;
                to.b0(1838989780);
                String str = c(interfaceC1367Nd12) ? (String) interfaceC1367Nd14.getValue() : (String) interfaceC1367Nd13.getValue();
                C4923iq1 c4923iq1 = new C4923iq1();
                C6013nC0 c6013nC0 = new C6013nC0(0, null, 7, 0, 123);
                InterfaceC0216Cb1 d3 = d.d(c9113zb13, 0.86f);
                to.b0(-910506098);
                Object Q4 = to.Q();
                if (Q4 == c0767Hj04) {
                    Q4 = new C2683Zu1(interfaceC1367Nd114, interfaceC1367Nd12, interfaceC1367Nd14, interfaceC1367Nd13, 0);
                    to.l0(Q4);
                }
                to.r(false);
                AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q4, d3, false, false, null, null, null, null, null, null, null, null, false, c4923iq1, c6013nC0, null, true, 0, 0, null, null, to, 432, 12779520, 0, 4014072);
                EnumC2267Vu1 enumC2267Vu12 = (EnumC2267Vu1) AbstractC4244g8.i(c9113zb13, 8, to, interfaceC1367Nd114);
                to.b0(-910493437);
                if (enumC2267Vu12 != null) {
                    g(enumC2267Vu12, to, 0);
                }
                to.r(false);
                AbstractC8216w03.a(to, d.f(c9113zb13, 12));
                if (z || (!((Boolean) interfaceC1367Nd12.getValue()).booleanValue() ? ((String) interfaceC1367Nd13.getValue()).length() > 0 : ((String) interfaceC1367Nd14.getValue()).length() > 0)) {
                    z3 = false;
                    f = 0.86f;
                } else {
                    f = 0.86f;
                    z3 = true;
                }
                InterfaceC0216Cb1 d4 = d.d(c9113zb13, f);
                to.b0(-910489663);
                boolean z11 = (i3 & 112) == 32;
                Object Q5 = to.Q();
                if (z11 || Q5 == c0767Hj04) {
                    Q5 = new C6468p1(interfaceC1367Nd12, interfaceC0959Jf0, interfaceC1367Nd14, interfaceC1367Nd13, interfaceC1367Nd114, interfaceC1367Nd1);
                    to.l0(Q5);
                }
                to.r(false);
                c0767Hj0 = c0767Hj04;
                c9113zb1 = c9113zb13;
                interfaceC1367Nd15 = interfaceC1367Nd114;
                AbstractC6028nG.c((InterfaceC0439Ef0) Q5, d4, z3, null, null, null, null, null, null, GN.c, to, 805306416, 504);
                z4 = false;
                to.r(false);
            }
            to.b0(-910479401);
            InterfaceC1367Nd1 interfaceC1367Nd115 = interfaceC1367Nd1;
            String g3 = p13.g(((EnumC2163Uu1) AbstractC4244g8.i(c9113zb1, (float) 10, to, interfaceC1367Nd115)) == enumC2163Uu1 ? R.string.settings_safety_applock_use_password : R.string.settings_safety_applock_use_pin_instead, to);
            C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            long j = C1589Ph.c().k;
            C6054nM1 c6054nM1 = AbstractC6304oM1.a;
            InterfaceC0216Cb1 f3 = LZ2.f(c9113zb1, c6054nM1);
            boolean z12 = !z;
            to.b0(-910467194);
            Object Q6 = to.Q();
            C0767Hj0 c0767Hj06 = c0767Hj0;
            if (Q6 == c0767Hj06) {
                Q6 = new C2938av1(interfaceC1367Nd115, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd12, interfaceC1367Nd15, 0);
                to.l0(Q6);
            }
            to.r(z4);
            C9113zb1 c9113zb14 = c9113zb1;
            AbstractC2020Tk2.b(g3, a.m(androidx.compose.foundation.a.e(f3, z12, null, null, (InterfaceC0439Ef0) Q6, 6), 8), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to, 0, 0, 65528);
            to.r(false);
            to.b0(-910461585);
            if (c(interfaceC1367Nd12)) {
                String g4 = p13.g(R.string.settings_safety_applock_start_over, to);
                C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                long j2 = C1589Ph.c().q;
                InterfaceC0216Cb1 f4 = LZ2.f(c9113zb14, c6054nM1);
                boolean z13 = !z;
                to.b0(-910453253);
                Object Q7 = to.Q();
                if (Q7 == c0767Hj06) {
                    Q7 = new C2938av1(interfaceC1367Nd115, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd12, interfaceC1367Nd15, 1);
                    to.l0(Q7);
                }
                to.r(false);
                AbstractC2020Tk2.b(g4, a.m(androidx.compose.foundation.a.e(f4, z13, null, null, (InterfaceC0439Ef0) Q7, 6), 8), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to, 0, 0, 65528);
                z5 = false;
            } else {
                z5 = false;
            }
            to.r(z5);
            to.r(true);
            z6 = true;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new DG(z, interfaceC0959Jf0, z6, i, 1);
        }
    }

    public static final boolean c(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z2, C5802mM c5802mM, TO to, int i, int i2) {
        int i3;
        boolean z3;
        boolean z4;
        to.d0(611629503);
        if ((i & 14) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            z3 = z2;
            i3 |= to.h(z3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            if ((i & 7168) == 0) {
                i3 |= to.i(c5802mM) ? 2048 : 1024;
            }
            if ((i3 & 5851) == 1170 || !to.F()) {
                z4 = i4 == 0 ? false : z3;
                InterfaceC0216Cb1 interfaceC0216Cb1 = C9113zb1.b;
                InterfaceC0216Cb1 l = d.l(interfaceC0216Cb1, a);
                C6054nM1 c6054nM1 = AbstractC6304oM1.a;
                InterfaceC0216Cb1 f = LZ2.f(l, c6054nM1);
                if (!z4) {
                    if (JZ2.i()) {
                        interfaceC0216Cb1 = JZ2.g(interfaceC0216Cb1, EnumC6528pG.Q, 999);
                    } else {
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        InterfaceC0216Cb1 b = androidx.compose.foundation.a.b(interfaceC0216Cb1, C1589Ph.c().i, PO2.a);
                        c1589Ph.a();
                        interfaceC0216Cb1 = BX2.c(1, C1589Ph.c().j, b, c6054nM1);
                    }
                }
                InterfaceC0216Cb1 e = androidx.compose.foundation.a.e(f.k(interfaceC0216Cb1), z, null, null, interfaceC0439Ef0, 6);
                I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
                int i5 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, e);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                if (to.a instanceof InterfaceC1693Qh) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, e2);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to, i5, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                AbstractC3830eU.m((i3 >> 9) & 14, c5802mM, to, true);
            } else {
                to.V();
                z4 = z3;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C9097zX1(z, interfaceC0439Ef0, z4, c5802mM, i, i2);
                return;
            }
            return;
        }
        z3 = z2;
        if ((i & 7168) == 0) {
        }
        if ((i3 & 5851) == 1170) {
        }
        if (i4 == 0) {
        }
        InterfaceC0216Cb1 interfaceC0216Cb12 = C9113zb1.b;
        InterfaceC0216Cb1 l2 = d.l(interfaceC0216Cb12, a);
        C6054nM1 c6054nM12 = AbstractC6304oM1.a;
        InterfaceC0216Cb1 f2 = LZ2.f(l2, c6054nM12);
        if (!z4) {
        }
        InterfaceC0216Cb1 e3 = androidx.compose.foundation.a.e(f2.k(interfaceC0216Cb12), z, null, null, interfaceC0439Ef0, 6);
        I61 e22 = AbstractC5426kr.e(C7363sb1.S, false);
        int i52 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, e3);
        KO.f.getClass();
        C0995Jo0 c0995Jo02 = JO.b;
        if (to.a instanceof InterfaceC1693Qh) {
        }
    }

    public static final void e(int i, int i2, boolean z, TO to, int i3) {
        int i4;
        long j;
        to.d0(-1161533578);
        if ((i3 & 14) == 0) {
            i4 = (to.e(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 112) == 0) {
            i4 |= to.e(i2) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i4 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i4 & 731) == 146 && to.F()) {
            to.V();
        } else {
            int max = (4 > i2 || i2 >= 7) ? Math.max(4, i) : i2;
            float f = 14;
            C2525Yh g = AbstractC3385ci.g(f);
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(g, c2553Yo, to, 54);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            to.b0(241103669);
            int i6 = 0;
            while (true) {
                if (i6 >= max) {
                    break;
                }
                boolean z2 = i6 < i;
                if (z) {
                    C1589Ph.a.a();
                    j = C1589Ph.c().o;
                } else if (!z2) {
                    C1589Ph.a.a();
                    j = C1589Ph.c().j;
                } else if (JZ2.i()) {
                    j = AbstractC2772aG.c();
                } else {
                    C1589Ph.a.a();
                    j = C1589Ph.c().k;
                }
                InterfaceC0216Cb1 l = d.l(c9113zb1, f);
                C6054nM1 c6054nM1 = AbstractC6304oM1.a;
                AbstractC5426kr.a(LZ2.f(l, c6054nM1).k(z2 ? androidx.compose.foundation.a.b(c9113zb1, j, PO2.a) : BX2.c(2, j, c9113zb1, c6054nM1)), to, 0);
                i6++;
            }
            to.r(false);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3189bv1(i, i2, i3, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i, int i2) {
        int i3;
        InterfaceC0959Jf0 interfaceC0959Jf02;
        int i4;
        boolean z2;
        InterfaceC0959Jf0 interfaceC0959Jf03;
        boolean z3;
        to.d0(843778172);
        if ((i & 14) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            interfaceC0959Jf02 = interfaceC0959Jf0;
            i3 |= to.i(interfaceC0959Jf02) ? 2048 : 1024;
            i4 = i3;
            if ((i4 & 5851) == 1170 || !to.F()) {
                InterfaceC0959Jf0 interfaceC0959Jf04 = i5 == 0 ? null : interfaceC0959Jf02;
                List m = TK.m("123", "456", "789");
                C2525Yh g = AbstractC3385ci.g(12);
                C2449Xo c2449Xo = C7363sb1.b0;
                C9113zb1 c9113zb1 = C9113zb1.b;
                C7547tL a2 = AbstractC7047rL.a(g, c2449Xo, to, 54);
                int i6 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                z2 = to.a instanceof InterfaceC1693Qh;
                if (z2) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, a2);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                    AbstractC4244g8.n(i6, to, i6, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                to.b0(-1754155767);
                Iterator it = m.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    C0767Hj0 c0767Hj0 = OO.a;
                    if (hasNext) {
                        String str = (String) it.next();
                        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(18), C7363sb1.X, to, 6);
                        int i7 = to.P;
                        InterfaceC3431ct1 n2 = to.n();
                        InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo02 = JO.b;
                        if (!z2) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        C9113zb1 c9113zb12 = c9113zb1;
                        if (to.O) {
                            to.m(c0995Jo02);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to, JO.f, b);
                        YQ2.c(to, JO.e, n2);
                        C6060nO c6060nO2 = JO.g;
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                            AbstractC4244g8.n(i7, to, i7, c6060nO2);
                        }
                        YQ2.c(to, JO.d, h2);
                        to.b0(-1014023037);
                        int i8 = 0;
                        while (i8 < str.length()) {
                            char charAt = str.charAt(i8);
                            to.b0(-55831332);
                            boolean z4 = (i4 & 112) == 32;
                            Object I = to.I();
                            if ((I instanceof Character) && charAt == ((Character) I).charValue()) {
                                z3 = false;
                            } else {
                                to.m0(Character.valueOf(charAt));
                                z3 = true;
                            }
                            boolean z5 = z4 | z3;
                            Object Q = to.Q();
                            if (z5 || Q == c0767Hj0) {
                                Q = new C3439cv1(interfaceC0543Ff0, charAt);
                                to.l0(Q);
                            }
                            to.r(false);
                            d(z, (InterfaceC0439Ef0) Q, false, AbstractC1416Np2.o(1506666949, to, new C3689dv1(charAt)), to, (i4 & 14) | 3072, 4);
                            i8++;
                            str = str;
                            c0767Hj0 = c0767Hj0;
                        }
                        to.r(false);
                        to.r(true);
                        c9113zb1 = c9113zb12;
                    } else {
                        C9113zb1 c9113zb13 = c9113zb1;
                        to.r(false);
                        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(18), C7363sb1.Y, to, 54);
                        int i9 = to.P;
                        InterfaceC3431ct1 n3 = to.n();
                        InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb13);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo03 = JO.b;
                        if (!z2) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c0995Jo03);
                        } else {
                            to.o0();
                        }
                        C6060nO c6060nO3 = JO.f;
                        YQ2.c(to, c6060nO3, b2);
                        C6060nO c6060nO4 = JO.e;
                        YQ2.c(to, c6060nO4, n3);
                        C6060nO c6060nO5 = JO.g;
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                            AbstractC4244g8.n(i9, to, i9, c6060nO5);
                        }
                        C6060nO c6060nO6 = JO.d;
                        YQ2.c(to, c6060nO6, h3);
                        InterfaceC0216Cb1 l = d.l(c9113zb13, a);
                        I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                        int i10 = to.P;
                        InterfaceC3431ct1 n4 = to.n();
                        InterfaceC0216Cb1 h4 = CP0.h(to, l);
                        if (!z2) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c0995Jo03);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to, c6060nO3, e);
                        YQ2.c(to, c6060nO4, n4);
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                            AbstractC4244g8.n(i10, to, i10, c6060nO5);
                        }
                        YQ2.c(to, c6060nO6, h4);
                        to.b0(-1014013321);
                        if (interfaceC0959Jf04 != null) {
                            interfaceC0959Jf04.j(to, Integer.valueOf((i4 >> 9) & 14));
                        }
                        to.r(false);
                        to.r(true);
                        to.b0(1048088224);
                        boolean z6 = (i4 & 112) == 32;
                        Object Q2 = to.Q();
                        if (z6 || Q2 == c0767Hj0) {
                            Q2 = new C4475h3(17, interfaceC0543Ff0);
                            to.l0(Q2);
                        }
                        to.r(false);
                        int i11 = i4 & 14;
                        d(z, (InterfaceC0439Ef0) Q2, false, GN.a, to, i11 | 3072, 4);
                        d(z, interfaceC0439Ef0, true, AbstractC1416Np2.o(1450628905, to, new C4909in(p13.g(R.string.settings_safety_applock_pad_delete, to), 18)), to, i11 | 3456 | ((i4 >> 3) & 112), 0);
                        to.r(true);
                        to.r(true);
                        interfaceC0959Jf03 = interfaceC0959Jf04;
                    }
                }
            } else {
                to.V();
                interfaceC0959Jf03 = interfaceC0959Jf02;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C4992j70(z, interfaceC0543Ff0, interfaceC0439Ef0, interfaceC0959Jf03, i, i2);
                return;
            }
            return;
        }
        interfaceC0959Jf02 = interfaceC0959Jf0;
        i4 = i3;
        if ((i4 & 5851) == 1170) {
        }
        if (i5 == 0) {
        }
        List m2 = TK.m("123", "456", "789");
        C2525Yh g2 = AbstractC3385ci.g(12);
        C2449Xo c2449Xo2 = C7363sb1.b0;
        C9113zb1 c9113zb14 = C9113zb1.b;
        C7547tL a22 = AbstractC7047rL.a(g2, c2449Xo2, to, 54);
        int i62 = to.P;
        InterfaceC3431ct1 n5 = to.n();
        InterfaceC0216Cb1 h5 = CP0.h(to, c9113zb14);
        KO.f.getClass();
        C0995Jo0 c0995Jo04 = JO.b;
        z2 = to.a instanceof InterfaceC1693Qh;
        if (z2) {
        }
    }

    public static final void g(EnumC2267Vu1 enumC2267Vu1, TO to, int i) {
        int i2;
        int i3;
        to.d0(1731271576);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC2267Vu1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            int ordinal = enumC2267Vu1.ordinal();
            if (ordinal == 0) {
                i3 = R.string.settings_safety_applock_problem_short;
            } else if (ordinal == 1) {
                i3 = R.string.settings_safety_applock_problem_long;
            } else if (ordinal == 2) {
                i3 = R.string.settings_safety_applock_problem_digits;
            } else if (ordinal == 3) {
                i3 = R.string.settings_safety_applock_problem_simple;
            } else {
                if (ordinal != 4) {
                    throw new RuntimeException();
                }
                i3 = R.string.settings_safety_applock_problem_mismatch;
            }
            String g = p13.g(i3, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I, to, 0, 0, 65018);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(enumC2267Vu1, i, 16);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        if (defpackage.AbstractC1564Pa2.r0(r9).size() == 1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00cd, code lost:
    
        if (r9.equals(java.util.Collections.singleton(-1)) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        Iterable iterable;
        String str = (String) interfaceC1367Nd1.getValue();
        int ordinal = ((EnumC2163Uu1) interfaceC1367Nd12.getValue()).ordinal();
        EnumC2267Vu1 enumC2267Vu1 = EnumC2267Vu1.Q;
        EnumC2267Vu1 enumC2267Vu12 = EnumC2267Vu1.O;
        EnumC2267Vu1 enumC2267Vu13 = EnumC2267Vu1.N;
        if (ordinal == 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 < str.length()) {
                    char charAt = str.charAt(i2);
                    if (!('0' <= charAt && charAt < ':')) {
                        enumC2267Vu1 = EnumC2267Vu1.P;
                        break;
                    }
                    i2++;
                } else if (str.length() >= 4) {
                    if (str.length() <= 6) {
                        if (str.length() >= 2 && AbstractC1564Pa2.r0(str).size() != 1) {
                            int length = str.length() - 1;
                            if (length < 1) {
                                iterable = H30.N;
                            } else {
                                ArrayList arrayList = new ArrayList(length);
                                while (i < length) {
                                    char charAt2 = str.charAt(i);
                                    i++;
                                    arrayList.add(Integer.valueOf(str.charAt(i) - charAt2));
                                }
                                iterable = arrayList;
                            }
                            Set t0 = SK.t0(iterable);
                            if (!t0.equals(Collections.singleton(1))) {
                            }
                        }
                    }
                }
            }
        } else {
            if (ordinal != 1) {
                throw new RuntimeException();
            }
            if (str.length() >= 6) {
                if (str.length() <= 64) {
                }
                enumC2267Vu1 = enumC2267Vu12;
            }
            enumC2267Vu1 = enumC2267Vu13;
        }
        interfaceC1367Nd13.setValue(enumC2267Vu1);
        if (((EnumC2267Vu1) interfaceC1367Nd13.getValue()) == null) {
            interfaceC1367Nd14.setValue(Boolean.TRUE);
        }
    }

    public static final void i(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        if (TX2.b((String) interfaceC1367Nd1.getValue(), (String) interfaceC1367Nd12.getValue())) {
            interfaceC0959Jf0.j((String) interfaceC1367Nd12.getValue(), (EnumC2163Uu1) interfaceC1367Nd14.getValue());
        } else {
            interfaceC1367Nd13.setValue(EnumC2267Vu1.R);
            interfaceC1367Nd1.setValue("");
        }
    }

    public static final void j(int i, TO to, String str) {
        int i2;
        long j;
        to.d0(-137285626);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            long e = UO2.e(26);
            C3370ce0 c3370ce0 = C3370ce0.T;
            if (JZ2.i()) {
                j = AbstractC2772aG.d();
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().p;
            }
            AbstractC2020Tk2.b(str, null, j, e, null, c3370ce0, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, (i2 & 14) | 199680, 0, 131026);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 9);
        }
    }
}
