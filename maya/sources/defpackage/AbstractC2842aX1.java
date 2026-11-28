package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: aX1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2842aX1 {
    public static final float a = 110;

    public static final void a(List list, InterfaceC0543Ff0 interfaceC0543Ff0, GR0 gr0, C5926mr c5926mr, TO to, int i) {
        to.d0(388878298);
        float f = 20;
        TY2.a(d.d(C9113zb1.b, 1.0f), null, new C9169zp1(f, 4, f, 24), false, null, null, null, false, new C5480l4(list, c5926mr, gr0, interfaceC0543Ff0, 26), to, 6, 250);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8((Object) list, (Object) interfaceC0543Ff0, (InterfaceC0439Ef0) gr0, (InterfaceC0751Hf0) c5926mr, i, 15);
        }
    }

    public static final void b(String str, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        long j;
        long j2;
        to.d0(-109082216);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 28;
            InterfaceC0216Cb1 n = a.n(d.d(c9113zb1, 1.0f), f, f);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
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
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            String h2 = p13.h(R.string.settings_core_search_no_results, new Object[]{AbstractC1564Pa2.s0(str).toString()}, to);
            C6655pl2 M = JZ2.i() ? C7562tO2.M(17.0f, C3370ce0.W, 0.0f) : C1779Rc1.z();
            if (JZ2.i()) {
                j = AbstractC2772aG.d();
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().p;
            }
            AbstractC2020Tk2.b(h2, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, M, to, 0, 0, 65530);
            String h3 = IB0.h(c9113zb1, 6, to, R.string.settings_core_search_no_results_hint, to);
            C6655pl2 M2 = JZ2.i() ? C7562tO2.M(13.0f, C3370ce0.U, 0.0f) : C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            if (JZ2.i()) {
                j2 = AbstractC2772aG.e();
            } else {
                C1589Ph.a.a();
                j2 = C1589Ph.c().q;
            }
            AbstractC2020Tk2.b(h3, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, M2, to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, 18));
            AbstractC6028nG.c(interfaceC0439Ef0, null, false, null, null, null, null, null, null, RN.h, to, ((i2 >> 3) & 14) | 805306368, 510);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C9080zT0(str, interfaceC0439Ef0, i, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        float f;
        InterfaceC0216Cb1 c;
        long j;
        long j2;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        to.d0(1573541953);
        if ((i & 14) == 0) {
            i3 = i | (to.i(interfaceC0439Ef0) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? 32 : 16;
            if ((i3 & 91) == 18 || !to.F()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                InterfaceC0216Cb1 interfaceC0216Cb14 = i4 == 0 ? c9113zb1 : interfaceC0216Cb12;
                String g = p13.g(R.string.settings_core_search_hint, to);
                if (JZ2.i()) {
                    C1589Ph.a.a();
                    f = 20 * C1589Ph.b().O;
                } else {
                    f = 18;
                }
                C6054nM1 b = AbstractC6304oM1.b(f);
                InterfaceC0216Cb1 h = d.h(d.d(interfaceC0216Cb14, 1.0f), 50, 0.0f, 2);
                if (JZ2.i()) {
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(c9113zb1, C1589Ph.c().i, b);
                    c1589Ph.a();
                    c = BX2.c(1, C1589Ph.c().j, b2, b);
                } else {
                    c = JZ2.g(c9113zb1, EnumC6528pG.S, 18);
                }
                InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.e(h.k(c), false, g, new JL1(0), interfaceC0439Ef0, 1), 16, 12);
                C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                int i5 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, n);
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
                YQ2.c(to, JO.f, b3);
                YQ2.c(to, JO.e, n2);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to, i5, c6060nO);
                }
                YQ2.c(to, JO.d, h2);
                C1854Rv0 e = IY2.e();
                if (JZ2.i()) {
                    j = AbstractC2772aG.e();
                } else {
                    C1589Ph.a.a();
                    j = C1589Ph.c().q;
                }
                AbstractC0699Gs0.a(e, null, d.l(c9113zb1, 20), j, to, 432, 0);
                AbstractC8216w03.a(to, d.p(c9113zb1, 10));
                C6655pl2 M = JZ2.i() ? C7562tO2.M(15.0f, C3370ce0.U, 0.0f) : C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                if (JZ2.i()) {
                    j2 = AbstractC2772aG.e();
                } else {
                    C1589Ph.a.a();
                    j2 = C1589Ph.c().q;
                }
                AbstractC2020Tk2.b(g, null, j2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, M, to, 0, 3120, 55290);
                to.r(true);
                interfaceC0216Cb13 = interfaceC0216Cb14;
            } else {
                to.V();
                interfaceC0216Cb13 = interfaceC0216Cb12;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C2237Vn(interfaceC0439Ef0, interfaceC0216Cb13, i, i2, 6);
                return;
            }
            return;
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        if ((i3 & 91) == 18) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (i4 == 0) {
        }
        String g2 = p13.g(R.string.settings_core_search_hint, to);
        if (JZ2.i()) {
        }
        C6054nM1 b4 = AbstractC6304oM1.b(f);
        InterfaceC0216Cb1 h3 = d.h(d.d(interfaceC0216Cb14, 1.0f), 50, 0.0f, 2);
        if (JZ2.i()) {
        }
        InterfaceC0216Cb1 n3 = a.n(androidx.compose.foundation.a.e(h3.k(c), false, g2, new JL1(0), interfaceC0439Ef0, 1), 16, 12);
        C8803yM1 b32 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
        int i52 = to.P;
        InterfaceC3431ct1 n22 = to.n();
        InterfaceC0216Cb1 h22 = CP0.h(to, n3);
        KO.f.getClass();
        C0995Jo0 c0995Jo02 = JO.b;
        if (to.a instanceof InterfaceC1693Qh) {
        }
    }

    public static final void d(boolean z, BU0 bu0, BU0 bu02, TO to, int i) {
        int i2;
        C5802mM o;
        boolean z2;
        boolean z3;
        TO to2;
        boolean z4;
        to.d0(663774075);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(bu0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(bu02) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, FL1.Y, to, 3080, 6);
            InterfaceC1367Nd1 b = AbstractC6217o03.b(RQ1.c, to);
            to.b0(1639259269);
            Object Q2 = to.Q();
            if (Q2 == obj) {
                Q2 = AbstractC5717m03.i(0);
                to.l0(Q2);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) Q2;
            Object k = AbstractC2628Zg2.k(1639260999, to, false);
            H30 h30 = H30.N;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (k == obj) {
                k = AbstractC6217o03.g(h30, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1639263744, to, false);
            I30 i30 = I30.N;
            if (k2 == obj) {
                k2 = AbstractC6217o03.g(i30, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(1639266343, to, false);
            if (k3 == obj) {
                k3 = AbstractC6217o03.g(i30, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(1639269114, to, false);
            if (k4 == obj) {
                k4 = AbstractC6217o03.g(h30, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            to.r(false);
            InterfaceC1367Nd1 b2 = AbstractC6217o03.b(C4536hI0.w.r(context).p, to);
            to.b0(1639274465);
            Object Q3 = to.Q();
            if (Q3 == obj) {
                Q3 = new C1466Oc0();
                to.l0(Q3);
            }
            C1466Oc0 c1466Oc0 = (C1466Oc0) Q3;
            to.r(false);
            I62 i62 = (I62) to.l(AbstractC3560dP.n);
            AbstractC6793qJ2.e(to, new NW1(context, null), Integer.valueOf(c2663Zp1.h()));
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            AbstractC6793qJ2.e(to, new PW1(null, interfaceC1367Nd15, context), c0589Fq2);
            InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AbstractC7048rL0.a);
            AS as = (AS) interfaceC7329sT;
            AbstractC6793qJ2.b(interfaceC9036zI0, new P2(interfaceC9036zI0, as, context, interfaceC1367Nd13, interfaceC1367Nd14, 13), to);
            to.b0(1639305679);
            boolean g = to.g(i62);
            Object Q4 = to.Q();
            if (g || Q4 == obj) {
                Q4 = new RW1(i62, c1466Oc0, null);
                to.l0(Q4);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q4, c0589Fq2);
            NQ1 nq1 = (NQ1) b.getValue();
            MQ1 mq1 = nq1 instanceof MQ1 ? (MQ1) nq1 : null;
            SU1 su1 = mq1 != null ? mq1.a : null;
            AbstractC6793qJ2.f((String) interfaceC1367Nd1.getValue(), su1, new TW1(su1, interfaceC1367Nd1, interfaceC1367Nd12, null), to);
            C9113zb1 c9113zb1 = C9113zb1.b;
            FillElement fillElement = d.c;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            SU1 su12 = su1;
            ZK zk = new ZK(C1589Ph.c().f);
            c1589Ph.a();
            InterfaceC0216Cb1 b3 = XT2.b(androidx.compose.foundation.a.a(fillElement, UG.g0(TK.m(zk, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6));
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b3);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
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
            String str = (String) interfaceC1367Nd1.getValue();
            to.b0(-463952379);
            if (((String) interfaceC1367Nd1.getValue()).length() == 0) {
                z2 = false;
                o = null;
            } else {
                o = AbstractC1416Np2.o(1293365879, to, new C0176Br1(4, interfaceC1367Nd1, c1466Oc0));
                z2 = false;
            }
            to.r(z2);
            C6013nC0 c6013nC0 = new C6013nC0(0, null, 0, 3, 119);
            C5513lC0 c5513lC0 = new C5513lC0(null, null, new P2(i62, as, interfaceC1367Nd1, context, interfaceC1367Nd15, 14), null, 47);
            C2895ak2 o2 = AbstractC5106jZ2.o(to);
            float f = 20;
            float f2 = 10;
            InterfaceC0216Cb1 a3 = androidx.compose.ui.focus.a.a(a.n(d.d(c9113zb1, 1.0f), f, f2), c1466Oc0);
            to.b0(-463962495);
            boolean g2 = to.g(interfaceC1367Nd1);
            Object Q5 = to.Q();
            if (g2 || Q5 == obj) {
                Q5 = new TR0(interfaceC1367Nd1, 26);
                to.l0(Q5);
            }
            to.r(false);
            AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q5, a3, false, false, null, null, RN.b, RN.c, o, null, null, null, false, null, c6013nC0, c5513lC0, true, 0, 0, null, o2, to, 113246208, 12779520, 0, 1866872);
            if (((NQ1) b.getValue()) instanceof LQ1) {
                to.b0(-463925120);
                e(p13.g(R.string.settings_core_search_failed, to), AbstractC1416Np2.o(-1445841174, to, new PR0(1, c2663Zp1)), to, 48);
                to.r(false);
            } else if (su12 == null) {
                to.b0(-463918172);
                e(p13.g(R.string.settings_core_search_loading, to), RN.e, to, 48);
                to.r(false);
            } else {
                if (AbstractC2396Xa2.p((String) interfaceC1367Nd1.getValue())) {
                    to.b0(-463914863);
                    List list = (List) interfaceC1367Nd15.getValue();
                    to.b0(-463912815);
                    boolean g3 = to.g(interfaceC1367Nd1);
                    Object Q6 = to.Q();
                    if (g3 || Q6 == obj) {
                        Q6 = new TR0(interfaceC1367Nd1, 27);
                        to.l0(Q6);
                    }
                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q6;
                    to.r(false);
                    GR0 gr0 = new GR0((Object) as, (Object) interfaceC1367Nd15, context, 22);
                    C5926mr c5926mr = new C5926mr(i62, bu0, as, interfaceC1367Nd1, context, interfaceC1367Nd15, 7);
                    z3 = true;
                    a(list, interfaceC0543Ff0, gr0, c5926mr, to, 8);
                    to.r(false);
                } else {
                    z3 = true;
                    if (((List) interfaceC1367Nd12.getValue()).isEmpty()) {
                        to.b0(-463905365);
                        String str2 = (String) interfaceC1367Nd1.getValue();
                        to.b0(-463904745);
                        boolean g4 = ((i3 & 896) == 256) | to.g(interfaceC1367Nd1);
                        Object Q7 = to.Q();
                        if (g4 || Q7 == obj) {
                            Q7 = new C8996z80(bu02, interfaceC1367Nd1, 5);
                            to.l0(Q7);
                        }
                        to.r(false);
                        b(str2, (InterfaceC0439Ef0) Q7, to, 0);
                        to.r(false);
                    } else {
                        to.b0(-463901424);
                        InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        to2 = to;
                        TY2.a(d.k(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true)), null, new C9169zp1(f, 4, f, 24), false, AbstractC3385ci.g(JZ2.i() ? f2 : 8), null, null, false, new WW1(interfaceC1367Nd12, z, b2, interfaceC1367Nd1, interfaceC1367Nd13, interfaceC1367Nd14, as, context, i62, bu0, interfaceC1367Nd15, bu02), to, 0, 234);
                        to2.r(false);
                        z4 = true;
                        to2.r(z4);
                    }
                }
                to2 = to;
                z4 = z3;
                to2.r(z4);
            }
            z4 = true;
            to2 = to;
            to2.r(z4);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4364gc(z, bu0, bu02, i, 8);
        }
    }

    public static final void e(String str, C5802mM c5802mM, TO to, int i) {
        int i2;
        long j;
        C5802mM c5802mM2 = c5802mM;
        to.d0(-1140642028);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c5802mM2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 n = a.n(d.d(c9113zb1, 1.0f), 28, 32);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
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
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C6655pl2 M = JZ2.i() ? C7562tO2.M(13.0f, C3370ce0.U, 0.0f) : C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            if (JZ2.i()) {
                j = AbstractC2772aG.e();
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().q;
            }
            AbstractC2020Tk2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, M, to, i3 & 14, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, 16));
            c5802mM2 = c5802mM;
            AbstractC3830eU.m((i3 >> 3) & 14, c5802mM2, to, true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(str, c5802mM2, i, 7);
        }
    }

    public static final void f(int i, TO to, String str) {
        int i2;
        long j;
        to.d0(50787452);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            String upperCase = str.toUpperCase(Locale.ROOT);
            C6655pl2 M = JZ2.i() ? C7562tO2.M(13.0f, C3370ce0.V, 0.0f) : C1779Rc1.B();
            if (JZ2.i()) {
                j = AbstractC2772aG.e();
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().q;
            }
            AbstractC2020Tk2.b(upperCase, a.q(C9113zb1.b, 4, 8, 0.0f, 10, 4), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, M, to, 48, 0, 65528);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0496  */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v15, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r5v43 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(AU1 au1, String str, String str2, boolean z, Boolean bool, P2 p2, C4316gQ c4316gQ, TO to, int i) {
        long j;
        float f;
        InterfaceC0216Cb1 c;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        boolean z2;
        C9113zb1 c9113zb1;
        int i2;
        C6060nO c6060nO3;
        ?? r5;
        float f2;
        Object rk1;
        List<C9204zy0> list;
        char c2;
        C9119zd f3;
        long j2;
        String R;
        float f4;
        C6655pl2 I;
        long j3;
        C9113zb1 c9113zb12;
        boolean z3;
        long j4;
        C5276kF1 v;
        long j5;
        to.d0(859232979);
        String g = p13.g(au1.c, to);
        if (JZ2.i()) {
            j = AbstractC2772aG.a();
        } else {
            C1589Ph.a.a();
            j = C1589Ph.c().k;
        }
        long j6 = j;
        if (JZ2.i()) {
            f = 22;
        } else {
            C1589Ph.a.a();
            f = 14 * C1589Ph.b().O;
        }
        C6054nM1 b = AbstractC6304oM1.b(f);
        C9113zb1 c9113zb13 = C9113zb1.b;
        InterfaceC0216Cb1 d = d.d(c9113zb13, 1.0f);
        if (JZ2.i()) {
            c = JZ2.g(c9113zb13, EnumC6528pG.Q, 22);
        } else {
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(c9113zb13, C1589Ph.c().h, b);
            c1589Ph.a();
            c = BX2.c(1, C1589Ph.c().j, b2, b);
        }
        float f5 = 14;
        float f6 = 12;
        InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.e(d.k(c), false, null, null, c4316gQ, 7), f5, f6);
        C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
        int i3 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, n);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        boolean z4 = to.a instanceof InterfaceC1693Qh;
        if (!z4) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        C6060nO c6060nO4 = JO.f;
        YQ2.c(to, c6060nO4, b3);
        C6060nO c6060nO5 = JO.e;
        YQ2.c(to, c6060nO5, n2);
        C6060nO c6060nO6 = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
            AbstractC4244g8.n(i3, to, i3, c6060nO6);
        }
        C6060nO c6060nO7 = JO.d;
        YQ2.c(to, c6060nO7, h);
        boolean i4 = JZ2.i();
        TQ1 tq1 = au1.h;
        if (i4) {
            to.b0(334760427);
            c6060nO = c6060nO5;
            c6060nO2 = c6060nO6;
            z2 = z4;
            c9113zb1 = c9113zb13;
            FG.c(h(tq1), 38, f5, false, false, 19, to, 197040, 24);
            i2 = 0;
            to.r(false);
            f2 = f6;
            c6060nO3 = c6060nO4;
            r5 = 1;
        } else {
            c6060nO = c6060nO5;
            c6060nO2 = c6060nO6;
            z2 = z4;
            c9113zb1 = c9113zb13;
            i2 = 0;
            to.b0(334763003);
            InterfaceC0216Cb1 l = d.l(c9113zb1, 36);
            C1589Ph.a.a();
            InterfaceC0216Cb1 b4 = androidx.compose.foundation.a.b(l, C1589Ph.c().i, AbstractC6304oM1.b(X51.c));
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i5 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b4);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO4, e);
            YQ2.c(to, c6060nO, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO2);
            }
            YQ2.c(to, c6060nO7, h2);
            c6060nO3 = c6060nO4;
            AbstractC0699Gs0.a(h(tq1), null, d.l(c9113zb1, 18), j6, to, 432, 0);
            r5 = 1;
            to.r(true);
            to.r(false);
            f2 = f6;
        }
        AbstractC8216w03.a(to, d.p(c9113zb1, f2));
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), r5);
        C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, i2);
        int i6 = to.P;
        InterfaceC3431ct1 n4 = to.n();
        InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
        if (!z2) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO3, a2);
        YQ2.c(to, c6060nO, n4);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
            AbstractC4244g8.n(i6, to, i6, c6060nO2);
        }
        YQ2.c(to, c6060nO7, h3);
        try {
            HashSet hashSet = SU1.h;
            RQ1 rq1 = RQ1.a;
            try {
                rk1 = AbstractC5607lZ2.e(g, str, (JQ1) RQ1.e.getValue());
            } catch (Throwable th) {
                th = th;
                rk1 = new RK1(th);
                Object obj = H30.N;
                if (rk1 instanceof RK1) {
                }
                list = (List) rk1;
                if (list.isEmpty()) {
                }
                C9119zd c9119zd = f3;
                C6655pl2 M = !JZ2.i() ? C7562tO2.M(16.0f, C3370ce0.W, 0.0f) : C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                if (JZ2.i()) {
                }
                AbstractC2020Tk2.c(c9119zd, null, j2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, null, M, to, 0, 3120, 120826);
                to.b0(2018387247);
                String str3 = " " + p13.g(R.string.settings_core_search_crumb_sep, to) + " ";
                to.b0(-56645616);
                C9113zb1 c9113zb14 = c9113zb1;
                if (au1.b != 4) {
                }
                if (JZ2.i()) {
                }
                C6655pl2 c6655pl2 = I;
                if (JZ2.i()) {
                }
                float f7 = f4;
                AbstractC2020Tk2.b(R, a.q(c9113zb14, 0.0f, 2, 0.0f, 0.0f, 13), j3, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c6655pl2, to, 48, 3120, 55288);
                to.r(true);
                to.b0(334795904);
                if (z) {
                }
                to.r(false);
                if (bool == null) {
                }
                to.r(z3);
                v = to.v();
                if (v == null) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Object obj2 = H30.N;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        list = (List) rk1;
        if (list.isEmpty()) {
            c2 = 6;
            C8619xd c8619xd = new C8619xd();
            c8619xd.c(g);
            for (C9204zy0 c9204zy0 : list) {
                int i7 = c9204zy0.O + r5;
                int length = g.length();
                if (i7 > length) {
                    i7 = length;
                }
                int i8 = c9204zy0.N;
                if (i8 >= 0 && i8 < i7) {
                    c8619xd.a(new C7494t72(j6, 0L, C3370ce0.W, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530), i8, i7);
                }
            }
            f3 = c8619xd.f();
        } else {
            c2 = 6;
            f3 = new C9119zd(6, g, null);
        }
        C9119zd c9119zd2 = f3;
        C6655pl2 M2 = !JZ2.i() ? C7562tO2.M(16.0f, C3370ce0.W, 0.0f) : C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
        if (JZ2.i()) {
            C1589Ph.a.a();
            j2 = C1589Ph.c().p;
        } else {
            j2 = AbstractC2772aG.d();
        }
        AbstractC2020Tk2.c(c9119zd2, null, j2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, null, M2, to, 0, 3120, 120826);
        to.b0(2018387247);
        String str32 = " " + p13.g(R.string.settings_core_search_crumb_sep, to) + " ";
        to.b0(-56645616);
        C9113zb1 c9113zb142 = c9113zb1;
        if (au1.b != 4) {
            R = p13.g(R.string.settings_core_search_crumb_phone, to);
            to.r(false);
            to.r(false);
        } else {
            to.r(false);
            to.b0(-56641296);
            ArrayList b5 = GU1.b(au1);
            ArrayList arrayList = new ArrayList(UK.t(b5, 10));
            Iterator it = b5.iterator();
            while (it.hasNext()) {
                arrayList.add(p13.g(((AU1) it.next()).c, to));
            }
            to.r(false);
            R = SK.R(arrayList.isEmpty() ? Collections.singletonList(p13.g(R.string.settings_core_search_crumb_menu, to)) : arrayList, str32, null, null, null, 62);
            to.r(false);
        }
        if (JZ2.i()) {
            f4 = 0.0f;
            I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
        } else {
            f4 = 0.0f;
            I = C7562tO2.M(13.0f, C3370ce0.U, 0.0f);
        }
        C6655pl2 c6655pl22 = I;
        if (JZ2.i()) {
            C1589Ph.a.a();
            j3 = C1589Ph.c().q;
        } else {
            j3 = AbstractC2772aG.e();
        }
        float f72 = f4;
        AbstractC2020Tk2.b(R, a.q(c9113zb142, 0.0f, 2, 0.0f, 0.0f, 13), j3, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c6655pl22, to, 48, 3120, 55288);
        to.r(true);
        to.b0(334795904);
        if (z) {
            c9113zb12 = c9113zb142;
        } else {
            c9113zb12 = c9113zb142;
            AbstractC8216w03.a(to, d.p(c9113zb12, 8));
            C1854Rv0 b6 = TZ2.b();
            String g2 = p13.g(R.string.settings_core_search_locked, to);
            if (JZ2.i()) {
                j5 = AbstractC2772aG.b();
            } else {
                C1589Ph.a.a();
                j5 = C1589Ph.c().k;
            }
            AbstractC0699Gs0.a(b6, g2, d.l(c9113zb12, 18), j5, to, 384, 0);
        }
        to.r(false);
        if (bool == null) {
            to.b0(1789096887);
            AbstractC8216w03.a(to, d.p(c9113zb12, 10));
            AbstractC6028nG.h(bool.booleanValue(), p2, null, null, false, null, null, to, (i >> 12) & 126, 124);
            to.r(false);
            z3 = true;
        } else {
            if (str2 == null || z) {
                to.b0(1789654515);
                to.r(false);
            } else {
                to.b0(1789264349);
                AbstractC8216w03.a(to, d.p(c9113zb12, 8));
                C6655pl2 M3 = JZ2.i() ? C7562tO2.M(13.0f, C3370ce0.U, f72) : C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, f72);
                if (JZ2.i()) {
                    j4 = AbstractC2772aG.e();
                } else {
                    C1589Ph.a.a();
                    j4 = C1589Ph.c().q;
                }
                AbstractC2020Tk2.b(str2, d.q(c9113zb12, a), j4, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, M3, to, ((i >> 6) & 14) | 48, 3120, 55288);
                to.r(false);
            }
            z3 = true;
        }
        to.r(z3);
        v = to.v();
        if (v == null) {
            v.d = new C4619hd(au1, str, str2, z, bool, p2, c4316gQ, i);
        }
    }

    public static final C1854Rv0 h(TQ1 tq1) {
        switch (tq1.ordinal()) {
            case 0:
                return M03.o0();
            case 1:
                return M03.f0();
            case 2:
                return PT2.b();
            case 3:
                return NU2.d();
            case 4:
                return TZ2.b();
            case 5:
                return AX2.a();
            case 6:
                return M03.v0();
            case 7:
                return M03.H();
            case 8:
                return M03.p();
            case 9:
                return M03.p0();
            case 10:
                return M03.A();
            case 11:
                return M03.m();
            case 12:
                return M03.j();
            case TYPE_UINT32_VALUE:
                return M03.T();
            case TYPE_ENUM_VALUE:
                return M03.h0();
            case 15:
                return AbstractC9086zU2.e();
            case 16:
                return RP2.d();
            case TYPE_SINT32_VALUE:
                return AbstractC9086zU2.e();
            case TYPE_SINT64_VALUE:
                return MN2.b();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return RY2.a();
            case 20:
                return M03.K();
            case 21:
                return M03.D();
            case 22:
                return M03.z0();
            case 23:
                return TZ2.b();
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return RY2.a();
            case 25:
                return AbstractC7352sY2.a();
            case 26:
                return AbstractC7835uU1.c();
            case 27:
                return M03.O();
            case 28:
                return M03.U();
            case 29:
                return AbstractC7542tJ2.e();
            case 30:
                return AbstractC3082bU2.c();
            case 31:
                return AbstractC3082bU2.c();
            case 32:
                return M03.X();
            case 33:
                return M03.W();
            case 34:
                return M03.N();
            case 35:
                return M03.z();
            case 36:
                return M03.y0();
            case 37:
                return M03.r();
            case 38:
                return M03.V();
            case 39:
                return M03.h();
            case 40:
                return M03.m0();
            case 41:
                return M03.e0();
            case 42:
                return M03.g();
            case 43:
                return O03.e();
            case 44:
                return M03.S();
            case 45:
                return AbstractC3082bU2.d();
            case 46:
                return AbstractC7835uU1.c();
            case 47:
                C1854Rv0 c1854Rv0 = TZ2.b;
                if (c1854Rv0 != null) {
                    return c1854Rv0;
                }
                C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Smartphone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i = AbstractC8936yt2.a;
                L62 l62 = new L62(ZK.b);
                C0622Fz d = AbstractC5894mj.d(17.0f, 1.01f, 7.0f, 1.0f);
                d.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                d.r(18.0f);
                d.g(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                d.i(10.0f);
                d.g(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                d.q(3.0f);
                d.g(0.0f, -1.1f, -0.9f, -1.99f, -2.0f, -1.99f);
                d.e();
                d.l(17.0f, 19.0f);
                d.h(7.0f);
                d.q(5.0f);
                d.i(10.0f);
                d.r(14.0f);
                d.e();
                C1750Qv0.a(c1750Qv0, d.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                C1854Rv0 b = c1750Qv0.b();
                TZ2.b = b;
                return b;
            case ZT2.f /* 48 */:
                return M03.b0();
            case 49:
                return M03.V();
            case 50:
                return M03.n();
            case 51:
                return M03.G();
            case 52:
                return M03.g0();
            case 53:
                return M03.f("update");
            case 54:
                return M03.Z();
            case 55:
                return M03.d0();
            case 56:
                return M03.B();
            case 57:
                return NU2.d();
            default:
                throw new RuntimeException();
        }
    }
}
