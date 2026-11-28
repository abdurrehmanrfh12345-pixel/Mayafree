package defpackage;

import java.util.ArrayList;

/* renamed from: Zu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2683Zu1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2683Zu1(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.Q;
        InterfaceC1367Nd1 interfaceC1367Nd14 = this.P;
        switch (this.O) {
            case 0:
                String str = (String) obj;
                interfaceC1367Nd14.setValue(null);
                if (AbstractC3940ev1.c(interfaceC1367Nd13)) {
                    interfaceC1367Nd12.setValue(str);
                } else {
                    interfaceC1367Nd1.setValue(str);
                }
                return c0589Fq2;
            case 1:
                interfaceC1367Nd14.setValue((String) obj);
                AbstractC1444Nw2.k(interfaceC1367Nd13, false);
                interfaceC1367Nd12.setValue(null);
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            default:
                ArrayList arrayList = AbstractC1444Nw2.a;
                interfaceC1367Nd14.setValue((String) obj);
                AbstractC1444Nw2.k(interfaceC1367Nd13, false);
                interfaceC1367Nd12.setValue(null);
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
        }
    }
}
