package defpackage;

/* renamed from: sv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7442sv0 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ C1438Nv0 R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7442sv0(C1438Nv0 c1438Nv0, CS cs) {
        super(cs);
        this.R = c1438Nv0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        Object s = this.R.s(null, null, this);
        return s == EnumC7579tT.N ? s : new SK1(s);
    }
}
