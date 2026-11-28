package defpackage;

/* renamed from: yA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8755yA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8755yA1(String str, String str2, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8755yA1 c8755yA1 = (C8755yA1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8755yA1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8755yA1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        C1371Ne1 c1371Ne1;
        LX2.c(obj);
        synchronized (GA1.e) {
            C6510pB1 c6510pB1 = GA1.f;
            str = (c6510pB1 == null || (c1371Ne1 = (C1371Ne1) c6510pB1.O) == null) ? null : c1371Ne1.b;
        }
        if (TX2.b(str, this.R)) {
            GA1 ga1 = GA1.a;
            GA1.i(this.S);
        }
        return C0589Fq2.a;
    }
}
