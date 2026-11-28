package defpackage;

import android.content.Context;
import android.icu.text.Transliterator;
import android.os.Build;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: yR2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8824yR2 {
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r6) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(IW1 iw1, C3233c6 c3233c6, int i, C8758yB0 c8758yB0, TO to, int i2) {
        to.d0(1716863868);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-337426410);
        boolean g = to.g(iw1);
        Object Q = to.Q();
        Object obj = OO.a;
        if (g || Q == obj) {
            Q = new C4987j6(iw1.f, 0);
            to.l0(Q);
        }
        to.r(false);
        InterfaceC1367Nd1 b = AbstractC6571pQ2.b((InterfaceC1047Kb0) Q, "hinglish", to, 56);
        Object obj2 = (String) b.getValue();
        to.b0(-337421052);
        boolean g2 = to.g(obj2);
        Object Q2 = to.Q();
        if (g2 || Q2 == obj) {
            UU1 uu1 = IW1.g;
            String str = (String) b.getValue();
            uu1.getClass();
            C7266sD0 g3 = UU1.g(str);
            String str2 = g3.c;
            String str3 = g3.g;
            if (str3 == null || AbstractC2396Xa2.p(str3)) {
                str3 = "hi-IN";
                if (!g3.e) {
                    if (str2 != null) {
                    }
                }
            }
            str2 = str3;
            Q2 = str2.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : TK.m(str2, "en-IN");
            to.l0(Q2);
        }
        List list = (List) Q2;
        to.r(false);
        to.b0(-337415203);
        boolean g4 = to.g(list);
        Object Q3 = to.Q();
        if (g4 || Q3 == obj) {
            Q3 = Boolean.valueOf(AbstractC6177nr0.g(list));
            to.l0(Q3);
        }
        boolean booleanValue = ((Boolean) Q3).booleanValue();
        to.r(false);
        to.b0(-337412435);
        Object Q4 = to.Q();
        if (Q4 == obj) {
            Q4 = AbstractC6217o03.g(null, C7562tO2.d0);
            to.l0(Q4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q4;
        to.r(false);
        AbstractC6793qJ2.f(Integer.valueOf(i), list, new C3734e6(context, list, interfaceC1367Nd1, null), to);
        AbstractC5106jZ2.k(M03.Z(), p13.g(R.string.settings_voice_ears_title, to), null, null, 0L, null, false, "voice_engine.ears", AbstractC1416Np2.o(-1147550149, to, new G4(booleanValue, list, c8758yB0, interfaceC1367Nd1)), to, 113246208, 124);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4236g6(iw1, c3233c6, i, c8758yB0, i2, 0);
        }
    }

    public static final void b(EnumC0392Dt1 enumC0392Dt1, EnumC1463Ob1 enumC1463Ob1, boolean z, TO to, int i) {
        int i2;
        long j;
        to.d0(-915486296);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC0392Dt1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(enumC1463Ob1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C2945ax0 a = BX2.a(BX2.e(0, to, "bg"), 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(9000, 0, null, 6), 2, 4), "drift", to, 29112, 0);
            C0912It1 h = HR2.h(enumC0392Dt1);
            EnumC0392Dt1 enumC0392Dt12 = EnumC0392Dt1.Q;
            long i3 = enumC0392Dt1 == enumC0392Dt12 ? i(enumC1463Ob1) : h.d;
            OI0 a2 = h.a();
            FillElement fillElement = d.c;
            InterfaceC0216Cb1 a3 = a.a(fillElement, a2, null, 6);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, a3);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h2);
            ZK zk = new ZK(ZK.b(z ? 0.22f : 0.1f, i3));
            long j2 = ZK.g;
            AbstractC5426kr.a(a.a(fillElement, UG.T(TK.m(zk, new ZK(j2)), HO2.a((((Number) a.Q.getValue()).floatValue() * 400.0f) + 300.0f, (((Number) a.Q.getValue()).floatValue() * 300.0f) + 500.0f), 900.0f, 8), null, 6), to, 0);
            if (enumC0392Dt1 == enumC0392Dt12) {
                C1589Ph.a.a();
                j = C1589Ph.c().l;
            } else {
                j = i3;
            }
            List m = TK.m(new ZK(ZK.b(0.13f, j)), new ZK(j2));
            C3419cq1 c3419cq1 = a.Q;
            AbstractC5426kr.a(a.a(fillElement, UG.T(m, HO2.a(900.0f - (((Number) c3419cq1.getValue()).floatValue() * 300.0f), 1400.0f - (((Number) c3419cq1.getValue()).floatValue() * 200.0f)), 800.0f, 8), null, 6), to, 0);
            AbstractC0808Ht1.b(enumC0392Dt1, i3, z, to, i2 & 910);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4364gc(enumC0392Dt1, enumC1463Ob1, z, i, 7);
        }
    }

    public static final void c(EnumC0392Dt1 enumC0392Dt1, EnumC5732m41 enumC5732m41, EnumC1463Ob1 enumC1463Ob1, float f, long j, EnumC0576Fn1 enumC0576Fn1, EnumC1719Qn1 enumC1719Qn1, C0795Hq0 c0795Hq0, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(1693537412);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC0392Dt1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(enumC5732m41) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(enumC1463Ob1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.d(f) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.f(j) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i2 |= to.g(enumC0576Fn1) ? 131072 : 65536;
        }
        if ((i & 3670016) == 0) {
            i2 |= to.g(enumC1719Qn1) ? 1048576 : 524288;
        }
        if ((i & 29360128) == 0) {
            i2 |= to.g(c0795Hq0) ? 8388608 : 4194304;
        }
        if ((i & 234881024) == 0) {
            i2 |= to.h(z) ? 67108864 : 33554432;
        }
        if ((i & 1879048192) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 536870912 : 268435456;
        }
        if ((i2 & 1533916891) == 306783378 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            C0912It1 h = HR2.h(enumC0392Dt1);
            AbstractC5797mK2.a(h.e, enumC5732m41, f, enumC0392Dt1 == EnumC0392Dt1.Q ? i(enumC1463Ob1) : j, h.d, enumC0576Fn1, enumC1719Qn1, c0795Hq0, z, d.c, interfaceC0439Ef0, to, ((i2 >> 3) & 896) | (i2 & 112) | 805306368 | (458752 & i2) | (3670016 & i2) | (29360128 & i2) | (234881024 & i2), (i2 >> 27) & 14);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0496Et1(enumC0392Dt1, enumC5732m41, enumC1463Ob1, f, j, enumC0576Fn1, enumC1719Qn1, c0795Hq0, z, interfaceC0439Ef0, i);
        }
    }

    public static final long d(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final void e(int i, TO to) {
        String str;
        int i2 = 0;
        to.d0(-885592872);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(648397896);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                C0481Ep2 c0481Ep2 = AbstractC0169Bp2.a;
                Q = AbstractC6217o03.g(AbstractC0169Bp2.b, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            EnumC0585Fp2 enumC0585Fp2 = EnumC0585Fp2.SERVER;
            Map f = CP0.f(new C1727Qp1(enumC0585Fp2, p13.g(R.string.shell_agents_pick_auto, to)), new C1727Qp1(EnumC0585Fp2.QUICK, p13.g(R.string.settings_voice_pause_fast, to)), new C1727Qp1(EnumC0585Fp2.CAREFUL, p13.g(R.string.settings_voice_pause_patient, to)), new C1727Qp1(EnumC0585Fp2.OFF, p13.g(R.string.settings_voice_awareness_off, to)));
            AbstractC5106jZ2.b(p13.g(R.string.settings_voice_pause_title, to), null, to, 0, 2);
            List q0 = SK.q0(f.keySet());
            if (f.containsKey((EnumC0585Fp2) interfaceC1367Nd1.getValue())) {
                enumC0585Fp2 = (EnumC0585Fp2) interfaceC1367Nd1.getValue();
            }
            FG.i(q0, enumC0585Fp2, new C5238k6(f, i2), new I3(4, interfaceC1367Nd1, context), null, to, 8);
            EnumC0585Fp2 enumC0585Fp22 = (EnumC0585Fp2) interfaceC1367Nd1.getValue();
            to.b0(648425083);
            boolean g = to.g(enumC0585Fp22);
            Object Q2 = to.Q();
            if (g || Q2 == c0767Hj0) {
                Q2 = AbstractC0169Bp2.b();
                to.l0(Q2);
            }
            C0481Ep2 c0481Ep22 = (C0481Ep2) Q2;
            to.r(false);
            if (c0481Ep22.a) {
                StringBuilder n = AbstractC8195vw.n("p ≥ ", String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(Math.max(c0481Ep22.b, C8170vp2.N.c().a))}, 1)), " · ", c0481Ep22.c);
                n.append(" ms");
                str = n.toString();
            } else {
                str = "–";
            }
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(str, androidx.compose.foundation.layout.a.q(C9113zb1.b, 0.0f, 6, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 48, 0, 65528);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 6);
        }
    }

    public static String f(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 128) {
                String normalize = Normalizer.normalize(str, Normalizer.Form.NFD);
                StringBuilder sb = new StringBuilder(normalize.length());
                int length = normalize.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char charAt = normalize.charAt(i2);
                    if (Character.getType(charAt) != 6) {
                        sb.append(charAt);
                    }
                }
                return sb.toString();
            }
        }
        return str;
    }

    public static boolean g(String str, String str2) {
        int min = Math.min(str.length(), str2.length());
        int max = Math.max(str.length(), str2.length());
        if (min >= 4 && min / max >= 0.6f) {
            return AbstractC2396Xa2.u(str, str2, false) || AbstractC2396Xa2.u(str2, str, false);
        }
        return false;
    }

    public static String h(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 128) {
                Map map = AbstractC5749m82.a;
                String f = f(AbstractC5749m82.e(Normalizer.normalize(str, Normalizer.Form.NFC)));
                for (int i2 = 0; i2 < f.length(); i2++) {
                    char charAt = f.charAt(i2);
                    if (Character.isLetter(charAt) && charAt >= 592) {
                        C0021Ae2 c0021Ae2 = AbstractC0803Hs0.a;
                        String str2 = null;
                        try {
                            if (Build.VERSION.SDK_INT >= 29) {
                                Object value = AbstractC0803Hs0.a.getValue();
                                Transliterator e = AbstractC1702Qj0.v(value) ? WI1.e(value) : null;
                                if (e != null) {
                                    str2 = e.transliterate(f);
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        return str2 != null ? f(str2) : f;
                    }
                }
                return f;
            }
        }
        return str;
    }

    public static final long i(EnumC1463Ob1 enumC1463Ob1) {
        int ordinal = enumC1463Ob1.ordinal();
        if (ordinal == 0) {
            C1589Ph.a.a();
            return C1589Ph.c().l;
        }
        if (ordinal == 1) {
            C1589Ph.a.a();
            return C1589Ph.c().m;
        }
        if (ordinal == 2) {
            C1589Ph.a.a();
            return C1589Ph.c().o;
        }
        if (ordinal != 3) {
            throw new RuntimeException();
        }
        C1589Ph.a.a();
        return C1589Ph.c().k;
    }

    public static String j(String str) {
        String s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), "ph", "f", false), "sh", "s", false), "ch", "c", false), "kh", "k", false), "gh", "g", false), "th", "t", false), "dh", "d", false), "bh", "b", false), "aa", "a", false), "ee", "i", false), "oo", "u", false);
        ArrayList arrayList = new ArrayList(s.length());
        for (int i = 0; i < s.length(); i++) {
            char charAt = s.charAt(i);
            if (charAt == 'z') {
                charAt = 'j';
            } else if (charAt == 'w') {
                charAt = 'v';
            } else if (charAt == 'q' || charAt == 'x') {
                charAt = 'k';
            } else if (charAt == 'y') {
                charAt = 'i';
            }
            arrayList.add(Character.valueOf(charAt));
        }
        String R = SK.R(arrayList, "", null, null, null, 62);
        StringBuilder sb = new StringBuilder();
        int length = R.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt2 = R.charAt(i2);
            if (sb.length() == 0 || AbstractC1564Pa2.N(sb) != charAt2) {
                sb.append(charAt2);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        int length2 = sb.length();
        for (int i3 = 0; i3 < length2; i3++) {
            char charAt3 = sb.charAt(i3);
            if (Character.isLetterOrDigit(charAt3)) {
                sb2.append(charAt3);
            }
        }
        return sb2.toString();
    }

    public static List k(String str, List list, float f, InterfaceC0543Ff0 interfaceC0543Ff0) {
        WW ww = new WW(str, 8);
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        for (Object obj : list) {
            arrayList.add(new C1727Qp1(obj, Float.valueOf(l(ww, (String) interfaceC0543Ff0.l(obj)))));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((Number) ((C1727Qp1) next).O).floatValue() >= f) {
                arrayList2.add(next);
            }
        }
        return SK.k0(arrayList2, new IT(18));
    }

    public static float l(WW ww, String str) {
        boolean z;
        float n;
        Float valueOf;
        float n2;
        RQ i;
        List list = (List) ww.O;
        if (!list.isEmpty()) {
            List<C0540Fe1> p = AbstractC0748He1.p(str);
            if (AbstractC0748He1.j(list, p, false)) {
                return 1.0f;
            }
            if (list.size() == 1 && !p.isEmpty()) {
                for (C0540Fe1 c0540Fe1 : p) {
                    Map map = AbstractC0748He1.a;
                    if (AbstractC0748He1.l((C0540Fe1) list.get(0), c0540Fe1, false)) {
                        return 1.0f;
                    }
                }
            }
            if (list.size() == 1 && !p.isEmpty()) {
                for (C0540Fe1 c0540Fe12 : p) {
                    Map map2 = AbstractC0748He1.a;
                    RQ i2 = AbstractC0748He1.i((C0540Fe1) list.get(0));
                    if (i2 != null && (i = AbstractC0748He1.i(c0540Fe12)) != null && i2 != i) {
                        z = true;
                        break;
                    }
                }
            }
        }
        z = false;
        String str2 = (String) ww.P;
        if (str2.length() == 0) {
            return 0.0f;
        }
        String h = h(str);
        String j = j(h);
        if (j.length() == 0) {
            return 0.0f;
        }
        float n3 = n(str2, j);
        if (g(str2, j)) {
            n3 = Math.max(n3, 0.85f);
        }
        List d0 = AbstractC1564Pa2.d0(h, new char[]{' ', '\t', '\n', '_', '-', '.'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            String j2 = j((String) it.next());
            if (j2.length() == 0) {
                n = 0.0f;
            } else {
                n = n(str2, j2);
                if (g(str2, j2)) {
                    n = Math.max(n, 0.85f);
                }
            }
            while (it.hasNext()) {
                String j3 = j((String) it.next());
                if (j3.length() == 0) {
                    n2 = 0.0f;
                } else {
                    n2 = n(str2, j3);
                    if (g(str2, j3)) {
                        n2 = Math.max(n2, 0.85f);
                    }
                }
                n = Math.max(n, n2);
            }
            valueOf = Float.valueOf(n);
        } else {
            valueOf = null;
        }
        float max = Math.max(n3, valueOf != null ? valueOf.floatValue() : 0.0f);
        return z ? Math.min(max, 0.75f) : max;
    }

    public static float m(String str, String str2) {
        return l(new WW(str, 8), str2);
    }

    public static float n(String str, String str2) {
        int i;
        if (str.length() == 0 || str2.length() == 0) {
            return 0.0f;
        }
        if (str.equals(str2)) {
            return 1.0f;
        }
        if (str.length() == 0) {
            i = str2.length();
        } else if (str2.length() == 0) {
            i = str.length();
        } else {
            int length = str2.length() + 1;
            int[] iArr = new int[length];
            for (int i2 = 0; i2 < length; i2++) {
                iArr[i2] = i2;
            }
            int[] iArr2 = new int[str2.length() + 1];
            int length2 = str.length();
            if (1 <= length2) {
                int i3 = 1;
                while (true) {
                    iArr2[0] = i3;
                    int length3 = str2.length();
                    if (1 <= length3) {
                        int i4 = 1;
                        while (true) {
                            int i5 = i4 - 1;
                            iArr2[i4] = Math.min(iArr2[i5] + 1, Math.min(iArr[i4] + 1, iArr[i5] + (str.charAt(i3 + (-1)) == str2.charAt(i5) ? 0 : 1)));
                            if (i4 == length3) {
                                break;
                            }
                            i4++;
                        }
                    }
                    AbstractC6140ni.j(0, 0, 14, iArr2, iArr);
                    if (i3 == length2) {
                        break;
                    }
                    i3++;
                }
            }
            i = iArr[str2.length()];
        }
        return 1.0f - (i / Math.max(str.length(), str2.length()));
    }
}
