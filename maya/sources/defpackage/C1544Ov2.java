package defpackage;

import org.json.JSONObject;

/* renamed from: Ov2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1544Ov2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ WB T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1544Ov2(WB wb, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.T = wb;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1544Ov2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1544Ov2 c1544Ov2 = new C1544Ov2(this.T, this.U, cs);
        c1544Ov2.S = obj;
        return c1544Ov2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                WB wb = this.T;
                JSONObject jSONObject = this.U;
                this.R = 1;
                obj = WB.e(wb, jSONObject, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (JSONObject) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a = SK1.a(rk1);
        if (a == null) {
            return rk1;
        }
        String simpleName = a.getClass().getSimpleName();
        String message = a.getMessage();
        if (message == null) {
            message = "";
        }
        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("File khul nahi paayi: ", simpleName, " ", AbstractC1564Pa2.p0(80, message)), false);
    }
}
