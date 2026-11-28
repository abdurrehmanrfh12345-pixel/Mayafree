package defpackage;

/* renamed from: zX1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9097zX1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9097zX1(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z2, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.O = 2;
        this.P = z;
        this.S = interfaceC0439Ef0;
        this.Q = z2;
        this.R = c5802mM;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.T | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) this.R;
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.S;
                AbstractC6357oZ2.f(this.P, this.Q, interfaceC0216Cb1, interfaceC0439Ef0, (TO) obj, h, this.U);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                InterfaceC0216Cb1 interfaceC0216Cb12 = (InterfaceC0216Cb1) this.R;
                InterfaceC0439Ef0 interfaceC0439Ef02 = this.S;
                AbstractC6357oZ2.f(this.P, this.Q, interfaceC0216Cb12, interfaceC0439Ef02, (TO) obj, h2, this.U);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.T | 1);
                boolean z = this.Q;
                C5802mM c5802mM = (C5802mM) ((InterfaceC0959Jf0) this.R);
                AbstractC3940ev1.d(this.P, this.S, z, c5802mM, (TO) obj, h3, this.U);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9097zX1(boolean z, boolean z2, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = z;
        this.Q = z2;
        this.R = interfaceC0216Cb1;
        this.S = interfaceC0439Ef0;
        this.T = i;
        this.U = i2;
    }
}
