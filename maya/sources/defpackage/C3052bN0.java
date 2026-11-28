package defpackage;

/* renamed from: bN0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3052bN0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C8560xO0 R;
    public final /* synthetic */ QM0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3052bN0(C8560xO0 c8560xO0, QM0 qm0, CS cs) {
        super(2, cs);
        this.R = c8560xO0;
        this.S = qm0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3052bN0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3052bN0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        LX2.c(obj);
        C8560xO0 c8560xO0 = this.R;
        QM0 qm0 = this.S;
        synchronized (c8560xO0.b) {
            try {
                c8560xO0.c = qm0;
                z = false;
                boolean z2 = qm0.b == null && TX2.b(qm0.a, new C8310wO0(0, 0));
                if (!c8560xO0.d || !z2) {
                    z = AbstractC4084fU2.j(c8560xO0.a, AbstractC4465h03.c(qm0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Boolean.valueOf(z);
    }
}
