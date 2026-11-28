package defpackage;

/* loaded from: classes.dex */
public final class WM0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C8560xO0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WM0(C8560xO0 c8560xO0, CS cs) {
        super(2, cs);
        this.R = c8560xO0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((WM0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new WM0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        QM0 qm0;
        LX2.c(obj);
        C8560xO0 c8560xO0 = this.R;
        synchronized (c8560xO0.b) {
            try {
                qm0 = c8560xO0.c;
                if (qm0 == null) {
                    C1074Ki c = T03.c(c8560xO0.a, YG0.b0);
                    c8560xO0.d = T03.d(c);
                    String str = c.a;
                    if (str != null) {
                        qm0 = AbstractC4465h03.b(str);
                        if (qm0 == null) {
                        }
                        c8560xO0.c = qm0;
                    }
                    qm0 = new QM0();
                    c8560xO0.c = qm0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qm0;
    }
}
