package defpackage;

/* renamed from: of0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6379of0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0751Hf0 T;
    public final /* synthetic */ InterfaceC0751Hf0 U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ InterfaceC0751Hf0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6379of0(int i, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, OD2 od2, InterfaceC0959Jf0 interfaceC0959Jf04, int i2) {
        super(2);
        this.P = i;
        this.R = interfaceC0959Jf0;
        this.S = c5802mM;
        this.T = interfaceC0959Jf02;
        this.U = interfaceC0959Jf03;
        this.V = od2;
        this.W = interfaceC0959Jf04;
        this.Q = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.Q | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.V;
                InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) this.W;
                AbstractC7574tR2.c((C4628hf0) this.R, this.P, (C0623Fz0) this.S, (InterfaceC0439Ef0) this.T, (InterfaceC0439Ef0) this.U, interfaceC0439Ef0, interfaceC0439Ef02, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.Q | 1);
                InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) this.U;
                C5802mM c5802mM = (C5802mM) ((InterfaceC1063Kf0) this.S);
                CN1.b(this.P, (InterfaceC0959Jf0) this.R, c5802mM, (InterfaceC0959Jf0) this.T, interfaceC0959Jf0, (OD2) this.V, (InterfaceC0959Jf0) this.W, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6379of0(C4628hf0 c4628hf0, int i, C0623Fz0 c0623Fz0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03, InterfaceC0439Ef0 interfaceC0439Ef04, int i2) {
        super(2);
        this.R = c4628hf0;
        this.P = i;
        this.S = c0623Fz0;
        this.T = interfaceC0439Ef0;
        this.U = interfaceC0439Ef02;
        this.V = interfaceC0439Ef03;
        this.W = interfaceC0439Ef04;
        this.Q = i2;
    }
}
