package defpackage;

/* renamed from: wu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8437wu extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0082Au T;
    public final /* synthetic */ UG1 U;
    public final /* synthetic */ SG1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8437wu(C0082Au c0082Au, UG1 ug1, SG1 sg1, CS cs) {
        super(2, cs);
        this.T = c0082Au;
        this.U = ug1;
        this.V = sg1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8437wu) r((CS) obj2, (String) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8437wu c8437wu = new C8437wu(this.T, this.U, this.V, cs);
        c8437wu.S = obj;
        return c8437wu;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String str2 = (String) this.S;
            this.T.j = true;
            if (AbstractC3098bY2.c(str2, this.T.s)) {
                return C8687xu.x(this.V, "heard her own line");
            }
            C0602Fu c0602Fu = C0602Fu.a;
            String g = IW1.g.d(this.T.a).g();
            String str3 = this.T.t;
            this.S = str2;
            this.R = 1;
            Enum b = c0602Fu.b(g, str3, str2, this);
            if (b == enumC7579tT) {
                return enumC7579tT;
            }
            str = str2;
            obj = b;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.S;
            LX2.c(obj);
        }
        EnumC6938qu enumC6938qu = (EnumC6938qu) obj;
        if (enumC6938qu == EnumC6938qu.P) {
            return C8687xu.x(this.V, "not an answer");
        }
        if (enumC6938qu == EnumC6938qu.N) {
            this.T.u = AbstractC0814Hv.a(str).a;
        }
        this.U.N = enumC6938qu;
        return M82.N;
    }
}
