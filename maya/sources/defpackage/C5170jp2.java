package defpackage;

/* renamed from: jp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5170jp2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5671lp2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5170jp2(C5671lp2 c5671lp2, CS cs) {
        super(2, cs);
        this.R = c5671lp2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5170jp2 c5170jp2 = (C5170jp2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5170jp2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5170jp2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C5671lp2 c5671lp2 = this.R;
        synchronized (c5671lp2.b) {
            C5671lp2.a(c5671lp2);
        }
        return C0589Fq2.a;
    }
}
