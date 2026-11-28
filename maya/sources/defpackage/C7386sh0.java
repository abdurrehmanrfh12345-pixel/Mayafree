package defpackage;

/* renamed from: sh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7386sh0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C7636th0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7386sh0(C7636th0 c7636th0, String str, boolean z, CS cs) {
        super(2, cs);
        this.T = c7636th0;
        this.U = str;
        this.V = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7386sh0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7386sh0 c7386sh0 = new C7386sh0(this.T, this.U, this.V, cs);
        c7386sh0.S = obj;
        return c7386sh0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        C7636th0 c7636th0 = this.T;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            return obj;
        }
        LX2.c(obj);
        try {
            rk1 = IW1.g.d(c7636th0.a).g();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = "";
        }
        String str = (String) rk1;
        long currentTimeMillis = System.currentTimeMillis();
        UG ug = UG.V;
        AS as = c7636th0.c;
        C7136rh0 c7136rh0 = new C7136rh0(c7636th0, this.U, this.V, str, currentTimeMillis, null, 0);
        C7136rh0 c7136rh02 = new C7136rh0(this.T, this.U, this.V, str, currentTimeMillis, null, 1);
        this.R = 1;
        Object C = ug.C(as, 2000L, c7136rh0, c7136rh02, this);
        return C == enumC7579tT ? enumC7579tT : C;
    }
}
