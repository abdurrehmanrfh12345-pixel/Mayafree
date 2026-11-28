package defpackage;

/* renamed from: j3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4975j3 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC0543Ff0 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4975j3(int i, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CR1 cr1, String str, String str2, String str3) {
        super(0);
        this.O = str;
        this.P = i;
        this.Q = str2;
        this.R = str3;
        this.S = cr1;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Integer k = AbstractC2292Wa2.k(10, (String) this.T.getValue());
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        if (k == null) {
            interfaceC1367Nd1.setValue(this.O);
        } else {
            int intValue = k.intValue();
            int i = this.P;
            if (intValue > i || k.intValue() < 1900) {
                interfaceC1367Nd1.setValue(this.Q);
            } else {
                UU1 uu1 = IW1.g;
                int intValue2 = k.intValue();
                uu1.getClass();
                if (i - intValue2 < 18) {
                    interfaceC1367Nd1.setValue(this.R);
                } else {
                    this.S.l(k);
                }
            }
        }
        return C0589Fq2.a;
    }
}
