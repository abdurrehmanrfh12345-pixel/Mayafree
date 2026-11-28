package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: bZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3102bZ2 {
    public static final void a(String str, String str2, GU0 gu0, TO to, int i) {
        int i2;
        String str3;
        C0767Hj0 c0767Hj0;
        AS as;
        boolean z;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        to.d0(1026105256);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(gu0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            AbstractC6793qJ2.e(to, new C3754eB((Context) to.l(AndroidCompositionLocals_androidKt.b), null), C0589Fq2.a);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(C2748aA.i, to);
            Object Q = to.Q();
            C0767Hj0 c0767Hj02 = OO.a;
            if (Q == c0767Hj02) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            to.b0(-41817122);
            String obj = AbstractC1564Pa2.s0(str).toString();
            if (AbstractC2396Xa2.p(obj)) {
                obj = p13.g(R.string.toolsui_chess_you, to);
            }
            String str4 = obj;
            to.r(false);
            String obj2 = AbstractC1564Pa2.s0(str2).toString();
            if (AbstractC2396Xa2.p(obj2)) {
                obj2 = "Maya";
            }
            String str5 = obj2;
            to.b0(-41813046);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj02) {
                Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q2;
            Object k = AbstractC2628Zg2.k(-41811190, to, false);
            if (k == c0767Hj02) {
                k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-41809462, to, false);
            if (k2 == c0767Hj02) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            to.r(false);
            AS as2 = (AS) interfaceC7329sT;
            AbstractC5833mT2.f(p13.g(R.string.toolsui_carrom_title, to), gu0, p13.g(R.string.toolsui_gz_back, to), null, false, null, GM.a, AbstractC1416Np2.o(-1367725872, to, new C7217s1(str5, str4, d, as2, (InterfaceC1367Nd1) k2, interfaceC1367Nd13, interfaceC1367Nd14)), to, ((i2 >> 3) & 112) | 14155776, 56);
            to.b0(-41648538);
            if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                String g = p13.g(R.string.toolsui_carrom_new_title, to);
                to.b0(-41645157);
                Object Q3 = to.Q();
                c0767Hj0 = c0767Hj02;
                if (Q3 == c0767Hj0) {
                    interfaceC1367Nd12 = interfaceC1367Nd13;
                    Q3 = new HA(interfaceC1367Nd12, 6);
                    to.l0(Q3);
                } else {
                    interfaceC1367Nd12 = interfaceC1367Nd13;
                }
                to.r(false);
                as = as2;
                str3 = str5;
                z = false;
                AbstractC8082vT2.b(g, (InterfaceC0439Ef0) Q3, p13.g(R.string.toolsui_proom_cancel, to), AbstractC1416Np2.o(1363412002, to, new Q6(str5, d, as2, interfaceC1367Nd12)), null, null, false, to, 3120, 112);
            } else {
                str3 = str5;
                c0767Hj0 = c0767Hj02;
                as = as2;
                z = false;
            }
            to.r(z);
            if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
                String h = p13.h(R.string.toolsui_carrom_quit_confirm, new Object[]{str3}, to);
                to.b0(-41621121);
                Object Q4 = to.Q();
                if (Q4 == c0767Hj0) {
                    interfaceC1367Nd1 = interfaceC1367Nd14;
                    Q4 = new HA(interfaceC1367Nd1, 7);
                    to.l0(Q4);
                } else {
                    interfaceC1367Nd1 = interfaceC1367Nd14;
                }
                to.r(z);
                AbstractC8082vT2.b(h, (InterfaceC0439Ef0) Q4, p13.g(R.string.toolsui_proom_cancel, to), null, p13.g(R.string.toolsui_carrom_quit_yes, to), new JA(as, interfaceC1367Nd1, 1), true, to, 1572912, 8);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6008nB(str, str2, gu0, i, 0);
        }
    }

    public static final void b(EnumC2999bA enumC2999bA, String str, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        int i2;
        int i3;
        to.d0(-829082771);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC2999bA) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i2;
        if ((i4 & 731) == 146 && to.F()) {
            to.V();
        } else {
            to.b0(2019434102);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g(enumC2999bA, c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(2019435923, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            to.r(false);
            List m = TK.m(new C1727Qp1(EnumC2999bA.T, Integer.valueOf(R.string.toolsui_carrom_level_easy)), new C1727Qp1(EnumC2999bA.U, Integer.valueOf(R.string.toolsui_carrom_level_medium)), new C1727Qp1(EnumC2999bA.V, Integer.valueOf(R.string.toolsui_carrom_level_hard)));
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(10), C7363sb1.b0, to, 54);
            int i5 = to.P;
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
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC5833mT2.g(p13.h(R.string.toolsui_carrom_level, new Object[]{str}, to), null, 0L, to, 0);
            to.b0(860814428);
            ArrayList arrayList = new ArrayList(UK.t(m, 10));
            Iterator it = m.iterator();
            while (it.hasNext()) {
                arrayList.add(new C3649dl0(p13.g(((Number) ((C1727Qp1) it.next()).O).intValue(), to), null));
            }
            to.r(false);
            Iterator it2 = m.iterator();
            int i6 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i3 = -1;
                    break;
                } else {
                    if (((C1727Qp1) it2.next()).N == ((EnumC2999bA) interfaceC1367Nd1.getValue())) {
                        i3 = i6;
                        break;
                    }
                    i6++;
                }
            }
            AbstractC5833mT2.c(arrayList, i3, new C6258oB(m, interfaceC1367Nd1, 0), null, null, to, 8, 24);
            AbstractC5833mT2.g(p13.g(R.string.toolsui_carrom_first, to), null, 0L, to, 0);
            List m2 = TK.m(new C3649dl0(p13.g(R.string.toolsui_carrom_first_me, to), null), new C3649dl0(str, null));
            int i7 = !((Boolean) interfaceC1367Nd12.getValue()).booleanValue() ? 1 : 0;
            to.b0(860827943);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new C6975r3(interfaceC1367Nd12, 16);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC5833mT2.c(m2, i7, (InterfaceC0543Ff0) Q2, null, null, to, 384, 24);
            String h2 = IB0.h(c9113zb1, 4, to, R.string.toolsui_carrom_start, to);
            to.b0(860832461);
            boolean z = (i4 & 896) == 256;
            Object Q3 = to.Q();
            if (z || Q3 == c0767Hj0) {
                Q3 = new C6508pB(interfaceC0959Jf0, interfaceC1367Nd1, interfaceC1367Nd12, 0);
                to.l0(Q3);
            }
            to.r(false);
            AbstractC5833mT2.q(h2, (InterfaceC0439Ef0) Q3, null, null, false, to, 0, 28);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) enumC2999bA, (Object) str, (Object) interfaceC0959Jf0, i, 9);
        }
    }

    public static final void c(InterfaceC7081rT1 interfaceC7081rT1) {
        AbstractC4793iJ2.g(interfaceC7081rT1).B();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [nE0, java.lang.Object, ZM1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [ur2, nE0, java.lang.Object] */
    public static InterfaceC6021nE0 d(InterfaceC0439Ef0 interfaceC0439Ef0) {
        int C = AbstractC8195vw.C(3);
        if (C == 0) {
            return new C0021Ae2(interfaceC0439Ef0);
        }
        q13 q13Var = q13.c0;
        if (C == 1) {
            ?? obj = new Object();
            obj.N = interfaceC0439Ef0;
            obj.O = q13Var;
            return obj;
        }
        if (C != 2) {
            throw new RuntimeException();
        }
        ?? obj2 = new Object();
        obj2.N = interfaceC0439Ef0;
        obj2.O = q13Var;
        return obj2;
    }
}
