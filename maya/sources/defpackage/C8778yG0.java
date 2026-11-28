package defpackage;

import java.util.List;

/* renamed from: yG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8778yG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ BG0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8778yG0(BG0 bg0, CS cs) {
        super(2, cs);
        this.S = bg0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8778yG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8778yG0 c8778yG0 = new C8778yG0(this.S, cs);
        c8778yG0.R = obj;
        return c8778yG0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        List list = BG0.g;
        BG0 bg0 = this.S;
        for (Object obj2 : list) {
            try {
                rk1 = bg0.b.getPackageManager().getPackageInfo((String) obj2, 0);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (!(rk1 instanceof RK1)) {
                return obj2;
            }
        }
        return null;
    }
}
