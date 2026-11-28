package defpackage;

import java.util.List;

/* renamed from: xB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8510xB2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8510xB2(String str, CS cs) {
        super(2, cs);
        this.R = str;
    }

    public static final int x(PJ1 pj1) {
        try {
            JK1 f = AB2.a().b(pj1).f();
            try {
                int i = f.Q;
                PZ2.s(f, null);
                return i;
            } finally {
            }
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8510xB2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8510xB2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        List list = AbstractC2034To0.a;
        String str = this.R;
        AbstractC1930So0 a = AbstractC2034To0.a(str);
        if (!(a instanceof C1722Qo0)) {
            return a instanceof C1826Ro0 ? new Integer(0) : new Integer(-1);
        }
        OJ1 a2 = AB2.b(str).a();
        a2.d("HEAD", null);
        int x = x(a2.a());
        if (200 > x || x >= 400) {
            OJ1 a3 = AB2.b(str).a();
            a3.c.p("Range", "bytes=0-1023");
            x = x(a3.a());
            if (x == 206) {
                x = 200;
            }
        }
        return new Integer(x);
    }
}
