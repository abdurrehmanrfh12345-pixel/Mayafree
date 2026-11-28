package defpackage;

/* renamed from: Ct, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0286Ct extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1221Lt R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0286Ct(C1221Lt c1221Lt, CS cs) {
        super(2, cs);
        this.R = c1221Lt;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0286Ct) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0286Ct(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.b();
    }
}
