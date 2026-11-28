package defpackage;

import java.io.File;

/* loaded from: classes.dex */
public final class J01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ File S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J01(File file, CS cs) {
        super(2, cs);
        this.S = file;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((J01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        J01 j01 = new J01(this.S, cs);
        j01.R = obj;
        return j01;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = AbstractC1250Ma0.i(this.S);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
