package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: of2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6381of2 {
    public static final float a = 90;
    public static final C0793Hp2 b;
    public static final C0793Hp2 c;

    static {
        XT xt = AbstractC5473l20.a;
        b = AbstractC4833iT2.q(250, 0, xt, 2);
        c = AbstractC4833iT2.q(250, 0, xt, 2);
    }

    public static final void a(int i, InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, float f, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, TO to, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        InterfaceC1063Kf0 o;
        InterfaceC0959Jf0 interfaceC0959Jf02;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        InterfaceC1063Kf0 interfaceC1063Kf02;
        InterfaceC0959Jf0 interfaceC0959Jf03;
        to.d0(-497821003);
        if ((i2 & 6) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= to.f(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= to.d(f) ? 16384 : 8192;
        }
        int i5 = i4 | 1769472;
        if ((12582912 & i2) == 0) {
            i5 |= to.i(c5802mM) ? 8388608 : 4194304;
        }
        if ((4793491 & i5) == 4793490 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            interfaceC1063Kf02 = interfaceC1063Kf0;
            interfaceC0959Jf03 = interfaceC0959Jf0;
        } else {
            to.X();
            if ((i2 & 1) == 0 || to.D()) {
                interfaceC0216Cb12 = C9113zb1.b;
                o = AbstractC1416Np2.o(-913748678, to, new C4379gf2(i, 0));
                interfaceC0959Jf02 = AbstractC3556dO.b;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                o = interfaceC1063Kf0;
                interfaceC0959Jf02 = interfaceC0959Jf0;
            }
            to.s();
            int i6 = i5 << 3;
            b(i, o, interfaceC0216Cb12, j, j2, f, interfaceC0959Jf02, c5802mM, FY2.d(0, to, 0, 1), to, (i5 & 14) | ((i5 >> 12) & 112) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (i6 & 458752) | (3670016 & i5) | (i5 & 29360128));
            interfaceC0216Cb13 = interfaceC0216Cb12;
            interfaceC1063Kf02 = o;
            interfaceC0959Jf03 = interfaceC0959Jf02;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4630hf2(i, interfaceC0216Cb13, j, j2, f, interfaceC1063Kf02, interfaceC0959Jf03, c5802mM, i2);
        }
    }

    public static final void b(int i, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, float f, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, C3816eQ1 c3816eQ1, TO to, int i2) {
        int i3;
        to.d0(-955409947);
        if ((i2 & 6) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= to.i(interfaceC1063Kf0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= to.f(j) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= to.f(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= to.d(f) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= to.i(interfaceC0959Jf0) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= to.i(c5802mM) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= to.g(c3816eQ1) ? 67108864 : 33554432;
        }
        if ((38347923 & i3) == 38347922 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i2 & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            int i4 = ((i3 >> 6) & 14) | 12582912;
            int i5 = i3 >> 3;
            AbstractC3118bd2.a(interfaceC0216Cb1, null, j, j2, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1572959552, to, new C5381kf2(c3816eQ1, f, c5802mM, interfaceC0959Jf0, interfaceC1063Kf0, i)), to, i4 | (i5 & 896) | (i5 & 7168), 114);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5631lf2(i, interfaceC1063Kf0, interfaceC0216Cb1, j, j2, f, interfaceC0959Jf0, c5802mM, c3816eQ1, i2);
        }
    }

    public static final void c(int i, InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, TO to, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        InterfaceC1063Kf0 o;
        InterfaceC0959Jf0 interfaceC0959Jf02;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        InterfaceC1063Kf0 interfaceC1063Kf02;
        InterfaceC0959Jf0 interfaceC0959Jf03;
        to.d0(-1199178586);
        if ((i2 & 6) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= to.f(j2) ? 2048 : 1024;
        }
        int i5 = i4 | 221184;
        if ((1572864 & i2) == 0) {
            i5 |= to.i(c5802mM) ? 1048576 : 524288;
        }
        if ((599187 & i5) == 599186 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            interfaceC1063Kf02 = interfaceC1063Kf0;
            interfaceC0959Jf03 = interfaceC0959Jf0;
        } else {
            to.X();
            if ((i2 & 1) == 0 || to.D()) {
                interfaceC0216Cb12 = C9113zb1.b;
                o = AbstractC1416Np2.o(-2052073983, to, new C4379gf2(i, 1));
                interfaceC0959Jf02 = AbstractC3556dO.a;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                o = interfaceC1063Kf0;
                interfaceC0959Jf02 = interfaceC0959Jf0;
            }
            to.s();
            d(interfaceC0216Cb12, j, j2, o, interfaceC0959Jf02, c5802mM, to, (i5 >> 3) & 524286);
            interfaceC0216Cb13 = interfaceC0216Cb12;
            interfaceC1063Kf02 = o;
            interfaceC0959Jf03 = interfaceC0959Jf02;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1187Lk0(i, interfaceC0216Cb13, j, j2, interfaceC1063Kf02, interfaceC0959Jf03, c5802mM, i2);
        }
    }

    public static final void d(InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(-160898917);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.f(j2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.i(interfaceC1063Kf0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.i(c5802mM) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && to.F()) {
            to.V();
        } else {
            int i3 = i2 << 3;
            AbstractC3118bd2.a(AbstractC6832qT1.b(interfaceC0216Cb1, false, C3315cQ1.i0), null, j, j2, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1617702432, to, new C6131nf2(c5802mM, interfaceC0959Jf0, interfaceC1063Kf0, 1)), to, (i3 & 896) | 12582912 | (i3 & 7168), 114);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1096Kn1(interfaceC0216Cb1, j, j2, interfaceC1063Kf0, interfaceC0959Jf0, c5802mM, i);
        }
    }
}
