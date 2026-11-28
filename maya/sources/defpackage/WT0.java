package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class WT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WT0(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((WT0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new WT0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AS as = AbstractC3759eC0.a;
        AbstractC5759mB0 d = AbstractC3759eC0.d(this.R);
        C5259kB0 c5259kB0 = d instanceof C5259kB0 ? (C5259kB0) d : null;
        return Boolean.valueOf((c5259kB0 != null ? c5259kB0.a : null) != null);
    }
}
