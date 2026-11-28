package defpackage;

/* loaded from: classes.dex */
public final class DL0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ LL0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DL0(LL0 ll0, CS cs) {
        super(2, cs);
        this.S = ll0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DL0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        DL0 dl0 = new DL0(this.S, cs);
        dl0.R = obj;
        return dl0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            try {
                rk1 = this.S.d();
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            return (String) rk1;
        } finally {
            LL0.c.set(false);
        }
    }
}
