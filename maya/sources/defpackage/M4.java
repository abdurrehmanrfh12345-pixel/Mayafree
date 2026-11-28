package defpackage;

/* loaded from: classes.dex */
public final class M4 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ IW1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M4(String str, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, IW1 iw1, int i) {
        super(0);
        this.O = i;
        this.P = str;
        this.Q = as;
        this.R = interfaceC1367Nd1;
        this.S = iw1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
                String str = this.P;
                interfaceC1367Nd1.setValue(str);
                KX2.d(this.Q, null, 0, new L4(this.S, str, null), 3);
                return C0589Fq2.a;
            case 1:
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                String str2 = this.P;
                interfaceC1367Nd12.setValue(str2);
                KX2.d(this.Q, null, 0, new C7097rX1(this.S, str2, null), 3);
                return C0589Fq2.a;
            default:
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.R;
                String str3 = this.P;
                interfaceC1367Nd13.setValue(str3);
                KX2.d(this.Q, null, 0, new C7597tX1(this.S, str3, null), 3);
                return C0589Fq2.a;
        }
    }
}
