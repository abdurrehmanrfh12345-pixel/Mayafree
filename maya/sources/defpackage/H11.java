package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class H11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H11(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((H11) r((CS) obj2, (String) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        H11 h11 = new H11(this.T, cs);
        h11.S = obj;
        return h11;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String str = (String) this.S;
            C0145Bj2 c0145Bj2 = (C0145Bj2) this.T.P4.getValue();
            JSONObject put = new JSONObject().put("command", str).put("timeout_sec", 120);
            this.R = 1;
            obj = c0145Bj2.c("termux_run", put, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        String optString = ((JSONObject) obj).optString("message");
        if (!AbstractC2396Xa2.p(optString)) {
            return optString;
        }
        return null;
    }
}
