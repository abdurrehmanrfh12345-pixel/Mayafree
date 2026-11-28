package defpackage;

/* loaded from: classes.dex */
public final class BA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BA1(String str, CS cs) {
        super(2, cs);
        this.R = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        BA1 ba1 = (BA1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        ba1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new BA1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        GA1 ga1 = GA1.a;
        GA1.i(this.R);
        return C0589Fq2.a;
    }
}
