package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class VC extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ long P;
    public final /* synthetic */ J92 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ EnumC7733u5 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VC(List list, long j, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, EnumC7733u5 enumC7733u5) {
        super(1);
        this.O = list;
        this.P = j;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = enumC7733u5;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C9024zF0 c9024zF0 = (C9024zF0) obj;
        List list = this.O;
        if (list.isEmpty()) {
            C9024zF0.o(c9024zF0, null, IM.a, 3);
        }
        int size = list.size();
        long j = this.P;
        C9024zF0.q(c9024zF0, size, null, new C5802mM(new UC(list, j), true, -1494407868), 6);
        boolean booleanValue = ((Boolean) ((InterfaceC1367Nd1) this.Q).getValue()).booleanValue();
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
        if (booleanValue && ((FS) interfaceC1367Nd1.getValue()) == null) {
            C9024zF0.o(c9024zF0, null, new C5802mM(new F0(1, j), true, 216480283), 3);
        }
        if (((FS) interfaceC1367Nd1.getValue()) == null) {
            C9024zF0.o(c9024zF0, null, new C5802mM(new I4(this.S, 3), true, -820636294), 3);
        }
        return C0589Fq2.a;
    }
}
