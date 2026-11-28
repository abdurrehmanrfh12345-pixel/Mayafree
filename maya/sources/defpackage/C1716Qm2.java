package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: Qm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1716Qm2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ DC1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1716Qm2(DC1 dc1, CS cs) {
        super(2, cs);
        this.R = dc1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C1716Qm2 c1716Qm2 = (C1716Qm2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c1716Qm2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1716Qm2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List<C1612Pm2> q0;
        LX2.c(obj);
        DC1 dc1 = this.R;
        synchronized (dc1.c) {
            q0 = SK.q0(((LinkedHashMap) dc1.c()).values());
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (C1612Pm2 c1612Pm2 : q0) {
                JSONObject put = new JSONObject().put("n", c1612Pm2.b).put("at", c1612Pm2.c);
                put.put("g", c1612Pm2.d);
                int i = c1612Pm2.e;
                if (i > 0) {
                    put.put("f", i);
                }
                jSONObject.put(c1612Pm2.a, put);
            }
            AbstractC1250Ma0.o(dc1.b, jSONObject.toString());
        } catch (Exception e) {
            e.getMessage();
        }
        return C0589Fq2.a;
    }
}
