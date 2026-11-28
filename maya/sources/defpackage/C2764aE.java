package defpackage;

import java.util.List;

/* renamed from: aE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2764aE extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4007fB1 R;
    public final /* synthetic */ C4808iN1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2764aE(C4007fB1 c4007fB1, C4808iN1 c4808iN1, CS cs) {
        super(2, cs);
        this.R = c4007fB1;
        this.S = c4808iN1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2764aE) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2764aE(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        List list = F40.k;
        F40 c = PO2.c(this.S.d);
        C5520lE c5520lE = C5520lE.a;
        return C7363sb1.h(this.R, c, (C3606da1) C5520lE.u.getValue(), C5520lE.w);
    }
}
