package defpackage;

/* loaded from: classes.dex */
public final class VU0 extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public /* synthetic */ Object Q;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((VU0) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [VU0, CS, QK1] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? qk1 = new QK1(cs);
        qk1.Q = obj;
        return qk1;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c A[LOOP:0: B:6:0x0036->B:8:0x003c, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x002b -> B:5:0x002e). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r5) {
        /*
            r4 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r4.P
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.Q
            Ad2 r1 = (defpackage.C0017Ad2) r1
            defpackage.LX2.c(r5)
            goto L2e
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L19:
            defpackage.LX2.c(r5)
            java.lang.Object r5 = r4.Q
            Ad2 r5 = (defpackage.C0017Ad2) r5
            r1 = r5
        L21:
            IA1 r5 = defpackage.IA1.N
            r4.Q = r1
            r4.P = r2
            java.lang.Object r5 = r1.b(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            HA1 r5 = (defpackage.HA1) r5
            java.util.List r5 = r5.a
            java.util.Iterator r5 = r5.iterator()
        L36:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L21
            java.lang.Object r3 = r5.next()
            OA1 r3 = (defpackage.OA1) r3
            r3.a()
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.VU0.u(java.lang.Object):java.lang.Object");
    }
}
