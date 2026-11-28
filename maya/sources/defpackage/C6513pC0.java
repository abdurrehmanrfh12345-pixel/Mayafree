package defpackage;

/* renamed from: pC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6513pC0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1837Rr R;
    public final /* synthetic */ PJ1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6513pC0(C1837Rr c1837Rr, PJ1 pj1, CS cs) {
        super(2, cs);
        this.R = c1837Rr;
        this.S = pj1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6513pC0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6513pC0(this.R, this.S, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r3) != false) goto L15;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        LX2.c(obj);
        C1837Rr c1837Rr = this.R;
        PJ1 pj1 = this.S;
        c1837Rr.getClass();
        try {
            JK1 f = c1837Rr.c.b(pj1).f();
            try {
                YE1 ye1 = f.T;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                if (!f.c()) {
                    c1837Rr.b = "HTTP " + f.Q + ": " + AbstractC1564Pa2.p0(120, y);
                }
                y = null;
                PZ2.s(f, null);
                return y;
            } finally {
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            c1837Rr.b = message;
            return null;
        }
    }
}
