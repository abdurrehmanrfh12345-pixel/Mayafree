package defpackage;

/* renamed from: bW1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3089bW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ boolean S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3089bW1(boolean z, CS cs) {
        super(2, cs);
        this.S = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3089bW1 c3089bW1 = (C3089bW1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3089bW1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3089bW1 c3089bW1 = new C3089bW1(this.S, cs);
        c3089bW1.R = obj;
        return c3089bW1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        ((C0224Cd1) this.R).e(IW1.A, Boolean.valueOf(this.S));
        return C0589Fq2.a;
    }
}
