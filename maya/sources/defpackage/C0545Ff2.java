package defpackage;

/* renamed from: Ff2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0545Ff2 extends QK1 implements InterfaceC0959Jf0 {
    public long P;
    public int Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ OA1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0545Ff2(OA1 oa1, CS cs) {
        super(cs);
        this.S = oa1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0545Ff2) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0545Ff2 c0545Ff2 = new C0545Ff2(this.S, cs);
        c0545Ff2.R = obj;
        return c0545Ff2;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x003e -> B:5:0x0041). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r8) {
        /*
            r7 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r7.Q
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.P
            java.lang.Object r1 = r7.R
            Ad2 r1 = (defpackage.C0017Ad2) r1
            defpackage.LX2.c(r8)
            goto L41
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            defpackage.LX2.c(r8)
            java.lang.Object r8 = r7.R
            Ad2 r8 = (defpackage.C0017Ad2) r8
            OA1 r1 = r7.S
            long r3 = r1.b
            jv2 r1 = r8.g()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r8
            r3 = r5
        L32:
            r7.R = r1
            r7.P = r3
            r7.Q = r2
            r8 = 0
            r5 = 3
            java.lang.Object r8 = defpackage.AbstractC3380cg2.c(r1, r8, r7, r5)
            if (r8 != r0) goto L41
            return r0
        L41:
            OA1 r8 = (defpackage.OA1) r8
            long r5 = r8.b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L32
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0545Ff2.u(java.lang.Object):java.lang.Object");
    }
}
