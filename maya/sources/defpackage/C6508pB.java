package defpackage;

import java.util.List;

/* renamed from: pB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6508pB extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0959Jf0 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6508pB(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC0959Jf0;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.P;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
        switch (this.O) {
            case 0:
                EnumC2999bA enumC2999bA = (EnumC2999bA) interfaceC1367Nd12.getValue();
                Boolean bool = (Boolean) interfaceC1367Nd1.getValue();
                bool.booleanValue();
                interfaceC0959Jf0.j(enumC2999bA, bool);
                return c0589Fq2;
            case 1:
                List list = I90.b;
                interfaceC0959Jf0.j(AbstractC1564Pa2.s0((String) interfaceC1367Nd12.getValue()).toString(), (String) interfaceC1367Nd1.getValue());
                return c0589Fq2;
            default:
                interfaceC0959Jf0.j((String) interfaceC1367Nd12.getValue(), (String) interfaceC1367Nd1.getValue());
                return c0589Fq2;
        }
    }
}
