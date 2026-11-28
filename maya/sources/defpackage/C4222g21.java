package defpackage;

import java.util.List;
import org.json.JSONObject;

/* renamed from: g21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4222g21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0157Bm2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4222g21(C0157Bm2 c0157Bm2, CS cs) {
        super(2, cs);
        this.T = c0157Bm2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4222g21) r((CS) obj2, (String) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4222g21 c4222g21 = new C4222g21(this.T, cs);
        c4222g21.S = obj;
        return c4222g21;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            JSONObject q = AbstractC8195vw.q("url", (String) this.S);
            this.R = 1;
            List list = C0157Bm2.n;
            obj = this.T.e("read_url", q, false, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject.optBoolean("success")) {
            return jSONObject.optString("message");
        }
        return null;
    }
}
