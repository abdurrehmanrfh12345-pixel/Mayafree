package defpackage;

/* renamed from: q81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6748q81 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC1063Kf0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6748q81(InterfaceC1063Kf0 interfaceC1063Kf0, String str, String str2, String str3, CS cs) {
        super(2, cs);
        this.S = interfaceC1063Kf0;
        this.T = str;
        this.U = str2;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6748q81) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6748q81(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C6534pH1 c6534pH1 = NY.a;
            String k = AbstractC5894mj.k(this.U, "]\n", AbstractC1564Pa2.p0(12000, NY.b(this.V)), new StringBuilder("["));
            this.R = 1;
            obj = this.S.i(this.T, k, this);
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
