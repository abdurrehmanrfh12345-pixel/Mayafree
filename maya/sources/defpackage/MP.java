package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class MP extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ WP R;
    public final /* synthetic */ C2215Vh1 S;
    public final /* synthetic */ XP T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MP(WP wp, C2215Vh1 c2215Vh1, XP xp, CS cs) {
        super(2, cs);
        this.R = wp;
        this.S = c2215Vh1;
        this.T = xp;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((MP) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new MP(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C2215Vh1 c2215Vh1 = this.S;
        String str = c2215Vh1.c;
        Set set = C2319Wh1.a;
        String a = C2319Wh1.a(CP0.d(new C1727Qp1("client_id", c2215Vh1.a), new C1727Qp1("grant_type", "refresh_token"), new C1727Qp1("refresh_token", this.T.c)));
        C7363sb1 c7363sb1 = WP.c;
        return this.R.j(str, a);
    }
}
