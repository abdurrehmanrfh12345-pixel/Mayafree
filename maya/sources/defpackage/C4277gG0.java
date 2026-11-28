package defpackage;

/* renamed from: gG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4277gG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6029nG0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4277gG0(C6029nG0 c6029nG0, CS cs) {
        super(2, cs);
        this.R = c6029nG0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4277gG0 c4277gG0 = (C4277gG0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4277gG0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4277gG0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C6029nG0 c6029nG0 = this.R;
        synchronized (c6029nG0.b) {
            c6029nG0.e();
        }
        return C0589Fq2.a;
    }
}
