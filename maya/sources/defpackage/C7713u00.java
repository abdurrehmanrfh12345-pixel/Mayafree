package defpackage;

/* renamed from: u00, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7713u00 extends QK1 implements InterfaceC0959Jf0 {
    public RG1 P;
    public int Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC0543Ff0 S;
    public final /* synthetic */ InterfaceC0959Jf0 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7713u00(C2893ak0 c2893ak0, SU0 su0, QU0 qu0, QU0 qu02, CS cs) {
        super(cs);
        this.S = c2893ak0;
        this.T = su0;
        this.U = qu0;
        this.V = qu02;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7713u00) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7713u00 c7713u00 = new C7713u00((C2893ak0) this.S, (SU0) this.T, (QU0) this.U, (QU0) this.V, cs);
        c7713u00.R = obj;
        return c7713u00;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00a2  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, RG1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C0017Ad2 c0017Ad2;
        C0017Ad2 c0017Ad22;
        RG1 rg1;
        OA1 oa1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.Q;
        if (i == 0) {
            LX2.c(obj);
            C0017Ad2 c0017Ad23 = (C0017Ad2) this.R;
            this.R = c0017Ad23;
            this.Q = 1;
            Object c = AbstractC3380cg2.c(c0017Ad23, null, this, 2);
            if (c == enumC7579tT) {
                return enumC7579tT;
            }
            c0017Ad2 = c0017Ad23;
            obj = c;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    if (((Boolean) obj).booleanValue()) {
                        this.V.a();
                    } else {
                        this.U.a();
                    }
                    return C0589Fq2.a;
                }
                rg1 = this.P;
                c0017Ad22 = (C0017Ad2) this.R;
                LX2.c(obj);
                oa1 = (OA1) obj;
                if (oa1 != null) {
                    this.S.l(new C7891ui1(oa1.c));
                    Float f = new Float(rg1.N);
                    InterfaceC0959Jf0 interfaceC0959Jf0 = this.T;
                    interfaceC0959Jf0.j(oa1, f);
                    C7463t00 c7463t00 = new C7463t00((SU0) interfaceC0959Jf0, 0);
                    this.R = null;
                    this.P = null;
                    this.Q = 3;
                    obj = AbstractC8463x00.e(c0017Ad22, oa1.a, c7463t00, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                return C0589Fq2.a;
            }
            c0017Ad2 = (C0017Ad2) this.R;
            LX2.c(obj);
        }
        OA1 oa12 = (OA1) obj;
        ?? obj2 = new Object();
        long j = oa12.a;
        K k = new K(obj2, 13);
        this.R = c0017Ad2;
        this.P = obj2;
        this.Q = 2;
        obj = AbstractC8463x00.b(c0017Ad2, j, oa12.i, k, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        c0017Ad22 = c0017Ad2;
        rg1 = obj2;
        oa1 = (OA1) obj;
        if (oa1 != null) {
        }
        return C0589Fq2.a;
    }
}
