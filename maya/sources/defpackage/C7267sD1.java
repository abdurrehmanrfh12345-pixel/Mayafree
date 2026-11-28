package defpackage;

/* renamed from: sD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7267sD1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0439Ef0 O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ int S;
    public final /* synthetic */ float T;
    public final /* synthetic */ InterfaceC0543Ff0 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7267sD1(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, int i, float f, InterfaceC0543Ff0 interfaceC0543Ff0, int i2, int i3) {
        super(2);
        this.O = interfaceC0439Ef0;
        this.P = interfaceC0216Cb1;
        this.Q = j;
        this.R = j2;
        this.S = i;
        this.T = f;
        this.U = interfaceC0543Ff0;
        this.V = i2;
        this.W = i3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        float f = this.T;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.U;
        AbstractC7517tD1.b(this.O, this.P, this.Q, this.R, this.S, f, interfaceC0543Ff0, (TO) obj, h, this.W);
        return C0589Fq2.a;
    }
}
