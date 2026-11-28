package defpackage;

/* loaded from: classes.dex */
public final class IN1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ String P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IN1(String str, String str2, long j, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2) {
        super(2);
        this.O = str;
        this.P = str2;
        this.Q = j;
        this.R = z;
        this.S = interfaceC0439Ef0;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.T | 1);
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.S;
        AbstractC5853mY2.a(this.O, this.P, this.Q, this.R, interfaceC0439Ef0, (TO) obj, h, this.U);
        return C0589Fq2.a;
    }
}
