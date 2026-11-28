package defpackage;

/* renamed from: q7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6742q7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8741y7 S;
    public final /* synthetic */ C6484p5 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ ML X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6742q7(C8741y7 c8741y7, C6484p5 c6484p5, String str, long j, long j2, NL nl, CS cs) {
        super(2, cs);
        this.S = c8741y7;
        this.T = c6484p5;
        this.U = str;
        this.V = j;
        this.W = j2;
        this.X = nl;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6742q7) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6742q7(this.S, this.T, this.U, this.V, this.W, (NL) this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C6492p7 c6492p7 = new C6492p7((NL) this.X, null);
            this.R = 1;
            obj = AbstractC6067nP2.e(400L, c6492p7, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        Float f = (Float) obj;
        if (!this.S.t0) {
            this.S.A0(this.T, this.U, this.V, this.W, false, f);
        }
        return C0589Fq2.a;
    }
}
