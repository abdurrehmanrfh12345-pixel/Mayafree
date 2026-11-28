package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class SJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SJ(C6544pK c6544pK, String str, CS cs) {
        super(2, cs);
        this.R = c6544pK;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((SJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new SJ(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        String R = SK.R(this.R.e.k(), ", ", null, null, EG.b0, 30);
        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC5894mj.k(this.S, "' naam ka koi project nahi mila. ", AbstractC2396Xa2.p(R) ? "Abhi tak koi project banaya hi nahi hai." : "Ye hain: ".concat(R), new StringBuilder("'")), false);
        if (!AbstractC2396Xa2.p("not_found")) {
            s.put("_reason", "not_found");
        }
        return s;
    }
}
