package defpackage;

/* loaded from: classes.dex */
public final class YU0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ EnumC4787iI0 T;
    public final /* synthetic */ C2360Wr2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YU0(EnumC4787iI0 enumC4787iI0, C2360Wr2 c2360Wr2, CS cs) {
        super(2, cs);
        this.T = enumC4787iI0;
        this.U = c2360Wr2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((YU0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        YU0 yu0 = new YU0(this.T, this.U, cs);
        yu0.S = obj;
        return yu0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            if (this.T == EnumC4787iI0.T) {
                C2360Wr2 c2360Wr2 = this.U;
                this.R = 1;
                obj = c2360Wr2.d(true, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        return C0589Fq2.a;
    }
}
