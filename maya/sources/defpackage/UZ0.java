package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class UZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UZ0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        UZ0 uz0 = (UZ0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        uz0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new UZ0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        U41 u41 = this.R.O;
        if (u41 != null) {
            C1552Ox2 c1552Ox2 = u41.e0;
            if (c1552Ox2.k) {
                boolean z = c1552Ox2.V != null;
                if (z) {
                    c1552Ox2.o0();
                }
                c1552Ox2.k = false;
                if (z) {
                    c1552Ox2.l0();
                }
            }
        }
        return C0589Fq2.a;
    }
}
