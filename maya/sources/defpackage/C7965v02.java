package defpackage;

/* renamed from: v02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7965v02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ B02 R;
    public final /* synthetic */ TB S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7965v02(B02 b02, TB tb, CS cs) {
        super(2, cs);
        this.R = b02;
        this.S = tb;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7965v02) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7965v02(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        TB tb = this.S;
        String str = tb.c;
        C0779Hm0 c0779Hm0 = B02.g;
        B02 b02 = this.R;
        b02.getClass();
        String b = B02.b(tb);
        return b == null ? "Ye skill abhi phone pe nahi pahunchi. Internet chalu rakh ke app ek baar band karke kholo, phir dobara Install dabao." : b02.f(b, "store", tb.d);
    }
}
