package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class N03 {
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02bb, code lost:
    
        if (defpackage.TX2.b(r84.Q(), java.lang.Integer.valueOf(r5)) == false) goto L167;
     */
    /* JADX WARN: Removed duplicated region for block: B:172:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x028d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, long j, boolean z, InterfaceC0439Ef0 interfaceC0439Ef02, String str2, boolean z2, int i, boolean z3, long j2, long j3, TO to, int i2, int i3, int i4) {
        int i5;
        boolean z4;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z5;
        long j4;
        boolean z6;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        boolean z7;
        String str3;
        boolean z8;
        int i12;
        long j5;
        boolean z9;
        String str4;
        long j6;
        boolean i13;
        long j7;
        InterfaceC0216Cb1 c;
        boolean z10;
        C6060nO c6060nO;
        InterfaceC0216Cb1 b;
        long j8;
        String str5;
        boolean z11;
        InterfaceC0439Ef0 interfaceC0439Ef04;
        boolean z12;
        int i14;
        boolean z13;
        long j9;
        long j10;
        to.d0(468966899);
        if ((i2 & 14) == 0) {
            i5 = (to.g(str) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 112) == 0) {
            i5 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i5 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i5 |= to.f(j) ? 2048 : 1024;
        }
        int i15 = i4 & 16;
        if (i15 != 0) {
            i5 |= 24576;
        } else if ((57344 & i2) == 0) {
            z4 = z;
            i5 |= to.h(z4) ? 16384 : 8192;
            i6 = i4 & 32;
            if (i6 == 0) {
                i5 |= 196608;
            } else if ((i2 & 458752) == 0) {
                i5 |= to.i(interfaceC0439Ef02) ? 131072 : 65536;
            }
            i7 = i4 & 64;
            if (i7 == 0) {
                i5 |= 1572864;
            } else if ((i2 & 3670016) == 0) {
                i5 |= to.g(str2) ? 1048576 : 524288;
            }
            i8 = i4 & 128;
            if (i8 == 0) {
                i5 |= 12582912;
            } else if ((i2 & 29360128) == 0) {
                i5 |= to.h(z2) ? 8388608 : 4194304;
            }
            int i16 = i5 | 100663296;
            i9 = i4 & 512;
            if (i9 == 0) {
                i16 = i5 | 905969664;
            } else if ((1879048192 & i2) == 0) {
                i16 |= to.h(z3) ? 536870912 : 268435456;
            }
            i10 = i16;
            if ((i3 & 14) != 0) {
                i11 = i3 | (((i4 & 1024) == 0 && to.f(j2)) ? 4 : 2);
            } else {
                i11 = i3;
            }
            if ((i3 & 112) == 0) {
                i11 |= ((i4 & 2048) == 0 && to.f(j3)) ? 32 : 16;
            }
            if ((1533916891 & i10) != 306783378 && (i11 & 91) == 18 && to.F()) {
                to.V();
                interfaceC0439Ef04 = interfaceC0439Ef02;
                str5 = str2;
                i14 = i;
                z13 = z3;
                j9 = j2;
                z11 = z4;
                z12 = z2;
                j10 = j3;
            } else {
                to.X();
                if ((i2 & 1) != 0 || to.D()) {
                    if (i15 != 0) {
                        z4 = false;
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef05 = i6 == 0 ? null : interfaceC0439Ef02;
                    String str6 = i7 == 0 ? null : str2;
                    boolean z14 = i8 == 0 ? true : z2;
                    boolean z15 = i9 == 0 ? false : z3;
                    if ((i4 & 1024) == 0) {
                        C1589Ph.a.a();
                        z5 = z14;
                        j4 = C1589Ph.c().i;
                    } else {
                        z5 = z14;
                        j4 = j2;
                    }
                    if ((i4 & 2048) == 0) {
                        C1589Ph.a.a();
                        z6 = z5;
                        interfaceC0439Ef03 = interfaceC0439Ef05;
                        z7 = z15;
                        z8 = z4;
                        i12 = 6;
                        str3 = str6;
                        j5 = C1589Ph.c().j;
                    } else {
                        z6 = z5;
                        interfaceC0439Ef03 = interfaceC0439Ef05;
                        z7 = z15;
                        str3 = str6;
                        z8 = z4;
                        i12 = 6;
                        j5 = j3;
                    }
                } else {
                    to.V();
                    interfaceC0439Ef03 = interfaceC0439Ef02;
                    str3 = str2;
                    z6 = z2;
                    i12 = i;
                    z7 = z3;
                    j4 = j2;
                    j5 = j3;
                    z8 = z4;
                }
                to.s();
                z9 = (!(AbstractC2396Xa2.p(str) ^ true) || z8) && !z7;
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                C6054nM1 b2 = AbstractC6304oM1.b((C1589Ph.b().O * 20) + 8);
                if (z9) {
                    c1589Ph.a();
                    str4 = str3;
                    j6 = C1589Ph.c().i;
                } else {
                    str4 = str3;
                    j6 = j;
                }
                J92 a = AbstractC4605hZ1.a(j6, null, "sendEnabled", to, 384, 10);
                i13 = JZ2.i();
                C9113zb1 c9113zb1 = C9113zb1.b;
                InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                C2366Wt0 c2366Wt0 = PO2.a;
                if (i13) {
                    j7 = j4;
                    c = BX2.c(1, j5, a.b(LZ2.f(c9113zb1, b2), j4, c2366Wt0), b2);
                } else {
                    c = JZ2.g(c9113zb1, EnumC6528pG.S, 999);
                    j7 = j4;
                }
                InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(d.k(c), X51.a + 2);
                C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                int i17 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, m);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                z10 = to.a instanceof InterfaceC1693Qh;
                if (z10) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                long j11 = j5;
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                C6060nO c6060nO2 = JO.f;
                YQ2.c(to, c6060nO2, b3);
                C6060nO c6060nO3 = JO.e;
                YQ2.c(to, c6060nO3, n);
                C6060nO c6060nO4 = JO.g;
                if (to.O) {
                    c6060nO = c6060nO3;
                } else {
                    c6060nO = c6060nO3;
                }
                AbstractC4244g8.n(i17, to, i17, c6060nO4);
                C6060nO c6060nO5 = JO.d;
                YQ2.c(to, c6060nO5, h);
                if (interfaceC0439Ef03 != null) {
                    to.b0(-997430376);
                    LU2.a(interfaceC0439Ef03, d.l(c9113zb1, 38), false, null, null, AbstractC7805uN.a, to, ((i10 >> 15) & 14) | 196656, 28);
                    to.r(false);
                } else {
                    to.b0(-997060267);
                    AbstractC8216w03.a(to, d.p(c9113zb1, X51.c));
                    to.r(false);
                }
                int i18 = z6 ? 1 : i12;
                C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                c1589Ph.a();
                C6655pl2 a2 = C6655pl2.a(I, C1589Ph.c().p, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                L62 l62 = new L62(j);
                C6013nC0 c6013nC0 = new C6013nC0(0, null, 0, z6 ? 4 : 1, 119);
                to.b0(-586334390);
                int i19 = i10 & 896;
                boolean h2 = to.h(z9) | (i19 == 256);
                Object Q = to.Q();
                C0767Hj0 c0767Hj0 = OO.a;
                if (h2 || Q == c0767Hj0) {
                    Q = new R40(2, interfaceC0439Ef0, z9);
                    to.l0(Q);
                }
                to.r(false);
                C5513lC0 c5513lC0 = new C5513lC0(null, null, null, (InterfaceC0543Ff0) Q, 31);
                boolean z16 = z9;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                String str7 = str4;
                C6060nO c6060nO6 = c6060nO;
                AbstractC0266Co.a(str, interfaceC0543Ff0, androidx.compose.foundation.layout.a.o(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), X51.b, 0.0f, 2), false, false, a2, c6013nC0, c5513lC0, z6, i18, 0, null, null, null, l62, AbstractC1416Np2.o(-1700265019, to, new C8902yl0(str, 2, str7)), to, (i10 & 126) | ((i10 << 3) & 234881024), 196608, 15384);
                InterfaceC0216Cb1 l = d.l(c9113zb1, i13 ? 42 : 38);
                if (i13) {
                    b = JZ2.g(c9113zb1, z16 ? EnumC6528pG.R : EnumC6528pG.Q, 42);
                } else {
                    b = a.b(LZ2.f(c9113zb1, AbstractC6304oM1.a), ((ZK) a.getValue()).a, c2366Wt0);
                }
                InterfaceC0216Cb1 k = l.k(b);
                to.b0(-586297155);
                boolean z17 = i19 == 256;
                Object Q2 = to.Q();
                if (z17 || Q2 == c0767Hj0) {
                    Q2 = new D4(interfaceC0439Ef0, 8);
                    to.l0(Q2);
                }
                to.r(false);
                InterfaceC0216Cb1 e = a.e(k, z16, null, null, (InterfaceC0439Ef0) Q2, 6);
                I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
                int i20 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, e);
                if (!z10) {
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
                YQ2.c(to, c6060nO6, n2);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i20))) {
                    AbstractC4244g8.n(i20, to, i20, c6060nO4);
                }
                YQ2.c(to, c6060nO5, h3);
                C1854Rv0 n0 = M03.n0();
                String g = p13.g(R.string.shell_common_send, to);
                if (i13 && z16) {
                    j8 = EnumC6528pG.R.a().d;
                } else if (i13) {
                    j8 = AbstractC2772aG.e();
                } else if (z16) {
                    j8 = ZK.d;
                } else {
                    c1589Ph.a();
                    j8 = C1589Ph.c().r;
                }
                AbstractC0699Gs0.a(n0, g, d.l(c9113zb1, 18), j8, to, 384, 0);
                to.r(true);
                to.r(true);
                str5 = str7;
                z11 = z8;
                interfaceC0439Ef04 = interfaceC0439Ef03;
                z12 = z6;
                i14 = i12;
                z13 = z7;
                j9 = j7;
                j10 = j11;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new H31(str, interfaceC0543Ff0, interfaceC0439Ef0, j, z11, interfaceC0439Ef04, str5, z12, i14, z13, j9, j10, i2, i3, i4);
                return;
            }
            return;
        }
        z4 = z;
        i6 = i4 & 32;
        if (i6 == 0) {
        }
        i7 = i4 & 64;
        if (i7 == 0) {
        }
        i8 = i4 & 128;
        if (i8 == 0) {
        }
        int i162 = i5 | 100663296;
        i9 = i4 & 512;
        if (i9 == 0) {
        }
        i10 = i162;
        if ((i3 & 14) != 0) {
        }
        if ((i3 & 112) == 0) {
        }
        if ((1533916891 & i10) != 306783378) {
        }
        to.X();
        if ((i2 & 1) != 0) {
        }
        if (i15 != 0) {
        }
        if (i6 == 0) {
        }
        if (i7 == 0) {
        }
        if (i8 == 0) {
        }
        if (i9 == 0) {
        }
        if ((i4 & 1024) == 0) {
        }
        if ((i4 & 2048) == 0) {
        }
        to.s();
        if (AbstractC2396Xa2.p(str) ^ true) {
        }
        C1589Ph c1589Ph2 = C1589Ph.a;
        c1589Ph2.a();
        C6054nM1 b22 = AbstractC6304oM1.b((C1589Ph.b().O * 20) + 8);
        if (z9) {
        }
        J92 a3 = AbstractC4605hZ1.a(j6, null, "sendEnabled", to, 384, 10);
        i13 = JZ2.i();
        C9113zb1 c9113zb12 = C9113zb1.b;
        InterfaceC0216Cb1 d2 = d.d(c9113zb12, 1.0f);
        C2366Wt0 c2366Wt02 = PO2.a;
        if (i13) {
        }
        InterfaceC0216Cb1 m2 = androidx.compose.foundation.layout.a.m(d2.k(c), X51.a + 2);
        C8803yM1 b32 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
        int i172 = to.P;
        InterfaceC3431ct1 n3 = to.n();
        InterfaceC0216Cb1 h4 = CP0.h(to, m2);
        KO.f.getClass();
        C0995Jo0 c0995Jo02 = JO.b;
        z10 = to.a instanceof InterfaceC1693Qh;
        if (z10) {
        }
    }

    public static String b(InterfaceC0543Ff0 interfaceC0543Ff0, String str) {
        String str2;
        StringBuilder sb = new StringBuilder(str.length() + 32);
        int i = 0;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt == '{') {
                int K = AbstractC1564Pa2.K(str, '}', i, false, 4);
                if (K < 0 || (str2 = (String) interfaceC0543Ff0.l(str.substring(i + 1, K))) == null) {
                    return null;
                }
                sb.append(str2);
                i = K + 1;
            } else {
                sb.append(charAt);
                i++;
            }
        }
        return sb.toString();
    }

    public static String c(String str) {
        List S = AbstractC1564Pa2.S(str);
        ArrayList arrayList = new ArrayList(UK.t(S, 10));
        Iterator it = S.iterator();
        while (it.hasNext()) {
            AbstractC8195vw.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        return SK.R(arrayList2, " / ", null, null, null, 62);
    }

    public static void d(StringBuilder sb, String str, String str2) {
        String c = c(str2);
        if (c.length() > 0) {
            AbstractC3637di0.o(sb, "- ", str, ": ", c);
            sb.append('\n');
        }
    }

    public static String e(String str, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(c(str));
        sb.append('\n');
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            C7571tR c7571tR = (C7571tR) obj;
            sb.append("## ");
            sb.append(i2);
            sb.append(". ");
            sb.append(c7571tR.c.O);
            sb.append(" - ");
            sb.append(c7571tR.d.O);
            String str2 = c7571tR.m;
            if (!AbstractC2396Xa2.p(str2)) {
                sb.append(" (");
                sb.append(c(str2));
                sb.append(')');
            }
            sb.append('\n');
            d(sb, "Title", c7571tR.e);
            d(sb, "Hook", c7571tR.f);
            for (C2806aO1 c2806aO1 : c7571tR.l) {
                String str3 = c2806aO1.b;
                String str4 = c2806aO1.c;
                String concat = AbstractC2396Xa2.p(str4) ? "" : "Text: ".concat(str4);
                String str5 = c2806aO1.d;
                List m = TK.m(str3, concat, AbstractC2396Xa2.p(str5) ? "" : "VO: ".concat(str5));
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : m) {
                    if (!AbstractC2396Xa2.p((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                String R = SK.R(arrayList, " / ", null, null, null, 62);
                String str6 = c2806aO1.a;
                d(sb, AbstractC2396Xa2.p(str6) ? "Scene" : "Scene ".concat(str6), R);
            }
            int i3 = 0;
            for (Object obj3 : c7571tR.k) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    TK.s();
                    throw null;
                }
                P02 p02 = (P02) obj3;
                String j = AbstractC4244g8.j("Slide ", i4);
                boolean p = AbstractC2396Xa2.p(p02.b);
                String str7 = p02.a;
                if (!p) {
                    StringBuilder i5 = AbstractC1815Rl1.i(str7, " - ");
                    i5.append(p02.b);
                    str7 = i5.toString();
                }
                d(sb, j, str7);
                i3 = i4;
            }
            d(sb, "Caption", c7571tR.g);
            d(sb, "Body", AbstractC1564Pa2.p0(600, c7571tR.j));
            d(sb, "CTA", c7571tR.i);
            if (!c7571tR.h.isEmpty()) {
                d(sb, "Hashtags", SK.R(c7571tR.h, " ", null, null, null, 62));
            }
            i = i2;
        }
        sb.append("---\n## Note\n- ");
        sb.append("Ye AI suggestion hai - approve karne ke baad hi schedule ya publish hoga.");
        sb.append('\n');
        return sb.toString();
    }
}
