package defpackage;

/* renamed from: mG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5778mG extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ InterfaceC0959Jf0 P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;
    public final /* synthetic */ InterfaceC0959Jf0 R;
    public final /* synthetic */ InterfaceC0959Jf0 S;
    public final /* synthetic */ InterfaceC0959Jf0 T;
    public final /* synthetic */ InterfaceC0959Jf0 U;
    public final /* synthetic */ InterfaceC0959Jf0 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ boolean X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5778mG(String str, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, InterfaceC0959Jf0 interfaceC0959Jf04, InterfaceC0959Jf0 interfaceC0959Jf05, InterfaceC0959Jf0 interfaceC0959Jf06, InterfaceC0959Jf0 interfaceC0959Jf07, boolean z, boolean z2) {
        super(3);
        this.O = str;
        this.P = interfaceC0959Jf0;
        this.Q = interfaceC0959Jf02;
        this.R = interfaceC0959Jf03;
        this.S = interfaceC0959Jf04;
        this.T = interfaceC0959Jf05;
        this.U = interfaceC0959Jf06;
        this.V = interfaceC0959Jf07;
        this.W = z;
        this.X = z2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.i(interfaceC0959Jf0) ? 4 : 2;
        }
        if ((intValue & 91) == 18 && to.F()) {
            to.V();
        } else {
            int i = (intValue << 3) & 112;
            AbstractC6028nG.j(this.O.length() == 0, interfaceC0959Jf0, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, to, i, 0);
        }
        return C0589Fq2.a;
    }
}
