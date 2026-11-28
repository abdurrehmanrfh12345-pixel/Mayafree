package defpackage;

/* loaded from: classes.dex */
public final class X60 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X60(int i, CS cs, String str) {
        super(2, cs);
        this.T = str;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((X60) r((CS) obj2, (RC1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        X60 x60 = new X60(this.U, cs, this.T);
        x60.S = obj;
        return x60;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        RC1 rc1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            RC1 rc12 = (RC1) this.S;
            LV lv = AbstractC7349sY.b;
            W60 w60 = new W60(this.U, null, this.T);
            this.S = rc12;
            this.R = 1;
            Object h = KX2.h(lv, w60, this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            rc1 = rc12;
            obj = h;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rc1 = (RC1) this.S;
            LX2.c(obj);
        }
        rc1.setValue(obj);
        return C0589Fq2.a;
    }
}
