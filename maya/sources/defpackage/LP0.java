package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class LP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ QP0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LP0(String str, QP0 qp0, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = qp0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((LP0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new LP0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        QP0 qp0 = this.S;
        LX2.c(obj);
        try {
            OJ1 oj1 = new OJ1();
            oj1.f(this.R);
            oj1.c.p("User-Agent", "Mozilla/5.0 (Android) Maya/1.0");
            oj1.c.p("Accept", "application/json");
            JK1 f = QP0.a.b(oj1.a()).f();
            try {
                YE1 ye1 = f.T;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                if (f.c()) {
                    qp0.getClass();
                    JSONObject jSONObject = new JSONObject(y);
                    PZ2.s(f, null);
                    return jSONObject;
                }
                qp0.getClass();
                AbstractC1564Pa2.p0(160, y);
                PZ2.s(f, null);
                return null;
            } finally {
            }
        } catch (Exception e) {
            e.getMessage();
            C0868Ii1 c0868Ii1 = QP0.a;
            qp0.getClass();
            return null;
        }
    }
}
