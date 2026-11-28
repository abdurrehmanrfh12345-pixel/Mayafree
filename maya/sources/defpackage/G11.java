package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class G11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G11(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((G11) r((CS) obj2, (String) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        G11 g11 = new G11(this.T, cs);
        g11.S = obj;
        return g11;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String str = (String) this.S;
            JB2 jb2 = (JB2) this.T.O4.getValue();
            JSONObject q = AbstractC8195vw.q("url", str);
            this.R = 1;
            obj = jb2.c("read_url", q, this);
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
