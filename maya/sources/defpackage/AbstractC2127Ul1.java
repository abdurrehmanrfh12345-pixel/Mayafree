package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: Ul1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC2127Ul1 {
    public static final long[] a = {91136, 2939904, 91136, 2939904};
    public static final long[] b = {91136, 91136, 2939904, 2939904};

    public static final void a(boolean z, long j, H3 h3, TO to, int i) {
        int i2;
        to.d0(-44691362);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(h3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            float f = 14;
            HR2.a(d.d(C9113zb1.b, 1.0f), j, 18, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(-1721908079, to, new C5115jc(z, h3, 4)), to, (i2 & 112) | 28038, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H81(z, j, h3, i);
        }
    }

    public static final void b(O71 o71, long j, String str, C1461Ob c1461Ob, TO to, int i) {
        int i2;
        to.d0(-1729897447);
        if ((i & 14) == 0) {
            i2 = (to.g(o71) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(c1461Ob) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            float f = 14;
            HR2.a(d.d(C9113zb1.b, 1.0f), j, 18, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(1931975174, to, new I81(o71, str, j, c1461Ob)), to, (i2 & 112) | 28038, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new HC(o71, j, str, c1461Ob, i);
        }
    }

    public static final void c(int i, boolean z, long j, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i2) {
        int i3;
        long j2;
        to.d0(2103570422);
        if ((i2 & 14) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.h(z) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 o = a.o(androidx.compose.foundation.a.e(LZ2.f(d.d(C9113zb1.b, 1.0f), AbstractC6304oM1.b(12)), false, null, null, interfaceC0439Ef0, 7), 0.0f, 6, 1);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i4 = to.P;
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
            YQ2.c(to, JO.f, b2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            String h2 = p13.h(R.string.shell_yaad_hidden_title, new Object[]{String.valueOf(i)}, to);
            if (z) {
                j2 = j;
            } else {
                C1589Ph.a.a();
                j2 = C1589Ph.c().q;
            }
            C6655pl2 x = C1779Rc1.x();
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(h2, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to, 0, 0, 65528);
            String str = z ? "−" : "+";
            C1589Ph.a.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new J81(i, z, j, interfaceC0439Ef0, i2);
        }
    }

    public static final void d(C4686ht2 c4686ht2, int i, long j, String str, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i2) {
        int i3;
        to.d0(-1152643257);
        if ((i2 & 14) == 0) {
            i3 = (to.g(c4686ht2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= to.g(str) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        if ((46811 & i3) == 9362 && to.F()) {
            to.V();
        } else {
            float f = 14;
            HR2.a(d.d(C9113zb1.b, 1.0f), j, 18, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(-416779782, to, new K81(interfaceC0439Ef0, c4686ht2, str, i, j)), to, ((i3 >> 3) & 112) | 28038, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0595Fs0(c4686ht2, i, j, str, interfaceC0439Ef0, i2);
        }
    }

    public static final void e(VC1 vc1, long j, String str, VZ1 vz1, C6614pb1 c6614pb1, TO to, int i) {
        to.d0(1127641729);
        float f = 14;
        HR2.a(d.d(C9113zb1.b, 1.0f), j, 18, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(303909550, to, new X31(vc1, j, str, vz1, c6614pb1)), to, (i & 112) | 28038, 0);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new Y31(vc1, j, str, vz1, c6614pb1, i, 2);
        }
    }

    public static final void f(String str, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(1151156623);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            C1589Ph.a.a();
            AbstractC2020Tk2.b(str, a.q(c9113zb1, 0.0f, 0.0f, 0.0f, 4, 7), C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), to, i3 & 14, 0, 65528);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1706Qk0(str, interfaceC0216Cb12, i, 5);
        }
    }

    public static final void g(String str, long j, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(1875932366);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.e(LZ2.f(C9113zb1.b, AbstractC6304oM1.b(14)), false, null, null, interfaceC0439Ef0, 7), 12, 8);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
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
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC2020Tk2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, (i2 & 14) | ((i2 << 3) & 896), 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new W31(str, j, interfaceC0439Ef0, i, 1);
        }
    }

    public static C8618xc2 i(int i, long j, List list) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int l = BU2.l(i, 1, 72);
        long j2 = j - (l * 3600000);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            long j3 = ((C2400Xb2) obj).b;
            if (j2 <= j3 && j3 <= j) {
                arrayList.add(obj);
            }
        }
        List<C2400Xb2> k0 = SK.k0(arrayList, new Z52(4));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = k0.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = ((C2400Xb2) next).g;
            if (str.equals("sent") || AbstractC2396Xa2.u(str, "hold:", false)) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : k0) {
            if (TX2.b(((C2400Xb2) obj2).g, "sent")) {
                arrayList3.add(obj2);
            }
        }
        Map n = VS2.n(new C6354oZ(arrayList3, 3));
        int size = n.size();
        Iterable iterable = H30.N;
        if (size != 0) {
            Iterator it2 = n.entrySet().iterator();
            if (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (it2.hasNext()) {
                    ArrayList arrayList4 = new ArrayList(n.size());
                    arrayList4.add(new C1727Qp1(entry.getKey(), entry.getValue()));
                    do {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        arrayList4.add(new C1727Qp1(entry2.getKey(), entry2.getValue()));
                    } while (it2.hasNext());
                    iterable = arrayList4;
                } else {
                    iterable = Collections.singletonList(new C1727Qp1(entry.getKey(), entry.getValue()));
                }
            }
        }
        List k02 = SK.k0(iterable, new C6324oR1(new Z52(3), 2));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C2400Xb2 c2400Xb2 : k0) {
            if (!TX2.b(c2400Xb2.g, "silent")) {
                String str2 = c2400Xb2.g;
                if (!TX2.b(str2, "no_pack") && (c2400Xb2.e || AbstractC2396Xa2.u(str2, "hold:", z))) {
                    linkedHashMap.put(AbstractC1564Pa2.s0(c2400Xb2.c).toString().toLowerCase(Locale.ROOT), new C8368wc2(c2400Xb2.c, c2400Xb2.f, c2400Xb2.d, c2400Xb2.g, c2400Xb2.b));
                    z = false;
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            C2400Xb2 c2400Xb22 = (C2400Xb2) it3.next();
            String lowerCase = AbstractC1564Pa2.s0(c2400Xb22.c).toString().toLowerCase(Locale.ROOT);
            if (!linkedHashMap.containsKey(lowerCase)) {
                linkedHashMap2.put(lowerCase, new C8368wc2(c2400Xb22.c, c2400Xb22.f, c2400Xb22.d, c2400Xb22.g, c2400Xb22.b));
                it3 = it3;
            }
        }
        ArrayList arrayList5 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList5.add(AbstractC1564Pa2.s0(((C2400Xb2) it4.next()).c).toString().toLowerCase(Locale.ROOT));
        }
        int size2 = SK.t0(arrayList5).size();
        int size3 = arrayList2.size();
        List k03 = SK.k0(linkedHashMap.values(), new Z52(5));
        List k04 = SK.k0(linkedHashMap2.values(), new Z52(6));
        if (k0.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it5 = k0.iterator();
            int i5 = 0;
            while (it5.hasNext()) {
                if (TX2.b(((C2400Xb2) it5.next()).g, "silent") && (i5 = i5 + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
            i2 = i5;
        }
        if (k0.isEmpty()) {
            i3 = 0;
        } else {
            Iterator it6 = k0.iterator();
            int i6 = 0;
            while (it6.hasNext()) {
                if (TX2.b(((C2400Xb2) it6.next()).g, "no_pack") && (i6 = i6 + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
            i3 = i6;
        }
        if (k0.isEmpty()) {
            i4 = 0;
        } else {
            Iterator it7 = k0.iterator();
            int i7 = 0;
            while (it7.hasNext()) {
                if (TX2.b(((C2400Xb2) it7.next()).g, "not_sent:no_notification") && (i7 = i7 + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
            i4 = i7;
        }
        return new C8618xc2(l, size2, size3, k02, k03, k04, i2, i3, i4);
    }

    public static final String j(String str, TO to) {
        to.b0(51382856);
        String[] stringArray = IX2.a(to).getStringArray(R.array.shell_yaad_card_fields);
        Iterator it = ZC1.a.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (TX2.b(((C1727Qp1) it.next()).N, str)) {
                break;
            }
            i++;
        }
        if (i >= 0 && i < stringArray.length) {
            str = stringArray[i];
        }
        to.r(false);
        return str;
    }

    public static void k(StringBuilder sb, List list, int i, long j, boolean z) {
        String str;
        String str2;
        String str3;
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C8368wc2 c8368wc2 = (C8368wc2) it.next();
            if (z) {
                String str4 = c8368wc2.a;
                long f = BU2.f((j - c8368wc2.c) / 60000, 0L);
                if (f < 1) {
                    str3 = "abhi";
                } else {
                    if (f < 60) {
                        str2 = " min pehle";
                    } else if (f < 120) {
                        str3 = "1 ghanta pehle";
                    } else if (f < 2880) {
                        f /= 60;
                        str2 = " ghante pehle";
                    } else {
                        f /= 1440;
                        str2 = " din pehle";
                    }
                    str3 = AbstractC5894mj.g(f, str2);
                }
                str = AbstractC2628Zg2.l(str4, " (", str3, ")");
            } else {
                str = c8368wc2.a;
            }
            String h = AbstractC8195vw.h(c8368wc2.b, 110);
            if (c8368wc2.a().length() > 0) {
                String a2 = c8368wc2.a();
                if (a2.equals("offline")) {
                    a2 = "net nahi tha";
                } else if (a2.equals("no_model")) {
                    a2 = "koi model set nahi tha";
                } else if (a2.equals("timeout")) {
                    a2 = "model ne time pe jawab nahi diya";
                } else if (a2.equals("failed")) {
                    a2 = "model tak baat nahi pahunchi";
                } else if (a2.equals("empty")) {
                    a2 = "model ne khaali jawab diya";
                } else if (a2.equals("refused")) {
                    a2 = "model ne likhne se mana kar diya";
                } else if (a2.equals("unsafe")) {
                    a2 = "jawab me aisa link ya number tha jo list me nahi hai";
                } else if (a2.equals("unreadable")) {
                    a2 = "model ka jawab sahi format me nahi tha";
                }
                h = AbstractC1815Rl1.g("jawab likh nahi payi - ", a2, ". Sirf hold wali line gayi");
            } else if (TX2.b(c8368wc2.e, "not_sent:no_notification")) {
                if (h.length() == 0) {
                    h = "jawab likha";
                }
                h = h.concat(" - par ye bheja nahi ja saka");
            } else if (h.length() <= 0) {
                h = "note nahi hai";
            }
            String s = AbstractC5894mj.s("\n- ", AbstractC3830eU.j(str, ": ", h));
            if (s.length() + sb.length() + 16 > i) {
                break;
            }
            sb.append(s);
            i2++;
        }
        int size = list.size() - i2;
        if (size > 0) {
            AbstractC8232w42.m("\n- aur ", size, " log", sb);
        }
    }

    public abstract int h(int i, HD0 hd0);
}
