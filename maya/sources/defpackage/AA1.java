package defpackage;

/* loaded from: classes.dex */
public final class AA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC3872ee1 R;
    public Object S;
    public String T;
    public InterfaceC0439Ef0 U;
    public int V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X = "pack replaced";
    public final /* synthetic */ InterfaceC0439Ef0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AA1(String str, C6614pb1 c6614pb1, CS cs) {
        super(2, cs);
        this.W = str;
        this.Y = c6614pb1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((AA1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AA1(this.W, (C6614pb1) this.Y, cs);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:1|(1:(3:(1:(5:6|7|8|9|10)(2:16|17))(6:18|19|20|21|22|(1:24)(3:25|9|10))|14|15)(1:32))(2:37|(1:39)(1:40))|33|34|(1:36)|22|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00aa, code lost:
    
        r0 = r11;
        r11 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARN: Type inference failed for: r3v4, types: [ee1] */
    /* JADX WARN: Type inference failed for: r7v4, types: [ee1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C4625he1 c4625he1;
        String str;
        String str2;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        InterfaceC3872ee1 interfaceC3872ee1;
        Throwable th;
        InterfaceC5580lT c;
        C9005zA1 c9005zA1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.V;
        if (i == 0) {
            LX2.c(obj);
            c4625he1 = GA1.d;
            this.R = c4625he1;
            str = this.W;
            this.S = str;
            String str3 = this.X;
            this.T = str3;
            InterfaceC0439Ef0 interfaceC0439Ef02 = this.Y;
            this.U = interfaceC0439Ef02;
            this.V = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            str2 = str3;
            interfaceC0439Ef0 = interfaceC0439Ef02;
        } else {
            if (i != 1) {
                if (i == 2) {
                    interfaceC0439Ef0 = (InterfaceC0439Ef0) this.S;
                    ?? r3 = this.R;
                    try {
                        LX2.c(obj);
                        c4625he1 = r3;
                        LV lv = AbstractC7349sY.b;
                        C0652Gg1 c0652Gg1 = C0652Gg1.O;
                        lv.getClass();
                        c = AbstractC6588pV.c(lv, c0652Gg1);
                        c9005zA1 = new C9005zA1(interfaceC0439Ef0, null);
                        this.R = c4625he1;
                        this.S = null;
                        this.V = 3;
                        if (KX2.h(c, c9005zA1, this) != enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3872ee1 = c4625he1;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return C0589Fq2.a;
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC3872ee1 = r3;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC3872ee1 = this.R;
                    try {
                        LX2.c(obj);
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return C0589Fq2.a;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                ((C4625he1) interfaceC3872ee1).f(null);
                throw th;
            }
            interfaceC0439Ef0 = this.U;
            str2 = this.T;
            str = (String) this.S;
            ?? r7 = this.R;
            LX2.c(obj);
            c4625he1 = r7;
        }
        GA1 ga1 = GA1.a;
        V50 b = GA1.b();
        C0652Gg1 c0652Gg12 = C0652Gg1.O;
        b.getClass();
        InterfaceC5580lT c2 = AbstractC6588pV.c(b, c0652Gg12);
        C8755yA1 c8755yA1 = new C8755yA1(str, str2, null);
        this.R = c4625he1;
        this.S = interfaceC0439Ef0;
        this.T = null;
        this.U = null;
        this.V = 2;
        if (KX2.h(c2, c8755yA1, this) == enumC7579tT) {
            return enumC7579tT;
        }
        LV lv2 = AbstractC7349sY.b;
        C0652Gg1 c0652Gg13 = C0652Gg1.O;
        lv2.getClass();
        c = AbstractC6588pV.c(lv2, c0652Gg13);
        c9005zA1 = new C9005zA1(interfaceC0439Ef0, null);
        this.R = c4625he1;
        this.S = null;
        this.V = 3;
        if (KX2.h(c, c9005zA1, this) != enumC7579tT) {
        }
    }
}
