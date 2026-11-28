package defpackage;

/* loaded from: classes.dex */
public final class J10 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ M10 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J10(M10 m10, String str, String str2, CS cs) {
        super(2, cs);
        this.R = m10;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((J10) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new J10(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String y;
        LX2.c(obj);
        M10 m10 = this.R;
        String str = this.S;
        String str2 = this.T;
        m10.getClass();
        try {
            OJ1 oj1 = new OJ1();
            oj1.f(str);
            oj1.c.p("User-Agent", str2);
            oj1.c.p("Accept-Language", "en-IN,en;q=0.9,hi;q=0.8");
            JK1 f = m10.b.b(oj1.a()).f();
            try {
                if (f.c()) {
                    YE1 ye1 = f.T;
                    if (ye1 != null) {
                        y = ye1.y();
                        PZ2.s(f, null);
                        return y;
                    }
                } else {
                    m10.a = "HTTP " + f.Q;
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
            m10.a = message;
            return null;
        }
    }
}
