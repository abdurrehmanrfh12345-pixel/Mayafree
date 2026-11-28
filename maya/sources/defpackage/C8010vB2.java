package defpackage;

import java.nio.charset.Charset;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: vB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8010vB2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8010vB2(String str, CS cs) {
        super(2, cs);
        this.R = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8010vB2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8010vB2(this.R, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d7, code lost:
    
        if (r0 == null) goto L53;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC5434kt w;
        Charset charset;
        LX2.c(obj);
        long currentTimeMillis = System.currentTimeMillis();
        List list = AbstractC2034To0.a;
        String str = this.R;
        AbstractC1930So0 a = AbstractC2034To0.a(str);
        if (a instanceof C1618Po0) {
            return new C6011nB2(((C1618Po0) a).a);
        }
        if (a instanceof C1410No0) {
            return new C6011nB2(((C1410No0) a).a);
        }
        if (a instanceof C1826Ro0) {
            return new C7260sB2(((C1826Ro0) a).a);
        }
        C1306Mo0 c1306Mo0 = null;
        try {
            JK1 f = AB2.a().b(AB2.b(str)).f();
            String str2 = this.R;
            try {
                if (!f.c()) {
                    C6261oB2 c6261oB2 = new C6261oB2(f.Q);
                    PZ2.s(f, null);
                    return c6261oB2;
                }
                String d = f.S.d("Content-Type");
                if (d == null) {
                    d = null;
                }
                if (d == null) {
                    d = "";
                }
                if (d.length() > 0 && !AbstractC1564Pa2.x(d, "html", true) && !AbstractC1564Pa2.x(d, "xml", true)) {
                    C6511pB2 c6511pB2 = new C6511pB2(AbstractC1564Pa2.l0(d, ';', d));
                    PZ2.s(f, null);
                    return c6511pB2;
                }
                YE1 ye1 = f.T;
                if (ye1 != null && (w = ye1.w()) != null) {
                    w.v(3145729L);
                    if (w.e().O > 3145728) {
                        C7010rB2 c7010rB2 = C7010rB2.a;
                        PZ2.s(f, null);
                        return c7010rB2;
                    }
                    int i = (int) w.e().O;
                    C1945Ss e = w.e();
                    C5744m71 m = ye1.m();
                    if (m != null) {
                        Pattern pattern = C5744m71.d;
                        charset = m.a(null);
                    }
                    charset = GC.a;
                    String J = e.J(e.O, charset);
                    int i2 = 0;
                    for (JK1 jk1 = f.W; jk1 != null && i2 < 10; jk1 = jk1.W) {
                        i2++;
                    }
                    C6761qB2 c6761qB2 = new C6761qB2(J, new C3855ea0(f.Q, i, i2, System.currentTimeMillis() - currentTimeMillis, str2, f.N.a.i));
                    PZ2.s(f, null);
                    return c6761qB2;
                }
                C7260sB2 c7260sB2 = new C7260sB2("khaali response");
                PZ2.s(f, null);
                return c7260sB2;
            } finally {
            }
        } catch (Exception e2) {
            List list2 = AbstractC2034To0.a;
            Throwable th = e2;
            int i3 = 0;
            while (true) {
                if (th == null || i3 >= 6) {
                    break;
                }
                if (th instanceof C1306Mo0) {
                    c1306Mo0 = (C1306Mo0) th;
                    break;
                }
                i3++;
                th = th.getCause();
            }
            if (c1306Mo0 != null) {
                return new C6011nB2(c1306Mo0.N);
            }
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            return new C7260sB2(message);
        }
    }
}
