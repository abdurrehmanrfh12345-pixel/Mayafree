package defpackage;

/* renamed from: mQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5818mQ extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ YP O;
    public final /* synthetic */ ZP P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC0439Ef0 V;
    public final /* synthetic */ InterfaceC0439Ef0 W;
    public final /* synthetic */ InterfaceC0439Ef0 X;
    public final /* synthetic */ InterfaceC0439Ef0 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5818mQ(YP yp, ZP zp, boolean z, boolean z2, String str, String str2, String str3, C4316gQ c4316gQ, C3564dQ c3564dQ, InterfaceC0439Ef0 interfaceC0439Ef0, C4224g3 c4224g3, int i, int i2) {
        super(2);
        this.O = yp;
        this.P = zp;
        this.Q = z;
        this.R = z2;
        this.S = str;
        this.T = str2;
        this.U = str3;
        this.V = c4316gQ;
        this.W = c3564dQ;
        this.X = interfaceC0439Ef0;
        this.Y = c4224g3;
        this.Z = i;
        this.a0 = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.Z | 1);
        int h2 = LU2.h(this.a0);
        C4316gQ c4316gQ = (C4316gQ) this.V;
        C3564dQ c3564dQ = (C3564dQ) this.W;
        C4224g3 c4224g3 = (C4224g3) this.Y;
        G03.g(this.O, this.P, this.Q, this.R, this.S, this.T, this.U, c4316gQ, c3564dQ, this.X, c4224g3, (TO) obj, h, h2);
        return C0589Fq2.a;
    }
}
