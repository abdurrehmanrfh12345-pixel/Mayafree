package defpackage;

/* renamed from: Pu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1641Pu extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ P42 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ EnumC5942mv U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1641Pu(P42 p42, int i, EnumC5942mv enumC5942mv, CS cs) {
        super(2, cs);
        this.S = p42;
        this.T = i;
        this.U = enumC5942mv;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1641Pu) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1641Pu c1641Pu = new C1641Pu(this.S, this.T, this.U, cs);
        c1641Pu.R = obj;
        return c1641Pu;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = P42.d(this.S, this.T, this.U);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
