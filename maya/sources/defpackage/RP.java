package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class RP extends DS {
    public WP Q;
    public Map R;
    public YP S;
    public /* synthetic */ Object T;
    public final /* synthetic */ WP U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RP(WP wp, CS cs) {
        super(cs);
        this.U = wp;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        Object e = this.U.e(null, null, null, null, this);
        return e == EnumC7579tT.N ? e : new SK1(e);
    }
}
