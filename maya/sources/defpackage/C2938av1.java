package defpackage;

/* renamed from: av1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2938av1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2938av1(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
        this.T = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                EnumC2163Uu1 enumC2163Uu1 = (EnumC2163Uu1) interfaceC1367Nd1.getValue();
                EnumC2163Uu1 enumC2163Uu12 = EnumC2163Uu1.P;
                if (enumC2163Uu1 == enumC2163Uu12) {
                    enumC2163Uu12 = EnumC2163Uu1.Q;
                }
                interfaceC1367Nd1.setValue(enumC2163Uu12);
                this.Q.setValue("");
                this.R.setValue("");
                this.S.setValue(Boolean.FALSE);
                this.T.setValue(null);
                return C0589Fq2.a;
            default:
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
                interfaceC1367Nd12.setValue((EnumC2163Uu1) interfaceC1367Nd12.getValue());
                this.Q.setValue("");
                this.R.setValue("");
                this.S.setValue(Boolean.FALSE);
                this.T.setValue(null);
                return C0589Fq2.a;
        }
    }
}
