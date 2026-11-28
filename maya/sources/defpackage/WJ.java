package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class WJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6544pK S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WJ(C6544pK c6544pK, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = c6544pK;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((WJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new WJ(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            return obj;
        }
        LX2.c(obj);
        C6544pK c6544pK = this.S;
        JK jk = c6544pK.e;
        JSONObject jSONObject = this.T;
        FI e = jk.e(c6544pK.p(jSONObject, true));
        if (e == null) {
            String p = c6544pK.p(jSONObject, true);
            this.R = 1;
            Object n = c6544pK.n(p, this);
            return n == enumC7579tT ? enumC7579tT : n;
        }
        boolean optBoolean = jSONObject.optBoolean("liked", true);
        String k = AbstractC8195vw.k("comment", jSONObject);
        c6544pK.e.r(FI.a(e, null, null, null, 0L, null, null, null, null, null, SK.e0(new DI(System.currentTimeMillis(), k, optBoolean), e.m), 4095));
        Z71 z71 = c6544pK.c;
        if (z71 != null) {
            Z71.p(z71, AbstractC5894mj.n(new StringBuilder("'"), e.b, "' website ke baare me user ne kaha: ", optBoolean ? "pasand aayi" : "pasand nahi aayi", AbstractC2396Xa2.p(k) ^ true ? " — ".concat(k) : ""), "preference", 2, null, 24);
        }
        return AbstractC8195vw.s("success", "message", "Yaad rakh liya.", true);
    }
}
