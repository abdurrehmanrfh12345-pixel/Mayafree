package defpackage;

/* renamed from: Gc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0637Gc2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C6527pF2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ OL V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0637Gc2(C6527pF2 c6527pF2, String str, String str2, C2494Xz0 c2494Xz0, CS cs) {
        super(2, cs);
        this.S = c6527pF2;
        this.T = str;
        this.U = str2;
        this.V = c2494Xz0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0637Gc2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0637Gc2 c0637Gc2 = new C0637Gc2(this.S, this.T, this.U, (C2494Xz0) this.V, cs);
        c0637Gc2.R = obj;
        return c0637Gc2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = this.S.i(this.T, this.U, (C2494Xz0) this.V);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
