package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class U1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4971j2 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U1(C4971j2 c4971j2, String str, CS cs) {
        super(2, cs);
        this.R = c4971j2;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((U1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new U1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C1727Qp1 l;
        LX2.c(obj);
        l = r2.l("/auth/forgot-password", null, this.R.e(), new JSONObject().put("email", AbstractC1564Pa2.s0(this.S).toString()));
        int intValue = ((Number) l.N).intValue();
        JSONObject jSONObject = (JSONObject) l.O;
        return jSONObject == null ? new SK1(new RK1(new ZI0(AbstractC9106zZ2.d(intValue, false)))) : new SK1(new Q1(jSONObject.optBoolean("sent", false), jSONObject.optInt("expires_in", 900)));
    }
}
