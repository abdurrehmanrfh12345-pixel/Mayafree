package defpackage;

/* loaded from: classes.dex */
public final class U40 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ V40 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U40(V40 v40, int i) {
        super(1);
        this.O = i;
        this.P = v40;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC6113nb0 interfaceC6113nb0;
        InterfaceC6113nb0 interfaceC6113nb02;
        switch (this.O) {
            case 0:
                InterfaceC1205Lo2 interfaceC1205Lo2 = (InterfaceC1205Lo2) obj;
                O40 o40 = O40.N;
                O40 o402 = O40.O;
                boolean b = interfaceC1205Lo2.b(o40, o402);
                Object obj2 = null;
                V40 v40 = this.P;
                if (b) {
                    C4762iC c4762iC = v40.e0.a.c;
                    if (c4762iC != null) {
                        obj2 = c4762iC.c;
                    }
                } else if (interfaceC1205Lo2.b(o402, O40.P)) {
                    C4762iC c4762iC2 = v40.f0.a.c;
                    if (c4762iC2 != null) {
                        obj2 = c4762iC2.c;
                    }
                } else {
                    obj2 = S40.d;
                }
                return obj2 == null ? S40.d : obj2;
            default:
                InterfaceC1205Lo2 interfaceC1205Lo22 = (InterfaceC1205Lo2) obj;
                O40 o403 = O40.N;
                O40 o404 = O40.O;
                boolean b2 = interfaceC1205Lo22.b(o403, o404);
                V40 v402 = this.P;
                if (b2) {
                    Q02 q02 = v402.e0.a.b;
                    return (q02 == null || (interfaceC6113nb02 = q02.b) == null) ? S40.c : interfaceC6113nb02;
                }
                if (!interfaceC1205Lo22.b(o404, O40.P)) {
                    return S40.c;
                }
                Q02 q022 = v402.f0.a.b;
                return (q022 == null || (interfaceC6113nb0 = q022.b) == null) ? S40.c : interfaceC6113nb0;
        }
    }
}
