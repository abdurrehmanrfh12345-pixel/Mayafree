package defpackage;

/* loaded from: classes.dex */
public final class Q40 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ W40 P;
    public final /* synthetic */ C6489p60 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q40(W40 w40, C6489p60 c6489p60, int i) {
        super(1);
        this.O = i;
        this.P = w40;
        this.Q = c6489p60;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC6113nb0 interfaceC6113nb0;
        InterfaceC6113nb0 interfaceC6113nb02;
        InterfaceC6113nb0 interfaceC6113nb03;
        InterfaceC6113nb0 interfaceC6113nb04;
        switch (this.O) {
            case 0:
                InterfaceC1205Lo2 interfaceC1205Lo2 = (InterfaceC1205Lo2) obj;
                O40 o40 = O40.N;
                O40 o402 = O40.O;
                if (interfaceC1205Lo2.b(o40, o402)) {
                    J90 j90 = this.P.a.a;
                    return (j90 == null || (interfaceC6113nb02 = j90.b) == null) ? S40.b : interfaceC6113nb02;
                }
                if (!interfaceC1205Lo2.b(o402, O40.P)) {
                    return S40.b;
                }
                J90 j902 = this.Q.a.a;
                return (j902 == null || (interfaceC6113nb0 = j902.b) == null) ? S40.b : interfaceC6113nb0;
            case 1:
                int ordinal = ((O40) obj).ordinal();
                float f = 1.0f;
                if (ordinal == 0) {
                    J90 j903 = this.P.a.a;
                    if (j903 != null) {
                        f = j903.a;
                    }
                } else if (ordinal != 1) {
                    if (ordinal != 2) {
                        throw new RuntimeException();
                    }
                    J90 j904 = this.Q.a.a;
                    if (j904 != null) {
                        f = j904.a;
                    }
                }
                return Float.valueOf(f);
            case 2:
                InterfaceC1205Lo2 interfaceC1205Lo22 = (InterfaceC1205Lo2) obj;
                O40 o403 = O40.N;
                O40 o404 = O40.O;
                if (interfaceC1205Lo22.b(o403, o404)) {
                    EN1 en1 = this.P.a.d;
                    return (en1 == null || (interfaceC6113nb04 = en1.c) == null) ? S40.b : interfaceC6113nb04;
                }
                if (!interfaceC1205Lo22.b(o404, O40.P)) {
                    return S40.b;
                }
                EN1 en12 = this.Q.a.d;
                return (en12 == null || (interfaceC6113nb03 = en12.c) == null) ? S40.b : interfaceC6113nb03;
            default:
                int ordinal2 = ((O40) obj).ordinal();
                float f2 = 1.0f;
                if (ordinal2 == 0) {
                    EN1 en13 = this.P.a.d;
                    if (en13 != null) {
                        f2 = en13.a;
                    }
                } else if (ordinal2 != 1) {
                    if (ordinal2 != 2) {
                        throw new RuntimeException();
                    }
                    EN1 en14 = this.Q.a.d;
                    if (en14 != null) {
                        f2 = en14.a;
                    }
                }
                return Float.valueOf(f2);
        }
    }
}
