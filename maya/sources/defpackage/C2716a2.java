package defpackage;

import org.json.JSONObject;

/* renamed from: a2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2716a2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4971j2 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2716a2(C4971j2 c4971j2, String str, String str2, CS cs) {
        super(2, cs);
        this.R = c4971j2;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2716a2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2716a2(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C1727Qp1 l;
        LX2.c(obj);
        C4971j2 c4971j2 = this.R;
        String a = C4971j2.a(c4971j2);
        if (a == null) {
            return KF1.T;
        }
        l = c4971j2.l("/auth/login", null, c4971j2.e(), new JSONObject().put("email", AbstractC1564Pa2.s0(this.S).toString()).put("password", this.T));
        int intValue = ((Number) l.N).intValue();
        JSONObject jSONObject = (JSONObject) l.O;
        if (jSONObject == null) {
            return C4971j2.b(c4971j2, intValue, false);
        }
        String f = RU2.f(jSONObject.optString("access"));
        return f == null ? KF1.R : a.equals(f) ? KF1.N : KF1.O;
    }
}
