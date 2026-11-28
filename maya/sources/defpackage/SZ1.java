package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class SZ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ JK R;
    public final /* synthetic */ FI S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SZ1(JK jk, FI fi, CS cs) {
        super(2, cs);
        this.R = jk;
        this.S = fi;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((SZ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new SZ1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Set set = W51.a;
        return W51.a(this.R.s(this.S.a));
    }
}
