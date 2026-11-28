package defpackage;

/* renamed from: c2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3217c2 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ C4971j2 R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3217c2(C4971j2 c4971j2, CS cs) {
        super(cs);
        this.R = c4971j2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        Object n = this.R.n(null, null, null, this);
        return n == EnumC7579tT.N ? n : new SK1(n);
    }
}
