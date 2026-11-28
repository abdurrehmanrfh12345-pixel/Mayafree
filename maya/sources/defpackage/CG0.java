package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class CG0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CG0(List list, int i, int i2) {
        super(1);
        this.O = i2;
        this.P = list;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                ((InterfaceC1367Nd1) this.P.get(this.Q)).setValue(AbstractC1564Pa2.p0(160, (String) obj));
                return C0589Fq2.a;
            case 1:
                ((InterfaceC1367Nd1) this.P.get(this.Q)).setValue(AbstractC1564Pa2.p0(600, (String) obj));
                return C0589Fq2.a;
            default:
                String str = (String) obj;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.P.get(this.Q);
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (Character.isDigit(charAt) || charAt == '.') {
                        sb.append(charAt);
                    }
                }
                interfaceC1367Nd1.setValue(AbstractC1564Pa2.p0(12, sb.toString()));
                return C0589Fq2.a;
        }
    }
}
