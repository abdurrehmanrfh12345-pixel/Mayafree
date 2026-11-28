package defpackage;

/* renamed from: qQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6820qQ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6820qQ1(long j, CS cs) {
        super(2, cs);
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6820qQ1 c6820qQ1 = (C6820qQ1) r((CS) obj2, (CQ1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6820qQ1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6820qQ1 c6820qQ1 = new C6820qQ1(this.S, cs);
        c6820qQ1.R = obj;
        return c6820qQ1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        FQ1 fq1 = ((CQ1) this.R).a;
        FQ1.a(fq1, fq1.h, this.S, 1);
        return C0589Fq2.a;
    }
}
