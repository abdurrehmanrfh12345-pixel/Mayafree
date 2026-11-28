package defpackage;

/* renamed from: uh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7888uh2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C2663Zp1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7888uh2(String str, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.T = str;
        this.U = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7888uh2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7888uh2(this.T, this.U, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        long longValue;
        int h;
        String str;
        C2609Zc c2609Zc;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            C7002r92 c7002r92 = C7002r92.r0;
            this.S = 1;
            obj = AbstractC7542tJ2.h(c7002r92, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                longValue = this.R;
                LX2.c(obj);
                do {
                    C0341Dg2 c0341Dg2 = AbstractC1073Kh2.a;
                    C2663Zp1 c2663Zp1 = this.U;
                    h = c2663Zp1.h();
                    str = this.T;
                    if (h < str.length()) {
                        return C0589Fq2.a;
                    }
                    c2609Zc = new C2609Zc(str, longValue, c2663Zp1, 5);
                    this.R = longValue;
                    this.S = 2;
                } while (AbstractC7542tJ2.h(c2609Zc, this) != enumC7579tT);
                return enumC7579tT;
            }
            LX2.c(obj);
        }
        longValue = ((Number) obj).longValue();
        do {
            C0341Dg2 c0341Dg22 = AbstractC1073Kh2.a;
            C2663Zp1 c2663Zp12 = this.U;
            h = c2663Zp12.h();
            str = this.T;
            if (h < str.length()) {
            }
        } while (AbstractC7542tJ2.h(c2609Zc, this) != enumC7579tT);
        return enumC7579tT;
    }
}
