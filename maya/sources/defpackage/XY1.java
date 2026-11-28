package defpackage;

/* loaded from: classes.dex */
public final class XY1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC0959Jf0 R;
    public int S;
    public final /* synthetic */ C1476Oe2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XY1(C1476Oe2 c1476Oe2, CS cs) {
        super(2, cs);
        this.T = c1476Oe2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((XY1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new XY1(this.T, cs);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0059 -> B:6:0x005c). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r7) {
        /*
            r6 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r6.S
            r2 = 2
            r3 = 1
            Oe2 r4 = r6.T
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            defpackage.LX2.c(r7)
            goto L5c
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            Jf0 r1 = r6.R
            defpackage.LX2.c(r7)
            goto L50
        L20:
            defpackage.LX2.c(r7)
            java.lang.Object r7 = r4.R
            CP r7 = (defpackage.CP) r7
            java.lang.Object r7 = r7.O
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.get()
            if (r7 <= 0) goto L6d
        L31:
            java.lang.Object r7 = r4.O
            sT r7 = (defpackage.InterfaceC7329sT) r7
            lT r7 = r7.i()
            defpackage.AbstractC3599dY2.d(r7)
            java.lang.Object r7 = r4.P
            r1 = r7
            Jf0 r1 = (defpackage.InterfaceC0959Jf0) r1
            r6.R = r1
            r6.S = r3
            java.lang.Object r7 = r4.Q
            ft r7 = (defpackage.C4181ft) r7
            java.lang.Object r7 = r7.r(r6)
            if (r7 != r0) goto L50
            return r0
        L50:
            r5 = 0
            r6.R = r5
            r6.S = r2
            java.lang.Object r7 = r1.j(r7, r6)
            if (r7 != r0) goto L5c
            return r0
        L5c:
            java.lang.Object r7 = r4.R
            CP r7 = (defpackage.CP) r7
            java.lang.Object r7 = r7.O
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.decrementAndGet()
            if (r7 != 0) goto L31
            Fq2 r7 = defpackage.C0589Fq2.a
            return r7
        L6d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.XY1.u(java.lang.Object):java.lang.Object");
    }
}
