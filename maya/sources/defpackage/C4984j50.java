package defpackage;

/* renamed from: j50, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4984j50 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5735m50 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4984j50(C5735m50 c5735m50, CS cs) {
        super(2, cs);
        this.R = c5735m50;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4984j50 c4984j50 = (C4984j50) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4984j50.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4984j50(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.e();
        return C0589Fq2.a;
    }
}
