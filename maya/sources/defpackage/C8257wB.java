package defpackage;

import java.util.List;

/* renamed from: wB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8257wB extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean R;
    public final /* synthetic */ C6758qB S;
    public final /* synthetic */ int T;
    public final /* synthetic */ C2663Zp1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8257wB(boolean z, C6758qB c6758qB, int i, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.R = z;
        this.S = c6758qB;
        this.T = i;
        this.U = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8257wB c8257wB = (C8257wB) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8257wB.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8257wB(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        LX2.c(obj);
        if (this.R) {
            List list = C3504dB.a;
            C2663Zp1 c2663Zp1 = this.U;
            int h = c2663Zp1.h();
            C6758qB c6758qB = this.S;
            int i = this.T;
            if (C3504dB.c(c6758qB, i, h)) {
                C8362wb0 c8362wb0 = new C8362wb0(new C8612xb0(new C6390oi(new C8704xy0(0, 40, 1), 1), new C6136nh(3, c2663Zp1), C2830aU1.V));
                while (true) {
                    if (!c8362wb0.a()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = c8362wb0.next();
                    int intValue = ((Number) obj2).intValue();
                    if (intValue >= 0 && intValue < 1001) {
                        List list2 = C3504dB.a;
                        if (!C3504dB.c(c6758qB, i, intValue)) {
                            break;
                        }
                    }
                }
                Integer num = (Integer) obj2;
                if (num != null) {
                    c2663Zp1.i(num.intValue());
                }
            }
        }
        return C0589Fq2.a;
    }
}
