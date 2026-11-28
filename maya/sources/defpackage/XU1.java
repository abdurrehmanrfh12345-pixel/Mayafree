package defpackage;

/* loaded from: classes.dex */
public final class XU1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XU1(int i, CS cs) {
        super(2, cs);
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        XU1 xu1 = (XU1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        xu1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        XU1 xu1 = new XU1(this.S, cs);
        xu1.R = obj;
        return xu1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0224Cd1 c0224Cd1 = (C0224Cd1) this.R;
        if (this.S == 1) {
            C7259sB1 c7259sB1 = IW1.t;
            if (c0224Cd1.c(c7259sB1) == null) {
                c0224Cd1.e(c7259sB1, Boolean.TRUE);
            }
        }
        c0224Cd1.e(IW1.E, Boolean.TRUE);
        return C0589Fq2.a;
    }
}
