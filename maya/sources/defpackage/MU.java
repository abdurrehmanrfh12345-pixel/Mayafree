package defpackage;

/* loaded from: classes.dex */
public final class MU extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int R;
    public /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MU(int i, CS cs) {
        super(i, cs);
        this.R = 1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.R) {
            case 0:
                MU mu = new MU((F82) ((InterfaceC1974Sz0) this.S), (CS) obj3, 0);
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                mu.u(c0589Fq2);
                return c0589Fq2;
            case 1:
                ((Number) obj2).intValue();
                MU mu2 = new MU(3, (CS) obj3);
                mu2.S = (V41) obj;
                LX2.c(C0589Fq2.a);
                return (V41) mu2.S;
            default:
                ((Number) obj2).floatValue();
                MU mu3 = new MU((C3967f12) this.S, (CS) obj3, 2);
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                mu3.u(c0589Fq22);
                return c0589Fq22;
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        switch (this.R) {
            case 0:
                LX2.c(obj);
                ((InterfaceC1974Sz0) this.S).g(null);
                return C0589Fq2.a;
            case 1:
                LX2.c(obj);
                return (V41) this.S;
            default:
                LX2.c(obj);
                ((C3967f12) this.S).Y.a();
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MU(Object obj, CS cs, int i) {
        super(3, cs);
        this.R = i;
        this.S = obj;
    }
}
