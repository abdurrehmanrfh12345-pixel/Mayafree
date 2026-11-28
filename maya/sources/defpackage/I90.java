package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public abstract class I90 {
    public static final long a = AbstractC5216k03.d(4281652121L);
    public static final List b = TK.m("family", "child", "friend", "partner", "colleague", "other");

    public static final void a(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        int i2;
        to.d0(936498373);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            to.b0(-2128102460);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g("", c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(-2128100905, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g("family", c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-2128098681, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            to.r(false);
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-159498883, to, new Q6(interfaceC0959Jf0, interfaceC1367Nd1, interfaceC1367Nd13, interfaceC1367Nd12, 7)), null, AbstractC1416Np2.o(-744270533, to, new C5476l3(interfaceC0439Ef0, 10)), null, AbstractC3552dN.u, AbstractC1416Np2.o(-1621428008, to, new F80(interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd13, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, (i3 & 14) | 1772592, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(interfaceC0439Ef0, interfaceC0959Jf0, i, 20);
        }
    }

    public static final void b(KU0 ku0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        Object obj;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C0767Hj0 c0767Hj0;
        boolean z;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        C0767Hj0 c0767Hj02;
        int i3;
        TO to2;
        boolean z2;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        InterfaceC1367Nd1 interfaceC1367Nd16;
        InterfaceC1367Nd1 interfaceC1367Nd17;
        InterfaceC1367Nd1 interfaceC1367Nd18;
        boolean z3;
        TO to3;
        C0767Hj0 c0767Hj03;
        InterfaceC1367Nd1 interfaceC1367Nd19;
        to.d0(-989181363);
        if ((i & 14) == 0) {
            i2 = (to.i(ku0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 91) == 18 && to.F()) {
            to.V();
            interfaceC0439Ef03 = interfaceC0439Ef0;
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            C0767Hj0 c0767Hj04 = OO.a;
            if (Q == c0767Hj04) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(Y80.f, to);
            to.b0(-27940396);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj04) {
                Q2 = AbstractC5894mj.f(to);
            }
            C6986r52 c6986r52 = (C6986r52) Q2;
            Object k = AbstractC2628Zg2.k(-27938179, to, false);
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (k == c0767Hj04) {
                k = AbstractC6454oy.c(context.getSharedPreferences("maya_faces", 0).getLong("consent_v1", 0L) > 0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-27935517, to, false);
            if (k2 == c0767Hj04) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-27932729, to, false);
            if (k3 == c0767Hj04) {
                k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-27930873, to, false);
            if (k4 == c0767Hj04) {
                k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(-27928939, to, false);
            if (k5 == c0767Hj04) {
                k5 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(-27926763, to, false);
            if (k6 == c0767Hj04) {
                k6 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) k6;
            Object k7 = AbstractC2628Zg2.k(-27924473, to, false);
            if (k7 == c0767Hj04) {
                k7 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k7);
            }
            InterfaceC1367Nd1 interfaceC1367Nd116 = (InterfaceC1367Nd1) k7;
            to.r(false);
            AS as = (AS) interfaceC7329sT;
            InterfaceC1367Nd1 interfaceC1367Nd117 = interfaceC1367Nd111;
            InterfaceC1367Nd1 interfaceC1367Nd118 = interfaceC1367Nd110;
            AbstractC6793qJ2.e(to, new B90(as, c6986r52, context, interfaceC1367Nd116, null), C0589Fq2.a);
            ListIterator listIterator = c6986r52.listIterator();
            while (true) {
                C7910un0 c7910un0 = (C7910un0) listIterator;
                if (!c7910un0.hasNext()) {
                    obj = null;
                    break;
                }
                obj = c7910un0.next();
                C8610xa2 c8610xa2 = (C8610xa2) obj;
                if (TX2.b(c8610xa2.c, "boss") && TX2.b(c8610xa2.d, "yunet640-sfacew8-v1")) {
                    break;
                }
            }
            C8610xa2 c8610xa22 = (C8610xa2) obj;
            boolean z4 = ((U80) d.getValue()) instanceof T80;
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 0;
            InterfaceC1367Nd1 interfaceC1367Nd119 = interfaceC1367Nd115;
            HR2.b(d.d(c9113zb1, 1.0f), null, null, 0L, null, 0.0f, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(-1354236771, to, new C5258kB(z4, c6986r52, ku0, interfaceC1367Nd118, interfaceC1367Nd117, c8610xa22)), to, 14155782, 62);
            to.b0(-27761139);
            if (!z4) {
                HR2.b(AbstractC4244g8.d(c9113zb1, 12, to, c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-2064576990, to, new C3726e4(9, d, context)), to, 12582918, 126);
            }
            if (((Boolean) AT0.c(to, false, -27690045, interfaceC1367Nd116)).booleanValue()) {
                String h = IB0.h(c9113zb1, 8, to, R.string.settings_safety_faces_read_problem, to);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(h, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
            }
            to.r(false);
            float f2 = 20;
            String h2 = IB0.h(c9113zb1, f2, to, R.string.settings_safety_faces_people_label, to);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.B(), to, 0, 0, 65530);
            float f3 = 8;
            AbstractC8216w03.a(to, d.f(c9113zb1, f3));
            to.b0(-27675486);
            if (c6986r52.isEmpty()) {
                HR2.b(d.d(c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC3552dN.e, to, 12582918, 126);
            }
            to.r(false);
            to.b0(-27661907);
            ListIterator listIterator2 = c6986r52.listIterator();
            while (true) {
                C7910un0 c7910un02 = (C7910un0) listIterator2;
                if (!c7910un02.hasNext()) {
                    break;
                }
                C8610xa2 c8610xa23 = (C8610xa2) c7910un02.next();
                InterfaceC1367Nd1 interfaceC1367Nd120 = interfaceC1367Nd117;
                InterfaceC1367Nd1 interfaceC1367Nd121 = interfaceC1367Nd118;
                ListIterator listIterator3 = listIterator2;
                InterfaceC1367Nd1 interfaceC1367Nd122 = interfaceC1367Nd119;
                c(c8610xa23, new C6246o8(c8610xa23, ku0, interfaceC1367Nd121, interfaceC1367Nd120), new E90(c8610xa23, interfaceC1367Nd114, 0), new E90(c8610xa23, interfaceC1367Nd122, 1), to, 8);
                AbstractC8216w03.a(to, d.f(c9113zb1, f3));
                interfaceC1367Nd117 = interfaceC1367Nd120;
                interfaceC1367Nd118 = interfaceC1367Nd121;
                interfaceC1367Nd119 = interfaceC1367Nd122;
                listIterator2 = listIterator3;
            }
            InterfaceC1367Nd1 interfaceC1367Nd123 = interfaceC1367Nd119;
            InterfaceC1367Nd1 interfaceC1367Nd124 = interfaceC1367Nd118;
            InterfaceC1367Nd1 interfaceC1367Nd125 = interfaceC1367Nd117;
            to.r(false);
            InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
            to.b0(-27645572);
            if (c8610xa22 != null) {
                to.b0(-27644963);
                Object Q3 = to.Q();
                c0767Hj0 = c0767Hj04;
                if (Q3 == c0767Hj0) {
                    interfaceC1367Nd1 = interfaceC1367Nd112;
                    Q3 = new C8750y90(interfaceC1367Nd1, 2);
                    to.l0(Q3);
                } else {
                    interfaceC1367Nd1 = interfaceC1367Nd112;
                }
                z = false;
                to.r(false);
                interfaceC0439Ef02 = (InterfaceC0439Ef0) Q3;
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd112;
                c0767Hj0 = c0767Hj04;
                z = false;
                interfaceC0439Ef02 = null;
            }
            to.r(z);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC1367Nd1 interfaceC1367Nd126 = interfaceC1367Nd1;
            long b2 = ZK.b(c8610xa22 != null ? 0.1f : 0.04f, C1589Ph.c().k);
            c1589Ph.a();
            HR2.b(d2, interfaceC0439Ef02, null, b2, new ZK(ZK.b(c8610xa22 != null ? 0.6f : 0.2f, C1589Ph.c().k)), 0.0f, null, AbstractC1416Np2.o(171738054, to, new D90(c8610xa22, 1)), to, 12582918, 100);
            String h3 = IB0.h(c9113zb1, f2, to, R.string.settings_safety_faces_use_label, to);
            c1589Ph.a();
            AbstractC2020Tk2.b(h3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.B(), to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, f3));
            AbstractC5106jZ2.i(TZ2.b(), p13.g(R.string.settings_safety_flset_title, to), p13.g(R.string.settings_safety_faces_facelock_sub, to), interfaceC0439Ef0, null, 0L, "page.face_lock", to, ((i4 << 6) & 7168) | 1572864);
            HR2.b(AbstractC4244g8.d(c9113zb1, f2, to, c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-2142067163, to, new C1689Qg(interfaceC1367Nd113, 9)), to, 12582918, 126);
            C2737a70 c2737a70 = (C2737a70) interfaceC1367Nd125.getValue();
            to.b0(-27567518);
            if (c2737a70 == null) {
                interfaceC1367Nd15 = interfaceC1367Nd123;
                interfaceC1367Nd13 = interfaceC1367Nd113;
                i3 = 4;
                z2 = false;
                interfaceC0439Ef03 = interfaceC0439Ef0;
                to2 = to;
                c0767Hj02 = c0767Hj0;
                interfaceC1367Nd14 = interfaceC1367Nd125;
            } else {
                to.b0(225411549);
                Object Q4 = to.Q();
                if (Q4 == c0767Hj0) {
                    interfaceC1367Nd12 = interfaceC1367Nd125;
                    Q4 = new C8750y90(interfaceC1367Nd12, 4);
                    to.l0(Q4);
                } else {
                    interfaceC1367Nd12 = interfaceC1367Nd125;
                }
                to.r(false);
                interfaceC1367Nd13 = interfaceC1367Nd113;
                interfaceC0439Ef03 = interfaceC0439Ef0;
                c0767Hj02 = c0767Hj0;
                i3 = 4;
                to2 = to;
                z2 = false;
                interfaceC1367Nd14 = interfaceC1367Nd12;
                interfaceC1367Nd15 = interfaceC1367Nd123;
                AbstractC7578tS2.a((InterfaceC0439Ef0) Q4, AbstractC1416Np2.o(-483526165, to, new ZX(context, c2737a70, ku0, interfaceC1367Nd124, interfaceC1367Nd12, 1)), null, AbstractC1416Np2.o(419394413, to, new C7225s3(interfaceC1367Nd12, 18)), null, AbstractC3552dN.i, AbstractC3552dN.j, null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
            }
            if (((Boolean) AT0.c(to2, z2, -27541241, interfaceC1367Nd126)).booleanValue()) {
                to2.b0(-27539362);
                Object Q5 = to.Q();
                if (Q5 == c0767Hj02) {
                    Q5 = new XH(interfaceC1367Nd126, 26);
                    to2.l0(Q5);
                }
                InterfaceC0439Ef0 interfaceC0439Ef04 = (InterfaceC0439Ef0) Q5;
                to2.r(z2);
                to2.b0(-27537661);
                boolean z5 = (i4 & 14) != i3 ? z2 : true;
                Object Q6 = to.Q();
                if (z5 || Q6 == c0767Hj02) {
                    interfaceC1367Nd16 = interfaceC1367Nd124;
                    Q6 = new C3918eq(interfaceC1367Nd126, ku0, interfaceC1367Nd16, interfaceC1367Nd14);
                    to2.l0(Q6);
                } else {
                    interfaceC1367Nd16 = interfaceC1367Nd124;
                }
                to2.r(z2);
                a(interfaceC0439Ef04, (InterfaceC0959Jf0) Q6, to2, 6);
            } else {
                interfaceC1367Nd16 = interfaceC1367Nd124;
            }
            to2.r(z2);
            C8610xa2 c8610xa24 = (C8610xa2) interfaceC1367Nd114.getValue();
            to2.b0(-27527754);
            if (c8610xa24 == null) {
                interfaceC1367Nd18 = interfaceC1367Nd16;
            } else {
                to2.b0(225451228);
                Object Q7 = to.Q();
                if (Q7 == c0767Hj02) {
                    interfaceC1367Nd17 = interfaceC1367Nd114;
                    Q7 = new XH(interfaceC1367Nd17, 27);
                    to2.l0(Q7);
                } else {
                    interfaceC1367Nd17 = interfaceC1367Nd114;
                }
                to2.r(z2);
                interfaceC1367Nd18 = interfaceC1367Nd16;
                AbstractC7578tS2.a((InterfaceC0439Ef0) Q7, AbstractC1416Np2.o(811225093, to2, new C2089Uc(as, interfaceC1367Nd17, c8610xa24, c6986r52, context, interfaceC1367Nd116)), null, AbstractC1416Np2.o(737640515, to2, new C7225s3(interfaceC1367Nd17, 16)), null, AbstractC1416Np2.o(664055937, to2, new C8000v90(c8610xa24, 0)), AbstractC1416Np2.o(-1520220000, to2, new C8000v90(c8610xa24, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
            }
            to2.r(z2);
            C8610xa2 c8610xa25 = (C8610xa2) interfaceC1367Nd15.getValue();
            to2.b0(-27500525);
            if (c8610xa25 == null) {
                z3 = z2;
                to3 = to2;
                c0767Hj03 = c0767Hj02;
            } else {
                to2.b0(225478902);
                Object Q8 = to.Q();
                if (Q8 == c0767Hj02) {
                    Q8 = new XH(interfaceC1367Nd15, 29);
                    to2.l0(Q8);
                }
                to2.r(z2);
                C5926mr c5926mr = new C5926mr(as, interfaceC1367Nd15, c8610xa25, c6986r52, context, interfaceC1367Nd116, 2);
                z3 = z2;
                to3 = to2;
                c0767Hj03 = c0767Hj02;
                K03.a((InterfaceC0439Ef0) Q8, c5926mr, false, to, 6, 4);
            }
            to3.r(z3);
            if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                to3.b0(-27484708);
                Object Q9 = to.Q();
                if (Q9 == c0767Hj03) {
                    interfaceC1367Nd19 = interfaceC1367Nd13;
                    Q9 = new C8750y90(interfaceC1367Nd19, 0);
                    to3.l0(Q9);
                } else {
                    interfaceC1367Nd19 = interfaceC1367Nd13;
                }
                to3.r(z3);
                AbstractC7578tS2.a((InterfaceC0439Ef0) Q9, AbstractC1416Np2.o(-578809056, to3, new C2089Uc(as, interfaceC1367Nd19, context, interfaceC1367Nd18, c6986r52, interfaceC1367Nd116, 6)), null, AbstractC1416Np2.o(1318170402, to3, new C7225s3(interfaceC1367Nd19, 17)), null, AbstractC3552dN.o, AbstractC3552dN.p, null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7475t3(ku0, interfaceC0439Ef03, i, 8);
        }
    }

    public static final void c(C8610xa2 c8610xa2, C6246o8 c6246o8, E90 e90, E90 e902, TO to, int i) {
        to.d0(-1040173276);
        boolean z = !TX2.b(c8610xa2.d, "yunet640-sfacew8-v1");
        float f = 14;
        HR2.b(d.d(C9113zb1.b, 1.0f), null, null, 0L, null, 0.0f, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(-600510092, to, new UH(h(c8610xa2.c), e902, c6246o8, e90, c8610xa2, z)), to, 14155782, 62);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8((Object) c8610xa2, (Object) c6246o8, (InterfaceC0751Hf0) e90, (InterfaceC0751Hf0) e902, i, 3);
        }
    }

    public static final void d(KU0 ku0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2737a70 c2737a70) {
        if (c2737a70.a == 1 && !((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            interfaceC1367Nd12.setValue(c2737a70);
            return;
        }
        M92 m92 = AbstractC2988b70.a;
        m92.getClass();
        m92.j(null, c2737a70);
        ku0.a();
    }

    public static final void e(InterfaceC7329sT interfaceC7329sT, C6986r52 c6986r52, Context context, InterfaceC1367Nd1 interfaceC1367Nd1) {
        KX2.d(interfaceC7329sT, null, 0, new G90(c6986r52, context, interfaceC1367Nd1, null), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0070, code lost:
    
        if ((r42 & 4) != 0) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(C1854Rv0 c1854Rv0, String str, long j, TO to, int i, int i2) {
        int i3;
        long j2;
        long j3;
        int i4;
        to.d0(1677550926);
        if ((i & 14) == 0) {
            i3 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0) {
                j2 = j;
                if (to.f(j2)) {
                    i4 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    i3 |= i4;
                }
            } else {
                j2 = j;
            }
            i4 = 128;
            i3 |= i4;
        } else {
            j2 = j;
        }
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
            j3 = j2;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                if ((i2 & 4) != 0) {
                    C1589Ph.a.a();
                    j2 = C1589Ph.c().p;
                    i3 &= -897;
                }
                int i5 = i3;
                long j4 = j2;
                to.s();
                C9113zb1 c9113zb1 = C9113zb1.b;
                float f = 5;
                InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.b(LZ2.f(c9113zb1, AbstractC6304oM1.a()), ZK.b(0.08f, ZK.d), PO2.a), 10, f);
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                int i6 = to.P;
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
                YQ2.c(to, JO.f, b2);
                YQ2.c(to, JO.e, n2);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                    AbstractC4244g8.n(i6, to, i6, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                to.b0(-350372605);
                if (c1854Rv0 != null) {
                    AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 14), j4, to, (i5 & 14) | 432 | ((i5 << 3) & 7168), 0);
                    AbstractC8216w03.a(to, d.p(c9113zb1, f));
                }
                to.r(false);
                AbstractC2020Tk2.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, ((i5 >> 3) & 14) | (i5 & 896), 0, 65530);
                to.r(true);
                j3 = j4;
            } else {
                to.V();
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H90(c1854Rv0, str, j3, i, i2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int g(String str) {
        switch (str.hashCode()) {
            case -1266283874:
                return !str.equals("friend") ? R.string.settings_safety_faces_role_family : R.string.settings_safety_faces_role_friend;
            case -792929080:
                if (str.equals("partner")) {
                    return R.string.settings_safety_faces_role_partner;
                }
                break;
            case 3029869:
                if (str.equals("boss")) {
                    return R.string.settings_safety_faces_role_you;
                }
                break;
            case 94631196:
                if (str.equals("child")) {
                    return R.string.settings_safety_faces_role_kid;
                }
                break;
            case 106069776:
                if (str.equals("other")) {
                    return R.string.settings_safety_faces_role_other;
                }
                break;
            case 1883419567:
                if (str.equals("colleague")) {
                    return R.string.settings_safety_faces_role_colleague;
                }
                break;
        }
    }

    public static final long h(String str) {
        switch (str.hashCode()) {
            case -1266283874:
                if (str.equals("friend")) {
                    return AbstractC5216k03.d(4281652121L);
                }
                break;
            case -792929080:
                if (str.equals("partner")) {
                    return AbstractC5216k03.d(4294210230L);
                }
                break;
            case 3029869:
                if (str.equals("boss")) {
                    return AbstractC5216k03.d(4283399423L);
                }
                break;
            case 94631196:
                if (str.equals("child")) {
                    return AbstractC5216k03.d(4281908728L);
                }
                break;
            case 106069776:
                if (str.equals("other")) {
                    return AbstractC5216k03.d(4287931320L);
                }
                break;
            case 1883419567:
                if (str.equals("colleague")) {
                    return AbstractC5216k03.d(4294688548L);
                }
                break;
        }
        return AbstractC5216k03.d(4289170426L);
    }
}
