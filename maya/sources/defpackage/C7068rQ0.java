package defpackage;

/* renamed from: rQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7068rQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ QP0 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ J92 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7068rQ0(QP0 qp0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, CS cs) {
        super(2, cs);
        this.S = qp0;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
        this.X = interfaceC1367Nd15;
        this.Y = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C7068rQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7068rQ0(this.S, this.T, (InterfaceC1367Nd1) this.U, (InterfaceC1367Nd1) this.V, this.W, this.X, this.Y, cs);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0077 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0075 -> B:12:0x0041). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r15) {
        /*
            r14 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r14.R
            J92 r2 = r14.V
            J92 r3 = r14.U
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L24
            if (r1 == r6) goto L20
            if (r1 == r5) goto L1c
            if (r1 != r4) goto L14
            goto L20
        L14:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1c:
            defpackage.LX2.c(r15)
            goto L5e
        L20:
            defpackage.LX2.c(r15)
            goto L41
        L24:
            defpackage.LX2.c(r15)
            r14.R = r6
            r8 = r3
            Nd1 r8 = (defpackage.InterfaceC1367Nd1) r8
            r9 = r2
            Nd1 r9 = (defpackage.InterfaceC1367Nd1) r9
            QP0 r6 = r14.S
            Nd1 r7 = r14.T
            Nd1 r10 = r14.W
            Nd1 r11 = r14.X
            Nd1 r12 = r14.Y
            r13 = r14
            java.lang.Object r15 = defpackage.C8499x9.i(r6, r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L41
            return r0
        L41:
            java.time.ZoneId r15 = defpackage.RP0.a
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.String r15 = "^NSEI"
            boolean r15 = defpackage.RP0.c(r6, r15)
            if (r15 == 0) goto L52
            r6 = 30000(0x7530, double:1.4822E-319)
            goto L55
        L52:
            r6 = 300000(0x493e0, double:1.482197E-318)
        L55:
            r14.R = r5
            java.lang.Object r15 = defpackage.AbstractC4040fJ2.d(r6, r14)
            if (r15 != r0) goto L5e
            return r0
        L5e:
            r14.R = r4
            r8 = r3
            Nd1 r8 = (defpackage.InterfaceC1367Nd1) r8
            r9 = r2
            Nd1 r9 = (defpackage.InterfaceC1367Nd1) r9
            QP0 r6 = r14.S
            Nd1 r7 = r14.T
            Nd1 r10 = r14.W
            Nd1 r11 = r14.X
            Nd1 r12 = r14.Y
            r13 = r14
            java.lang.Object r15 = defpackage.C8499x9.i(r6, r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L41
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7068rQ0.u(java.lang.Object):java.lang.Object");
    }
}
