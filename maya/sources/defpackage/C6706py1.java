package defpackage;

import java.util.List;
import org.json.JSONObject;

/* renamed from: py1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6706py1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C0740Hc1 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6706py1(int i, C0740Hc1 c0740Hc1, String str, String str2, String str3, String str4, boolean z) {
        super(1);
        this.O = str;
        this.P = i;
        this.Q = str2;
        this.R = str3;
        this.S = z;
        this.T = c0740Hc1;
        this.U = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        JSONObject jSONObject;
        Object obj2;
        int intValue = ((Number) obj).intValue();
        List list = C2954az1.a;
        C1727Qp1 c1727Qp1 = new C1727Qp1("room", this.O);
        C1727Qp1 c1727Qp12 = new C1727Qp1("seq", Integer.valueOf(this.P));
        C1727Qp1 c1727Qp13 = new C1727Qp1("move", C2954az1.j(this.Q));
        C1727Qp1 c1727Qp14 = new C1727Qp1("hash", this.R);
        Integer num = null;
        C1727Qp1 c1727Qp15 = new C1727Qp1("by_maya", this.S ? Boolean.TRUE : null);
        C0740Hc1 c0740Hc1 = this.T;
        if (c0740Hc1 != null) {
            JSONObject jSONObject2 = new JSONObject();
            String str = c0740Hc1.a;
            if (str == null) {
                obj2 = JSONObject.NULL;
            } else {
                Integer k = AbstractC2292Wa2.k(10, str);
                obj2 = str;
                if (k != null) {
                    obj2 = k;
                }
            }
            jSONObject2.put("winner", obj2);
            jSONObject2.put("reason", c0740Hc1.b);
            jSONObject = jSONObject2;
        } else {
            jSONObject = null;
        }
        C1727Qp1 c1727Qp16 = new C1727Qp1("end", jSONObject);
        String str2 = this.U;
        if (str2 != 0 && (num = AbstractC2292Wa2.k(10, str2)) == null) {
            num = str2;
        }
        return C2954az1.p("room.move", intValue, c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, c1727Qp15, c1727Qp16, new C1727Qp1("turn", num));
    }
}
