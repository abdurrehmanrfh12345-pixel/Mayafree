package defpackage;

import java.util.Map;
import java.util.Set;

/* renamed from: z80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8996z80 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8996z80(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC0543Ff0;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.P;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        switch (this.O) {
            case 0:
                interfaceC0543Ff0.l((Set) interfaceC1367Nd1.getValue());
                return c0589Fq2;
            case 1:
                interfaceC0543Ff0.l((String) interfaceC1367Nd1.getValue());
                return c0589Fq2;
            case 2:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                if (interfaceC0543Ff0 != null) {
                    interfaceC0543Ff0.l("play_room");
                }
                return c0589Fq2;
            case 3:
                Map map = WR0.a;
                interfaceC0543Ff0.l(AbstractC1564Pa2.s0((String) interfaceC1367Nd1.getValue()).toString());
                return c0589Fq2;
            case 4:
                interfaceC0543Ff0.l((String) interfaceC1367Nd1.getValue());
                return c0589Fq2;
            case 5:
                interfaceC0543Ff0.l((String) interfaceC1367Nd1.getValue());
                return c0589Fq2;
            default:
                float f = AbstractC2842aX1.a;
                interfaceC0543Ff0.l((String) interfaceC1367Nd1.getValue());
                return c0589Fq2;
        }
    }
}
