package defpackage;

import java.util.List;

/* renamed from: w02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8215w02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ B02 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8215w02(boolean z, B02 b02, CS cs) {
        super(2, cs);
        this.S = z;
        this.T = b02;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8215w02) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8215w02 c8215w02 = new C8215w02(this.S, this.T, cs);
        c8215w02.R = obj;
        return c8215w02;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        boolean z = this.S;
        B02 b02 = this.T;
        if (!z) {
            b02.getClass();
        }
        C0779Hm0 c0779Hm0 = B02.g;
        b02.getClass();
        List c = B02.c();
        List list = null;
        if (!c.isEmpty()) {
            return new SB(3, null, c);
        }
        b02.getClass();
        try {
            rk1 = b02.c.exists() ? AbstractC1250Ma0.k(b02.c) : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str = (String) rk1;
        if (str != null) {
            b02.getClass();
            list = B02.h(str);
        }
        H30 h30 = H30.N;
        if (list == null) {
            list = h30;
        }
        if (!list.isEmpty()) {
            return new SB(2, "Showing your saved copy - the skill list has not arrived from our server yet. Open the app once with the internet on, then Refresh.", list);
        }
        b02.getClass();
        List c2 = B02.c();
        return c2.isEmpty() ^ true ? new SB(3, "Showing the skills delivered to this phone. Install works offline.", c2) : new SB(4, "Store didn't load and no local copy was found.", h30);
    }
}
