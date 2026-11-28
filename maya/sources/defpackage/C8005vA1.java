package defpackage;

/* renamed from: vA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8005vA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8005vA1(String str, CS cs) {
        super(2, cs);
        this.R = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8005vA1 c8005vA1 = (C8005vA1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8005vA1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8005vA1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        GA1 ga1 = GA1.a;
        GA1.i("trim " + this.R);
        return C0589Fq2.a;
    }
}
