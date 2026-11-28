package defpackage;

/* renamed from: t90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7500t90 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C8610xa2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7500t90(C8610xa2 c8610xa2, CS cs) {
        super(2, cs);
        this.R = c8610xa2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7500t90) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7500t90(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C5751m90 c5751m90 = C5751m90.a;
        return Boolean.valueOf(C5751m90.h(this.R.a));
    }
}
