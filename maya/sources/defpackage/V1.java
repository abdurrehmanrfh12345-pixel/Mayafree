package defpackage;

/* loaded from: classes.dex */
public final class V1 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ C4971j2 R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V1(C4971j2 c4971j2, CS cs) {
        super(cs);
        this.R = c4971j2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        Object j = this.R.j(null, this);
        return j == EnumC7579tT.N ? j : new SK1(j);
    }
}
