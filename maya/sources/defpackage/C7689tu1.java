package defpackage;

/* renamed from: tu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7689tu1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C7939uu1 S;
    public final /* synthetic */ C9127zf T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7689tu1(C7939uu1 c7939uu1, C9127zf c9127zf, CS cs) {
        super(2, cs);
        this.S = c7939uu1;
        this.T = c9127zf;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7689tu1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7689tu1 c7689tu1 = new C7689tu1(this.S, this.T, cs);
        c7689tu1.R = obj;
        return c7689tu1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = Boolean.valueOf((this.S.a.getPackageManager().getApplicationInfo(this.T.a, 0).flags & 1) != 0);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? Boolean.FALSE : rk1;
    }
}
