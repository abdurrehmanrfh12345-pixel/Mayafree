package defpackage;

import java.util.Iterator;

/* renamed from: bG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3024bG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6029nG0 R;
    public final /* synthetic */ VF0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3024bG0(C6029nG0 c6029nG0, VF0 vf0, CS cs) {
        super(2, cs);
        this.R = c6029nG0;
        this.S = vf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3024bG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3024bG0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C1727Qp1 c1727Qp1;
        Object obj2;
        LX2.c(obj);
        C6029nG0 c6029nG0 = this.R;
        Object obj3 = c6029nG0.b;
        VF0 vf0 = this.S;
        synchronized (obj3) {
            try {
                c6029nG0.e();
                String str = vf0.d;
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (Character.isDigit(charAt)) {
                        sb.append(charAt);
                    }
                }
                String q0 = AbstractC1564Pa2.q0(10, sb.toString());
                if (q0.length() >= 7) {
                    Iterator it = ((Iterable) c6029nG0.e.getValue()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        VF0 vf02 = (VF0) obj2;
                        if (vf02.b == vf0.b) {
                            String str2 = vf02.d;
                            StringBuilder sb2 = new StringBuilder();
                            int length2 = str2.length();
                            for (int i2 = 0; i2 < length2; i2++) {
                                char charAt2 = str2.charAt(i2);
                                if (Character.isDigit(charAt2)) {
                                    sb2.append(charAt2);
                                }
                            }
                            if (AbstractC1564Pa2.q0(10, sb2.toString()).equals(q0)) {
                                break;
                            }
                        }
                    }
                    VF0 vf03 = (VF0) obj2;
                    if (vf03 != null) {
                        c1727Qp1 = new C1727Qp1(vf03, Boolean.FALSE);
                    }
                }
                c1727Qp1 = new C1727Qp1(C6029nG0.a(c6029nG0, vf0), Boolean.TRUE);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1727Qp1;
    }
}
