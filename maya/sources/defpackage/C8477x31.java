package defpackage;

/* renamed from: x31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8477x31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2723a32 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8477x31(C2723a32 c2723a32, CS cs) {
        super(2, cs);
        this.R = c2723a32;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8477x31 c8477x31 = (C8477x31) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8477x31.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8477x31(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C2723a32.N(this.R);
        return C0589Fq2.a;
    }
}
