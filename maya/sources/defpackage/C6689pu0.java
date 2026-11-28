package defpackage;

import java.util.List;

/* renamed from: pu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6689pu0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ IW1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6689pu0(int i, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, IW1 iw1) {
        super(1);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = iw1;
        this.R = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                AbstractC4590hV2.e(this.Q, interfaceC1367Nd1, SK.e0((C5188ju0) obj, (List) interfaceC1367Nd1.getValue()));
                this.R.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            default:
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
                AbstractC4508hB0.f(this.Q, interfaceC1367Nd12, SK.e0((C4363gb2) obj, (List) interfaceC1367Nd12.getValue()));
                this.R.setValue(Boolean.FALSE);
                return C0589Fq2.a;
        }
    }
}
