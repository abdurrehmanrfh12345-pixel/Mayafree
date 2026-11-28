package defpackage;

/* renamed from: ys1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8931ys1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C5682ls1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8931ys1(C5682ls1 c5682ls1, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = c5682ls1;
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C8931ys1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8931ys1(this.S, this.T, cs);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0039 -> B:6:0x003c). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r6) {
        /*
            r5 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r5.R
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            defpackage.LX2.c(r6)
            goto L3c
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            defpackage.LX2.c(r6)
            goto L31
        L1c:
            defpackage.LX2.c(r6)
            r5.R = r3
            MF0 r6 = defpackage.MF0.b0
            ls1 r1 = r5.S
            java.lang.Object r6 = r1.b(r6, r5)
            if (r6 != r0) goto L2c
            goto L2e
        L2c:
            Fq2 r6 = defpackage.C0589Fq2.a
        L2e:
            if (r6 != r0) goto L31
            return r0
        L31:
            r5.R = r2
            r3 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r6 = defpackage.AbstractC4040fJ2.d(r3, r5)
            if (r6 != r0) goto L3c
            return r0
        L3c:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.Long r6 = java.lang.Long.valueOf(r3)
            Nd1 r1 = r5.T
            r1.setValue(r6)
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8931ys1.u(java.lang.Object):java.lang.Object");
    }
}
