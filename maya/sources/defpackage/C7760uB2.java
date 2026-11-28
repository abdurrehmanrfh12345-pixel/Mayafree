package defpackage;

import java.util.List;

/* renamed from: uB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7760uB2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7760uB2(String str, CS cs) {
        super(2, cs);
        this.R = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7760uB2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7760uB2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object c5511lB2;
        JK1 f;
        InterfaceC5434kt w;
        LX2.c(obj);
        List list = AbstractC2034To0.a;
        String str = this.R;
        AbstractC1930So0 a = AbstractC2034To0.a(str);
        if (a instanceof C1618Po0) {
            return new C4761iB2(((C1618Po0) a).a);
        }
        if (a instanceof C1410No0) {
            return new C4761iB2(((C1410No0) a).a);
        }
        if (a instanceof C1826Ro0) {
            return new C5511lB2(((C1826Ro0) a).a);
        }
        int i = 0;
        C1306Mo0 c1306Mo0 = null;
        try {
            f = AB2.a().b(AB2.b(str)).f();
            try {
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(f, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            List list2 = AbstractC2034To0.a;
            Throwable th3 = e;
            while (true) {
                if (th3 == null || i >= 6) {
                    break;
                }
                if (th3 instanceof C1306Mo0) {
                    c1306Mo0 = (C1306Mo0) th3;
                    break;
                }
                i++;
                th3 = th3.getCause();
            }
            if (c1306Mo0 != null) {
                return new C4761iB2(c1306Mo0.N);
            }
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            c5511lB2 = new C5511lB2(message);
        }
        if (!f.c()) {
            C5010jB2 c5010jB2 = new C5010jB2(f.Q);
            PZ2.s(f, null);
            return c5010jB2;
        }
        YE1 ye1 = f.T;
        if (ye1 != null && (w = ye1.w()) != null) {
            w.v(524289L);
            boolean z = w.e().O > 524288;
            C1945Ss e2 = w.e();
            String p0 = AbstractC1564Pa2.p0(524288, e2.J(e2.O, GC.a));
            String d = f.S.d("Content-Type");
            if (d == null) {
                d = null;
            }
            if (d == null) {
                d = "";
            }
            c5511lB2 = new C5261kB2(p0, AbstractC1564Pa2.s0(AbstractC1564Pa2.l0(d, ';', d)).toString(), z);
            PZ2.s(f, null);
            return c5511lB2;
        }
        C5511lB2 c5511lB22 = new C5511lB2("khaali response");
        PZ2.s(f, null);
        return c5511lB22;
    }
}
