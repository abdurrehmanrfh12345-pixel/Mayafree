package defpackage;

import org.json.JSONArray;

/* renamed from: zk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9147zk extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ X7 S;
    public final /* synthetic */ C3233c6 T;
    public final /* synthetic */ JSONArray U;
    public final /* synthetic */ OL V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9147zk(X7 x7, C3233c6 c3233c6, JSONArray jSONArray, C2494Xz0 c2494Xz0, CS cs) {
        super(2, cs);
        this.S = x7;
        this.T = c3233c6;
        this.U = jSONArray;
        this.V = c2494Xz0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9147zk) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C9147zk c9147zk = new C9147zk(this.S, this.T, this.U, (C2494Xz0) this.V, cs);
        c9147zk.R = obj;
        return c9147zk;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        X7 x7 = this.S;
        C3233c6 c3233c6 = this.T;
        OL ol = this.V;
        try {
            rk1 = O7.j(C0767Hj0.K(C0767Hj0.P, x7, c3233c6.c, 4, false, 0, false, 0L, C2085Ub.h0, 120), this.U, null, ol, 600, false, null, C2085Ub.i0, 48);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
