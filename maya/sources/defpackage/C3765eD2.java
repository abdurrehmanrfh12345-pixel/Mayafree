package defpackage;

/* renamed from: eD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3765eD2 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public int R;
    public final /* synthetic */ C5269kD2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3765eD2(C5269kD2 c5269kD2, String str, String str2, String str3, boolean z, boolean z2, boolean z3, CS cs) {
        super(1, cs);
        this.S = c5269kD2;
        this.T = str;
        this.U = str2;
        this.V = str3;
        this.W = z;
        this.X = z2;
        this.Y = z3;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean z = this.X;
        boolean z2 = this.Y;
        return new C3765eD2(this.S, this.T, this.U, this.V, this.W, z, z2, (CS) obj).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            if (C4039fJ1.c(this.S.i, this.T)) {
                return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("Ye screenshot '"), this.U, "' ko abhi bheji hi thi — dobara nahi bhej rahi (repeat rok diya)."), true);
            }
            this.R = 1;
            obj = C5269kD2.d(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
