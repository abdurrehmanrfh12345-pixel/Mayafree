package defpackage;

/* loaded from: classes.dex */
public final class E00 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public UG1 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ UG1 U;
    public final /* synthetic */ G00 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E00(UG1 ug1, G00 g00, CS cs) {
        super(2, cs);
        this.U = ug1;
        this.V = g00;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((E00) r((CS) obj2, (InterfaceC0543Ff0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        E00 e00 = new E00(this.U, this.V, cs);
        e00.T = obj;
        return e00;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0041 -> B:6:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004d -> B:5:0x0050). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC0543Ff0 interfaceC0543Ff0;
        Object obj2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            interfaceC0543Ff0 = (InterfaceC0543Ff0) this.T;
            r1 = this.U;
            obj2 = r1.N;
            if (obj2 instanceof C5464l00) {
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        UG1 ug1 = this.R;
        interfaceC0543Ff0 = (InterfaceC0543Ff0) this.T;
        LX2.c(obj);
        AbstractC5714m00 abstractC5714m00 = (AbstractC5714m00) obj;
        ug1.N = abstractC5714m00;
        ug1 = this.U;
        obj2 = ug1.N;
        if (!(obj2 instanceof C5464l00) || (obj2 instanceof C4713i00)) {
            return C0589Fq2.a;
        }
        abstractC5714m00 = null;
        C4962j00 c4962j00 = obj2 instanceof C4962j00 ? (C4962j00) obj2 : null;
        if (c4962j00 != null) {
            interfaceC0543Ff0.l(c4962j00);
        }
        InterfaceC5262kC interfaceC5262kC = this.V.g0;
        if (interfaceC5262kC != null) {
            this.T = interfaceC0543Ff0;
            this.R = ug1;
            this.S = 1;
            obj = interfaceC5262kC.r(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            AbstractC5714m00 abstractC5714m002 = (AbstractC5714m00) obj;
        }
        ug1.N = abstractC5714m002;
        ug1 = this.U;
        obj2 = ug1.N;
        if (obj2 instanceof C5464l00) {
        }
        return C0589Fq2.a;
    }
}
