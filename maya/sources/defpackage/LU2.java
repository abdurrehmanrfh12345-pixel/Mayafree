package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.security.crypto.MasterKey;
import java.io.IOException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public abstract class LU2 {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, C9180zs0 c9180zs0, C7121rd1 c7121rd1, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        boolean z2;
        int i5;
        long j;
        C9180zs0 c9180zs02;
        long j2;
        int i6;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        C9180zs0 c9180zs03;
        boolean z3;
        C7121rd1 c7121rd12;
        boolean z4;
        InterfaceC0216Cb1 interfaceC0216Cb14;
        to.d0(-1142896114);
        if ((i & 6) == 0) {
            i3 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                z2 = z;
                i3 |= to.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                if ((i & 3072) == 0) {
                    i3 |= 1024;
                }
                i5 = i3 | 24576;
                if ((196608 & i) == 0) {
                    i5 |= to.i(interfaceC0959Jf0) ? 131072 : 65536;
                }
                if ((74899 & i5) == 74898 || !to.F()) {
                    to.X();
                    if ((i & 1) != 0 || to.D()) {
                        InterfaceC0216Cb1 interfaceC0216Cb15 = i7 != 0 ? C9113zb1.b : interfaceC0216Cb12;
                        if (i4 != 0) {
                            z2 = true;
                        }
                        to.b0(-1519621781);
                        j = ((ZK) to.l(AbstractC6072nR.a)).a;
                        C4547hL c4547hL = (C4547hL) to.l(AbstractC4798iL.a);
                        c9180zs02 = c4547hL.R;
                        if (c9180zs02 == null) {
                            long j3 = ZK.g;
                            c9180zs02 = new C9180zs0(j3, j, j3, ZK.b(0.38f, j));
                            c4547hL.R = c9180zs02;
                        }
                        j2 = c9180zs02.b;
                        if (ZK.c(j2, j)) {
                            to.r(false);
                        } else {
                            long b = ZK.b(0.38f, j);
                            long j4 = j != 16 ? j : j2;
                            if (b == 16) {
                                b = c9180zs02.d;
                            }
                            C9180zs0 c9180zs04 = new C9180zs0(c9180zs02.a, j4, c9180zs02.c, b);
                            to.r(false);
                            c9180zs02 = c9180zs04;
                        }
                        i6 = i5 & (-7169);
                        interfaceC0216Cb13 = interfaceC0216Cb15;
                        c9180zs03 = c9180zs02;
                        z3 = z2;
                        c7121rd12 = null;
                    } else {
                        to.V();
                        int i8 = i5 & (-7169);
                        c9180zs03 = c9180zs0;
                        c7121rd12 = c7121rd1;
                        i6 = i8;
                        interfaceC0216Cb13 = interfaceC0216Cb12;
                        z3 = z2;
                    }
                    to.s();
                    C3356ca2 c3356ca2 = AbstractC1346My0.a;
                    InterfaceC0216Cb1 k = interfaceC0216Cb13.k(MinimumInteractiveModifier.b);
                    float f = AbstractC0075As0.b;
                    InterfaceC0216Cb1 d = a.d(a.b(LZ2.f(d.l(k, f), AbstractC6352oY1.a(5, to)), z3 ? c9180zs03.a : c9180zs03.c, PO2.a), c7121rd12, AbstractC9049zL1.b(false, f / 2, 0L, to, 54, 4), z3, null, new JL1(0), interfaceC0439Ef0, 8);
                    I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                    int i9 = to.P;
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
                    YQ2.c(to, JO.f, e);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                        AbstractC4244g8.n(i9, to, i9, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    AbstractC8466x03.a(AbstractC4244g8.e(z3 ? c9180zs03.b : c9180zs03.d, AbstractC6072nR.a), interfaceC0959Jf0, to, ((i6 >> 12) & 112) | 8);
                    to.r(true);
                    z4 = z3;
                    interfaceC0216Cb14 = interfaceC0216Cb13;
                } else {
                    to.V();
                    c9180zs03 = c9180zs0;
                    c7121rd12 = c7121rd1;
                    interfaceC0216Cb14 = interfaceC0216Cb12;
                    z4 = z2;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C4368gd(interfaceC0439Ef0, interfaceC0216Cb14, z4, c9180zs03, c7121rd12, interfaceC0959Jf0, i, i2);
                    return;
                }
                return;
            }
            z2 = z;
            if ((i & 3072) == 0) {
            }
            i5 = i3 | 24576;
            if ((196608 & i) == 0) {
            }
            if ((74899 & i5) == 74898) {
            }
            to.X();
            if ((i & 1) != 0) {
            }
            if (i7 != 0) {
            }
            if (i4 != 0) {
            }
            to.b0(-1519621781);
            j = ((ZK) to.l(AbstractC6072nR.a)).a;
            C4547hL c4547hL2 = (C4547hL) to.l(AbstractC4798iL.a);
            c9180zs02 = c4547hL2.R;
            if (c9180zs02 == null) {
            }
            j2 = c9180zs02.b;
            if (ZK.c(j2, j)) {
            }
            i6 = i5 & (-7169);
            interfaceC0216Cb13 = interfaceC0216Cb15;
            c9180zs03 = c9180zs02;
            z3 = z2;
            c7121rd12 = null;
            to.s();
            C3356ca2 c3356ca22 = AbstractC1346My0.a;
            InterfaceC0216Cb1 k2 = interfaceC0216Cb13.k(MinimumInteractiveModifier.b);
            float f2 = AbstractC0075As0.b;
            InterfaceC0216Cb1 d2 = a.d(a.b(LZ2.f(d.l(k2, f2), AbstractC6352oY1.a(5, to)), z3 ? c9180zs03.a : c9180zs03.c, PO2.a), c7121rd12, AbstractC9049zL1.b(false, f2 / 2, 0L, to, 54, 4), z3, null, new JL1(0), interfaceC0439Ef0, 8);
            I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
            int i92 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, d2);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        i5 = i3 | 24576;
        if ((196608 & i) == 0) {
        }
        if ((74899 & i5) == 74898) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i7 != 0) {
        }
        if (i4 != 0) {
        }
        to.b0(-1519621781);
        j = ((ZK) to.l(AbstractC6072nR.a)).a;
        C4547hL c4547hL22 = (C4547hL) to.l(AbstractC4798iL.a);
        c9180zs02 = c4547hL22.R;
        if (c9180zs02 == null) {
        }
        j2 = c9180zs02.b;
        if (ZK.c(j2, j)) {
        }
        i6 = i5 & (-7169);
        interfaceC0216Cb13 = interfaceC0216Cb15;
        c9180zs03 = c9180zs02;
        z3 = z2;
        c7121rd12 = null;
        to.s();
        C3356ca2 c3356ca222 = AbstractC1346My0.a;
        InterfaceC0216Cb1 k22 = interfaceC0216Cb13.k(MinimumInteractiveModifier.b);
        float f22 = AbstractC0075As0.b;
        InterfaceC0216Cb1 d22 = a.d(a.b(LZ2.f(d.l(k22, f22), AbstractC6352oY1.a(5, to)), z3 ? c9180zs03.a : c9180zs03.c, PO2.a), c7121rd12, AbstractC9049zL1.b(false, f22 / 2, 0L, to, 54, 4), z3, null, new JL1(0), interfaceC0439Ef0, 8);
        I61 e22 = AbstractC5426kr.e(C7363sb1.S, false);
        int i922 = to.P;
        InterfaceC3431ct1 n22 = to.n();
        InterfaceC0216Cb1 h22 = CP0.h(to, d22);
        KO.f.getClass();
        C0995Jo0 c0995Jo022 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object b(ArrayList arrayList, CS cs) {
        if (arrayList.isEmpty()) {
            return H30.N;
        }
        InterfaceC5592lW[] interfaceC5592lWArr = (InterfaceC5592lW[]) arrayList.toArray(new InterfaceC5592lW[0]);
        C2129Um c2129Um = new C2129Um(interfaceC5592lWArr);
        C1865Ry c1865Ry = new C1865Ry(1, UX2.b(cs));
        c1865Ry.w();
        int length = interfaceC5592lWArr.length;
        C1921Sm[] c1921SmArr = new C1921Sm[length];
        for (int i = 0; i < length; i++) {
            RF0 rf0 = interfaceC5592lWArr[i];
            rf0.d();
            C1921Sm c1921Sm = new C1921Sm(c2129Um, c1865Ry);
            c1921Sm.S = AbstractC3599dY2.f(rf0, false, c1921Sm, 3);
            c1921SmArr[i] = c1921Sm;
        }
        C2025Tm c2025Tm = new C2025Tm(c1921SmArr);
        for (int i2 = 0; i2 < length; i2++) {
            C1921Sm c1921Sm2 = c1921SmArr[i2];
            c1921Sm2.getClass();
            C1921Sm.U.set(c1921Sm2, c2025Tm);
        }
        if (!(C1865Ry.T.get(c1865Ry) instanceof InterfaceC2003Tg1)) {
            c2025Tm.a();
        } else {
            AbstractC7602tY2.b(c1865Ry, c2025Tm);
        }
        return c1865Ry.u();
    }

    public static final LinkedHashMap c(ArrayList arrayList) {
        String str = C5173jq1.O;
        C5173jq1 l = C3180bt0.l("/", false);
        C1727Qp1[] c1727Qp1Arr = {new C1727Qp1(l, new C3030bH2(l))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(CP0.e(1));
        CP0.k(linkedHashMap, c1727Qp1Arr);
        for (C3030bH2 c3030bH2 : SK.k0(arrayList, new Z52(28))) {
            if (((C3030bH2) linkedHashMap.put(c3030bH2.a, c3030bH2)) == null) {
                while (true) {
                    C5173jq1 c5173jq1 = c3030bH2.a;
                    C5173jq1 c = c5173jq1.c();
                    if (c != null) {
                        C3030bH2 c3030bH22 = (C3030bH2) linkedHashMap.get(c);
                        if (c3030bH22 != null) {
                            c3030bH22.h.add(c5173jq1);
                            break;
                        }
                        C3030bH2 c3030bH23 = new C3030bH2(c);
                        linkedHashMap.put(c, c3030bH23);
                        c3030bH23.h.add(c5173jq1);
                        c3030bH2 = c3030bH23;
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static final String d(int i) {
        AbstractC5857mZ2.a(16);
        return "0x".concat(Integer.toString(i, 16));
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, TG1] */
    public static final C3030bH2 e(PE1 pe1) {
        Long valueOf;
        Long l;
        long j;
        int H = pe1.H();
        if (H != 33639248) {
            throw new IOException("bad zip: expected " + d(33639248) + " but was " + d(H));
        }
        pe1.r(4L);
        short d = pe1.d();
        int i = d & 65535;
        if ((d & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + d(i));
        }
        int d2 = pe1.d() & 65535;
        short d3 = pe1.d();
        int i2 = d3 & 65535;
        short d4 = pe1.d();
        int i3 = d4 & 65535;
        if (i2 == -1) {
            valueOf = null;
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.set(14, 0);
            gregorianCalendar.set(((i3 >> 9) & 127) + 1980, ((i3 >> 5) & 15) - 1, d4 & 31, (i2 >> 11) & 31, (i2 >> 5) & 63, (d3 & 31) << 1);
            valueOf = Long.valueOf(gregorianCalendar.getTime().getTime());
        }
        Long l2 = valueOf;
        pe1.H();
        ?? obj = new Object();
        obj.N = pe1.H() & 4294967295L;
        ?? obj2 = new Object();
        obj2.N = pe1.H() & 4294967295L;
        int d5 = pe1.d() & 65535;
        int d6 = pe1.d() & 65535;
        int d7 = pe1.d() & 65535;
        pe1.r(8L);
        ?? obj3 = new Object();
        obj3.N = pe1.H() & 4294967295L;
        String g = pe1.g(d5);
        if (AbstractC1564Pa2.y(g, (char) 0)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        if (obj2.N == 4294967295L) {
            j = 8;
            l = l2;
        } else {
            l = l2;
            j = 0;
        }
        if (obj.N == 4294967295L) {
            j += 8;
        }
        if (obj3.N == 4294967295L) {
            j += 8;
        }
        long j2 = j;
        ?? obj4 = new Object();
        f(pe1, d6, new C3531dH2(obj4, j2, obj2, pe1, obj, obj3));
        if (j2 > 0 && !obj4.N) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        pe1.g(d7);
        String str = C5173jq1.O;
        return new C3030bH2(C3180bt0.l("/", false).e(g), AbstractC2396Xa2.m(g, "/", false), obj.N, obj2.N, d2, l, obj3.N);
    }

    public static final void f(PE1 pe1, int i, InterfaceC0959Jf0 interfaceC0959Jf0) {
        long j = i;
        while (j != 0) {
            if (j < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int d = pe1.d() & 65535;
            long d2 = pe1.d() & 65535;
            long j2 = j - 4;
            if (j2 < d2) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            pe1.i0(d2);
            C1945Ss c1945Ss = pe1.O;
            long j3 = c1945Ss.O;
            interfaceC0959Jf0.j(Integer.valueOf(d), Long.valueOf(d2));
            long j4 = (c1945Ss.O + d2) - j3;
            if (j4 < 0) {
                throw new IOException(AbstractC4244g8.j("unsupported zip: too many bytes processed for ", d));
            }
            if (j4 > 0) {
                c1945Ss.r(j4);
            }
            j = j2 - d2;
        }
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, UG1] */
    public static final M50 g(PE1 pe1, M50 m50) {
        ?? obj = new Object();
        obj.N = m50 != null ? (Long) m50.f : null;
        ?? obj2 = new Object();
        ?? obj3 = new Object();
        int H = pe1.H();
        if (H != 67324752) {
            throw new IOException("bad zip: expected " + d(67324752) + " but was " + d(H));
        }
        pe1.r(2L);
        short d = pe1.d();
        int i = d & 65535;
        if ((d & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + d(i));
        }
        pe1.r(18L);
        int d2 = pe1.d() & 65535;
        pe1.r(pe1.d() & 65535);
        if (m50 == null) {
            pe1.r(d2);
            return null;
        }
        f(pe1, d2, new Q6(pe1, obj, obj2, obj3, 18));
        return new M50(m50.b, m50.c, (Long) m50.d, (Long) obj3.N, (Long) obj.N, (Long) obj2.N);
    }

    public static final int h(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }
}
