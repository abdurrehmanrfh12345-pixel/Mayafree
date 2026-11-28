package defpackage;

/* renamed from: Nn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1407Nn1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C9161zn1 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ C2559Yp1 U;
    public final /* synthetic */ EnumC0576Fn1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1407Nn1(C9161zn1 c9161zn1, int i, C2559Yp1 c2559Yp1, EnumC0576Fn1 enumC0576Fn1, CS cs) {
        super(2, cs);
        this.S = c9161zn1;
        this.T = i;
        this.U = c2559Yp1;
        this.V = enumC0576Fn1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C1407Nn1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1407Nn1(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ZW zw;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        do {
            zw = new ZW(this.S, this.T, this.U, this.V);
            this.R = 1;
        } while (AbstractC7542tJ2.f(h()).z(zw, this) != enumC7579tT);
        return enumC7579tT;
    }
}
