package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: pY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6603pY2 {
    public static final void a(C7797uL c7797uL, C4006fB0 c4006fB0, String str, TO to, int i) {
        int i2;
        TO to2;
        C9113zb1 c9113zb1;
        TO to3;
        C9113zb1 c9113zb12;
        boolean z;
        boolean z2;
        to.d0(65750571);
        if ((i & 112) == 0) {
            i2 = (to.g(c4006fB0) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 721) == 144 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            TG tg = (TG) to.l(AbstractC3560dP.d);
            to.b0(364296868);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            AbstractC6793qJ2.f(c4006fB0.c(), Integer.valueOf(c4006fB0.e.h()), new C6259oB0(c4006fB0, context, str, null), to);
            c(1, p13.g(R.string.shell_setup_guide_step1, to), to, 6);
            c(2, p13.g(R.string.shell_setup_guide_step2, to), to, 6);
            c(3, p13.g(R.string.shell_setup_guide_step3, to), to, 6);
            c(4, p13.g(R.string.shell_setup_guide_step4, to), to, 6);
            C9113zb1 c9113zb13 = C9113zb1.b;
            OV0.c(IB0.h(c9113zb13, X51.a, to, R.string.shell_common_get_free_key, to), new C6509pB0(0, context, str), d.d(c9113zb13, 1.0f), M03.c0(), false, 0L, to, 384, 48);
            AbstractC8216w03.a(to, d.f(c9113zb13, X51.e));
            AbstractC6028nG.i(c4006fB0.c(), new C5480l4(c4006fB0, context, str, interfaceC1367Nd1), d.d(c9113zb13, 1.0f), false, false, null, null, AbstractC5055jN.a, null, AbstractC1416Np2.o(-2090092952, to, new C7008rB0(c4006fB0, 1)), null, null, null, false, ((Boolean) c4006fB0.b.getValue()).booleanValue() ? C7363sb1.o0 : new C4923iq1(), null, null, true, 0, 0, null, AbstractC5106jZ2.o(to), to, 817889664, 12582912, 0, 1949048);
            float f = X51.b;
            OV0.c(IB0.h(c9113zb13, f, to, R.string.shell_common_paste, to), new C1461Ob((Object) tg, (Object) context, str, (Object) c4006fB0, interfaceC1367Nd1, 11), d.d(c9113zb13, 1.0f), M03.U(), false, 0L, to, 384, 48);
            UU1 uu1 = IW1.g;
            String c = c4006fB0.c();
            uu1.getClass();
            String b = UU1.b(c);
            C2753aB0 a = c4006fB0.a();
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            EnumC2685Zv enumC2685Zv = EnumC2685Zv.O;
            if (booleanValue) {
                to2 = to;
                to2.b0(-1588101583);
                c9113zb1 = c9113zb13;
                AbstractC8216w03.a(to2, d.f(c9113zb1, f));
                AbstractC5106jZ2.a(p13.g(R.string.shell_setup_nothing_to_paste, to2), null, enumC2685Zv, to, 384, 2);
                to2.r(false);
            } else {
                to2 = to;
                c9113zb1 = c9113zb13;
                EnumC2685Zv enumC2685Zv2 = EnumC2685Zv.P;
                if (b != null) {
                    to2.b0(-1587869207);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f));
                    AbstractC5106jZ2.a(b, null, enumC2685Zv2, to, 384, 2);
                    to2.r(false);
                } else {
                    boolean booleanValue2 = ((Boolean) c4006fB0.c.getValue()).booleanValue();
                    EnumC2685Zv enumC2685Zv3 = EnumC2685Zv.N;
                    if (booleanValue2) {
                        to2.b0(-1587723197);
                        AbstractC8216w03.a(to2, d.f(c9113zb1, f));
                        AbstractC5106jZ2.a(p13.g(R.string.shell_setup_checking_key, to2), null, enumC2685Zv3, to, 384, 2);
                        to2.r(false);
                    } else {
                        if (a != null) {
                            to2.b0(-1587526254);
                            AbstractC8216w03.a(to2, d.f(c9113zb1, f));
                            int i4 = a.b;
                            int C = AbstractC8195vw.C(i4);
                            if (C != 0) {
                                z = true;
                                if (C != 1) {
                                    if (C != 2) {
                                        throw new RuntimeException();
                                    }
                                    enumC2685Zv2 = enumC2685Zv;
                                }
                            } else {
                                z = true;
                                enumC2685Zv2 = enumC2685Zv3;
                            }
                            AbstractC5106jZ2.a(a.c, null, enumC2685Zv2, to, 0, 2);
                            if (i4 == 3) {
                                String h = IB0.h(c9113zb1, f, to2, R.string.shell_setup_check_again, to2);
                                C1854Rv0 j0 = M03.j0();
                                InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                                to2.b0(364445557);
                                if ((i3 & 112) != 32) {
                                    z = false;
                                }
                                Object Q2 = to.Q();
                                if (z || Q2 == c0767Hj0) {
                                    Q2 = new C6759qB0(c4006fB0, 1);
                                    to2.l0(Q2);
                                }
                                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q2;
                                to2.r(false);
                                z2 = false;
                                to3 = to2;
                                c9113zb12 = c9113zb1;
                                OV0.c(h, interfaceC0439Ef0, d, j0, false, 0L, to, 384, 48);
                            } else {
                                z2 = false;
                                to3 = to2;
                                c9113zb12 = c9113zb1;
                            }
                            to3.r(z2);
                        } else {
                            to3 = to2;
                            c9113zb12 = c9113zb1;
                            to3.b0(-1586922560);
                            to3.r(false);
                        }
                        float f2 = X51.d;
                        String h2 = IB0.h(c9113zb12, f2, to3, R.string.shell_setup_key_privacy, to3);
                        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                        AbstractC8216w03.a(to3, d.f(c9113zb12, f2));
                    }
                }
            }
            to3 = to2;
            c9113zb12 = c9113zb1;
            float f22 = X51.d;
            String h22 = IB0.h(c9113zb12, f22, to3, R.string.shell_setup_key_privacy, to3);
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(h22, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
            AbstractC8216w03.a(to3, d.f(c9113zb12, f22));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1(c7797uL, c4006fB0, str, i, 23);
        }
    }

    public static final void b(IW1 iw1, C9084zU0 c9084zU0, C1461Ob c1461Ob, TO to, int i) {
        to.d0(835194868);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        C4006fB0 f = f(to);
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C0995Jo0.o0, to, 3080, 6);
        to.b0(-127873362);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(-127871650, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k;
        to.r(false);
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C0995Jo0.q0, to, 3080, 6);
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C0995Jo0.r0, to, 3080, 6);
        to.b0(-127863026);
        Object Q3 = to.Q();
        if (Q3 == c0767Hj0) {
            Q3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) Q3;
        Object k2 = AbstractC2628Zg2.k(-127861121, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k2;
        to.r(false);
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C0995Jo0.p0, to, 3080, 6);
        to.b0(-127856594);
        Object Q4 = to.Q();
        if (Q4 == c0767Hj0) {
            Q4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) Q4;
        Object k3 = AbstractC2628Zg2.k(-127854871, to, false);
        if (k3 == c0767Hj0) {
            k3 = new AtomicBoolean(false);
            to.l0(k3);
        }
        to.r(false);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        AbstractC6793qJ2.e(to, new C7758uB0(context, interfaceC1367Nd1, interfaceC1367Nd13, interfaceC1367Nd12, interfaceC1367Nd14, interfaceC1367Nd18, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd19, null), c0589Fq2);
        AbstractC6793qJ2.b(c0589Fq2, new Q7(context, 5), to);
        R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(1323064298, to, new C5886mh(c9084zU0, f, interfaceC1367Nd12, interfaceC1367Nd14, interfaceC1367Nd18, interfaceC1367Nd15, interfaceC1367Nd13, interfaceC1367Nd17, interfaceC1367Nd16, interfaceC1367Nd19, interfaceC1367Nd1, (AS) interfaceC7329sT, context, iw1, (AtomicBoolean) k3, c1461Ob)), to, 196608, 31);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C9008zB0(iw1, c9084zU0, c1461Ob, i, 0);
        }
    }

    public static final void c(int i, String str, TO to, int i2) {
        int i3;
        to.d0(-833281578);
        if ((i2 & 14) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.g(str) ? 32 : 16;
        }
        int i4 = i3;
        if ((i4 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.c;
            InterfaceC0216Cb1 q = a.q(c9113zb1, 0.0f, 0.0f, 0.0f, f, 7);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, q);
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
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 f2 = LZ2.f(d.l(c9113zb1, 22), AbstractC6304oM1.a);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(f2, ZK.b(0.16f, C1589Ph.c().k), PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b2);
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
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            String valueOf = String.valueOf(i);
            C6655pl2 D = C1779Rc1.D();
            c1589Ph.a();
            AbstractC2020Tk2.b(valueOf, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, D, to, 0, 0, 65018);
            to.r(true);
            AbstractC8216w03.a(to, d.p(c9113zb1, f));
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, ZK.b(0.92f, C1589Ph.c().p), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, (i4 >> 3) & 14, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8492x70(i, str, i2);
        }
    }

    public static final void d(String str, String str2, C9084zU0 c9084zU0, TO to, int i) {
        int i2;
        to.d0(-1220150054);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c9084zU0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 q = a.q(d.d(c9113zb1, 1.0f), 0.0f, X51.f, 0.0f, 0.0f, 13);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, q);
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
            YQ2.c(to, c6060nO, a);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 f = LZ2.f(d.l(c9113zb1, 56), AbstractC6304oM1.a);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 b = androidx.compose.foundation.a.b(f, ZK.b(0.14f, C1589Ph.c().n), PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b);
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
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C1854Rv0 q2 = M03.q();
            c1589Ph.a();
            AbstractC0699Gs0.a(q2, null, d.l(c9113zb1, 28), C1589Ph.c().n, to, 432, 0);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.d));
            C6655pl2 E = C1779Rc1.E();
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, E, to, i3 & 14, 0, 65018);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.b));
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            int i6 = i3 >> 3;
            AbstractC2020Tk2.b(str2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I, to, i6 & 14, 0, 65018);
            OV0.a(IB0.h(c9113zb1, X51.e, to, R.string.shell_setup_go_home, to), c9084zU0, d.d(c9113zb1, 1.0f), M03.M(), false, 0L, to, (i6 & 112) | 384, 48);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6008nB(str, str2, c9084zU0, i, 2);
        }
    }

    public static String e(C4452gy c4452gy, Integer num, List list) {
        if (num == null || !list.contains("0") || !list.contains("1")) {
            return null;
        }
        if (num.intValue() == 1) {
            if (((Integer) c4452gy.b("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                return "1";
            }
            return null;
        }
        if (num.intValue() == 0 && ((Integer) c4452gy.b("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return "0";
        }
        return null;
    }

    public static final C4006fB0 f(TO to) {
        Object h = AbstractC4244g8.h(-481527649, 42751034, to);
        if (h == OO.a) {
            h = new C4006fB0();
            to.l0(h);
        }
        C4006fB0 c4006fB0 = (C4006fB0) h;
        to.r(false);
        to.r(false);
        return c4006fB0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(8:5|6|(1:(1:9)(2:18|19))(2:20|(2:22|23)(4:24|(1:32)(1:28)|29|(1:31)))|10|11|12|13|14))|33|6|(0)(0)|10|11|12|13|14) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object g(Context context, IW1 iw1, C4006fB0 c4006fB0, String str, CS cs) {
        AB0 ab0;
        int i;
        String g;
        int i2;
        if (cs instanceof AB0) {
            AB0 ab02 = (AB0) cs;
            int i3 = ab02.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ab02.V = i3 - Integer.MIN_VALUE;
                ab0 = ab02;
                Object obj = ab0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ab0.V;
                if (i != 0) {
                    LX2.c(obj);
                    String c = c4006fB0.c();
                    if (AbstractC2396Xa2.p(c)) {
                        c4006fB0.a.setValue("");
                        c4006fB0.d.setValue(null);
                        c4006fB0.d(false);
                        Boolean bool = Boolean.FALSE;
                        c4006fB0.f.setValue(bool);
                        return bool;
                    }
                    C2753aB0 a = c4006fB0.a();
                    g = (a == null || (i2 = a.a) == 0) ? "none" : AbstractC3637di0.g(i2);
                    LV lv = AbstractC7349sY.b;
                    BB0 bb0 = new BB0(iw1, c, context, null);
                    ab0.Q = context;
                    ab0.R = c4006fB0;
                    ab0.S = str;
                    ab0.T = g;
                    ab0.V = 1;
                    if (KX2.h(lv, bb0, ab0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str2 = ab0.T;
                    str = ab0.S;
                    c4006fB0 = ab0.R;
                    Context context2 = ab0.Q;
                    LX2.c(obj);
                    g = str2;
                    context = context2;
                }
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.f();
                AS as = AbstractC3759eC0.a;
                ((NotificationManager) context.getApplicationContext().getSystemService("notification")).cancel(7361);
                AS as2 = AbstractC2102Uf0.a;
                AbstractC2102Uf0.b(context, "KEYGUIDE saved from=" + str + " checked=" + g);
                c4006fB0.a.setValue("");
                c4006fB0.d.setValue(null);
                c4006fB0.d(false);
                c4006fB0.f.setValue(Boolean.FALSE);
                return Boolean.TRUE;
            }
        }
        ab0 = new DS(cs);
        Object obj2 = ab0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ab0.V;
        if (i != 0) {
        }
        C3160bo0 c3160bo02 = MayaForegroundService.p5;
        C3160bo0.f();
        AS as3 = AbstractC3759eC0.a;
        ((NotificationManager) context.getApplicationContext().getSystemService("notification")).cancel(7361);
        AS as22 = AbstractC2102Uf0.a;
        AbstractC2102Uf0.b(context, "KEYGUIDE saved from=" + str + " checked=" + g);
        c4006fB0.a.setValue("");
        c4006fB0.d.setValue(null);
        c4006fB0.d(false);
        c4006fB0.f.setValue(Boolean.FALSE);
        return Boolean.TRUE;
    }
}
