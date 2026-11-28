package defpackage;

/* renamed from: qW1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6844qW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6844qW1(String str, long j, long j2, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = j;
        this.U = j2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6844qW1 c6844qW1 = (C6844qW1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6844qW1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6844qW1 c6844qW1 = new C6844qW1(this.S, this.T, this.U, cs);
        c6844qW1.R = obj;
        return c6844qW1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0224Cd1 c0224Cd1 = (C0224Cd1) this.R;
        c0224Cd1.e(IW1.I0, this.S);
        c0224Cd1.e(IW1.J0, new Long(this.T));
        c0224Cd1.e(IW1.K0, new Long(this.U));
        return C0589Fq2.a;
    }
}
