package defpackage;

/* renamed from: g2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4220g2 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ C4971j2 R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4220g2(C4971j2 c4971j2, CS cs) {
        super(cs);
        this.R = c4971j2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        Object r = this.R.r(null, null, null, this);
        return r == EnumC7579tT.N ? r : new SK1(r);
    }
}
