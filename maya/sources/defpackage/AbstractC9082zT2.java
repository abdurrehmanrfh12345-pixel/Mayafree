package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Locale;
import java.util.WeakHashMap;

/* renamed from: zT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9082zT2 {
    public static final void a(String str, C2022Tl0 c2022Tl0, C2022Tl0 c2022Tl02, String str2, InterfaceC0216Cb1 interfaceC0216Cb1, String str3, String str4, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        to.d0(-1540783128);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(c2022Tl0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(c2022Tl02) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.g(str2) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if ((458752 & i) == 0) {
            i3 |= to.g(str3) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i3 |= to.g(str4) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 8388608 : 4194304;
        }
        if ((i3 & 23967451) == 4793490 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                interfaceC0216Cb12 = C9113zb1.b;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
            }
            to.s();
            FX2.a(a.b(interfaceC0216Cb12.k(d.c), C0651Gg0.a, PO2.a), null, false, AbstractC1416Np2.o(-292602306, to, new C7217s1(c2022Tl0, c2022Tl02, str, str3, str2, str4, interfaceC0439Ef0, 6)), to, 3072);
            interfaceC0216Cb13 = interfaceC0216Cb12;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4726i3(str, c2022Tl0, c2022Tl02, str2, interfaceC0216Cb13, str3, str4, interfaceC0439Ef0, i);
        }
    }

    public static final void b(InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        to.d0(851096328);
        if ((i & 14) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            to.b0(1217732339);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6209nz0.a(0.0f);
                to.l0(Q);
            }
            C1569Pc c1569Pc = (C1569Pc) Q;
            to.r(false);
            AbstractC6793qJ2.e(to, new C1814Rl0(c1569Pc, null), C0589Fq2.a);
            String g = p13.g(R.string.toolsui_gz_vs, to);
            float B = ((PW) to.l(AbstractC3560dP.f)).B(AbstractC0443Eg0.y0);
            C6655pl2 n = AbstractC8082vT2.n(AbstractC0547Fg0.a, to);
            C6655pl2 a = C6655pl2.a(n, 0L, 0L, null, null, null, null, 0L, new C2500Ya2(B, 0.0f, 0, 0, null, 30), 0, 0L, null, null, 16760831);
            InterfaceC0216Cb1 a2 = androidx.compose.ui.graphics.a.a(AbstractC6832qT1.a(interfaceC0216Cb1, C7652tl0.e0), new C1918Sl0(c1569Pc, 0));
            I61 e = AbstractC5426kr.e(C7363sb1.P, false);
            int i3 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, a2);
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
            InterfaceC0216Cb1 k = androidx.compose.foundation.layout.a.k(C9113zb1.b, 0.0f, AbstractC0443Eg0.z0, 1);
            long j = C0651Gg0.a;
            AbstractC2020Tk2.b(g, k, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a, to, 48, 0, 65528);
            AbstractC2020Tk2.b(g, k, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, n, to, 48, 0, 65528);
            AbstractC2020Tk2.b(g, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a, to, 0, 0, 65530);
            AbstractC2020Tk2.b(g, null, C0651Gg0.n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, n, to, 0, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5175jr(interfaceC0216Cb1, i, 4);
        }
    }

    public static final void c(C2022Tl0 c2022Tl0, long j, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        int i3;
        boolean z2;
        to.d0(1257442712);
        if ((i & 14) == 0) {
            i2 = (to.g(c2022Tl0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            String str = c2022Tl0.e;
            String str2 = AbstractC2396Xa2.p(str) ? null : str;
            String str3 = c2022Tl0.a;
            String str4 = c2022Tl0.b;
            String R = SK.R(AbstractC6140ni.v(new String[]{str3, str4, str2}), ", ", null, null, null, 62);
            to.b0(1867857176);
            boolean g = to.g(R);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new J8(R, 19);
                to.l0(Q);
            }
            to.r(false);
            InterfaceC0216Cb1 a = AbstractC6832qT1.a(interfaceC0216Cb1, (InterfaceC0543Ff0) Q);
            C2553Yo c2553Yo = C7363sb1.Y;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(14), c2553Yo, to, 54);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, a);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            boolean z3 = to.a instanceof InterfaceC1693Qh;
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C5802mM o = AbstractC1416Np2.o(-1969399807, to, new C1710Ql0(c2022Tl0, 1));
            to.b0(906498444);
            if (z) {
                o.j(to, 6);
            }
            to.r(false);
            C2525Yh g2 = AbstractC3385ci.g(4);
            C2449Xo c2449Xo = z ? C7363sb1.a0 : C7363sb1.c0;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C7547tL a2 = AbstractC7047rL.a(g2, c2449Xo, to, 6);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, a2);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C6655pl2 c6655pl2 = AbstractC0547Fg0.f;
            long j2 = C0651Gg0.i;
            AbstractC2020Tk2.b(c2022Tl0.a, null, j2, 0L, null, null, null, 0L, null, new C1496Oj2(z ? 5 : 6), 0L, 0, false, 1, 0, null, c6655pl2, to, 0, 1575936, 56826);
            to.b0(1815717827);
            if (str4 != null && !AbstractC2396Xa2.p(str4)) {
                AbstractC2020Tk2.b(c2022Tl0.b, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.L, to, (i2 << 3) & 896, 1575936, 57338);
            }
            to.r(false);
            to.b0(1815722261);
            if ((!AbstractC2396Xa2.p(str)) || c2022Tl0.d != null) {
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(6), c2553Yo, to, 54);
                int i6 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
                if (!z3) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(interfaceC0439Ef0);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO, b2);
                YQ2.c(to, c6060nO2, n3);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                    AbstractC4244g8.n(i6, to, i6, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h3);
                C5802mM o2 = AbstractC1416Np2.o(1843587282, to, new C1710Ql0(c2022Tl0, 0));
                to.b0(-1239425494);
                if (z) {
                    o2.j(to, 6);
                }
                to.r(false);
                to.b0(-1239424284);
                if (!AbstractC2396Xa2.p(str)) {
                    i3 = 6;
                    AbstractC2020Tk2.b(c2022Tl0.e, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.N, to, 0, 1575936, 57338);
                } else {
                    i3 = 6;
                }
                to.r(false);
                to.b0(-1239420373);
                if (!z) {
                    o2.j(to, Integer.valueOf(i3));
                }
                to.r(false);
                z2 = true;
                to.r(true);
            } else {
                z2 = true;
                i3 = 6;
            }
            to.r(false);
            to.r(z2);
            to.b0(906537261);
            if (!z) {
                o.j(to, Integer.valueOf(i3));
            }
            to.r(false);
            to.r(z2);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6903ql0(c2022Tl0, j, z, interfaceC0216Cb1, i);
        }
    }

    public static void d(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void e(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void f(int i, int i2, int i3, String str) {
        if (i < i2) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too low)");
        }
        if (i <= i3) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too high)");
    }

    public static void g(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static void h(String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0047, code lost:
    
        if (r5.c == r8.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList i(Context context, int i) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C8295wK1 c8295wK1;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        C8545xK1 c8545xK1 = new C8545xK1(resources, theme);
        synchronized (AbstractC8795yK1.c) {
            try {
                SparseArray sparseArray = (SparseArray) AbstractC8795yK1.b.get(c8545xK1);
                colorStateList = null;
                if (sparseArray != null && sparseArray.size() > 0 && (c8295wK1 = (C8295wK1) sparseArray.get(i)) != null) {
                    if (c8295wK1.b.equals(resources.getConfiguration())) {
                        if (theme == null) {
                            if (c8295wK1.c != 0) {
                            }
                            colorStateList2 = c8295wK1.a;
                        }
                        if (theme != null) {
                        }
                    }
                    sparseArray.remove(i);
                }
                colorStateList2 = null;
            } finally {
            }
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        ThreadLocal threadLocal = AbstractC8795yK1.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 < 28 || i2 > 31) {
            try {
                colorStateList = AbstractC6298oL.a(resources, resources.getXml(i), theme);
            } catch (Exception unused) {
            }
        }
        if (colorStateList == null) {
            return AbstractC8045vK1.b(resources, i, theme);
        }
        synchronized (AbstractC8795yK1.c) {
            try {
                WeakHashMap weakHashMap = AbstractC8795yK1.b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(c8545xK1);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(c8545xK1, sparseArray2);
                }
                sparseArray2.append(i, new C8295wK1(colorStateList, c8545xK1.a.getConfiguration(), theme));
            } finally {
            }
        }
        return colorStateList;
    }

    public static Drawable j(Context context, int i) {
        return C7795uK1.c().e(context, i);
    }

    public static void k(C1737Qs c1737Qs, byte[] bArr) {
        long j;
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = c1737Qs.R;
            int i2 = c1737Qs.S;
            int i3 = c1737Qs.T;
            if (bArr2 != null) {
                while (i2 < i3) {
                    int i4 = i % length;
                    bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                    i2++;
                    i = i4 + 1;
                }
            }
            j = c1737Qs.Q;
            if (j == c1737Qs.N.O) {
                throw new IllegalStateException("no more bytes".toString());
            }
        } while (c1737Qs.d(j == -1 ? 0L : j + (c1737Qs.T - c1737Qs.S)) != -1);
    }
}
