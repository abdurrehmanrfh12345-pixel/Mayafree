package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CallLog;
import android.provider.ContactsContract;
import android.widget.Toast;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class L03 {
    public static final void a(C8970z12 c8970z12, EnumC2719a22 enumC2719a22, boolean z, C7486t52 c7486t52, C31 c31, C80 c80, C31 c312, ZX zx, C6246o8 c6246o8, C31 c313, F31 f31, F31 f312, GR0 gr0, TO to, int i, int i2) {
        to.d0(-141872376);
        int d = c8970z12.d();
        boolean z2 = d == 1;
        C1589Ph.a.a();
        AbstractC6028nG.f(d.d(C9113zb1.b, 1.0f), AbstractC6304oM1.b(20), HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(-115220100, to, new C7227s31(d, c8970z12, z2, enumC2719a22, c31, z, f312, f31, c7486t52, c80, zx, c312, c6246o8, gr0, c313)), to, 196614);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7477t31(c8970z12, enumC2719a22, z, c7486t52, c31, c80, c312, zx, c6246o8, c313, f31, f312, gr0, i, i2);
        }
    }

    public static final void b(C8720y12 c8720y12, InterfaceC0439Ef0 interfaceC0439Ef0, C5480l4 c5480l4, TO to, int i) {
        int i2;
        to.d0(-1729987475);
        if ((i & 14) == 0) {
            i2 = (to.g(c8720y12) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c5480l4) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            to.b0(182396979);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6217o03.g(c8720y12.d, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            C1589Ph.a.a();
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-577937627, to, new A80(c5480l4, interfaceC1367Nd1, 2)), null, AbstractC1416Np2.o(1581146467, to, new C5476l3(interfaceC0439Ef0, 16)), null, AbstractC1416Np2.o(-554736735, to, new C7727u31(c8720y12, 0)), AbstractC1416Np2.o(524805312, to, new C7225s3(interfaceC1367Nd1, 24)), null, C1589Ph.c().h, 0L, 0L, 0L, 0.0f, null, to, ((i3 >> 3) & 14) | 1772592, 0, 16020);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0((Object) c8720y12, interfaceC0439Ef0, (InterfaceC0751Hf0) c5480l4, i, 2);
        }
    }

    public static final void c(C8970z12 c8970z12, InterfaceC0439Ef0 interfaceC0439Ef0, L7 l7, TO to, int i) {
        to.d0(-1774638130);
        to.b0(-1103003602);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g(c8970z12.c, c7562tO2);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        Object k = AbstractC2628Zg2.k(-1103001592, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(c8970z12.d, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        to.r(false);
        C1589Ph.a.a();
        AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(1194155142, to, new L7(l7, interfaceC1367Nd1, interfaceC1367Nd12, 8)), null, AbstractC1416Np2.o(1612043844, to, new C5476l3(interfaceC0439Ef0, 17)), null, AbstractC7555tN.m, AbstractC1416Np2.o(91393249, to, new C5976n3(interfaceC1367Nd1, interfaceC1367Nd12, 1)), null, C1589Ph.c().h, 0L, 0L, 0L, 0.0f, null, to, ((i >> 3) & 14) | 1772592, 0, 16020);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0((Object) c8970z12, interfaceC0439Ef0, (InterfaceC0751Hf0) l7, i, 3);
        }
    }

    public static final void d(int i, TO to) {
        to.d0(856722847);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            C1589Ph.a.a();
            AbstractC6028nG.f(d.d(C9113zb1.b, 1.0f), AbstractC6304oM1.b(20), HY2.a(C1589Ph.c().h, to), null, null, AbstractC7555tN.j, to, 196614);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 28);
        }
    }

    public static final void e(C8970z12 c8970z12, InterfaceC0439Ef0 interfaceC0439Ef0, C5480l4 c5480l4, TO to, int i) {
        to.d0(-1398643270);
        to.b0(1461087901);
        Object obj = c8970z12.a;
        boolean g = to.g(obj);
        Object Q = to.Q();
        Object obj2 = OO.a;
        List<C8720y12> list = c8970z12.m;
        Object obj3 = Q;
        if (g || Q == obj2) {
            C7486t52 c7486t52 = new C7486t52();
            for (C8720y12 c8720y12 : list) {
                c7486t52.put(Integer.valueOf(c8720y12.b), Boolean.valueOf(c8720y12.g));
            }
            to.l0(c7486t52);
            obj3 = c7486t52;
        }
        C7486t52 c7486t522 = (C7486t52) obj3;
        to.r(false);
        to.b0(1461092826);
        boolean g2 = to.g(obj);
        Object Q2 = to.Q();
        Object obj4 = Q2;
        if (g2 || Q2 == obj2) {
            C7486t52 c7486t523 = new C7486t52();
            for (C8720y12 c8720y122 : list) {
                c7486t523.put(Integer.valueOf(c8720y122.b), c8720y122.d);
            }
            to.l0(c7486t523);
            obj4 = c7486t523;
        }
        C7486t52 c7486t524 = (C7486t52) obj4;
        to.r(false);
        List k0 = SK.k0(list, new C4528hG0(11));
        C1589Ph.a.a();
        AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(1914665586, to, new Q6(c5480l4, k0, c7486t522, c7486t524, 9)), null, AbstractC1416Np2.o(-1969691344, to, new C5476l3(interfaceC0439Ef0, 18)), null, AbstractC1416Np2.o(-1559080978, to, new C4675hr(c8970z12, 2)), AbstractC1416Np2.o(793707853, to, new L7(k0, c7486t522, c7486t524, 9)), null, C1589Ph.c().h, 0L, 0L, 0L, 0.0f, null, to, ((i >> 3) & 14) | 1772592, 0, 16020);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0((Object) c8970z12, interfaceC0439Ef0, (InterfaceC0751Hf0) c5480l4, i, 4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0252, code lost:
    
        if (defpackage.TX2.b(r63.Q(), java.lang.Integer.valueOf(r4)) == false) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int, boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(int i, TO to) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        TO to2;
        C2723a32 c2723a32;
        Context context;
        C0767Hj0 c0767Hj0;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        boolean z;
        C2723a32 c2723a322;
        InterfaceC1367Nd1 interfaceC1367Nd16;
        Object obj;
        InterfaceC1367Nd1 interfaceC1367Nd17;
        boolean z2;
        Context context2;
        InterfaceC1367Nd1 interfaceC1367Nd18;
        Context context3;
        Object obj2;
        InterfaceC1367Nd1 interfaceC1367Nd19;
        InterfaceC1367Nd1 interfaceC1367Nd110;
        Object obj3;
        InterfaceC1367Nd1 interfaceC1367Nd111;
        InterfaceC1367Nd1 interfaceC1367Nd112;
        String h;
        InterfaceC1367Nd1 interfaceC1367Nd113;
        to.d0(-400176766);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context4 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-526991867);
            Object Q = to.Q();
            C0767Hj0 c0767Hj02 = OO.a;
            if (Q == c0767Hj02) {
                Q = C2723a32.I.n(context4);
                to.l0(Q);
            }
            C2723a32 c2723a323 = (C2723a32) Q;
            to.r(false);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj02) {
                Q2 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q2).N;
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(c2723a323.f, to);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(c2723a323.h, to);
            InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(c2723a323.j, to);
            InterfaceC1367Nd1 d4 = AbstractC6571pQ2.d(c2723a323.A, to);
            AbstractC6793qJ2.e(to, new C8477x31(c2723a323, null), C0589Fq2.a);
            InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AbstractC7048rL0.a);
            AbstractC6793qJ2.e(to, new C8977z31(interfaceC9036zI0, c2723a323, null), interfaceC9036zI0);
            List list = (List) d2.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : list) {
                if (!((C6100nY) obj4).d) {
                    arrayList.add(obj4);
                }
            }
            to.b0(-526942679);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj02) {
                Q3 = new C7486t52();
                to.l0(Q3);
            }
            C7486t52 c7486t52 = (C7486t52) Q3;
            Object k = AbstractC2628Zg2.k(-526939570, to, false);
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (k == c0767Hj02) {
                k = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-526937278, to, false);
            if (k2 == c0767Hj02) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-526934354, to, false);
            if (k3 == c0767Hj02) {
                k3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd116 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-526931935, to, false);
            if (k4 == c0767Hj02) {
                k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd117 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(-526930079, to, false);
            if (k5 == c0767Hj02) {
                k5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd118 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(-526925933, to, false);
            if (k6 == c0767Hj02) {
                k6 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd119 = (InterfaceC1367Nd1) k6;
            Object k7 = AbstractC2628Zg2.k(-526921330, to, false);
            if (k7 == c0767Hj02) {
                k7 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k7);
            }
            InterfaceC1367Nd1 interfaceC1367Nd120 = (InterfaceC1367Nd1) k7;
            Object k8 = AbstractC2628Zg2.k(-526919122, to, false);
            if (k8 == c0767Hj02) {
                k8 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k8);
            }
            InterfaceC1367Nd1 interfaceC1367Nd121 = (InterfaceC1367Nd1) k8;
            Object k9 = AbstractC2628Zg2.k(-526916946, to, false);
            if (k9 == c0767Hj02) {
                k9 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k9);
            }
            InterfaceC1367Nd1 interfaceC1367Nd122 = (InterfaceC1367Nd1) k9;
            Object k10 = AbstractC2628Zg2.k(-526911935, to, false);
            if (k10 == c0767Hj02) {
                k10 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k10);
            }
            InterfaceC1367Nd1 interfaceC1367Nd123 = (InterfaceC1367Nd1) k10;
            Object k11 = AbstractC2628Zg2.k(-526910263, to, false);
            if (k11 == c0767Hj02) {
                k11 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k11);
            }
            InterfaceC1367Nd1 interfaceC1367Nd124 = (InterfaceC1367Nd1) k11;
            Object k12 = AbstractC2628Zg2.k(-526905815, to, false);
            if (k12 == c0767Hj02) {
                k12 = new C7486t52();
                to.l0(k12);
            }
            C7486t52 c7486t522 = (C7486t52) k12;
            to.r(false);
            C9113zb1 c9113zb1 = C9113zb1.b;
            FillElement fillElement = d.c;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            ZK zk = new ZK(C1589Ph.c().f);
            c1589Ph.a();
            InterfaceC0216Cb1 a = a.a(fillElement, UG.g0(TK.m(zk, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i2 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, a);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z3 = to.a instanceof InterfaceC1693Qh;
            if (!z3) {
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
            YQ2.c(to, c6060nO, e);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O) {
                interfaceC1367Nd1 = interfaceC1367Nd119;
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd119;
            }
            AbstractC4244g8.n(i2, to, i2, c6060nO3);
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h2);
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(FY2.e(XT2.b(fillElement), FY2.d(0, to, 0, 1)), 16);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(14), C7363sb1.a0, to, 6);
            int i3 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, m);
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, a2);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            String h4 = p13.h(R.string.toolsui_home_intro, new Object[]{"admin"}, to);
            c1589Ph.a();
            C7486t52 c7486t523 = c7486t522;
            InterfaceC1367Nd1 interfaceC1367Nd125 = interfaceC1367Nd122;
            Context context5 = context4;
            AbstractC2020Tk2.b(h4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
            C2723a32 c2723a324 = c2723a323;
            TO to3 = to;
            j(((Boolean) d.getValue()).booleanValue(), new A31(c2723a324, 0), to3, 0);
            to3.b0(-760532104);
            Object Q4 = to.Q();
            if (Q4 == c0767Hj02) {
                interfaceC1367Nd12 = interfaceC1367Nd117;
                Q4 = new ON0(interfaceC1367Nd12, 18);
                to3.l0(Q4);
            } else {
                interfaceC1367Nd12 = interfaceC1367Nd117;
            }
            to3.r(false);
            InterfaceC1367Nd1 interfaceC1367Nd126 = interfaceC1367Nd12;
            ?? r0 = 0;
            RX2.c((InterfaceC0439Ef0) Q4, d.d(c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC7555tN.a, to, 805306422, 508);
            to3.b0(-760521983);
            Object Q5 = to.Q();
            if (Q5 == c0767Hj02) {
                interfaceC1367Nd13 = interfaceC1367Nd124;
                interfaceC1367Nd14 = interfaceC1367Nd118;
                Q5 = new C3131bh(interfaceC1367Nd13, interfaceC1367Nd14, 7);
                to3.l0(Q5);
            } else {
                interfaceC1367Nd13 = interfaceC1367Nd124;
                interfaceC1367Nd14 = interfaceC1367Nd118;
            }
            to3.r(false);
            InterfaceC1367Nd1 interfaceC1367Nd127 = interfaceC1367Nd13;
            InterfaceC1367Nd1 interfaceC1367Nd128 = interfaceC1367Nd14;
            RX2.c((InterfaceC0439Ef0) Q5, d.d(c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC7555tN.b, to, 805306422, 508);
            to3.b0(-760513848);
            if (!arrayList.isEmpty()) {
                k(0, to3, p13.g(R.string.toolsui_home_new_found, to3));
                Iterator it = arrayList.iterator();
                r0 = r0;
                while (it.hasNext()) {
                    C6100nY c6100nY = (C6100nY) it.next();
                    C7486t52 c7486t524 = c7486t523;
                    i(c6100nY, TX2.b(c7486t524.get(c6100nY.a.a), Boolean.TRUE), new C1585Pg(c7486t524, c6100nY, (AS) interfaceC7329sT, c2723a324, context5, interfaceC1367Nd116, interfaceC1367Nd127, interfaceC1367Nd1), to3, 8);
                    c7486t523 = c7486t524;
                    r0 = 0;
                }
            }
            to3.r(r0);
            k(r0, to3, p13.g(R.string.toolsui_home_my_devices, to3));
            if (((List) d3.getValue()).isEmpty()) {
                to3.b0(-2099585927);
                d(r0, to3);
                to3.r(r0);
                to2 = to3;
                c2723a32 = c2723a324;
                context = context5;
            } else {
                to3.b0(-2099462640);
                Iterator it2 = ((List) d3.getValue()).iterator();
                TO to4 = to3;
                while (it2.hasNext()) {
                    C8970z12 c8970z12 = (C8970z12) it2.next();
                    EnumC2719a22 enumC2719a22 = (EnumC2719a22) ((Map) d4.getValue()).get(c8970z12.a.toLowerCase(Locale.ROOT));
                    if (enumC2719a22 == null) {
                        enumC2719a22 = EnumC2719a22.R;
                    }
                    boolean booleanValue = ((Boolean) d.getValue()).booleanValue();
                    C31 c31 = new C31(c8970z12, interfaceC1367Nd114, 0);
                    C80 c80 = new C80(19, c8970z12, interfaceC1367Nd115);
                    C31 c312 = new C31(c8970z12, interfaceC1367Nd116, 1);
                    AS as = (AS) interfaceC7329sT;
                    Context context6 = context5;
                    ZX zx = new ZX(c8970z12, c7486t52, as, c2723a324, context6, 4);
                    C6246o8 c6246o8 = new C6246o8(as, c2723a324, c8970z12, context6);
                    InterfaceC1367Nd1 interfaceC1367Nd129 = interfaceC1367Nd125;
                    interfaceC1367Nd125 = interfaceC1367Nd129;
                    a(c8970z12, enumC2719a22, booleanValue, c7486t52, c31, c80, c312, zx, c6246o8, new C31(c8970z12, interfaceC1367Nd129, 2), new F31(c8970z12, interfaceC1367Nd127, interfaceC1367Nd120, 0), new F31(c8970z12, interfaceC1367Nd127, interfaceC1367Nd121, 1), new GR0((Object) c2723a324, (Object) c8970z12, context6, 5), to, 3080, 0);
                    to4 = to;
                    it2 = it2;
                    context5 = context6;
                    c2723a324 = c2723a324;
                }
                to2 = to4;
                c2723a32 = c2723a324;
                context = context5;
                to2.r(false);
            }
            AbstractC8216w03.a(to2, d.f(c9113zb1, 24));
            to2.r(true);
            to2.r(true);
            C8970z12 c8970z122 = (C8970z12) interfaceC1367Nd114.getValue();
            to2.b0(-526693422);
            if (c8970z122 == null) {
                c0767Hj0 = c0767Hj02;
                c2723a322 = c2723a32;
                z = false;
            } else {
                to2.b0(-1180397069);
                Object Q6 = to.Q();
                c0767Hj0 = c0767Hj02;
                if (Q6 == c0767Hj0) {
                    interfaceC1367Nd15 = interfaceC1367Nd114;
                    Q6 = new ON0(interfaceC1367Nd15, 19);
                    to2.l0(Q6);
                } else {
                    interfaceC1367Nd15 = interfaceC1367Nd114;
                }
                z = false;
                to2.r(false);
                c2723a322 = c2723a32;
                c(c8970z122, (InterfaceC0439Ef0) Q6, new L7(c2723a322, c8970z122, interfaceC1367Nd15, 10), to2, 56);
            }
            to2.r(z);
            C1727Qp1 c1727Qp1 = (C1727Qp1) interfaceC1367Nd115.getValue();
            to2.b0(-526682032);
            if (c1727Qp1 != null) {
                C8970z12 c8970z123 = (C8970z12) c1727Qp1.N;
                C8720y12 c8720y12 = (C8720y12) c1727Qp1.O;
                to2.b0(-1180385196);
                Object Q7 = to.Q();
                if (Q7 == c0767Hj0) {
                    interfaceC1367Nd16 = interfaceC1367Nd115;
                    Q7 = new ON0(interfaceC1367Nd16, 20);
                    to2.l0(Q7);
                } else {
                    interfaceC1367Nd16 = interfaceC1367Nd115;
                }
                to2.r(false);
                b(c8720y12, (InterfaceC0439Ef0) Q7, new C5480l4((Object) c2723a322, (Object) c8970z123, (Object) c8720y12, interfaceC1367Nd16, 17), to2, 48);
            }
            to2.r(false);
            C8970z12 c8970z124 = (C8970z12) interfaceC1367Nd116.getValue();
            to2.b0(-526671297);
            if (c8970z124 == null) {
                interfaceC1367Nd17 = interfaceC1367Nd116;
                context2 = context;
                z2 = false;
            } else {
                Iterator it3 = ((List) d3.getValue()).iterator();
                while (true) {
                    if (it3.hasNext()) {
                        obj = it3.next();
                        if (TX2.b(((C8970z12) obj).a, c8970z124.a)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                C8970z12 c8970z125 = (C8970z12) obj;
                if (c8970z125 != null) {
                    c8970z124 = c8970z125;
                }
                to2.b0(-1180370219);
                Object Q8 = to.Q();
                if (Q8 == c0767Hj0) {
                    interfaceC1367Nd17 = interfaceC1367Nd116;
                    Q8 = new ON0(interfaceC1367Nd17, 21);
                    to2.l0(Q8);
                } else {
                    interfaceC1367Nd17 = interfaceC1367Nd116;
                }
                z2 = false;
                to2.r(false);
                context2 = context;
                e(c8970z124, (InterfaceC0439Ef0) Q8, new C5480l4(context2, c2723a322, c8970z124, interfaceC1367Nd17), to2, 56);
            }
            to2.r(z2);
            C6100nY c6100nY2 = (C6100nY) interfaceC1367Nd1.getValue();
            to2.b0(-526648129);
            if (c6100nY2 == null) {
                context3 = context2;
            } else {
                String str = c6100nY2.a.b;
                String g = p13.g(R.string.toolsui_home_has_pw_intro, to2);
                boolean booleanValue2 = ((Boolean) interfaceC1367Nd123.getValue()).booleanValue();
                String str2 = (String) interfaceC1367Nd127.getValue();
                to2.b0(-1180347689);
                Object Q9 = to.Q();
                if (Q9 == c0767Hj0) {
                    interfaceC1367Nd18 = interfaceC1367Nd1;
                    Q9 = new ON0(interfaceC1367Nd18, 22);
                    to2.l0(Q9);
                } else {
                    interfaceC1367Nd18 = interfaceC1367Nd1;
                }
                to2.r(false);
                context3 = context2;
                AbstractC4925ir.b(str, g, booleanValue2, str2, (InterfaceC0439Ef0) Q9, new C0858Ig(c2723a322, c6100nY2, interfaceC1367Nd18, context2, interfaceC1367Nd17, (AS) interfaceC7329sT, interfaceC1367Nd123, interfaceC1367Nd127, 3), to, 24576);
            }
            to2.r(false);
            C8970z12 c8970z126 = (C8970z12) interfaceC1367Nd120.getValue();
            to2.b0(-526631555);
            if (c8970z126 != null) {
                String b = c8970z126.b();
                if (c8970z126.d() == 2 && c8970z126.k) {
                    to2.b0(-1180331253);
                    h = p13.h(R.string.toolsui_home_reset_intro, new Object[]{"admin"}, to2);
                    to2.r(false);
                } else if (c8970z126.d() == 2) {
                    to2.b0(-1180325683);
                    h = p13.h(R.string.toolsui_home_changed_intro, new Object[]{"admin"}, to2);
                    to2.r(false);
                } else {
                    to2.b0(-1180322355);
                    h = p13.h(R.string.toolsui_home_type_pw_intro, new Object[]{"admin"}, to2);
                    to2.r(false);
                }
                String str3 = h;
                boolean booleanValue3 = ((Boolean) interfaceC1367Nd123.getValue()).booleanValue();
                String str4 = (String) interfaceC1367Nd127.getValue();
                to2.b0(-1180316935);
                Object Q10 = to.Q();
                if (Q10 == c0767Hj0) {
                    interfaceC1367Nd113 = interfaceC1367Nd120;
                    Q10 = new ON0(interfaceC1367Nd113, 23);
                    to2.l0(Q10);
                } else {
                    interfaceC1367Nd113 = interfaceC1367Nd120;
                }
                to2.r(false);
                AbstractC4925ir.b(b, str3, booleanValue3, str4, (InterfaceC0439Ef0) Q10, new C0858Ig(c2723a322, c8970z126, interfaceC1367Nd113, context3, interfaceC1367Nd17, (AS) interfaceC7329sT, interfaceC1367Nd123, interfaceC1367Nd127, 4), to, 24576);
            }
            if (((Boolean) AT0.c(to2, false, -526601329, interfaceC1367Nd128)).booleanValue()) {
                boolean booleanValue4 = ((Boolean) interfaceC1367Nd123.getValue()).booleanValue();
                String str5 = (String) interfaceC1367Nd127.getValue();
                to2.b0(-526597898);
                Object Q11 = to.Q();
                if (Q11 == c0767Hj0) {
                    Q11 = new ON0(interfaceC1367Nd128, 24);
                    to2.l0(Q11);
                }
                to2.r(false);
                AbstractC4925ir.a(booleanValue4, str5, (InterfaceC0439Ef0) Q11, new C4021fF(c2723a322, interfaceC1367Nd128, context3, interfaceC1367Nd17, (AS) interfaceC7329sT, interfaceC1367Nd123, interfaceC1367Nd127), to, 384);
            }
            to2.r(false);
            C8970z12 c8970z127 = (C8970z12) interfaceC1367Nd121.getValue();
            to2.b0(-526588414);
            if (c8970z127 == null) {
                interfaceC1367Nd110 = interfaceC1367Nd121;
            } else {
                Iterator it4 = ((List) d3.getValue()).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        obj2 = it4.next();
                        if (TX2.b(((C8970z12) obj2).a, c8970z127.a)) {
                            break;
                        }
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                C8970z12 c8970z128 = (C8970z12) obj2;
                if (c8970z128 != null) {
                    c8970z127 = c8970z128;
                }
                boolean booleanValue5 = ((Boolean) interfaceC1367Nd123.getValue()).booleanValue();
                String str6 = (String) interfaceC1367Nd127.getValue();
                to2.b0(-1180288270);
                Object Q12 = to.Q();
                if (Q12 == c0767Hj0) {
                    interfaceC1367Nd19 = interfaceC1367Nd121;
                    Q12 = new ON0(interfaceC1367Nd19, 15);
                    to2.l0(Q12);
                } else {
                    interfaceC1367Nd19 = interfaceC1367Nd121;
                }
                to2.r(false);
                interfaceC1367Nd110 = interfaceC1367Nd19;
                AbstractC4925ir.c(c8970z127, booleanValue5, str6, (InterfaceC0439Ef0) Q12, new C4021fF((AS) interfaceC7329sT, interfaceC1367Nd123, interfaceC1367Nd127, c2723a322, c8970z127, context3, interfaceC1367Nd19), to, 3080);
            }
            to2.r(false);
            C8970z12 c8970z129 = (C8970z12) interfaceC1367Nd125.getValue();
            to2.b0(-526556736);
            if (c8970z129 != null) {
                Iterator it5 = ((List) d3.getValue()).iterator();
                while (true) {
                    if (it5.hasNext()) {
                        obj3 = it5.next();
                        if (TX2.b(((C8970z12) obj3).a, c8970z129.a)) {
                            break;
                        }
                    } else {
                        obj3 = null;
                        break;
                    }
                }
                C8970z12 c8970z1210 = (C8970z12) obj3;
                if (c8970z1210 != null) {
                    c8970z129 = c8970z1210;
                }
                to2.b0(-1180257807);
                Object Q13 = to.Q();
                if (Q13 == c0767Hj0) {
                    interfaceC1367Nd111 = interfaceC1367Nd125;
                    Q13 = new ON0(interfaceC1367Nd111, 16);
                    to2.l0(Q13);
                } else {
                    interfaceC1367Nd111 = interfaceC1367Nd125;
                }
                to2.r(false);
                AbstractC4925ir.d(c8970z129, (InterfaceC0439Ef0) Q13, new C6246o8((Object) c8970z129, interfaceC1367Nd111, interfaceC1367Nd127, interfaceC1367Nd110, 25), to2, 56);
            }
            to2.r(false);
            if (((Boolean) interfaceC1367Nd126.getValue()).booleanValue()) {
                to2.b0(-526543173);
                Object Q14 = to.Q();
                if (Q14 == c0767Hj0) {
                    interfaceC1367Nd112 = interfaceC1367Nd126;
                    Q14 = new ON0(interfaceC1367Nd112, 17);
                    to2.l0(Q14);
                } else {
                    interfaceC1367Nd112 = interfaceC1367Nd126;
                }
                to2.r(false);
                AbstractC8848yX2.a((InterfaceC0439Ef0) Q14, new SC(2, interfaceC1367Nd112, interfaceC1367Nd17, context3), to2, 6);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 29);
        }
    }

    public static final void g(InterfaceC1367Nd1 interfaceC1367Nd1, boolean z) {
        interfaceC1367Nd1.setValue(Boolean.valueOf(z));
    }

    public static final void h(Context context, String str) {
        Toast.makeText(context, str, 0).show();
    }

    public static final void i(C6100nY c6100nY, boolean z, C1585Pg c1585Pg, TO to, int i) {
        to.d0(1033741695);
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        C8957yz a = HY2.a(C1589Ph.c().h, to);
        float f = 20;
        C6054nM1 b = AbstractC6304oM1.b(f);
        InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
        c1589Ph.a();
        AbstractC6028nG.f(BX2.c(1, ZK.b(0.35f, C1589Ph.c().k), d, AbstractC6304oM1.b(f)), b, a, null, null, AbstractC1416Np2.o(649619699, to, new C7988v60(c6100nY, c1585Pg, z, 2)), to, 196608);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4364gc(c6100nY, z, c1585Pg, i, 4);
        }
    }

    public static final void j(boolean z, A31 a31, TO to, int i) {
        int i2;
        int i3;
        int i4 = 2;
        to.d0(-1484708212);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(a31) ? 32 : 16;
        }
        int i5 = i2;
        if ((i5 & 91) == 18 && to.F()) {
            to.V();
            i3 = i;
        } else {
            InterfaceC0216Cb1 f = d.f(d.d(C9113zb1.b, 1.0f), 50);
            C6054nM1 b = AbstractC6304oM1.b(16);
            C9169zp1 c9169zp1 = AbstractC1429Nt.a;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j = C1589Ph.c().k;
            c1589Ph.a();
            i3 = i;
            AbstractC6028nG.c(a31, f, !z, b, AbstractC1429Nt.a(j, 0L, ZK.b(0.4f, C1589Ph.c().k), 0L, to, 10), null, null, null, null, AbstractC1416Np2.o(-440373320, to, new C8135vh(z, i4)), to, ((i5 >> 3) & 14) | 805306416, 480);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new E4(z, a31, i3, 3);
        }
    }

    public static final void k(int i, TO to, String str) {
        int i2;
        to.d0(2007402685);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C1589Ph.a.a();
            AbstractC2020Tk2.b(str, androidx.compose.foundation.layout.a.q(C9113zb1.b, 0.0f, 4, 0.0f, 0.0f, 13), C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, (i2 & 14) | 48, 0, 65528);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c3, code lost:
    
        if (defpackage.TX2.b(r40.Q(), java.lang.Integer.valueOf(r8)) == false) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(C8720y12 c8720y12, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        int i3;
        long j;
        to.d0(-1001380413);
        if ((i & 14) == 0) {
            i2 = (to.g(c8720y12) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 o = androidx.compose.foundation.layout.a.o(d.d(c9113zb1, 1.0f), 0.0f, 4, 1);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z2 = to.a instanceof InterfaceC1693Qh;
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
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O) {
                i3 = i2;
            } else {
                i3 = i2;
            }
            AbstractC4244g8.n(i4, to, i4, c6060nO3);
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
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
            YQ2.c(to, c6060nO, a);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            to.b0(1119960383);
            String str = c8720y12.d;
            boolean p = AbstractC2396Xa2.p(str);
            int i6 = c8720y12.b;
            String h3 = p ? p13.h(R.string.toolsui_home_channel_n, new Object[]{String.valueOf(i6)}, to) : str;
            to.r(false);
            if (AbstractC2396Xa2.p(str)) {
                C1589Ph.a.a();
                j = C1589Ph.c().q;
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().p;
            }
            AbstractC2020Tk2.b(h3, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65530);
            StringBuilder h4 = AbstractC1815Rl1.h("ch ", i6, " • ");
            String str2 = c8720y12.c;
            h4.append(str2);
            String sb = h4.toString();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(sb, null, ZK.b(0.7f, C1589Ph.c().q), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
            to.r(true);
            int i7 = i3 >> 6;
            RX2.c(interfaceC0439Ef0, null, false, null, null, null, null, null, null, AbstractC7555tN.i, to, (i7 & 14) | 805306368, 510);
            to.b0(76119758);
            if (TX2.b(str2, "relay")) {
                to.b0(76120691);
                if (z) {
                    c1589Ph.a();
                    AbstractC7517tD1.a(d.l(androidx.compose.foundation.layout.a.q(c9113zb1, 0.0f, 0.0f, 8, 0.0f, 11), 16), C1589Ph.c().k, 2, 0L, 0, to, 390, 24);
                }
                to.r(false);
                c1589Ph.a();
                long j2 = C1589Ph.c().k;
                c1589Ph.a();
                AbstractC6028nG.h(AbstractC2396Xa2.o(c8720y12.f, "on"), interfaceC0543Ff0, null, null, !z, AbstractC5285kH2.e(j2, ZK.b(0.4f, C1589Ph.c().k), 0L, 0L, 0L, 0L, to, 65532), null, to, i7 & 112, 76);
            }
            to.r(false);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(c8720y12, z, interfaceC0439Ef0, interfaceC0543Ff0, i, 7);
        }
    }

    public static final void m(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, I12 i12) {
        boolean z = i12.b;
        C8970z12 c8970z12 = i12.a;
        if (!z) {
            h(context, AbstractC8320wQ2.h(context, R.string.toolsui_home_ready, c8970z12.b()));
        } else {
            h(context, AbstractC8320wQ2.h(context, R.string.toolsui_home_added, c8970z12.b()));
            interfaceC1367Nd1.setValue(c8970z12);
        }
    }

    public static final void n(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        interfaceC1367Nd1.setValue(Boolean.TRUE);
        interfaceC1367Nd12.setValue(null);
        KX2.d(as, null, 0, new G31(interfaceC0543Ff0, interfaceC0543Ff02, interfaceC1367Nd1, interfaceC1367Nd12, null), 3);
    }

    public static ArrayList o(Context context) {
        String obj;
        String string;
        String obj2;
        ArrayList arrayList = new ArrayList();
        Cursor query = context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"display_name", "data1"}, null, null, "display_name");
        if (query == null) {
            return arrayList;
        }
        while (query.moveToNext()) {
            try {
                String string2 = query.getString(0);
                if (string2 != null && (obj = AbstractC1564Pa2.s0(string2).toString()) != null && (string = query.getString(1)) != null && (obj2 = AbstractC1564Pa2.s0(string).toString()) != null && obj.length() != 0 && obj2.length() != 0) {
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C3067bR c3067bR = (C3067bR) it.next();
                            if (TX2.b(c3067bR.a, obj)) {
                                if (AbstractC1564Pa2.q0(10, Pattern.compile("\\D").matcher(c3067bR.b).replaceAll("")).equals(AbstractC1564Pa2.q0(10, Pattern.compile("\\D").matcher(obj2).replaceAll("")))) {
                                    break;
                                }
                            }
                        }
                    }
                    arrayList.add(new C3067bR(obj, obj2));
                }
            } finally {
            }
        }
        PZ2.s(query, null);
        return arrayList;
    }

    public static String p(Context context, String str) {
        C3067bR c3067bR;
        AbstractC4320gR u = u(context, str);
        C3568dR c3568dR = u instanceof C3568dR ? (C3568dR) u : null;
        if (c3568dR == null || (c3067bR = c3568dR.a) == null) {
            return null;
        }
        return c3067bR.a;
    }

    public static String q(Context context) {
        if (RQ2.b(context, "android.permission.READ_CALL_LOG") != 0) {
            return null;
        }
        try {
            Cursor query = context.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "type", "date"}, null, null, "date DESC");
            if (query != null) {
                while (query.moveToNext()) {
                    try {
                        int i = query.getInt(1);
                        if (i == 1 || i == 3 || i == 5) {
                            if (System.currentTimeMillis() - query.getLong(2) > 30000) {
                                PZ2.s(query, null);
                                return null;
                            }
                            String string = query.getString(0);
                            String obj = string != null ? AbstractC1564Pa2.s0(string).toString() : null;
                            if (obj != null && obj.length() != 0) {
                                PZ2.s(query, null);
                                return obj;
                            }
                        }
                    } finally {
                    }
                }
                PZ2.s(query, null);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String r(Context context, String str) {
        Object obj;
        if (AbstractC2396Xa2.p(str) || RQ2.b(context, "android.permission.READ_CONTACTS") != 0) {
            return null;
        }
        try {
            Cursor query = context.getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str)), new String[]{"display_name"}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        String string = query.getString(0);
                        String obj2 = string != null ? AbstractC1564Pa2.s0(string).toString() : null;
                        if (obj2 != null) {
                            if (obj2.length() != 0) {
                                PZ2.s(query, null);
                                return obj2;
                            }
                        }
                    }
                    PZ2.s(query, null);
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        Iterator it = o(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC1564Pa2.q0(10, Pattern.compile("\\D").matcher(((C3067bR) obj).b).replaceAll("")).equals(AbstractC1564Pa2.q0(10, Pattern.compile("\\D").matcher(str).replaceAll("")))) {
                break;
            }
        }
        C3067bR c3067bR = (C3067bR) obj;
        if (c3067bR != null) {
            return c3067bR.a;
        }
        return null;
    }

    public static W82 s(String str, List list) {
        return ((list.isEmpty() ^ true) && TX2.b(v(list), str)) ? new W82(str, list) : t(str);
    }

    public static W82 t(String str) {
        return new W82(str, H30.N);
    }

    public static AbstractC4320gR u(Context context, String str) {
        C3568dR c3568dR;
        if (RQ2.b(context, "android.permission.READ_CONTACTS") != 0) {
            return C3818eR.a;
        }
        ArrayList o = o(context);
        boolean isEmpty = o.isEmpty();
        AbstractC4320gR abstractC4320gR = C4069fR.a;
        if (isEmpty) {
            return abstractC4320gR;
        }
        List list = SQ.a;
        if (o.isEmpty()) {
            return abstractC4320gR;
        }
        List k = AbstractC8824yR2.k(str, o, 0.62f, EG.r0);
        if (!k.isEmpty()) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) SK.K(k);
            ArrayList arrayList = new ArrayList();
            for (Object obj : k) {
                if (((Number) ((C1727Qp1) obj).O).floatValue() >= ((Number) c1727Qp1.O).floatValue() - 0.08f) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((C3067bR) ((C1727Qp1) it.next()).N);
            }
            ArrayList b = SQ.b(arrayList2);
            if (b.size() == 1) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (hashSet.add(((C3067bR) ((C1727Qp1) next).N).a)) {
                        arrayList3.add(next);
                    }
                }
                if (arrayList3.size() <= 1 || ((Number) c1727Qp1.O).floatValue() >= 0.92f) {
                    c3568dR = new C3568dR((C3067bR) b.get(0), ((Number) c1727Qp1.O).floatValue());
                    abstractC4320gR = c3568dR;
                } else {
                    abstractC4320gR = new C3317cR(b);
                }
            } else {
                if (((Number) c1727Qp1.O).floatValue() >= 0.92f) {
                    String j = AbstractC8824yR2.j(AbstractC8824yR2.h(str));
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = b.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Map map = AbstractC0748He1.a;
                        if (AbstractC0748He1.j(AbstractC0748He1.p(str), AbstractC0748He1.p(((C3067bR) next2).a), false)) {
                            arrayList4.add(next2);
                        }
                    }
                    if (arrayList4.size() != 1) {
                        arrayList4 = new ArrayList();
                        Iterator it4 = b.iterator();
                        while (it4.hasNext()) {
                            Object next3 = it4.next();
                            C3067bR c3067bR = (C3067bR) next3;
                            if (j.length() <= 0 || !TX2.b(AbstractC8824yR2.j(AbstractC8824yR2.h(c3067bR.a)), j)) {
                                Map map2 = AbstractC0748He1.a;
                                if (AbstractC0748He1.j(AbstractC0748He1.p(str), AbstractC0748He1.p(c3067bR.a), false)) {
                                }
                            }
                            arrayList4.add(next3);
                        }
                    }
                    if (arrayList4.size() == 1) {
                        C3067bR c3067bR2 = (C3067bR) arrayList4.get(0);
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            C1727Qp1 c1727Qp12 = (C1727Qp1) it5.next();
                            if (c1727Qp12.N == arrayList4.get(0)) {
                                c3568dR = new C3568dR(c3067bR2, ((Number) c1727Qp12.O).floatValue());
                                abstractC4320gR = c3568dR;
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                abstractC4320gR = new C3317cR(SK.l0(b, 5));
            }
        }
        ArrayList f = SQ.f(SQ.g(str));
        RQ rq = null;
        if (!f.isEmpty()) {
            Iterator it6 = f.iterator();
            RQ rq2 = null;
            while (true) {
                if (!it6.hasNext()) {
                    rq = rq2;
                    break;
                }
                RQ c = SQ.c((String) it6.next());
                if (c == null || (rq2 != null && rq2 != c)) {
                    break;
                }
                rq2 = c;
            }
        }
        if (rq == null) {
            return abstractC4320gR;
        }
        ArrayList f2 = SQ.f(SQ.g(str));
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Iterator it7 = o.iterator();
        while (it7.hasNext()) {
            C3067bR c3067bR3 = (C3067bR) it7.next();
            int C = AbstractC8195vw.C(SQ.e(c3067bR3.a, rq));
            if (C == 0) {
                arrayList5.add(c3067bR3);
            } else if (C == 1) {
                arrayList6.add(c3067bR3);
            }
        }
        if (!arrayList5.isEmpty()) {
            ArrayList arrayList7 = new ArrayList();
            Iterator it8 = arrayList5.iterator();
            while (true) {
                boolean hasNext = it8.hasNext();
                List list2 = SQ.a;
                if (!hasNext) {
                    break;
                }
                Object next4 = it8.next();
                if (SQ.g(((C3067bR) next4).a).equals(f2)) {
                    arrayList7.add(next4);
                }
            }
            ArrayList arrayList8 = new ArrayList();
            Iterator it9 = arrayList5.iterator();
            while (it9.hasNext()) {
                Object next5 = it9.next();
                ArrayList f3 = SQ.f(SQ.g(((C3067bR) next5).a));
                if (!f3.isEmpty()) {
                    Iterator it10 = f3.iterator();
                    while (true) {
                        if (!it10.hasNext()) {
                            break;
                        }
                        if (f2.contains((String) it10.next())) {
                            arrayList8.add(next5);
                            break;
                        }
                    }
                }
            }
            Iterator it11 = TK.m(arrayList7, arrayList8, arrayList5).iterator();
            while (it11.hasNext()) {
                ArrayList b2 = SQ.b((List) it11.next());
                if (b2.size() == 1) {
                    return new C3568dR((C3067bR) b2.get(0), 0.9f);
                }
                if (b2.size() > 1) {
                    return new C3317cR(SK.l0(b2, 5));
                }
            }
        }
        if (!(abstractC4320gR instanceof C3568dR)) {
            return ((abstractC4320gR instanceof C3317cR) || arrayList6.isEmpty()) ? abstractC4320gR : new C3317cR(SK.l0(SQ.b(arrayList6), 5));
        }
        C3067bR c3067bR4 = ((C3568dR) abstractC4320gR).a;
        return SQ.e(c3067bR4.a, rq) != 3 ? abstractC4320gR : new C3317cR(SK.l0(SQ.b(SK.d0(arrayList6, Collections.singletonList(c3067bR4))), 5));
    }

    public static String v(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1955Su1 c1955Su1 = (C1955Su1) it.next();
            String b = N03.b(new C6428or1(c1955Su1, 28), c1955Su1.a.b);
            if (b == null) {
                return null;
            }
            sb.append(b);
        }
        return sb.toString();
    }
}
