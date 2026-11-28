package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class CE extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4007fB1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CE(C4007fB1 c4007fB1, CS cs) {
        super(2, cs);
        this.R = c4007fB1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((CE) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new CE(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        List list = F40.k;
        return C7363sb1.h(this.R, PO2.c(1400), (C3606da1) KE.g.getValue(), KE.i);
    }
}
