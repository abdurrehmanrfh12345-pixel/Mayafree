package defpackage;

/* loaded from: classes.dex */
public final class ZH1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C3534dI1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZH1(C3534dI1 c3534dI1, CS cs) {
        super(2, cs);
        this.T = c3534dI1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((ZH1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ZH1 zh1 = new ZH1(this.T, cs);
        zh1.S = obj;
        return zh1;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:23:0x0039
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    @Override // defpackage.AbstractC8163vo
    public final java.lang.Object u(java.lang.Object r6) {
        /*
            r5 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r5.R
            Fq2 r2 = defpackage.C0589Fq2.a
            dI1 r3 = r5.T
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 != r4) goto L15
            java.lang.Object r0 = r5.S
            sT r0 = (defpackage.InterfaceC7329sT) r0
            defpackage.LX2.c(r6)     // Catch: java.lang.Throwable -> L39
            goto L39
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1d:
            defpackage.LX2.c(r6)
            java.lang.Object r6 = r5.S
            sT r6 = (defpackage.InterfaceC7329sT) r6
            ls1 r1 = r3.s()     // Catch: java.lang.Throwable -> L39
            r5.S = r6     // Catch: java.lang.Throwable -> L39
            r5.R = r4     // Catch: java.lang.Throwable -> L39
            MF0 r6 = defpackage.MF0.b0     // Catch: java.lang.Throwable -> L39
            java.lang.Object r6 = r1.b(r6, r5)     // Catch: java.lang.Throwable -> L39
            if (r6 != r0) goto L35
            goto L36
        L35:
            r6 = r2
        L36:
            if (r6 != r0) goto L39
            return r0
        L39:
            Ae2 r6 = r3.n     // Catch: java.lang.Throwable -> L44
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> L44
            Pr1 r6 = (defpackage.C1631Pr1) r6     // Catch: java.lang.Throwable -> L44
            r6.E()     // Catch: java.lang.Throwable -> L44
        L44:
            android.content.Context r6 = r3.a     // Catch: java.lang.Throwable -> L71
            android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L71
            eW2 r0 = defpackage.C4971j2.f     // Catch: java.lang.Throwable -> L71
            j2 r0 = r0.t(r6)     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.i()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L58
            r0 = r4
            goto L59
        L58:
            r0 = 2
        L59:
            android.content.ComponentName r1 = new android.content.ComponentName     // Catch: java.lang.Throwable -> L71
            java.lang.Class<com.getmaya.android.relay.SendToPcActivity> r3 = com.getmaya.android.relay.SendToPcActivity.class
            r1.<init>(r6, r3)     // Catch: java.lang.Throwable -> L71
            android.content.pm.PackageManager r3 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L71
            int r3 = r3.getComponentEnabledSetting(r1)     // Catch: java.lang.Throwable -> L71
            if (r3 == r0) goto L71
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L71
            r6.setComponentEnabledSetting(r1, r0, r4)     // Catch: java.lang.Throwable -> L71
        L71:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ZH1.u(java.lang.Object):java.lang.Object");
    }
}
