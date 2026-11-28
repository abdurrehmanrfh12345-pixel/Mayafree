package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class O62 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ int T = 5;
    public final /* synthetic */ X62 U;
    public final /* synthetic */ List V;
    public final /* synthetic */ String W;
    public final /* synthetic */ boolean X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O62(CS cs, X62 x62, String str, List list, boolean z) {
        super(2, cs);
        this.U = x62;
        this.V = list;
        this.W = str;
        this.X = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((O62) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        O62 o62 = new O62(cs, this.U, this.W, this.V, this.X);
        o62.S = obj;
        return o62;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003d A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        InterfaceC7329sT interfaceC7329sT2;
        boolean d;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            int i2 = this.T;
            if (i2 > 0) {
                this.S = interfaceC7329sT;
                this.R = 1;
                if (AbstractC4040fJ2.d(i2 * 1000, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC7329sT2 = interfaceC7329sT;
            }
            d = AbstractC5815mP0.d(interfaceC7329sT);
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            if (d) {
                return c0589Fq2;
            }
            X62 x62 = this.U;
            x62.e = KX2.d(x62.c, null, 0, new S62(null, x62, this.W, this.V, this.X), 3);
            return c0589Fq2;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC7329sT2 = (InterfaceC7329sT) this.S;
        LX2.c(obj);
        interfaceC7329sT = interfaceC7329sT2;
        d = AbstractC5815mP0.d(interfaceC7329sT);
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (d) {
        }
    }
}
