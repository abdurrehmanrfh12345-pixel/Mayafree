package defpackage;

/* renamed from: nQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6068nQ extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ YP O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ JP Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC0543Ff0 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;
    public final /* synthetic */ InterfaceC0439Ef0 W;
    public final /* synthetic */ InterfaceC0439Ef0 X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6068nQ(YP yp, boolean z, JP jp, String str, String str2, InterfaceC0543Ff0 interfaceC0543Ff0, D1 d1, C3564dQ c3564dQ, C1585Pg c1585Pg, C4316gQ c4316gQ, int i) {
        super(2);
        this.O = yp;
        this.P = z;
        this.Q = jp;
        this.R = str;
        this.S = str2;
        this.T = interfaceC0543Ff0;
        this.U = d1;
        this.V = c3564dQ;
        this.W = c1585Pg;
        this.X = c4316gQ;
        this.Y = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.Y | 1);
        D1 d1 = (D1) this.U;
        C3564dQ c3564dQ = (C3564dQ) this.V;
        C1585Pg c1585Pg = (C1585Pg) this.W;
        C4316gQ c4316gQ = (C4316gQ) this.X;
        G03.h(this.O, this.P, this.Q, this.R, this.S, this.T, d1, c3564dQ, c1585Pg, c4316gQ, (TO) obj, h);
        return C0589Fq2.a;
    }
}
