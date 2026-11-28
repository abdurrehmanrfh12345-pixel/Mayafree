package defpackage;

/* loaded from: classes.dex */
public final class YD extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6774qF R;
    public final /* synthetic */ C7765uD S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YD(C6774qF c6774qF, C7765uD c7765uD, CS cs) {
        super(2, cs);
        this.R = c6774qF;
        this.S = c7765uD;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((YD) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new YD(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        LX2.c(obj);
        C6774qF c6774qF = this.R;
        C7765uD c7765uD = this.S;
        synchronized (c6774qF.b) {
            try {
                c6774qF.c = c7765uD;
                z = false;
                boolean z2 = c7765uD.b == null && c7765uD.c.isEmpty() && TX2.b(c7765uD.a, new C5770mE());
                if (!c6774qF.d || !z2) {
                    z = AbstractC4084fU2.j(c6774qF.a, AbstractC8606xZ2.b(c7765uD));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Boolean.valueOf(z);
    }
}
