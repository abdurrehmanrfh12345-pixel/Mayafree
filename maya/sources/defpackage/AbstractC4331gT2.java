package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.ui.facelock.WatchmanActivity;
import java.util.List;
import java.util.ListIterator;

/* renamed from: gT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4331gT2 {
    public static final void a(C1620Po2 c1620Po2, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0, P8 p8, InterfaceC0543Ff0 interfaceC0543Ff02, C5802mM c5802mM, TO to, int i) {
        int i2;
        C6986r52 c6986r52;
        C3115bd c3115bd;
        Object obj;
        C0640Gd1 c0640Gd1;
        boolean z;
        int i3;
        to.d0(-114689412);
        if ((i & 6) == 0) {
            i2 = (to.g(c1620Po2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(p8) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.i(interfaceC0543Ff02) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.i(c5802mM) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && to.F()) {
            to.V();
        } else {
            int i4 = i2 & 14;
            boolean z2 = i4 == 4;
            Object Q = to.Q();
            Object obj2 = OO.a;
            if (z2 || Q == obj2) {
                Q = new C3115bd(c1620Po2, p8);
                to.l0(Q);
            }
            C3115bd c3115bd2 = (C3115bd) Q;
            boolean z3 = i4 == 4;
            Object Q2 = to.Q();
            Object obj3 = Q2;
            if (z3 || Q2 == obj2) {
                Object[] objArr = {c1620Po2.c()};
                C6986r52 c6986r522 = new C6986r52();
                c6986r522.addAll(AbstractC6140ni.K(objArr));
                to.l0(c6986r522);
                obj3 = c6986r522;
            }
            C6986r52 c6986r523 = (C6986r52) obj3;
            boolean z4 = i4 == 4;
            Object Q3 = to.Q();
            if (z4 || Q3 == obj2) {
                long[] jArr = VN1.a;
                Q3 = new C0640Gd1();
                to.l0(Q3);
            }
            C0640Gd1 c0640Gd12 = (C0640Gd1) Q3;
            if (!c6986r523.contains(c1620Po2.c())) {
                c6986r523.clear();
                c6986r523.add(c1620Po2.c());
            }
            Object c = c1620Po2.c();
            C3419cq1 c3419cq1 = c1620Po2.d;
            if (TX2.b(c, c3419cq1.getValue())) {
                if (c6986r523.size() != 1 || !TX2.b(c6986r523.get(0), c1620Po2.c())) {
                    c6986r523.clear();
                    c6986r523.add(c1620Po2.c());
                }
                if (c0640Gd12.e != 1 || c0640Gd12.b(c1620Po2.c())) {
                    c0640Gd12.a();
                }
                c3115bd2.b = p8;
            }
            if (!TX2.b(c1620Po2.c(), c3419cq1.getValue()) && !c6986r523.contains(c3419cq1.getValue())) {
                ListIterator listIterator = c6986r523.listIterator();
                int i5 = 0;
                while (true) {
                    C7910un0 c7910un0 = (C7910un0) listIterator;
                    if (!c7910un0.hasNext()) {
                        i3 = -1;
                        i5 = -1;
                        break;
                    }
                    Object l = interfaceC0543Ff02.l(c7910un0.next());
                    ListIterator listIterator2 = listIterator;
                    if (TX2.b(l, interfaceC0543Ff02.l(c3419cq1.getValue()))) {
                        i3 = -1;
                        break;
                    } else {
                        i5++;
                        listIterator = listIterator2;
                    }
                }
                if (i5 == i3) {
                    c6986r523.add(c3419cq1.getValue());
                } else {
                    c6986r523.set(i5, c3419cq1.getValue());
                }
            }
            if (c0640Gd12.b(c3419cq1.getValue()) && c0640Gd12.b(c1620Po2.c())) {
                to.b0(915535767);
                to.r(false);
                c0640Gd1 = c0640Gd12;
                c6986r52 = c6986r523;
                c3115bd = c3115bd2;
                obj = obj2;
            } else {
                boolean z5 = false;
                to.b0(912931457);
                c0640Gd12.a();
                int size = c6986r523.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj4 = c6986r523.get(i6);
                    C0640Gd1 c0640Gd13 = c0640Gd12;
                    C6986r52 c6986r524 = c6986r523;
                    c0640Gd13.i(obj4, AbstractC1416Np2.o(885640742, to, new C2089Uc(c1620Po2, obj4, interfaceC0543Ff0, c3115bd2, c6986r524, c5802mM, 0)));
                    i6++;
                    c0640Gd12 = c0640Gd13;
                    c6986r523 = c6986r524;
                    obj2 = obj2;
                    z5 = false;
                }
                c6986r52 = c6986r523;
                c3115bd = c3115bd2;
                obj = obj2;
                boolean z6 = z5;
                c0640Gd1 = c0640Gd12;
                to.r(z6);
            }
            C3115bd c3115bd3 = c3115bd;
            boolean g = to.g(c1620Po2.f()) | to.g(c3115bd3);
            Object Q4 = to.Q();
            Object obj5 = obj;
            if (g || Q4 == obj5) {
                Q4 = (C3822eS) interfaceC0543Ff0.l(c3115bd3);
                to.l0(Q4);
            }
            C3822eS c3822eS = (C3822eS) Q4;
            c3115bd3.getClass();
            boolean g2 = to.g(c3115bd3);
            Object Q5 = to.Q();
            if (g2 || Q5 == obj5) {
                Q5 = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                to.l0(Q5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q5;
            InterfaceC1367Nd1 m = AbstractC6217o03.m(c3822eS.d, to);
            C1620Po2 c1620Po22 = c3115bd3.a;
            if (TX2.b(c1620Po22.c(), c1620Po22.d.getValue())) {
                interfaceC1367Nd1.setValue(Boolean.FALSE);
            } else if (m.getValue() != null) {
                interfaceC1367Nd1.setValue(Boolean.TRUE);
            }
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            InterfaceC0216Cb1 interfaceC0216Cb12 = C9113zb1.b;
            if (booleanValue) {
                to.b0(249037309);
                C1101Ko2 a = AbstractC2036To2.a(c3115bd3.a, AbstractC7936ut2.h, null, to, 0, 2);
                boolean g3 = to.g(a);
                Object Q6 = to.Q();
                if (g3 || Q6 == obj5) {
                    C6466p02 c6466p02 = (C6466p02) m.getValue();
                    if (c6466p02 == null || c6466p02.a) {
                        interfaceC0216Cb12 = LZ2.g(interfaceC0216Cb12);
                    }
                    Q6 = interfaceC0216Cb12.k(new C2864ad(c3115bd3, a, m));
                    to.l0(Q6);
                }
                interfaceC0216Cb12 = (InterfaceC0216Cb1) Q6;
                to.r(false);
            } else {
                to.b0(249353726);
                to.r(false);
            }
            InterfaceC0216Cb1 k = interfaceC0216Cb1.k(interfaceC0216Cb12);
            Object Q7 = to.Q();
            if (Q7 == obj5) {
                Q7 = new C2297Wc(c3115bd3);
                to.l0(Q7);
            }
            C2297Wc c2297Wc = (C2297Wc) Q7;
            int i7 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, k);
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
            YQ2.c(to, JO.f, c2297Wc);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            to.b0(-1491001814);
            int size2 = c6986r52.size();
            int i8 = 0;
            while (i8 < size2) {
                C6986r52 c6986r525 = c6986r52;
                Object obj6 = c6986r525.get(i8);
                to.Z(1908315325, interfaceC0543Ff02.l(obj6));
                InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) c0640Gd1.e(obj6);
                if (interfaceC0959Jf0 == null) {
                    to.b0(-971711888);
                    z = false;
                } else {
                    z = false;
                    to.b0(1908317105);
                    interfaceC0959Jf0.j(to, 0);
                }
                to.r(z);
                to.r(z);
                i8++;
                c6986r52 = c6986r525;
            }
            to.r(false);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5226k3(c1620Po2, interfaceC0216Cb1, interfaceC0543Ff0, p8, interfaceC0543Ff02, c5802mM, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00eb, code lost:
    
        if (defpackage.TX2.b(r44.Q(), java.lang.Integer.valueOf(r11)) == false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(String str, long j, long j2, EnumC1290Mk0 enumC1290Mk0, InterfaceC0216Cb1 interfaceC0216Cb1, NB1 nb1, TO to, int i, int i2) {
        int i3;
        NB1 nb12;
        boolean z;
        C6060nO c6060nO;
        C9113zb1 c9113zb1;
        boolean z2;
        NB1 nb13;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-1958829103);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.f(j2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= to.g(enumC1290Mk0) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        int i5 = i2 & 32;
        if (i5 != 0) {
            i4 = 221184 | i3;
        } else if ((458752 & i) == 0) {
            nb12 = nb1;
            i4 |= to.g(nb12) ? 131072 : 65536;
            if ((374491 & i4) == 74898 || !to.F()) {
                C9113zb1 c9113zb12 = C9113zb1.b;
                NB1 nb14 = i5 == 0 ? null : nb12;
                float f = enumC1290Mk0.N;
                InterfaceC0216Cb1 a = AbstractC6832qT1.a(d.l(c9113zb12, f), C0551Fh0.f0);
                I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                int i6 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, a);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                z = to.a instanceof InterfaceC1693Qh;
                if (z) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                NB1 nb15 = nb14;
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                C6060nO c6060nO2 = JO.f;
                YQ2.c(to, c6060nO2, e);
                C6060nO c6060nO3 = JO.e;
                YQ2.c(to, c6060nO3, n);
                C6060nO c6060nO4 = JO.g;
                int i7 = i4;
                if (to.O) {
                    c6060nO = c6060nO3;
                } else {
                    c6060nO = c6060nO3;
                }
                AbstractC4244g8.n(i6, to, i6, c6060nO4);
                C6060nO c6060nO5 = JO.d;
                YQ2.c(to, c6060nO5, h);
                b bVar = b.a;
                InterfaceC0216Cb1 l = d.l(c9113zb12, f);
                C6054nM1 c6054nM1 = AbstractC6304oM1.a;
                InterfaceC0216Cb1 c = BX2.c(enumC1290Mk0.O, j2, a.b(l, j, c6054nM1), c6054nM1);
                I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
                int i8 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, c);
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
                YQ2.c(to, c6060nO2, e2);
                YQ2.c(to, c6060nO, n2);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                    AbstractC4244g8.n(i8, to, i8, c6060nO4);
                }
                YQ2.c(to, c6060nO5, h2);
                C6655pl2 n3 = AbstractC8082vT2.n(enumC1290Mk0.P, to);
                long j3 = C0651Gg0.a;
                AbstractC2020Tk2.b(str, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, n3, to, i7 & 14, 3072, 57338);
                to.r(true);
                to.b0(1921768303);
                if (nb15 != null) {
                    boolean z3 = nb15 == NB1.P || nb15 == NB1.Q;
                    c9113zb1 = c9113zb12;
                    InterfaceC0216Cb1 b = bVar.b(c9113zb1, C7363sb1.W);
                    float f2 = -AbstractC0443Eg0.X;
                    InterfaceC0216Cb1 c2 = BX2.c(AbstractC0443Eg0.W, j3, a.b(d.l(androidx.compose.foundation.layout.a.j(b, f2, f2), AbstractC0443Eg0.V), z3 ? C0651Gg0.A : C0651Gg0.l, c6054nM1), c6054nM1);
                    z2 = false;
                    AbstractC5426kr.a(c2, to, 0);
                } else {
                    c9113zb1 = c9113zb12;
                    z2 = false;
                }
                to.r(z2);
                to.r(true);
                nb13 = nb15;
                interfaceC0216Cb12 = c9113zb1;
            } else {
                to.V();
                nb13 = nb12;
                interfaceC0216Cb12 = interfaceC0216Cb1;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C1187Lk0(str, j, j2, enumC1290Mk0, interfaceC0216Cb12, nb13, i, i2);
                return;
            }
            return;
        }
        nb12 = nb1;
        if ((374491 & i4) == 74898) {
        }
        C9113zb1 c9113zb122 = C9113zb1.b;
        if (i5 == 0) {
        }
        float f3 = enumC1290Mk0.N;
        InterfaceC0216Cb1 a2 = AbstractC6832qT1.a(d.l(c9113zb122, f3), C0551Fh0.f0);
        I61 e3 = AbstractC5426kr.e(C7363sb1.O, false);
        int i62 = to.P;
        InterfaceC3431ct1 n4 = to.n();
        InterfaceC0216Cb1 h3 = CP0.h(to, a2);
        KO.f.getClass();
        C0995Jo0 c0995Jo02 = JO.b;
        z = to.a instanceof InterfaceC1693Qh;
        if (z) {
        }
    }

    public static boolean c() {
        WatchmanActivity watchmanActivity = WatchmanActivity.p0;
        return watchmanActivity != null && watchmanActivity.n0;
    }

    public static final long d(NB1 nb1) {
        if (nb1 == NB1.P || nb1 == NB1.Q) {
            List list = C0651Gg0.H;
            return C0651Gg0.A;
        }
        List list2 = C0651Gg0.H;
        return C0651Gg0.h;
    }

    public static InterfaceC0216Cb1 e(InterfaceC0216Cb1 interfaceC0216Cb1, C1357Nb c1357Nb) {
        return interfaceC0216Cb1.k(new PointerHoverIconModifierElement(c1357Nb, false));
    }
}
