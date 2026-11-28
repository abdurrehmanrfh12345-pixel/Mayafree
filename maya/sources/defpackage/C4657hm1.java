package defpackage;

/* renamed from: hm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4657hm1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4907im1 R;
    public final /* synthetic */ EnumC2204Ve2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4657hm1(C4907im1 c4907im1, EnumC2204Ve2 enumC2204Ve2, CS cs) {
        super(2, cs);
        this.R = c4907im1;
        this.S = enumC2204Ve2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4657hm1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4657hm1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(AbstractC5857mZ2.d(this.R.a, this.S));
    }
}
