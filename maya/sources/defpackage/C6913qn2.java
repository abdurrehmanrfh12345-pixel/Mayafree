package defpackage;

/* renamed from: qn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6913qn2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C8162vn2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6913qn2(C8162vn2 c8162vn2, CS cs) {
        super(2, cs);
        this.S = c8162vn2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6913qn2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6913qn2 c6913qn2 = new C6913qn2(this.S, cs);
        c6913qn2.R = obj;
        return c6913qn2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        LX2.c(obj);
        C8162vn2 c8162vn2 = this.S;
        try {
            c8162vn2.getClass();
            try {
                rk12 = new LL0(c8162vn2.a).d();
            } catch (Throwable th) {
                rk12 = new RK1(th);
            }
            if (rk12 instanceof RK1) {
                rk12 = null;
            }
            rk1 = (String) rk12;
        } catch (Throwable th2) {
            rk1 = new RK1(th2);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
