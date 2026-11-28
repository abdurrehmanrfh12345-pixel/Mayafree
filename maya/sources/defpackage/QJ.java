package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class QJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QJ(C6544pK c6544pK, CS cs) {
        super(2, cs);
        this.R = c6544pK;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((QJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new QJ(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C6544pK c6544pK = this.R;
        List k = c6544pK.e.k();
        return k.isEmpty() ? AbstractC8195vw.s("success", "message", "Abhi tak koi project nahi banaya.", true) : AbstractC8195vw.s("success", "message", "Projects:\n".concat(SK.R(k, "\n", null, null, new PJ(c6544pK, 0), 30)), true);
    }
}
