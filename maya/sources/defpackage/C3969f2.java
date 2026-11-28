package defpackage;

import org.json.JSONObject;

/* renamed from: f2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3969f2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4971j2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3969f2(C4971j2 c4971j2, CS cs, String str, String str2, String str3) {
        super(2, cs);
        this.S = c4971j2;
        this.T = str;
        this.U = str2;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3969f2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3969f2(this.S, cs, this.T, this.U, this.V);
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
            String str = this.V;
            if (str != null && !AbstractC2396Xa2.p(str)) {
                jSONObject.put("license_key", str);
            }
            C4971j2 c4971j2 = this.S;
            l = c4971j2.l("/auth/register", null, c4971j2.e(), jSONObject);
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
