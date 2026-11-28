package defpackage;

/* loaded from: classes.dex */
public final class A60 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ String O = "PrimaryNotEditable";
    public final /* synthetic */ boolean P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ I62 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A60(boolean z, String str, String str2, String str3, C2824aT c2824aT, I62 i62) {
        super(1);
        this.P = z;
        this.Q = str;
        this.R = str2;
        this.S = str3;
        this.T = c2824aT;
        this.U = i62;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C6332oT1 c6332oT1 = (C6332oT1) obj;
        if (TX2.b(this.O, "SecondaryEditable")) {
            AbstractC9081zT1.f(c6332oT1, 0);
            String str = this.P ? this.Q : this.R;
            AT1 at1 = C8581xT1.b;
            WA0 wa0 = AbstractC9081zT1.a[0];
            at1.a(c6332oT1, str);
            AbstractC9081zT1.e(c6332oT1, this.S);
        } else {
            AbstractC9081zT1.f(c6332oT1, 6);
        }
        c6332oT1.f(AbstractC6082nT1.b, new I0(null, new C4224g3((C2824aT) this.T, this.U)));
        return C0589Fq2.a;
    }
}
