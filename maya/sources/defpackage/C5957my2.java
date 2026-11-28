package defpackage;

/* renamed from: my2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5957my2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3702dy2 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5957my2(C3702dy2 c3702dy2, boolean z, boolean z2, long j, boolean z3, C6614pb1 c6614pb1, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.O = c3702dy2;
        this.P = z;
        this.Q = z2;
        this.R = j;
        this.S = z3;
        this.T = c6614pb1;
        this.U = interfaceC0439Ef0;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        boolean z = this.S;
        C6614pb1 c6614pb1 = (C6614pb1) this.T;
        HS2.h(this.O, this.P, this.Q, this.R, z, c6614pb1, this.U, (TO) obj, h);
        return C0589Fq2.a;
    }
}
