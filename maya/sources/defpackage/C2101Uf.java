package defpackage;

/* renamed from: Uf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2101Uf extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2876ag R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2101Uf(C2876ag c2876ag, CS cs) {
        super(2, cs);
        this.R = c2876ag;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2101Uf c2101Uf = (C2101Uf) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2101Uf.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2101Uf(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C2876ag c2876ag = this.R;
        synchronized (c2876ag.c) {
            c2876ag.e();
        }
        return C0589Fq2.a;
    }
}
