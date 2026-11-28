package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: nO2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6063nO2 {
    public static final int[] a = {63, 145, 34, 122, 196, 8, 94, 179, 17, 215, 108, 154, 64, 226, 133, 29};
    public static final int[] b = {15, 200, 18, 105, 194, 15, 116, 53, 89, 25, 81, 152, 65, 228, 141, 55, 185, 217, 236, 71, 199, 9, 89, 176, 83, 215, 104, 250, 59, 33, 201, 170, 199, 2, 214, 211, 180, 251, 221, 85, 145, 230, 156, 179, 94, 209, 214, 153, 218, 247, 35, 176, 63, 137, 238, 15, 153, 249, 209, 85, 224, 234, 36, 56, 205, 61, 69, 139, 7, 95, 177, 188, 132, 10, 110, 157, 240, 40, 68, 148, 68, 74, 44, 62, 172, 252, 51, 49, 59, 39, 157};
    public static final int[] c = new int[0];
    public static C1854Rv0 d;
    public static C1854Rv0 e;

    public static final void a(boolean z, EnumC6546pK1 enumC6546pK1, C8900yk2 c8900yk2, TO to, int i) {
        int i2;
        to.d0(-1344558920);
        if ((i & 6) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(enumC6546pK1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(c8900yk2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            int i3 = i2 & 14;
            boolean g = (i3 == 4) | to.g(c8900yk2);
            Object Q = to.Q();
            Object obj = OO.a;
            if (g || Q == obj) {
                Q = new C8327wS1(c8900yk2, z);
                to.l0(Q);
            }
            InterfaceC2640Zj2 interfaceC2640Zj2 = (InterfaceC2640Zj2) Q;
            boolean i4 = to.i(c8900yk2) | (i3 == 4);
            Object Q2 = to.Q();
            if (i4 || Q2 == obj) {
                Q2 = new C9150zk2(c8900yk2, z);
                to.l0(Q2);
            }
            InterfaceC9141zi1 interfaceC9141zi1 = (InterfaceC9141zi1) Q2;
            boolean f = C4904il2.f(c8900yk2.l().b);
            C9113zb1 c9113zb1 = C9113zb1.b;
            boolean i5 = to.i(interfaceC2640Zj2);
            Object Q3 = to.Q();
            if (i5 || Q3 == obj) {
                Q3 = new C0045Ak2(interfaceC2640Zj2, null);
                to.l0(Q3);
            }
            VS2.h(interfaceC9141zi1, z, enumC6546pK1, f, 0L, AbstractC8372wd2.a(c9113zb1, interfaceC2640Zj2, (InterfaceC0959Jf0) Q3), to, (i2 << 3) & 1008);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4364gc(z, enumC6546pK1, c8900yk2, i, 10);
        }
    }

    public static final boolean b(C8900yk2 c8900yk2, boolean z) {
        GD0 c2;
        C7032rH0 c7032rH0 = c8900yk2.d;
        if (c7032rH0 == null || (c2 = c7032rH0.c()) == null) {
            return false;
        }
        return AbstractC3312cP2.f(AbstractC3312cP2.i(c2), c8900yk2.k(z));
    }
}
