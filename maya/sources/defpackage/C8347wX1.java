package defpackage;

import java.util.ArrayList;

/* renamed from: wX1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8347wX1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8347wX1(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.P;
        switch (this.O) {
            case 0:
                interfaceC1367Nd13.setValue((String) obj);
                interfaceC1367Nd12.setValue(Boolean.FALSE);
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 1:
                ArrayList arrayList = AbstractC1444Nw2.a;
                interfaceC1367Nd13.setValue((String) obj);
                AbstractC1444Nw2.k(interfaceC1367Nd12, false);
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            default:
                ArrayList arrayList2 = AbstractC1444Nw2.a;
                interfaceC1367Nd13.setValue((String) obj);
                AbstractC1444Nw2.k(interfaceC1367Nd12, false);
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
        }
    }
}
