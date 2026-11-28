package defpackage;

/* loaded from: classes.dex */
public final class E81 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ G81 R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E81(G81 g81, CS cs) {
        super(cs);
        this.R = g81;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        Object o = this.R.o(this);
        return o == EnumC7579tT.N ? o : new SK1(o);
    }
}
