package defpackage;

/* renamed from: b41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2977b41 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ U41 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2977b41(boolean z, boolean z2, U41 u41) {
        super(0);
        this.O = z;
        this.P = z2;
        this.Q = u41;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        return Boolean.valueOf((!this.O || this.P || this.Q.T.e == EnumC4457gz0.N || SX2.a) ? false : true);
    }
}
