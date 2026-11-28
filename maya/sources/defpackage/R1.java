package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class R1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C4971j2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R1(C4971j2 c4971j2, String str, String str2, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = c4971j2;
        this.T = str;
        this.U = str2;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((R1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        R1 r1 = new R1(this.S, this.T, this.U, this.V, cs);
        r1.R = obj;
        return r1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        C3841eW2 c3841eW2 = C4971j2.f;
        C4971j2 c4971j2 = this.S;
        String string = c4971j2.h().getString("access", null);
        if (string == null) {
            return null;
        }
        String str = this.T;
        String str2 = this.U;
        JSONObject jSONObject = this.V;
        C1727Qp1 c = C4971j2.c(c4971j2, str, str2, jSONObject, string);
        if (c != null && ((Number) c.N).intValue() == 401) {
            String o = c4971j2.o();
            if (o == null) {
                return null;
            }
            c = C4971j2.c(c4971j2, str, str2, jSONObject, o);
        }
        if (c == null) {
            return null;
        }
        int intValue = ((Number) c.N).intValue();
        String str3 = (String) c.O;
        if (intValue / 100 != 2 || str3 == null) {
            return null;
        }
        try {
            rk1 = new JSONObject(str3);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (JSONObject) (rk1 instanceof RK1 ? null : rk1);
    }
}
