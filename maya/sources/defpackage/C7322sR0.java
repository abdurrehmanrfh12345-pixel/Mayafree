package defpackage;

/* renamed from: sR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7322sR0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C7822uR0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7322sR0(C7822uR0 c7822uR0, CS cs) {
        super(2, cs);
        this.R = c7822uR0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7322sR0 c7322sR0 = (C7322sR0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7322sR0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7322sR0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C7822uR0.a(this.R);
        return C0589Fq2.a;
    }
}
