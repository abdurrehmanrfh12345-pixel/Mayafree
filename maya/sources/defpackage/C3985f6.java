package defpackage;

import java.util.Map;

/* renamed from: f6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3985f6 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3985f6(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC0439Ef0;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.P;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        switch (this.O) {
            case 0:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                B7.d.a();
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 1:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 2:
                if (!((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                    interfaceC0439Ef0.a();
                }
                return c0589Fq2;
            case 3:
                interfaceC1367Nd1.setValue(null);
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 4:
                interfaceC1367Nd1.setValue(null);
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 5:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 6:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 7:
                Map map = SG0.a;
                if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                    interfaceC0439Ef0.a();
                } else {
                    interfaceC1367Nd1.setValue(Boolean.TRUE);
                }
                return c0589Fq2;
            default:
                if (!WR0.b(interfaceC1367Nd1)) {
                    interfaceC0439Ef0.a();
                }
                return c0589Fq2;
        }
    }
}
