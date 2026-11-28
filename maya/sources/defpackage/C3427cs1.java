package defpackage;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3427cs1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4971j2 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3427cs1(C4971j2 c4971j2, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = c4971j2;
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3427cs1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3427cs1(this.S, this.T, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [H30] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            C4971j2 c4971j2 = this.S;
            c4971j2.getClass();
            obj = KX2.h(AbstractC7349sY.b, new S1(c4971j2, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        JSONArray jSONArray = (JSONArray) obj;
        if (jSONArray != null) {
            C9204zy0 v = BU2.v(0, jSONArray.length());
            obj2 = new ArrayList(UK.t(v, 10));
            C8954yy0 it = v.iterator();
            while (it.P) {
                JSONObject jSONObject = jSONArray.getJSONObject(it.a());
                obj2.add(new C1727Qp1(AbstractC3830eU.k("[", jSONObject.optString("platform"), "] ", jSONObject.optString("device_name")), Boolean.valueOf(jSONObject.optBoolean("ws_online"))));
            }
        } else {
            obj2 = H30.N;
        }
        this.T.setValue(obj2);
        return C0589Fq2.a;
    }
}
