package defpackage;

/* renamed from: Ol0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1502Ol0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ InterfaceC8669xp1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ InterfaceC0751Hf0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1502Ol0(InterfaceC0439Ef0 interfaceC0439Ef0, C1914Sk0 c1914Sk0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, boolean z2, Boolean bool, String str, InterfaceC8669xp1 interfaceC8669xp1, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.O = 0;
        this.V = interfaceC0439Ef0;
        this.W = c1914Sk0;
        this.P = interfaceC0216Cb1;
        this.R = z;
        this.S = z2;
        this.X = bool;
        this.Y = str;
        this.Q = interfaceC8669xp1;
        this.Z = c5802mM;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.T | 1);
                int i = this.U;
                C5802mM c5802mM = (C5802mM) ((InterfaceC1063Kf0) this.Z);
                AbstractC8582xT2.e((InterfaceC0439Ef0) this.V, (C1914Sk0) this.W, this.P, this.R, this.S, (Boolean) this.X, (String) this.Y, this.Q, c5802mM, (TO) obj, h, i);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                boolean z = this.S;
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.Z;
                TY2.a(this.P, (JF0) this.V, this.Q, this.R, (InterfaceC2629Zh) this.W, (O8) this.X, (GV) this.Y, z, interfaceC0543Ff0, (TO) obj, h2, this.U);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.T | 1);
                boolean z2 = this.S;
                InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) this.Z;
                TY2.b(this.P, (JF0) this.V, this.Q, this.R, (InterfaceC2421Xh) this.W, (C2553Yo) this.X, (GV) this.Y, z2, interfaceC0543Ff02, (TO) obj, h3, this.U);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1502Ol0(InterfaceC0216Cb1 interfaceC0216Cb1, JF0 jf0, InterfaceC8669xp1 interfaceC8669xp1, boolean z, Object obj, Object obj2, GV gv, boolean z2, InterfaceC0543Ff0 interfaceC0543Ff0, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = interfaceC0216Cb1;
        this.V = jf0;
        this.Q = interfaceC8669xp1;
        this.R = z;
        this.W = obj;
        this.X = obj2;
        this.Y = gv;
        this.S = z2;
        this.Z = interfaceC0543Ff0;
        this.T = i;
        this.U = i2;
    }
}
