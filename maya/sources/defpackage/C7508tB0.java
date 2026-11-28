package defpackage;

import android.content.Context;

/* renamed from: tB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7508tB0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7508tB0(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7508tB0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7508tB0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AS as = AbstractC3759eC0.a;
        AbstractC5759mB0 d = AbstractC3759eC0.d(this.R);
        C5259kB0 c5259kB0 = d instanceof C5259kB0 ? (C5259kB0) d : null;
        if (c5259kB0 != null) {
            return c5259kB0.a;
        }
        return null;
    }
}
