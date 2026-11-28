package defpackage;

import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.ui.graphics.a;
import androidx.security.crypto.MasterKey;

/* renamed from: bd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3118bd2 {
    public static final C4061fP a = AbstractC8466x03.c(C5253k92.T);

    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1, long j, long j2, float f, float f2, C0794Hq c0794Hq, C5802mM c5802mM, TO to, int i, int i2) {
        InterfaceC5352kY1 interfaceC5352kY12 = (i2 & 2) != 0 ? PO2.a : interfaceC5352kY1;
        long b = (i2 & 8) != 0 ? AbstractC4798iL.b(j, to) : j2;
        float f3 = (i2 & 16) != 0 ? 0 : f;
        float f4 = (i2 & 32) != 0 ? 0 : f2;
        C0794Hq c0794Hq2 = (i2 & 64) != 0 ? null : c0794Hq;
        C4061fP c4061fP = a;
        float f5 = ((LZ) to.l(c4061fP)).N + f3;
        AbstractC8466x03.b(new SD1[]{AbstractC4244g8.e(b, AbstractC6072nR.a), c4061fP.a(new LZ(f5))}, AbstractC1416Np2.o(-70914509, to, new C2508Yc2(interfaceC0216Cb1, interfaceC5352kY12, j, f5, c0794Hq2, f4, c5802mM)), to, 56);
    }

    public static final void b(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, InterfaceC5352kY1 interfaceC5352kY1, long j, float f, C0794Hq c0794Hq, C7121rd1 c7121rd1, C5802mM c5802mM, TO to, int i, int i2) {
        boolean z3;
        long j2;
        if ((i2 & 8) != 0) {
            j2 = j;
            z3 = true;
        } else {
            z3 = z2;
            j2 = j;
        }
        long b = AbstractC4798iL.b(j2, to);
        float f2 = 0;
        float f3 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0 : f;
        C0794Hq c0794Hq2 = (i2 & 512) != 0 ? null : c0794Hq;
        C4061fP c4061fP = a;
        float f4 = ((LZ) to.l(c4061fP)).N + f2;
        AbstractC8466x03.b(new SD1[]{AbstractC4244g8.e(b, AbstractC6072nR.a), c4061fP.a(new LZ(f4))}, AbstractC1416Np2.o(-1164547968, to, new C2867ad2(interfaceC0216Cb1, interfaceC5352kY1, j, f4, c0794Hq2, z, c7121rd1, z3, interfaceC0439Ef0, f3, c5802mM)), to, 56);
    }

    public static final InterfaceC0216Cb1 c(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1, long j, C0794Hq c0794Hq, float f) {
        InterfaceC0216Cb1 interfaceC0216Cb12 = C9113zb1.b;
        InterfaceC0216Cb1 k = interfaceC0216Cb1.k(f > 0.0f ? a.b(interfaceC0216Cb12, 0.0f, 0.0f, 0.0f, f, 0.0f, interfaceC5352kY1, false, 124895) : interfaceC0216Cb12);
        if (c0794Hq != null) {
            interfaceC0216Cb12 = new BorderModifierNodeElement(c0794Hq.a, c0794Hq.b, interfaceC5352kY1);
        }
        return LZ2.f(androidx.compose.foundation.a.b(k.k(interfaceC0216Cb12), j, interfaceC5352kY1), interfaceC5352kY1);
    }

    public static final long d(long j, float f, TO to) {
        C4547hL c4547hL = (C4547hL) to.l(AbstractC4798iL.a);
        boolean booleanValue = ((Boolean) to.l(AbstractC4798iL.b)).booleanValue();
        if (!ZK.c(j, c4547hL.p) || !booleanValue) {
            return j;
        }
        boolean a2 = LZ.a(f, 0);
        long j2 = c4547hL.p;
        return a2 ? j2 : AbstractC5216k03.g(ZK.b(((((float) Math.log(f + 1)) * 4.5f) + 2.0f) / 100.0f, c4547hL.t), j2);
    }
}
