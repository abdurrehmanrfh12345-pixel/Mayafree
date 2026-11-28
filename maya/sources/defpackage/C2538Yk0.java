package defpackage;

/* renamed from: Yk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2538Yk0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1854Rv0 O;
    public final /* synthetic */ String P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ float S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ InterfaceC0216Cb1 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2538Yk0(C1854Rv0 c1854Rv0, String str, long j, float f, float f2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, long j2, int i, int i2) {
        super(2);
        this.O = c1854Rv0;
        this.P = str;
        this.Q = j;
        this.R = f;
        this.S = f2;
        this.T = interfaceC0439Ef0;
        this.U = interfaceC0216Cb1;
        this.V = j2;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.W | 1);
        InterfaceC0216Cb1 interfaceC0216Cb1 = this.U;
        long j = this.V;
        AbstractC5333kT2.e(this.O, this.P, this.Q, this.R, this.S, this.T, interfaceC0216Cb1, j, (TO) obj, h, this.X);
        return C0589Fq2.a;
    }
}
