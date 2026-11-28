package defpackage;

import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class OJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6544pK S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OJ(C6544pK c6544pK, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = c6544pK;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((OJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new OJ(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C6544pK c6544pK = this.S;
            JK jk = c6544pK.e;
            JSONObject jSONObject = this.T;
            FI e = jk.e(c6544pK.p(jSONObject, true));
            if (e != null) {
                List h = JK.h(c6544pK.e, e.a);
                boolean isEmpty = h.isEmpty();
                String str = e.b;
                return isEmpty ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' abhi khaali hai."), true) : AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", str, "' ki files:\n", SK.R(h, "\n", null, null, new C1(21, c6544pK, e), 30)), true);
            }
            String p = c6544pK.p(jSONObject, true);
            this.R = 1;
            obj = c6544pK.n(p, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
