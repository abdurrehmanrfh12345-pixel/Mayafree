package defpackage;

import org.json.JSONObject;

/* renamed from: b2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2967b2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public KF1 R;
    public int S;
    public final /* synthetic */ C4971j2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2967b2(C4971j2 c4971j2, CS cs, String str, String str2, String str3) {
        super(2, cs);
        this.T = c4971j2;
        this.U = str;
        this.V = str2;
        this.W = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2967b2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2967b2(this.T, cs, this.U, this.V, this.W);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C1727Qp1 l;
        KF1 kf1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            C4971j2 c4971j2 = this.T;
            String a = C4971j2.a(c4971j2);
            if (a == null) {
                return KF1.T;
            }
            l = c4971j2.l("/auth/reset-password", null, c4971j2.e(), new JSONObject().put("email", AbstractC1564Pa2.s0(this.U).toString()).put("code", AbstractC1564Pa2.s0(this.V).toString()).put("new_password", this.W));
            int intValue = ((Number) l.N).intValue();
            JSONObject jSONObject = (JSONObject) l.O;
            if (jSONObject == null) {
                return C4971j2.b(c4971j2, intValue, true);
            }
            String f = RU2.f(jSONObject.optString("access"));
            KF1 kf12 = KF1.N;
            KF1 kf13 = f == null ? KF1.R : a.equals(f) ? kf12 : KF1.O;
            if (kf13 != kf12) {
                return kf13;
            }
            C4971j2.d(c4971j2, jSONObject);
            this.R = kf13;
            this.S = 1;
            if (c4971j2.j(null, this) == enumC7579tT) {
                return enumC7579tT;
            }
            kf1 = kf13;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kf1 = this.R;
            LX2.c(obj);
            ((SK1) obj).getClass();
        }
        return kf1;
    }
}
