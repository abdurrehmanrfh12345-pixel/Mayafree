package defpackage;

/* loaded from: classes.dex */
public final class JD extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6774qF R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JD(C6774qF c6774qF, CS cs) {
        super(2, cs);
        this.R = c6774qF;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((JD) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new JD(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C7765uD c7765uD;
        LX2.c(obj);
        C6774qF c6774qF = this.R;
        synchronized (c6774qF.b) {
            try {
                c7765uD = c6774qF.c;
                if (c7765uD == null) {
                    C1074Ki c = T03.c(c6774qF.a, C2908ao.p0);
                    c6774qF.d = T03.d(c);
                    String str = c.a;
                    if (str != null) {
                        c7765uD = AbstractC8606xZ2.a(str);
                        if (c7765uD == null) {
                        }
                        c6774qF.c = c7765uD;
                    }
                    c7765uD = new C7765uD();
                    c6774qF.c = c7765uD;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c7765uD;
    }
}
