package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import androidx.compose.ui.draw.a;
import androidx.security.crypto.MasterKey;
import java.util.List;

/* renamed from: hZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4606hZ2 {
    public static final void a(VA0 va0, InterfaceC0216Cb1 interfaceC0216Cb1, C6525pF0 c6525pF0, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        int i2;
        to.d0(2002163445);
        if ((i & 6) == 0) {
            i2 = (to.i(va0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(c6525pF0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            AbstractC5357kZ2.a(AbstractC1416Np2.o(-1488997347, to, new b(c6525pF0, interfaceC0216Cb1, interfaceC0959Jf0, AbstractC6217o03.m(va0, to))), to, 6);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8(va0, interfaceC0216Cb1, c6525pF0, interfaceC0959Jf0, i, 7);
        }
    }

    public static final InterfaceC0216Cb1 c(InterfaceC0216Cb1 interfaceC0216Cb1, String str, TO to) {
        long j;
        AbstractC3876ef1 abstractC3876ef1;
        to.b0(802997392);
        if (str.length() == 0) {
            to.r(false);
            return interfaceC0216Cb1;
        }
        InterfaceC1367Nd1 b = AbstractC6217o03.b(CU1.c, to);
        InterfaceC0713Gv2 a = AbstractC7798uL0.a(to);
        String str2 = null;
        C1995Te1 c1995Te1 = a instanceof C1995Te1 ? (C1995Te1) a : null;
        if (c1995Te1 != null && (abstractC3876ef1 = c1995Te1.O) != null) {
            str2 = abstractC3876ef1.U;
        }
        to.b0(-1835572362);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = new C2461Xr();
            to.l0(Q);
        }
        C2461Xr c2461Xr = (C2461Xr) Q;
        Object k = AbstractC2628Zg2.k(-1835570644, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6209nz0.a(0.0f);
            to.l0(k);
        }
        C1569Pc c1569Pc = (C1569Pc) k;
        Object k2 = AbstractC2628Zg2.k(-1835569271, to, false);
        if (k2 == c0767Hj0) {
            k2 = new int[2];
            to.l0(k2);
        }
        int[] iArr = (int[]) k2;
        to.r(false);
        C3356ca2 c3356ca2 = AbstractC3560dP.f;
        float B = ((PW) to.l(c3356ca2)).B(56);
        BU1 bu1 = (BU1) b.getValue();
        boolean z = bu1 != null && TX2.b(bu1.b, str) && (str2 == null || str2.equals(bu1.a));
        boolean z2 = z;
        AbstractC6793qJ2.e(to, new C8835yU1(z, bu1, c2461Xr, B, iArr, c1569Pc, null), Long.valueOf(z ? bu1.c : -1L));
        if (JZ2.i()) {
            j = AbstractC2772aG.a();
        } else {
            C1589Ph.a.a();
            j = C1589Ph.c().k;
        }
        InterfaceC0216Cb1 c = a.c(androidx.compose.foundation.relocation.a.a(androidx.compose.ui.layout.a.e(interfaceC0216Cb1, new C6428or1(iArr, 21)), c2461Xr), new C9085zU1(c1569Pc, z2, j, ((PW) to.l(c3356ca2)).B(18)));
        to.r(false);
        return c;
    }

    public abstract List b(String str, List list);
}
