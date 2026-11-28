package defpackage;

/* renamed from: rV1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7089rV1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ SG1 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7089rV1(SG1 sg1, long j, CS cs) {
        super(2, cs);
        this.S = sg1;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7089rV1 c7089rV1 = (C7089rV1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7089rV1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7089rV1 c7089rV1 = new C7089rV1(this.S, this.T, cs);
        c7089rV1.R = obj;
        return c7089rV1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0224Cd1 c0224Cd1 = (C0224Cd1) this.R;
        C7259sB1 c7259sB1 = IW1.D0;
        Long l = (Long) c0224Cd1.c(c7259sB1);
        long longValue = l != null ? l.longValue() : -1L;
        C7259sB1 c7259sB12 = IW1.C0;
        Integer num = (Integer) c0224Cd1.c(c7259sB12);
        int intValue = num != null ? num.intValue() : 0;
        long j = this.T;
        int i = 1;
        if (longValue == j) {
            if (intValue < 1) {
                intValue = 1;
            }
            i = intValue;
        } else if (longValue == j - 1) {
            i = 1 + intValue;
        }
        this.S.N = i;
        c0224Cd1.e(c7259sB12, new Integer(i));
        c0224Cd1.e(c7259sB1, new Long(j));
        return C0589Fq2.a;
    }
}
