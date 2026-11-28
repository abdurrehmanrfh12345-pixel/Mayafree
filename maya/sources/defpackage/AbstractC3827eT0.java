package defpackage;

import androidx.compose.foundation.e;
import androidx.security.crypto.MasterKey;

/* renamed from: eT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3827eT0 {
    static {
        AbstractC8466x03.g(C7294sK0.a0);
    }

    public static final void a(C4547hL c4547hL, C6102nY1 c6102nY1, C4172fq2 c4172fq2, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(-2127166334);
        if ((i & 6) == 0) {
            i2 = (to.g(c4547hL) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(c6102nY1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(c4172fq2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.i(c5802mM) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            InterfaceC0091Aw0 b = AbstractC9049zL1.b(false, 0.0f, 0L, to, 0, 7);
            long j = c4547hL.a;
            boolean f = to.f(j);
            Object Q = to.Q();
            if (f || Q == OO.a) {
                Q = new C5405kl2(j, ZK.b(0.4f, j));
                to.l0(Q);
            }
            AbstractC8466x03.b(new SD1[]{AbstractC4798iL.a.a(c4547hL), e.a.a(b), GL1.a.a(LL.b), AbstractC6352oY1.a.a(c6102nY1), AbstractC5655ll2.a.a((C5405kl2) Q), AbstractC4423gq2.a.a(c4172fq2)}, AbstractC1416Np2.o(-1066563262, to, new K8(22, c4172fq2, c5802mM)), to, 56);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8(c4547hL, c6102nY1, c4172fq2, c5802mM, i, 10);
        }
    }
}
