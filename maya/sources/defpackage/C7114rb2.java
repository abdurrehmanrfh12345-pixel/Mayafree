package defpackage;

/* renamed from: rb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7114rb2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4363gb2 R;
    public String S;
    public String T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C9114zb2 W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7114rb2(C9114zb2 c9114zb2, String str, String str2, CS cs) {
        super(2, cs);
        this.W = c9114zb2;
        this.X = str;
        this.Y = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7114rb2) r((CS) obj2, (C4363gb2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7114rb2 c7114rb2 = new C7114rb2(this.W, this.X, this.Y, cs);
        c7114rb2.V = obj;
        return c7114rb2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C9114zb2 c9114zb2;
        String str;
        C4363gb2 c4363gb2;
        String str2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        if (i == 0) {
            LX2.c(obj);
            C4363gb2 c4363gb22 = (C4363gb2) this.V;
            C9114zb2 c9114zb22 = this.W;
            this.V = c9114zb22;
            this.R = c4363gb22;
            String str3 = this.X;
            this.S = str3;
            String str4 = this.Y;
            this.T = str4;
            this.U = 1;
            C4697hw1 c4697hw1 = (C4697hw1) this.O.P(C4697hw1.P);
            String str5 = c4697hw1 != null ? c4697hw1.O : null;
            if (str5 == enumC7579tT) {
                return enumC7579tT;
            }
            c9114zb2 = c9114zb22;
            str = str4;
            c4363gb2 = c4363gb22;
            obj = str5;
            str2 = str3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str6 = this.T;
            String str7 = this.S;
            C4363gb2 c4363gb23 = this.R;
            C9114zb2 c9114zb23 = (C9114zb2) this.V;
            LX2.c(obj);
            str = str6;
            c9114zb2 = c9114zb23;
            str2 = str7;
            c4363gb2 = c4363gb23;
        }
        return C9114zb2.e(c9114zb2, c4363gb2, str2, str, (String) obj, C7886uh0.p, false, 32);
    }
}
