package defpackage;

/* loaded from: classes.dex */
public final class KP1 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ OP1 R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KP1(OP1 op1, CS cs) {
        super(cs);
        this.R = op1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        return this.R.g(null, null, this);
    }
}
