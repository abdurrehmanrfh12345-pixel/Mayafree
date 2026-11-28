package defpackage;

/* renamed from: aK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2788aK extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2788aK(C6544pK c6544pK, CS cs) {
        super(2, cs);
        this.R = c6544pK;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2788aK) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2788aK(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.e.t();
    }
}
