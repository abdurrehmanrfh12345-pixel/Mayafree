package defpackage;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class HQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ IQ0 R;
    public final /* synthetic */ List S;
    public final /* synthetic */ List T;
    public final /* synthetic */ List U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HQ0(IQ0 iq0, List list, List list2, List list3, CS cs) {
        super(2, cs);
        this.R = iq0;
        this.S = list;
        this.T = list2;
        this.U = list3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new HQ0(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        boolean z = (this.R.j && (this.S.isEmpty() && this.T.isEmpty() && this.U.isEmpty())) ? false : true;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z) {
            return c0589Fq2;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            List<C4757iA2> list = this.S;
            List<C8660xn0> list2 = this.T;
            List<C7013rC1> list3 = this.U;
            JSONArray jSONArray = new JSONArray();
            for (C4757iA2 c4757iA2 : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("symbol", c4757iA2.a);
                jSONObject2.put("name", c4757iA2.b);
                jSONObject2.put("addedAt", c4757iA2.c);
                jSONObject2.put("note", c4757iA2.d);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("watchlist", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (C8660xn0 c8660xn0 : list2) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("symbol", c8660xn0.a);
                jSONObject3.put("name", c8660xn0.b);
                jSONObject3.put("qty", c8660xn0.c);
                jSONObject3.put("avgPrice", c8660xn0.d);
                jSONObject3.put("addedAt", c8660xn0.e);
                jSONArray2.put(jSONObject3);
            }
            jSONObject.put("holdings", jSONArray2);
            JSONArray jSONArray3 = new JSONArray();
            for (C7013rC1 c7013rC1 : list3) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("id", c7013rC1.a);
                jSONObject4.put("symbol", c7013rC1.b);
                jSONObject4.put("name", c7013rC1.c);
                jSONObject4.put("above", c7013rC1.d);
                jSONObject4.put("price", c7013rC1.e);
                jSONObject4.put("note", c7013rC1.f);
                jSONObject4.put("createdAt", c7013rC1.g);
                jSONObject4.put("repeat", c7013rC1.i);
                Long l = c7013rC1.h;
                if (l != null) {
                    jSONObject4.put("firedAt", l.longValue());
                }
                jSONArray3.put(jSONObject4);
            }
            jSONObject.put("alerts", jSONArray3);
            AbstractC4084fU2.j(this.R.a, jSONObject.toString());
        } catch (Exception unused) {
        }
        return c0589Fq2;
    }
}
