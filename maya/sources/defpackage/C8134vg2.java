package defpackage;

/* renamed from: vg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8134vg2 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ C8634xg2 R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8134vg2(C8634xg2 c8634xg2, CS cs) {
        super(cs);
        this.R = c8634xg2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        Object a = this.R.a(null, this);
        return a == EnumC7579tT.N ? a : new SK1(a);
    }
}
