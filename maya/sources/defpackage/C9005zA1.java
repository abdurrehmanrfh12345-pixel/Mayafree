package defpackage;

/* renamed from: zA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9005zA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC0439Ef0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9005zA1(InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.S = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C9005zA1 c9005zA1 = (C9005zA1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c9005zA1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C9005zA1 c9005zA1 = new C9005zA1(this.S, cs);
        c9005zA1.R = obj;
        return c9005zA1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            this.S.a();
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
