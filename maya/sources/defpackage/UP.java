package defpackage;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class UP extends DS {
    public WP Q;
    public YP R;
    public String S;
    public /* synthetic */ Object T;
    public final /* synthetic */ WP U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UP(WP wp, CS cs) {
        super(cs);
        this.U = wp;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        Serializable i = this.U.i(null, null, this);
        return i == EnumC7579tT.N ? i : new SK1(i);
    }
}
