package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class EP0 extends QK1 implements InterfaceC0959Jf0 {
    public OA1 P;
    public int Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC0543Ff0 S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EP0(InterfaceC0543Ff0 interfaceC0543Ff0, List list, CS cs) {
        super(cs);
        this.S = interfaceC0543Ff0;
        this.T = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((EP0) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        EP0 ep0 = new EP0(this.S, this.T, cs);
        ep0.R = obj;
        return ep0;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0083  */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0064 -> B:13:0x009b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0072 -> B:6:0x0075). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r15) {
        /*
            r14 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r14.Q
            r2 = 0
            r3 = 2
            java.util.List r4 = r14.T
            r5 = 32
            Ff0 r6 = r14.S
            r7 = 1
            if (r1 == 0) goto L2d
            if (r1 == r7) goto L25
            if (r1 != r3) goto L1d
            OA1 r1 = r14.P
            java.lang.Object r8 = r14.R
            Ad2 r8 = (defpackage.C0017Ad2) r8
            defpackage.LX2.c(r15)
            goto L75
        L1d:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L25:
            java.lang.Object r1 = r14.R
            Ad2 r1 = (defpackage.C0017Ad2) r1
            defpackage.LX2.c(r15)
            goto L42
        L2d:
            defpackage.LX2.c(r15)
            java.lang.Object r15 = r14.R
            Ad2 r15 = (defpackage.C0017Ad2) r15
            r1 = r15
        L35:
            r14.R = r1
            r14.P = r2
            r14.Q = r7
            java.lang.Object r15 = defpackage.AbstractC3380cg2.c(r1, r2, r14, r3)
            if (r15 != r0) goto L42
            return r0
        L42:
            OA1 r15 = (defpackage.OA1) r15
            long r8 = r15.c
            float r8 = defpackage.C7891ui1.e(r8)
            Dd2 r9 = r1.R
            long r9 = r9.j0
            long r9 = r9 >> r5
            int r9 = (int) r9
            int r10 = r4.size()
            int r8 = defpackage.AbstractC7966v03.h(r8, r9, r10)
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r8)
            r6.l(r9)
            r8 = r1
            r1 = r15
        L62:
            boolean r15 = r15.d
            if (r15 == 0) goto L9b
            r14.R = r8
            r14.P = r1
            r14.Q = r3
            IA1 r15 = defpackage.IA1.O
            java.lang.Object r15 = r8.b(r15, r14)
            if (r15 != r0) goto L75
            return r0
        L75:
            HA1 r15 = (defpackage.HA1) r15
            java.util.List r15 = r15.a
            java.util.Iterator r15 = r15.iterator()
        L7d:
            boolean r9 = r15.hasNext()
            if (r9 == 0) goto L95
            java.lang.Object r9 = r15.next()
            r10 = r9
            OA1 r10 = (defpackage.OA1) r10
            long r10 = r10.a
            long r12 = r1.a
            boolean r10 = defpackage.NA1.a(r10, r12)
            if (r10 == 0) goto L7d
            goto L96
        L95:
            r9 = r2
        L96:
            r15 = r9
            OA1 r15 = (defpackage.OA1) r15
            if (r15 != 0) goto L9d
        L9b:
            r1 = r8
            goto Lc1
        L9d:
            boolean r9 = r15.d
            if (r9 == 0) goto L62
            r15.a()
            long r9 = r15.c
            float r9 = defpackage.C7891ui1.e(r9)
            Dd2 r10 = r8.R
            long r10 = r10.j0
            long r10 = r10 >> r5
            int r10 = (int) r10
            int r11 = r4.size()
            int r9 = defpackage.AbstractC7966v03.h(r9, r10, r11)
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
            r6.l(r10)
            goto L62
        Lc1:
            r6.l(r2)
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.EP0.u(java.lang.Object):java.lang.Object");
    }
}
