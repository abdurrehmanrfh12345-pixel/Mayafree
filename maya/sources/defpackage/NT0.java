package defpackage;

/* loaded from: classes.dex */
public final class NT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C4536hI0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NT0(C4536hI0 c4536hI0, CS cs) {
        super(2, cs);
        this.T = c4536hI0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((NT0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        NT0 nt0 = new NT0(this.T, cs);
        nt0.S = obj;
        return nt0;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:19:0x0013
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0046 -> B:8:0x0013). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r7) {
        /*
            r6 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r6.R
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L25
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r1 = r6.S
            sT r1 = (defpackage.InterfaceC7329sT) r1
            defpackage.LX2.c(r7)     // Catch: java.lang.Throwable -> L13
        L13:
            r7 = r1
            goto L2c
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1d:
            java.lang.Object r1 = r6.S
            sT r1 = (defpackage.InterfaceC7329sT) r1
            defpackage.LX2.c(r7)
            goto L3a
        L25:
            defpackage.LX2.c(r7)
            java.lang.Object r7 = r6.S
            sT r7 = (defpackage.InterfaceC7329sT) r7
        L2c:
            r6.S = r7
            r6.R = r3
            r4 = 6000(0x1770, double:2.9644E-320)
            java.lang.Object r1 = defpackage.AbstractC4040fJ2.d(r4, r6)
            if (r1 != r0) goto L39
            return r0
        L39:
            r1 = r7
        L3a:
            hI0 r7 = r6.T
            r6.S = r1     // Catch: java.lang.Throwable -> L13
            r6.R = r2     // Catch: java.lang.Throwable -> L13
            r4 = 0
            r5 = 3
            java.lang.Object r7 = defpackage.C4536hI0.B(r7, r4, r6, r5)     // Catch: java.lang.Throwable -> L13
            if (r7 != r0) goto L13
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.NT0.u(java.lang.Object):java.lang.Object");
    }
}
