package defpackage;

/* renamed from: nl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6153nl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ String P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0216Cb1 S;
    public final /* synthetic */ InterfaceC1063Kf0 T;
    public final /* synthetic */ InterfaceC0959Jf0 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6153nl0(String str, String str2, long j, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0959Jf0 interfaceC0959Jf0, int i, int i2) {
        super(2);
        this.O = str;
        this.P = str2;
        this.Q = j;
        this.R = z;
        this.S = interfaceC0216Cb1;
        this.T = interfaceC1063Kf0;
        this.U = interfaceC0959Jf0;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        InterfaceC1063Kf0 interfaceC1063Kf0 = this.T;
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.U;
        AbstractC5833mT2.j(this.O, this.P, this.Q, this.R, this.S, interfaceC1063Kf0, interfaceC0959Jf0, (TO) obj, h, this.W);
        return C0589Fq2.a;
    }
}
