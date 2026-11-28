package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class WX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6315oP0 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WX1(C6315oP0 c6315oP0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, CS cs) {
        super(2, cs);
        this.R = c6315oP0;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((WX1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new WX1(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
        boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!booleanValue) {
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.T;
            if (!((List) interfaceC1367Nd12.getValue()).isEmpty()) {
                OX1 ox1 = (OX1) SK.K((List) interfaceC1367Nd12.getValue());
                interfaceC1367Nd12.setValue(SK.F((List) interfaceC1367Nd12.getValue(), 1));
                if (AbstractC6857qZ2.b(ox1, new VX1(this.U, 0))) {
                    return c0589Fq2;
                }
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                this.R.b(ox1.d.toArray(new String[0]));
            }
        }
        return c0589Fq2;
    }
}
