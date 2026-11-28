package defpackage;

import java.util.List;

/* renamed from: s90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7250s90 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7250s90(String str, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = str;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        String str = this.P;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        switch (this.O) {
            case 0:
                List list = I90.b;
                interfaceC1367Nd1.setValue(str);
                return c0589Fq2;
            case 1:
                interfaceC1367Nd1.setValue(str);
                return c0589Fq2;
            case 2:
                interfaceC1367Nd1.setValue(str);
                return c0589Fq2;
            default:
                interfaceC1367Nd1.setValue(str);
                return c0589Fq2;
        }
    }
}
