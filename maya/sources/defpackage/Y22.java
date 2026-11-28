package defpackage;

/* loaded from: classes.dex */
public final class Y22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C2723a32 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y22(C2723a32 c2723a32, CS cs) {
        super(2, cs);
        this.T = c2723a32;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Y22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        Y22 y22 = new Y22(this.T, cs);
        y22.S = obj;
        return y22;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            C3160bo0 c3160bo0 = C2723a32.I;
            C2723a32 c2723a32 = this.T;
            c2723a32.G();
            if (((Number) c2723a32.z.g().getValue()).intValue() > 0) {
                this.R = 1;
                Object h = KX2.h(AbstractC7349sY.b, new I22(c2723a32, null), this);
                if (h != enumC7579tT) {
                    h = c0589Fq2;
                }
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            return c0589Fq2;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        return c0589Fq2;
    }
}
