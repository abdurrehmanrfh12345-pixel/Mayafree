package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class LD extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4007fB1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LD(C4007fB1 c4007fB1, CS cs) {
        super(2, cs);
        this.R = c4007fB1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((LD) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new LD(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        List list = C6782qH.a;
        return new Integer(C6782qH.e(this.R, (C3606da1) C5520lE.v.getValue()));
    }
}
