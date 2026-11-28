package defpackage;

/* renamed from: oU, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6334oU extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC1974Sz0 S;
    public final /* synthetic */ C6834qU T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6334oU(InterfaceC1974Sz0 interfaceC1974Sz0, C6834qU c6834qU, CS cs) {
        super(2, cs);
        this.S = interfaceC1974Sz0;
        this.T = c6834qU;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C6334oU) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6334oU(this.S, this.T, cs);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0057 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0055 -> B:8:0x003a). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r10) {
        /*
            r9 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r9.R
            r2 = 0
            r3 = 500(0x1f4, double:2.47E-321)
            r5 = 3
            r6 = 2
            r7 = 1
            qU r8 = r9.T
            if (r1 == 0) goto L2a
            if (r1 == r7) goto L26
            if (r1 == r6) goto L22
            if (r1 != r5) goto L1a
            defpackage.LX2.c(r10)     // Catch: java.lang.Throwable -> L18
            goto L3a
        L18:
            r10 = move-exception
            goto L58
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L22:
            defpackage.LX2.c(r10)     // Catch: java.lang.Throwable -> L18
            goto L4a
        L26:
            defpackage.LX2.c(r10)
            goto L3a
        L2a:
            defpackage.LX2.c(r10)
            Sz0 r10 = r9.S
            if (r10 == 0) goto L3a
            r9.R = r7
            java.lang.Object r10 = defpackage.AbstractC3599dY2.c(r10, r9)
            if (r10 != r0) goto L3a
            return r0
        L3a:
            Yp1 r10 = r8.b     // Catch: java.lang.Throwable -> L18
            r1 = 1065353216(0x3f800000, float:1.0)
            r10.i(r1)     // Catch: java.lang.Throwable -> L18
            r9.R = r6     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = defpackage.AbstractC4040fJ2.d(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L4a
            return r0
        L4a:
            Yp1 r10 = r8.b     // Catch: java.lang.Throwable -> L18
            r10.i(r2)     // Catch: java.lang.Throwable -> L18
            r9.R = r5     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = defpackage.AbstractC4040fJ2.d(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L3a
            return r0
        L58:
            Yp1 r0 = r8.b
            r0.i(r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6334oU.u(java.lang.Object):java.lang.Object");
    }
}
