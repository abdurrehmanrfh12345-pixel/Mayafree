package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class CN1 {
    public static final float a = 16;

    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, InterfaceC0959Jf0 interfaceC0959Jf04, int i, long j, long j2, OD2 od2, C5802mM c5802mM, TO to, int i2) {
        OD2 od22;
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        InterfaceC0959Jf0 interfaceC0959Jf05;
        InterfaceC0959Jf0 interfaceC0959Jf06;
        long j3;
        InterfaceC0959Jf0 interfaceC0959Jf07;
        InterfaceC0959Jf0 interfaceC0959Jf08;
        int i5;
        long j4;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        OD2 od23;
        to.d0(-1219521777);
        int i6 = i2 | 6;
        if ((i2 & 48) == 0) {
            i6 |= to.i(interfaceC0959Jf0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i6 |= to.i(interfaceC0959Jf02) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i7 = i6 | 224256;
        if ((1572864 & i2) == 0) {
            i7 |= to.f(j) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i7 |= 4194304;
        }
        if ((100663296 & i2) == 0) {
            i7 |= 33554432;
        }
        if ((805306368 & i2) == 0) {
            i7 |= to.i(c5802mM) ? 536870912 : 268435456;
        }
        if ((306783379 & i7) == 306783378 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            interfaceC0959Jf07 = interfaceC0959Jf03;
            interfaceC0959Jf08 = interfaceC0959Jf04;
            i5 = i;
            j4 = j2;
            od23 = od2;
        } else {
            to.X();
            if ((i2 & 1) == 0 || to.D()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                C5802mM c5802mM2 = MN.a;
                C5802mM c5802mM3 = MN.b;
                long b = AbstractC4798iL.b(j, to);
                WeakHashMap weakHashMap = C6273oE2.v;
                od22 = C0555Fi0.h(to).g;
                i3 = i7 & (-264241153);
                interfaceC0216Cb12 = c9113zb1;
                i4 = 2;
                interfaceC0959Jf05 = c5802mM2;
                interfaceC0959Jf06 = c5802mM3;
                j3 = b;
            } else {
                to.V();
                interfaceC0959Jf05 = interfaceC0959Jf03;
                interfaceC0959Jf06 = interfaceC0959Jf04;
                i4 = i;
                j3 = j2;
                od22 = od2;
                i3 = i7 & (-264241153);
                interfaceC0216Cb12 = interfaceC0216Cb1;
            }
            to.s();
            boolean g = to.g(od22);
            Object Q = to.Q();
            Object obj = OO.a;
            if (g || Q == obj) {
                Q = new C2303Wd1(od22);
                to.l0(Q);
            }
            C2303Wd1 c2303Wd1 = (C2303Wd1) Q;
            boolean g2 = to.g(c2303Wd1) | to.g(od22);
            Object Q2 = to.Q();
            if (g2 || Q2 == obj) {
                Q2 = new C6916qo1(10, c2303Wd1, od22);
                to.l0(Q2);
            }
            QD1 qd1 = AbstractC6523pE2.a;
            AbstractC3118bd2.a(CP0.a(interfaceC0216Cb12, new C6963r00(3, (InterfaceC0543Ff0) Q2)), null, j, j3, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1979205334, to, new C5226k3(i4, interfaceC0959Jf0, c5802mM, interfaceC0959Jf05, interfaceC0959Jf06, c2303Wd1, interfaceC0959Jf02)), to, ((i3 >> 12) & 896) | 12582912, 114);
            interfaceC0959Jf07 = interfaceC0959Jf05;
            interfaceC0959Jf08 = interfaceC0959Jf06;
            i5 = i4;
            j4 = j3;
            interfaceC0216Cb13 = interfaceC0216Cb12;
            od23 = od22;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new AN1(interfaceC0216Cb13, interfaceC0959Jf0, interfaceC0959Jf02, interfaceC0959Jf07, interfaceC0959Jf08, i5, j, j4, od23, c5802mM, i2);
        }
    }

    public static final void b(int i, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, OD2 od2, InterfaceC0959Jf0 interfaceC0959Jf04, TO to, int i2) {
        int i3;
        to.d0(-975511942);
        if ((i2 & 6) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= to.i(interfaceC0959Jf0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= to.i(c5802mM) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= to.i(interfaceC0959Jf02) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= to.i(interfaceC0959Jf03) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= to.g(od2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= to.i(interfaceC0959Jf04) ? 1048576 : 524288;
        }
        if ((i3 & 599187) == 599186 && to.F()) {
            to.V();
        } else {
            boolean z = ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072) | ((57344 & i3) == 16384) | ((i3 & 14) == 4) | ((3670016 & i3) == 1048576) | ((i3 & 896) == 256);
            Object Q = to.Q();
            if (z || Q == OO.a) {
                Q = new C5226k3(interfaceC0959Jf0, interfaceC0959Jf02, interfaceC0959Jf03, i, od2, interfaceC0959Jf04, c5802mM, 11);
                to.l0(Q);
            }
            BP2.c(null, (InterfaceC0959Jf0) Q, to, 0, 1);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6379of0(i, interfaceC0959Jf0, c5802mM, interfaceC0959Jf02, interfaceC0959Jf03, od2, interfaceC0959Jf04, i2);
        }
    }
}
