package defpackage;

/* renamed from: Kz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1142Kz extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C7007rB R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1142Kz(C7007rB c7007rB, CS cs) {
        super(2, cs);
        this.R = c7007rB;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1142Kz) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1142Kz(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C0414Dz c0414Dz;
        LX2.c(obj);
        C7007rB c7007rB = this.R;
        synchronized (c7007rB.b) {
            try {
                C1074Ki c = T03.c(c7007rB.a, C2908ao.h0);
                c7007rB.c = T03.d(c);
                String str = c.a;
                if (str != null) {
                    c0414Dz = KY2.e(str);
                    if (c0414Dz == null) {
                    }
                }
                c0414Dz = new C0414Dz();
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0414Dz;
    }
}
