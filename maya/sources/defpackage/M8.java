package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public abstract class M8 {
    public static final float a = 280;
    public static final float b = 560;
    public static final float c = 8;
    public static final float d = 12;
    public static final C9169zp1 e;
    public static final C9169zp1 f;
    public static final C9169zp1 g;
    public static final C9169zp1 h;

    static {
        float f2 = 24;
        e = new C9169zp1(f2, f2, f2, f2);
        float f3 = 16;
        f = a.d(0.0f, 0.0f, 0.0f, f3, 7);
        g = a.d(0.0f, 0.0f, 0.0f, f3, 7);
        h = a.d(0.0f, 0.0f, 0.0f, f2, 7);
    }

    public static final void a(C5802mM c5802mM, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, InterfaceC5352kY1 interfaceC5352kY1, long j, float f2, long j2, long j3, long j4, long j5, TO to, int i, int i2) {
        int i3;
        int i4;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(1522575799);
        if ((i & 6) == 0) {
            i3 = (to.i(c5802mM) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | 48;
        if ((i & 384) == 0) {
            i5 |= to.i(interfaceC0959Jf0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= to.i(interfaceC0959Jf02) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i5 |= to.i(interfaceC0959Jf03) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i5 |= to.g(interfaceC5352kY1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i5 |= to.f(j) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i5 |= to.d(f2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i5 |= to.f(j2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i5 |= to.f(j3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (to.f(j4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= to.f(j5) ? 32 : 16;
        }
        if ((306783379 & i5) == 306783378 && (i4 & 19) == 18 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            int i6 = i5 >> 12;
            AbstractC3118bd2.a(c9113zb1, interfaceC5352kY1, j, 0L, f2, 0.0f, null, AbstractC1416Np2.o(-2126308228, to, new C8(interfaceC0959Jf0, interfaceC0959Jf02, interfaceC0959Jf03, j3, j4, j5, j2, c5802mM)), to, ((i5 >> 3) & 14) | 12582912 | (i6 & 112) | (i6 & 896) | ((i5 >> 9) & 57344), 104);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new D8(c5802mM, interfaceC0216Cb12, interfaceC0959Jf0, interfaceC0959Jf02, interfaceC0959Jf03, interfaceC5352kY1, j, f2, j2, j3, j4, j5, i, i2);
        }
    }

    public static final void b(C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(586821353);
        if ((i & 6) == 0) {
            i2 = (to.d(c) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.d(d) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(c5802mM) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object Q = to.Q();
            if (z || Q == OO.a) {
                Q = new F8();
                to.l0(Q);
            }
            I61 i61 = (I61) Q;
            C9113zb1 c9113zb1 = C9113zb1.b;
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            int i4 = ((((i2 >> 6) & 14) << 6) & 896) | 6;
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
            YQ2.c(to, JO.f, i61);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h2);
            AbstractC3830eU.m((i4 >> 6) & 14, c5802mM, to, true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new G8(c5802mM, i, 0);
        }
    }

    public static final void c(InterfaceC0439Ef0 interfaceC0439Ef0, C5802mM c5802mM, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, InterfaceC0959Jf0 interfaceC0959Jf04, InterfaceC5352kY1 interfaceC5352kY1, long j, long j2, long j3, long j4, float f2, C4097fY c4097fY, TO to, int i, int i2) {
        int i3;
        int i4;
        to.d0(-919826268);
        if ((i & 6) == 0) {
            i3 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.i(c5802mM) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= to.i(interfaceC0959Jf0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= to.i(interfaceC0959Jf02) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= to.i(interfaceC0959Jf03) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= to.i(interfaceC0959Jf04) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= to.g(interfaceC5352kY1) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= to.f(j) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= to.f(j2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (to.f(j3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= to.f(j4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= to.d(f2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= to.g(c4097fY) ? 2048 : 1024;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            d(interfaceC0439Ef0, interfaceC0216Cb1, c4097fY, AbstractC1416Np2.o(-1852840226, to, new H8(interfaceC0959Jf02, interfaceC0959Jf03, interfaceC0959Jf04, interfaceC5352kY1, j, f2, j2, j3, j4, interfaceC0959Jf0, c5802mM)), to, ((i3 >> 3) & 112) | (i3 & 14) | 3072 | ((i4 >> 3) & 896));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new I8(interfaceC0439Ef0, c5802mM, interfaceC0216Cb1, interfaceC0959Jf0, interfaceC0959Jf02, interfaceC0959Jf03, interfaceC0959Jf04, interfaceC5352kY1, j, j2, j3, j4, f2, c4097fY, i, i2);
        }
    }

    public static final void d(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, C4097fY c4097fY, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(-1922902937);
        if ((i & 6) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(c4097fY) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.i(c5802mM) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            DS2.a(interfaceC0439Ef0, c4097fY, AbstractC1416Np2.o(905289008, to, new K8(0, interfaceC0216Cb1, c5802mM)), to, (i2 & 14) | 384 | ((i2 >> 3) & 112), 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8(interfaceC0439Ef0, interfaceC0216Cb1, c4097fY, c5802mM, i, 0);
        }
    }
}
