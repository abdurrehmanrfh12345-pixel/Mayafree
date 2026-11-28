package defpackage;

/* loaded from: classes.dex */
public final class M22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2723a32 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ ML V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M22(C2723a32 c2723a32, String str, String str2, NL nl, CS cs) {
        super(2, cs);
        this.S = c2723a32;
        this.T = str;
        this.U = str2;
        this.V = nl;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((M22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new M22(this.S, this.T, this.U, (NL) this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1974Sz0 interfaceC1974Sz0 = this.V;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        String str = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                C2909ao0 c2909ao0 = this.S.c;
                this.R = 1;
                C5744m71 c5744m71 = C2909ao0.d;
                c2909ao0.getClass();
                obj = KX2.h(AbstractC7349sY.b, new C2342Wn0(c2909ao0, str, "", null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            C7164ro0 c7164ro0 = (C7164ro0) obj;
            if (c7164ro0 != null && AbstractC2396Xa2.o(c7164ro0.a, this.U) && !((C5004jA0) interfaceC1974Sz0).d0()) {
                ((NL) interfaceC1974Sz0).h0(str);
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return C0589Fq2.a;
    }
}
