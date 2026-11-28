package defpackage;

import java.util.List;

/* renamed from: vo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8164vo0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8164vo0(int i, int i2, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.R = i;
        this.S = i2;
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8164vo0 c8164vo0 = (C8164vo0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8164vo0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8164vo0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        if (this.R > 0 && this.S > 0) {
            List list = AbstractC0163Bo0.a;
            this.T.setValue(Boolean.TRUE);
        }
        return C0589Fq2.a;
    }
}
