package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: fA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4004fA2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4506hA2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4004fA2(C4506hA2 c4506hA2, CS cs) {
        super(2, cs);
        this.R = c4506hA2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4004fA2 c4004fA2 = (C4004fA2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4004fA2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4004fA2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        InterfaceC1974Sz0 interfaceC1974Sz0;
        LX2.c(obj);
        C4506hA2 c4506hA2 = this.R;
        ArrayList a = c4506hA2.d.a(System.currentTimeMillis());
        if (!a.isEmpty()) {
            Iterator it = a.iterator();
            while (it.hasNext()) {
                if (((C2392Wz2) it.next()).b == EnumC2288Vz2.P) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (z && ((interfaceC1974Sz0 = c4506hA2.e) == null || !interfaceC1974Sz0.c())) {
            InterfaceC1974Sz0 interfaceC1974Sz02 = c4506hA2.e;
            if (interfaceC1974Sz02 != null) {
                interfaceC1974Sz02.g(null);
            }
            c4506hA2.e = KX2.d(c4506hA2.b, AbstractC7349sY.b, 0, new C4255gA2(c4506hA2, null), 2);
        }
        if (!z) {
            InterfaceC1974Sz0 interfaceC1974Sz03 = c4506hA2.e;
            if (interfaceC1974Sz03 != null) {
                interfaceC1974Sz03.g(null);
            }
            c4506hA2.e = null;
        }
        return C0589Fq2.a;
    }
}
