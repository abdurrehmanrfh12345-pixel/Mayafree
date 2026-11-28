package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: Bl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0151Bl0 {
    public static final List a;

    static {
        float f = 12;
        a = TK.m(new C1394Nk0(62, 70, f, C0651Gg0.n, 0), new C1394Nk0(214, 116, 10, C0651Gg0.y, 500), new C1394Nk0(176, 226, f, C0651Gg0.q, 1000));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, O8 o8, C5802mM c5802mM, TO to, int i, int i2) {
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i3;
        O8 o82;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        O8 o83;
        C5276kF1 v;
        to.d0(1731765619);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else if ((i & 14) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            o82 = o8;
            i3 |= to.g(o8) ? 32 : 16;
            if ((i & 896) == 0) {
                i3 |= to.i(c5802mM) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            if ((i3 & 731) == 146 || !to.F()) {
                interfaceC0216Cb13 = i4 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                o83 = i5 == 0 ? C7363sb1.b0 : o82;
                FX2.a(a.b(interfaceC0216Cb13.k(d.c), C0651Gg0.a, PO2.a), null, false, AbstractC1416Np2.o(837629897, to, new C3726e4(11, o83, c5802mM)), to, 3072);
            } else {
                to.V();
                interfaceC0216Cb13 = interfaceC0216Cb12;
                o83 = o82;
            }
            v = to.v();
            if (v == null) {
                v.d = new C1249Ma(interfaceC0216Cb13, o83, c5802mM, i, i2, 1);
                return;
            }
            return;
        }
        o82 = o8;
        if ((i & 896) == 0) {
        }
        if ((i3 & 731) == 146) {
        }
        if (i4 == 0) {
        }
        if (i5 == 0) {
        }
        FX2.a(a.b(interfaceC0216Cb13.k(d.c), C0651Gg0.a, PO2.a), null, false, AbstractC1416Np2.o(837629897, to, new C3726e4(11, o83, c5802mM)), to, 3072);
        v = to.v();
        if (v == null) {
        }
    }

    public static final void b(InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-2099904996);
        if (((i | 6) & 11) == 2 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.h(6), C7363sb1.Y, to, 54);
            int i2 = to.P;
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C1854Rv0 c1854Rv0 = (C1854Rv0) C7402sl0.e.getValue();
            long j = C0651Gg0.j;
            AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, AbstractC0443Eg0.q0), j, to, 432, 0);
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_gz_mm_fair, to), null, j, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, AbstractC0547Fg0.O, to, 0, 1572864, 65018);
            to.r(true);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5175jr(interfaceC0216Cb12, i, 3);
        }
    }

    public static final void c(String str, String str2, InterfaceC0216Cb1 interfaceC0216Cb1, String str3, InterfaceC0439Ef0 interfaceC0439Ef0, String str4, InterfaceC0439Ef0 interfaceC0439Ef02, String str5, InterfaceC0439Ef0 interfaceC0439Ef03, TO to, int i) {
        int i2;
        C9113zb1 c9113zb1;
        C9169zp1 c9169zp1;
        boolean z;
        TO to2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-1779548925);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 7168) == 0) {
            i3 |= to.g(str3) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i3 |= to.g(str4) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i3 |= to.i(interfaceC0439Ef02) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i3 |= to.g(str5) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i3 |= to.i(interfaceC0439Ef03) ? 67108864 : 33554432;
        }
        int i4 = i3;
        if ((i4 & 191739611) == 38347922 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb12 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
            float f = 12;
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(f), C7363sb1.a0, to, 6);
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
            YQ2.c(to, JO.f, a2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            float f2 = 6;
            AbstractC8582xT2.d(d.d(c9113zb12, 1.0f), 0.0f, 0L, null, null, AbstractC3385ci.g(f2), null, AbstractC1416Np2.o(830502824, to, new C8902yl0(str, 0, str2)), to, 12779526, 94);
            InterfaceC0216Cb1 h2 = d.h(d.d(c9113zb12, 1.0f), AbstractC0443Eg0.m0, 0.0f, 2);
            C9169zp1 c9169zp12 = new C9169zp1(f, f2, f, f2);
            to.b0(-694536125);
            if (interfaceC0439Ef0 == null || str3 == null) {
                c9113zb1 = c9113zb12;
                c9169zp1 = c9169zp12;
            } else {
                int i6 = i4 >> 9;
                c9113zb1 = c9113zb12;
                c9169zp1 = c9169zp12;
                AbstractC8582xT2.f(str3, interfaceC0439Ef0, AbstractC2018Tk0.a, h2, false, false, c9169zp12, to, (i6 & 14) | 1576320 | (i6 & 112), 48);
            }
            to.r(false);
            to.b0(-694532000);
            if (interfaceC0439Ef02 == null || str4 == null) {
                z = false;
            } else {
                int i7 = i4 >> 15;
                z = false;
                AbstractC8582xT2.f(str4, interfaceC0439Ef02, AbstractC2018Tk0.h, h2, false, false, c9169zp1, to, (i7 & 14) | 1576320 | (i7 & 112), 48);
            }
            to.r(z);
            to.b0(-694527968);
            if (interfaceC0439Ef03 == null || str5 == null) {
                to2 = to;
            } else {
                int i8 = i4 >> 21;
                to2 = to;
                AbstractC8582xT2.f(str5, interfaceC0439Ef03, AbstractC2018Tk0.m, h2, false, false, c9169zp1, to, (i8 & 14) | 1576320 | (i8 & 112), 48);
            }
            to2.r(z);
            to2.r(true);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0755Hg0(str, str2, interfaceC0216Cb12, str3, interfaceC0439Ef0, str4, interfaceC0439Ef02, str5, interfaceC0439Ef03, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(String str, InterfaceC0216Cb1 interfaceC0216Cb1, String str2, TO to, int i, int i2) {
        int i3;
        String str3;
        int i4;
        boolean z;
        String str4;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-496741470);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | 48;
        int i6 = i2 & 4;
        if (i6 != 0) {
            i5 = i3 | 432;
        } else if ((i & 896) == 0) {
            str3 = str2;
            i5 |= to.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            i4 = i5;
            if ((i4 & 731) == 146 || !to.F()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                String str5 = i6 == 0 ? null : str3;
                InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                int i7 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, d);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                z = to.a instanceof InterfaceC1693Qh;
                if (z) {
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
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                    AbstractC4244g8.n(i7, to, i7, c6060nO3);
                }
                C6060nO c6060nO4 = JO.d;
                YQ2.c(to, c6060nO4, h);
                String str6 = str5;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(2), C7363sb1.a0, to, 6);
                int i8 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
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
                YQ2.c(to, c6060nO, a2);
                YQ2.c(to, c6060nO2, n2);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                    AbstractC4244g8.n(i8, to, i8, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h2);
                AbstractC2020Tk2.b(p13.g(R.string.toolsui_gz_rm_title, to), null, C0651Gg0.n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.x, to, 0, 1572864, 65530);
                AbstractC2020Tk2.b(str, AbstractC6832qT1.b(c9113zb1, false, C7652tl0.W), C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.k, to, i4 & 14, 1572864, 65528);
                to.r(true);
                to.b0(-123305373);
                if (str6 != null) {
                    g(str6, null, to, (i4 >> 6) & 14);
                }
                to.r(false);
                to.r(true);
                str4 = str6;
                interfaceC0216Cb12 = c9113zb1;
            } else {
                to.V();
                str4 = str3;
                interfaceC0216Cb12 = interfaceC0216Cb1;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C1249Ma(str, interfaceC0216Cb12, str4, i, i2, 2);
                return;
            }
            return;
        }
        str3 = str2;
        i4 = i5;
        if ((i4 & 731) == 146) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (i6 == 0) {
        }
        InterfaceC0216Cb1 d2 = d.d(c9113zb12, 1.0f);
        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
        int i72 = to.P;
        InterfaceC3431ct1 n3 = to.n();
        InterfaceC0216Cb1 h3 = CP0.h(to, d2);
        KO.f.getClass();
        C0995Jo0 c0995Jo02 = JO.b;
        z = to.a instanceof InterfaceC1693Qh;
        if (z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(String str, String str2, String str3, String str4, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, String str5, String str6, String str7, String str8, boolean z, InterfaceC0439Ef0 interfaceC0439Ef02, String str9, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i, int i2, int i3) {
        int i4;
        String str10;
        int i5;
        boolean z2;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        String str11;
        String str12;
        String str13;
        String str14;
        C5276kF1 v;
        to.d0(-597598745);
        if ((i & 14) == 0) {
            i4 = (to.g(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 112) == 0) {
            i4 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i4 |= to.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i4 |= to.g(str4) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i4 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        int i6 = i4 | 196608;
        if ((i & 3670016) == 0) {
            i6 |= to.g(str5) ? 1048576 : 524288;
        }
        int i7 = i3 & 128;
        if (i7 != 0) {
            i6 |= 12582912;
        } else if ((i & 29360128) == 0) {
            i6 |= to.g(str6) ? 8388608 : 4194304;
        }
        int i8 = i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        if (i8 != 0) {
            i6 |= 100663296;
            str10 = str7;
        } else {
            str10 = str7;
            if ((i & 234881024) == 0) {
                i6 |= to.g(str10) ? 67108864 : 33554432;
            }
        }
        int i9 = i3 & 512;
        if (i9 != 0) {
            i6 |= 805306368;
        } else if ((i & 1879048192) == 0) {
            i6 |= to.g(str8) ? 536870912 : 268435456;
        }
        int i10 = i3 & 1024;
        if (i10 != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = i2 | (to.h(z) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i11 = i3 & 2048;
        if (i11 != 0) {
            i5 |= 48;
        } else if ((i2 & 112) == 0) {
            i5 |= to.i(interfaceC0439Ef02) ? 32 : 16;
        }
        int i12 = i5;
        int i13 = i3 & 4096;
        if (i13 != 0) {
            i12 |= 384;
        } else if ((i2 & 896) == 0) {
            i12 |= to.g(str9) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            if ((i2 & 7168) == 0) {
                i12 |= to.i(interfaceC0959Jf0) ? 2048 : 1024;
            }
            if ((i6 & 1533916891) != 306783378 && (i12 & 5851) == 1170 && to.F()) {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                str14 = str6;
                z2 = z;
                interfaceC0439Ef03 = interfaceC0439Ef02;
                str11 = str9;
                str12 = str10;
                str13 = str8;
            } else {
                C9113zb1 c9113zb1 = C9113zb1.b;
                String str15 = i7 == 0 ? null : str6;
                if (i8 != 0) {
                    str10 = null;
                }
                String str16 = i9 == 0 ? null : str8;
                boolean z3 = i10 == 0 ? false : z;
                InterfaceC0439Ef0 interfaceC0439Ef04 = i11 == 0 ? C1378Ng0.o0 : interfaceC0439Ef02;
                String str17 = i13 == 0 ? str9 : null;
                a(c9113zb1, null, AbstractC1416Np2.o(-1118728669, to, new C9152zl0(str, str5, interfaceC0959Jf0, str2, str15, str10, str16, z3, interfaceC0439Ef04, str3, str4, str17, interfaceC0439Ef0)), to, ((i6 >> 15) & 14) | 384, 2);
                z2 = z3;
                interfaceC0439Ef03 = interfaceC0439Ef04;
                interfaceC0216Cb12 = c9113zb1;
                str11 = str17;
                str12 = str10;
                str13 = str16;
                str14 = str15;
            }
            v = to.v();
            if (v == null) {
                v.d = new C0047Al0(str, str2, str3, str4, interfaceC0439Ef0, interfaceC0216Cb12, str5, str14, str12, str13, z2, interfaceC0439Ef03, str11, interfaceC0959Jf0, i, i2, i3);
                return;
            }
            return;
        }
        if ((i2 & 7168) == 0) {
        }
        if ((i6 & 1533916891) != 306783378) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (i7 == 0) {
        }
        if (i8 != 0) {
        }
        if (i9 == 0) {
        }
        if (i10 == 0) {
        }
        if (i11 == 0) {
        }
        if (i13 == 0) {
        }
        a(c9113zb12, null, AbstractC1416Np2.o(-1118728669, to, new C9152zl0(str, str5, interfaceC0959Jf0, str2, str15, str10, str16, z3, interfaceC0439Ef04, str3, str4, str17, interfaceC0439Ef0)), to, ((i6 >> 15) & 14) | 384, 2);
        z2 = z3;
        interfaceC0439Ef03 = interfaceC0439Ef04;
        interfaceC0216Cb12 = c9113zb12;
        str11 = str17;
        str12 = str10;
        str13 = str16;
        str14 = str15;
        v = to.v();
        if (v == null) {
        }
    }

    public static final void f(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i3;
        to.d0(-1846672);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i4 & 91) == 18 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 = i;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.j0);
            float f = 12;
            InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(BX2.c(1, C0651Gg0.d0, a.b(d.d(c9113zb1, 1.0f), C0651Gg0.c0, b), b), 14, f);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f), C7363sb1.Y, to, 54);
            int i5 = to.P;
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
            YQ2.c(to, JO.f, b2);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            String g = p13.g(R.string.toolsui_gz_mm_offer, to);
            C6655pl2 c6655pl2 = AbstractC0547Fg0.K;
            long j = C0651Gg0.e0;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(g, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to, 0, 1572864, 65528);
            float f2 = 4;
            interfaceC0216Cb12 = c9113zb1;
            i3 = i;
            AbstractC8582xT2.f(p13.g(R.string.toolsui_gz_mm_offer_button, to), interfaceC0439Ef0, AbstractC2018Tk0.h, d.h(c9113zb1, AbstractC0443Eg0.k0, 0.0f, 2), false, false, new C9169zp1(f, f2, f, f2), to, ((i4 << 3) & 112) | 1576320, 48);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3713e1(interfaceC0439Ef0, interfaceC0216Cb12, i3, 2);
        }
    }

    public static final void g(String str, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-770853446);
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
            C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.r0);
            float f = 6;
            InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(BX2.c(1, C0651Gg0.h, a.b(c9113zb1, C0651Gg0.c, b), b), 10, f);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f), C7363sb1.Y, to, 54);
            int i4 = to.P;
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
            YQ2.c(to, JO.f, b2);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC8582xT2.a(0.0f, 0, C0651Gg0.A, to, null);
            AbstractC2020Tk2.b(str, null, C0651Gg0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.N, to, i3 & 14, 1575936, 57338);
            to.r(true);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1706Qk0(str, interfaceC0216Cb12, i, 2);
        }
    }

    public static final void h(String str, InterfaceC0216Cb1 interfaceC0216Cb1, long j, TO to, int i) {
        int i2;
        int i3;
        long j2;
        long j3;
        to.d0(503873726);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
            j3 = j;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                i3 = i2 & (-897);
                j2 = C0651Gg0.u;
            } else {
                to.V();
                j2 = j;
                i3 = i2 & (-897);
            }
            to.s();
            C2945ax0 a2 = BX2.a(BX2.e(0, to, "gzRadar"), 0.0f, 4800, AbstractC4833iT2.m(AbstractC4833iT2.q(4800, 0, AbstractC5473l20.d, 2), 1, 4), "gzRadarT", to, 28728, 0);
            InterfaceC0216Cb1 a3 = AbstractC6832qT1.a(d.l(interfaceC0216Cb1, AbstractC0443Eg0.b0), C7652tl0.Z);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, a3);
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
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            FillElement fillElement = d.c;
            to.b0(-805864958);
            boolean g = to.g(a2);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new DX(a2, 1);
                to.l0(Q);
            }
            to.r(false);
            FY2.a(fillElement, (InterfaceC0543Ff0) Q, to, 6);
            AbstractC4331gT2.b(str, j2, C0651Gg0.q, EnumC1290Mk0.T, null, null, to, (i3 & 14) | 3072, 48);
            to.r(true);
            j3 = j2;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5152jl0(str, interfaceC0216Cb1, j3, i, 1);
        }
    }

    public static final void i(String str, String str2, long j, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        to.d0(101951167);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            float f = 10;
            AbstractC8582xT2.d(interfaceC0216Cb1, AbstractC0443Eg0.i0, 0L, null, new C9169zp1(f, f, f, f), AbstractC3385ci.c, C7363sb1.b0, AbstractC1416Np2.o(1616375728, to, new C7967v1(1, j, str, str2)), to, ((i2 >> 9) & 14) | 14377008, 12);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new HC(str, str2, j, interfaceC0216Cb1, i);
        }
    }
}
