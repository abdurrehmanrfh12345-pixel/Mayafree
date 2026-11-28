package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: cP2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3312cP2 {
    public static final WF1 a = new WF1(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static final void a(String str, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(74551216);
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
            InterfaceC0216Cb1 e = a.e(c9113zb1, false, null, null, interfaceC0439Ef0, 7);
            float f = X51.b;
            InterfaceC0216Cb1 o = androidx.compose.foundation.layout.a.o(e, 0.0f, f, 1);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i3 = to.P;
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C1854Rv0 l = M03.l();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC0699Gs0.a(l, null, d.l(c9113zb1, 20), C1589Ph.c().k, to, 432, 0);
            AbstractC8216w03.a(to, d.p(c9113zb1, f));
            C6655pl2 x = C1779Rc1.x();
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to, i2 & 14, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C9080zT0(str, interfaceC0439Ef0, i, 2);
        }
    }

    public static final void b(C5908mm1 c5908mm1, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(1353526512);
        if ((i & 14) == 0) {
            i2 = (to.g(c5908mm1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-444472346, to, new C8131vg((Object) interfaceC0439Ef0, (Object) c5908mm1, (Object) AbstractC6217o03.j(C9044zK0.a, c5908mm1.b, new C5658lm1(((Context) to.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext(), c5908mm1, null), to, 518), 18)), to, 196656, 29);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(c5908mm1, interfaceC0439Ef0, i, 2);
        }
    }

    public static final void c(InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        Object obj;
        to.d0(-647163295);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C6864qb1.Y, to, 3080, 6);
            C6390oi c6390oi = new C6390oi(AbstractC6908qm1.d, 1);
            C0644Ge1 c0644Ge1 = C0644Ge1.n0;
            C2830aU1 c2830aU1 = C2830aU1.V;
            C8362wb0 c8362wb0 = new C8362wb0(new C8612xb0(new C8612xb0(c6390oi, c0644Ge1, c2830aU1), C0644Ge1.o0, c2830aU1));
            while (true) {
                if (!c8362wb0.a()) {
                    obj = null;
                    break;
                } else {
                    obj = c8362wb0.next();
                    if (TX2.b(((C5908mm1) obj).b, (String) interfaceC1367Nd1.getValue())) {
                        break;
                    }
                }
            }
            C5908mm1 c5908mm1 = (C5908mm1) obj;
            to.b0(1736698368);
            boolean g = ((i2 & 14) == 4) | to.g(c5908mm1) | to.g(interfaceC1367Nd1);
            Object Q = to.Q();
            Object obj2 = OO.a;
            if (g || Q == obj2) {
                Q = new GR0(c5908mm1, interfaceC0439Ef0, interfaceC1367Nd1);
                to.l0(Q);
            }
            to.r(false);
            PU2.a(false, (InterfaceC0439Ef0) Q, to, 0, 1);
            to.b0(1736700269);
            if (c5908mm1 != null) {
                to.b0(1736701952);
                boolean g2 = to.g(interfaceC1367Nd1);
                Object Q2 = to.Q();
                if (g2 || Q2 == obj2) {
                    Q2 = new A71(interfaceC1367Nd1, 8);
                    to.l0(Q2);
                }
                to.r(false);
                b(c5908mm1, (InterfaceC0439Ef0) Q2, to, 0);
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new H4(i, 9, interfaceC0439Ef0);
                    return;
                }
                return;
            }
            to.r(false);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-159293865, to, new C3726e4(interfaceC0439Ef0, interfaceC1367Nd1, 17)), to, 196608, 31);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new H4(i, 10, interfaceC0439Ef0);
        }
    }

    public static final void d(C6408om1 c6408om1, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        to.d0(1613077223);
        HR2.b(d.d(C9113zb1.b, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-1386803561, to, new C8131vg(c6408om1, (Context) to.l(AndroidCompositionLocals_androidKt.b), interfaceC0543Ff0, 19)), to, 12582918, 126);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(c6408om1, interfaceC0543Ff0, i, 3);
        }
    }

    public static List e(List list, EX ex) {
        EnumC6735q50 enumC6735q50 = EnumC6735q50.T;
        EnumC6735q50 enumC6735q502 = ex.a;
        if (enumC6735q502 == enumC6735q50 || enumC6735q502 == EnumC6735q50.U) {
            Iterator it = list.iterator();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                EnumC6735q50 enumC6735q503 = ((EX) it.next()).a;
                if (enumC6735q503 == EnumC6735q50.T || enumC6735q503 == EnumC6735q50.U) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    int i3 = i + 1;
                    if (i < 0) {
                        TK.s();
                        throw null;
                    }
                    if (i != i2) {
                        arrayList.add(obj);
                    }
                    i = i3;
                }
                return arrayList;
            }
        }
        return list.size() < 3 ? SK.e0(ex, list) : list;
    }

    public static final boolean f(WF1 wf1, long j) {
        float e = C7891ui1.e(j);
        if (wf1.a <= e && e <= wf1.c) {
            float f = C7891ui1.f(j);
            if (wf1.b <= f && f <= wf1.d) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x012f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long g(C8827yS1 c8827yS1, long j, VR1 vr1) {
        GD0 gd0;
        GD0 c;
        long a2;
        int f;
        int f2;
        float k;
        float b;
        int f3;
        C2507Yc1 c2507Yc1 = (C2507Yc1) c8827yS1.a.c.e(vr1.c);
        if (c2507Yc1 == null || (gd0 = c8827yS1.k) == null || (c = c2507Yc1.c()) == null) {
            return 9205357640488583168L;
        }
        InterfaceC0439Ef0 interfaceC0439Ef0 = c2507Yc1.c;
        C2332Wk2 c2332Wk2 = (C2332Wk2) interfaceC0439Ef0.a();
        int b2 = c2332Wk2 == null ? 0 : c2507Yc1.b(c2332Wk2);
        int i = vr1.b;
        if (i > b2) {
            return 9205357640488583168L;
        }
        float e = C7891ui1.e(c.t(gd0, ((C7891ui1) c8827yS1.q.getValue()).a));
        C2332Wk2 c2332Wk22 = (C2332Wk2) interfaceC0439Ef0.a();
        if (c2332Wk22 == null) {
            a2 = C4904il2.b;
        } else {
            int b3 = c2507Yc1.b(c2332Wk22);
            if (b3 < 1) {
                a2 = C4904il2.b;
            } else {
                int f4 = c2332Wk22.f(BU2.l(i, 0, b3 - 1));
                a2 = JO2.a(c2332Wk22.i(f4), c2332Wk22.e(f4, true));
            }
        }
        if (C4904il2.b(a2)) {
            C2332Wk2 c2332Wk23 = (C2332Wk2) interfaceC0439Ef0.a();
            k = (c2332Wk23 != null && (f3 = c2332Wk23.f(i)) < c2332Wk23.b.f) ? c2332Wk23.g(f3) : -1.0f;
        } else {
            int i2 = (int) (a2 >> 32);
            C2332Wk2 c2332Wk24 = (C2332Wk2) interfaceC0439Ef0.a();
            float g = (c2332Wk24 != null && (f = c2332Wk24.f(i2)) < c2332Wk24.b.f) ? c2332Wk24.g(f) : -1.0f;
            int i3 = ((int) (4294967295L & a2)) - 1;
            C2332Wk2 c2332Wk25 = (C2332Wk2) interfaceC0439Ef0.a();
            float h = (c2332Wk25 != null && (f2 = c2332Wk25.f(i3)) < c2332Wk25.b.f) ? c2332Wk25.h(f2) : -1.0f;
            k = BU2.k(e, Math.min(g, h), Math.max(g, h));
        }
        if (k == -1.0f) {
            return 9205357640488583168L;
        }
        if (!C0411Dy0.a(j, 0L) && Math.abs(e - k) > ((int) (j >> 32)) / 2) {
            return 9205357640488583168L;
        }
        C2332Wk2 c2332Wk26 = (C2332Wk2) interfaceC0439Ef0.a();
        if (c2332Wk26 != null) {
            int f5 = c2332Wk26.f(i);
            C2091Uc1 c2091Uc1 = c2332Wk26.b;
            if (f5 < c2091Uc1.f) {
                float d = c2091Uc1.d(f5);
                b = ((c2091Uc1.b(f5) - d) / 2) + d;
                if (b != -1.0f) {
                    return 9205357640488583168L;
                }
                return gd0.t(c, HO2.a(k, b));
            }
        }
        b = -1.0f;
        if (b != -1.0f) {
        }
    }

    public static void h(String str, InterfaceC0439Ef0 interfaceC0439Ef0) {
        C0881Il2 c0881Il2 = new C0881Il2(interfaceC0439Ef0);
        c0881Il2.setDaemon(true);
        c0881Il2.setName(str);
        c0881Il2.start();
    }

    public static final WF1 i(GD0 gd0) {
        WF1 c = IY2.c(gd0);
        long f = gd0.f(c.f());
        long f2 = gd0.f(HO2.a(c.c, c.d));
        return new WF1(C7891ui1.e(f), C7891ui1.f(f), C7891ui1.e(f2), C7891ui1.f(f2));
    }
}
