package defpackage;

/* renamed from: y61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8739y61 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ E61 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8739y61(E61 e61, CS cs) {
        super(2, cs);
        this.R = e61;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8739y61 c8739y61 = (C8739y61) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8739y61.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8739y61(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        E61 e61 = this.R;
        e61.o = false;
        e61.r = false;
        e61.f(false);
        return C0589Fq2.a;
    }
}
