package defpackage;

/* renamed from: up, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7917up extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0894Ip R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7917up(C0894Ip c0894Ip, CS cs) {
        super(2, cs);
        this.R = c0894Ip;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7917up c7917up = (C7917up) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7917up.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7917up(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.c();
        return C0589Fq2.a;
    }
}
