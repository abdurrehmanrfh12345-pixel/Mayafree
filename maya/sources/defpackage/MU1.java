package defpackage;

/* loaded from: classes.dex */
public final class MU1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0216Cb1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MU1(String str, InterfaceC0439Ef0 interfaceC0439Ef0, C1914Sk0 c1914Sk0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, boolean z2, InterfaceC8669xp1 interfaceC8669xp1, int i, int i2) {
        super(2);
        this.O = 2;
        this.P = str;
        this.S = interfaceC0439Ef0;
        this.V = c1914Sk0;
        this.T = interfaceC0216Cb1;
        this.Q = z;
        this.U = z2;
        this.R = interfaceC8669xp1;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.W | 1);
                boolean z = this.U;
                String str = (String) this.V;
                AbstractC5106jZ2.l(this.P, this.Q, (InterfaceC0543Ff0) this.R, (String) this.S, this.T, z, str, (TO) obj, h, this.X);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.W | 1);
                boolean z2 = this.U;
                String str2 = (String) this.V;
                AbstractC5106jZ2.l(this.P, this.Q, (InterfaceC0543Ff0) this.R, (String) this.S, this.T, z2, str2, (TO) obj, h2, this.X);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.W | 1);
                boolean z3 = this.U;
                InterfaceC8669xp1 interfaceC8669xp1 = (InterfaceC8669xp1) this.R;
                AbstractC8582xT2.f(this.P, (InterfaceC0439Ef0) this.S, (C1914Sk0) this.V, this.T, this.Q, z3, interfaceC8669xp1, (TO) obj, h3, this.X);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MU1(String str, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, String str2, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, String str3, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = str;
        this.Q = z;
        this.R = interfaceC0543Ff0;
        this.S = str2;
        this.T = interfaceC0216Cb1;
        this.U = z2;
        this.V = str3;
        this.W = i;
        this.X = i2;
    }
}
