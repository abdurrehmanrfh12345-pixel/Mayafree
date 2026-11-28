package defpackage;

import org.json.JSONArray;

/* loaded from: classes.dex */
public final class S1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C4971j2 S;
    public final /* synthetic */ String T = "/auth/devices";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S1(C4971j2 c4971j2, CS cs) {
        super(2, cs);
        this.S = c4971j2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((S1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        S1 s1 = new S1(this.S, cs);
        s1.R = obj;
        return s1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        C3841eW2 c3841eW2 = C4971j2.f;
        C4971j2 c4971j2 = this.S;
        String string = c4971j2.h().getString("access", null);
        if (string == null) {
            return null;
        }
        String str = this.T;
        C1727Qp1 c = C4971j2.c(c4971j2, "GET", str, null, string);
        if (c != null && ((Number) c.N).intValue() == 401) {
            String o = c4971j2.o();
            if (o == null) {
                return null;
            }
            c = C4971j2.c(c4971j2, "GET", str, null, o);
        }
        if (c == null) {
            return null;
        }
        int intValue = ((Number) c.N).intValue();
        String str2 = (String) c.O;
        if (intValue / 100 != 2 || str2 == null) {
            return null;
        }
        try {
            rk1 = new JSONArray(str2);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (JSONArray) (rk1 instanceof RK1 ? null : rk1);
    }
}
