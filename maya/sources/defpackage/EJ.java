package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class EJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;
    public final /* synthetic */ FI S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EJ(C6544pK c6544pK, FI fi, CS cs) {
        super(2, cs);
        this.R = c6544pK;
        this.S = fi;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((EJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new EJ(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Set set = W51.a;
        return W51.a(this.R.e.s(this.S.a));
    }
}
