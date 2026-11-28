package defpackage;

/* renamed from: oj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6397oj2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0145Bj2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6397oj2(C0145Bj2 c0145Bj2, CS cs) {
        super(2, cs);
        this.R = c0145Bj2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6397oj2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6397oj2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return OJ2.c(this.R.a);
    }
}
