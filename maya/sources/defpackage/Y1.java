package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Y1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4971j2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y1(C4971j2 c4971j2, String str, String str2, CS cs) {
        super(2, cs);
        this.S = c4971j2;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Y1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new Y1(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C1727Qp1 l;
        Object j;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("email", AbstractC1564Pa2.s0(this.T).toString());
            jSONObject.put("password", this.U);
            C4971j2 c4971j2 = this.S;
            l = c4971j2.l("/auth/login", null, c4971j2.e(), jSONObject);
            int intValue = ((Number) l.N).intValue();
            JSONObject jSONObject2 = (JSONObject) l.O;
            if (jSONObject2 == null) {
                c4971j2.getClass();
                return new SK1(C4971j2.f(intValue, false));
            }
            C4971j2.d(c4971j2, jSONObject2);
            this.R = 1;
            j = c4971j2.j(null, this);
            if (j == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            j = ((SK1) obj).N;
        }
        return new SK1(j);
    }
}
