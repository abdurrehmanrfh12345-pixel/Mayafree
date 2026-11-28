package defpackage;

/* renamed from: Xe2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2412Xe2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0959Jf0 S;
    public final /* synthetic */ InterfaceC0959Jf0 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ long V;
    public final /* synthetic */ C7121rd1 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2412Xe2(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, long j, long j2, C7121rd1 c7121rd1, int i) {
        super(2);
        this.O = z;
        this.P = interfaceC0439Ef0;
        this.Q = interfaceC0216Cb1;
        this.R = z2;
        this.S = interfaceC0959Jf0;
        this.T = interfaceC0959Jf02;
        this.U = j;
        this.V = j2;
        this.W = c7121rd1;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.X | 1);
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.T;
        long j = this.U;
        AbstractC3376cf2.b(this.O, this.P, this.Q, this.R, this.S, interfaceC0959Jf0, j, this.V, this.W, (TO) obj, h);
        return C0589Fq2.a;
    }
}
