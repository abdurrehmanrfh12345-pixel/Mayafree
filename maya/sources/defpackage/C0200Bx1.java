package defpackage;

/* renamed from: Bx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0200Bx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0200Bx1(C0204By1 c0204By1, String str, CS cs) {
        super(2, cs);
        this.R = c0204By1;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0200Bx1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0200Bx1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.y.c(this.S);
    }
}
