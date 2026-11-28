package defpackage;

/* loaded from: classes.dex */
public final class PP extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ WP R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PP(WP wp, CS cs) {
        super(cs);
        this.R = wp;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        Object c = this.R.c(null, this);
        return c == EnumC7579tT.N ? c : new SK1(c);
    }
}
