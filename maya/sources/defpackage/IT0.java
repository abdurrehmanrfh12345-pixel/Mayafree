package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class IT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C2360Wr2 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IT0(C2360Wr2 c2360Wr2, Context context, CS cs) {
        super(2, cs);
        this.T = c2360Wr2;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((IT0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        IT0 it0 = new IT0(this.T, this.U, cs);
        it0.S = obj;
        return it0;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:12:0x004f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.AbstractC8163vo
    public final java.lang.Object u(java.lang.Object r15) {
        /*
            r14 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r14.R
            android.content.Context r2 = r14.U
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            java.lang.Object r0 = r14.S
            sT r0 = (defpackage.InterfaceC7329sT) r0
            defpackage.LX2.c(r15)     // Catch: java.lang.Throwable -> L4f
            goto L4f
        L16:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1e:
            java.lang.Object r1 = r14.S
            sT r1 = (defpackage.InterfaceC7329sT) r1
            defpackage.LX2.c(r15)     // Catch: java.lang.Throwable -> L3e
            goto L3c
        L26:
            defpackage.LX2.c(r15)
            java.lang.Object r15 = r14.S
            r1 = r15
            sT r1 = (defpackage.InterfaceC7329sT) r1
            Wr2 r15 = r14.T
            r14.S = r1     // Catch: java.lang.Throwable -> L3e
            r14.R = r4     // Catch: java.lang.Throwable -> L3e
            r4 = 0
            java.lang.Object r15 = r15.d(r4, r14)     // Catch: java.lang.Throwable -> L3e
            if (r15 != r0) goto L3c
            return r0
        L3c:
            Hr2 r15 = (defpackage.C0801Hr2) r15     // Catch: java.lang.Throwable -> L3e
        L3e:
            Fi0 r15 = defpackage.C4282gH1.f     // Catch: java.lang.Throwable -> L4f
            gH1 r15 = r15.o(r2)     // Catch: java.lang.Throwable -> L4f
            r14.S = r1     // Catch: java.lang.Throwable -> L4f
            r14.R = r3     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r15 = r15.b(r14)     // Catch: java.lang.Throwable -> L4f
            if (r15 != r0) goto L4f
            return r0
        L4f:
            java.util.concurrent.TimeUnit r15 = java.util.concurrent.TimeUnit.HOURS     // Catch: java.lang.Throwable -> L87
            Il1 r0 = new Il1     // Catch: java.lang.Throwable -> L87
            java.lang.Class<com.getmaya.android.notify.NoticeWorker> r1 = com.getmaya.android.notify.NoticeWorker.class
            r3 = 3
            r0.<init>(r1, r3, r15)     // Catch: java.lang.Throwable -> L87
            java.util.LinkedHashSet r15 = new java.util.LinkedHashSet     // Catch: java.lang.Throwable -> L87
            r15.<init>()     // Catch: java.lang.Throwable -> L87
            java.util.Set r13 = defpackage.SK.t0(r15)     // Catch: java.lang.Throwable -> L87
            IQ r15 = new IQ     // Catch: java.lang.Throwable -> L87
            r5 = 0
            r6 = 0
            r4 = 2
            r7 = 0
            r8 = 0
            r9 = -1
            r11 = -1
            r3 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r11, r13)     // Catch: java.lang.Throwable -> L87
            java.lang.Object r1 = r0.b     // Catch: java.lang.Throwable -> L87
            mF2 r1 = (defpackage.C5777mF2) r1     // Catch: java.lang.Throwable -> L87
            r1.j = r15     // Catch: java.lang.Throwable -> L87
            kF2 r15 = r0.b()     // Catch: java.lang.Throwable -> L87
            Qs1 r15 = (defpackage.C1739Qs1) r15     // Catch: java.lang.Throwable -> L87
            bF2 r0 = defpackage.C3022bF2.l(r2)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = "maya_notice_poll"
            r0.k(r1, r15)     // Catch: java.lang.Throwable -> L87
        L87:
            Fq2 r15 = defpackage.C0589Fq2.a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.IT0.u(java.lang.Object):java.lang.Object");
    }
}
