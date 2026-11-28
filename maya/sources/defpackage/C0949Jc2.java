package defpackage;

import org.json.JSONArray;

/* renamed from: Jc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0949Jc2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ O7 S;
    public final /* synthetic */ JSONArray T;
    public final /* synthetic */ OL U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0949Jc2(O7 o7, JSONArray jSONArray, C2494Xz0 c2494Xz0, CS cs) {
        super(2, cs);
        this.S = o7;
        this.T = jSONArray;
        this.U = c2494Xz0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0949Jc2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0949Jc2 c0949Jc2 = new C0949Jc2(this.S, this.T, (C2494Xz0) this.U, cs);
        c0949Jc2.R = obj;
        return c0949Jc2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        O7 o7 = this.S;
        OL ol = this.U;
        try {
            rk1 = O7.j(o7, this.T, null, ol, 0, false, null, C7002r92.V, 48);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
