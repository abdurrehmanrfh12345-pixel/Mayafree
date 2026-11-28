package defpackage;

/* renamed from: Rc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1777Rc extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C2928at R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC5262kC U;
    public final /* synthetic */ C1569Pc V;
    public final /* synthetic */ J92 W;
    public final /* synthetic */ J92 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1777Rc(InterfaceC5262kC interfaceC5262kC, C1569Pc c1569Pc, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.U = interfaceC5262kC;
        this.V = c1569Pc;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1777Rc) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1777Rc c1777Rc = new C1777Rc(this.U, this.V, (InterfaceC1367Nd1) this.W, (InterfaceC1367Nd1) this.X, cs);
        c1777Rc.T = obj;
        return c1777Rc;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0033 -> B:5:0x0036). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C2928at it;
        InterfaceC7329sT interfaceC7329sT;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        InterfaceC5262kC interfaceC5262kC = this.U;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.T;
            it = interfaceC5262kC.iterator();
            interfaceC7329sT = interfaceC7329sT2;
            this.T = interfaceC7329sT;
            this.R = it;
            this.S = 1;
            obj = it.b(this);
            if (obj == enumC7579tT) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.T;
            LX2.c(obj);
            if (((Boolean) obj).booleanValue()) {
                Object c = it.c();
                Object a = C9011zC.a(interfaceC5262kC.n());
                KX2.d(interfaceC7329sT, null, 0, new C1673Qc(a == null ? c : a, this.V, (InterfaceC1367Nd1) this.W, (InterfaceC1367Nd1) this.X, null), 3);
                this.T = interfaceC7329sT;
                this.R = it;
                this.S = 1;
                obj = it.b(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                if (((Boolean) obj).booleanValue()) {
                    return C0589Fq2.a;
                }
            }
        }
    }
}
