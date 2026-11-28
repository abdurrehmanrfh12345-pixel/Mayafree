package defpackage;

/* loaded from: classes.dex */
public final class PE0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ QE0 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PE0(QE0 qe0, int i, int i2, CS cs) {
        super(2, cs);
        this.R = qe0;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        PE0 pe0 = (PE0) r((CS) obj2, (ZP1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        pe0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new PE0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        QE0 qe0 = this.R;
        HE0 he0 = qe0.b;
        int h = he0.b.h();
        int i = this.T;
        int i2 = this.S;
        if (h != i2 || he0.c.h() != i) {
            qe0.k.e();
        }
        he0.c(i2, i);
        he0.e = null;
        UD0 ud0 = qe0.h;
        if (ud0 != null) {
            ud0.k();
        }
        return C0589Fq2.a;
    }
}
