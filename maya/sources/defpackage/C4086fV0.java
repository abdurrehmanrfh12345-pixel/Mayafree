package defpackage;

/* renamed from: fV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4086fV0 extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public /* synthetic */ Object Q;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C4086fV0) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, fV0, QK1] */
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
    /* JADX WARN: Removed duplicated region for block: B:18:0x002d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x002b -> B:5:0x002e). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r6) {
        /*
            r5 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r5.P
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r5.Q
            Ad2 r1 = (defpackage.C0017Ad2) r1
            defpackage.LX2.c(r6)
            goto L2e
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            defpackage.LX2.c(r6)
            java.lang.Object r6 = r5.Q
            Ad2 r6 = (defpackage.C0017Ad2) r6
            r1 = r6
        L21:
            IA1 r6 = defpackage.IA1.O
            r5.Q = r1
            r5.P = r2
            java.lang.Object r6 = r1.b(r6, r5)
            if (r6 != r0) goto L2e
            return r0
        L2e:
            HA1 r6 = (defpackage.HA1) r6
            java.util.List r6 = r6.a
            java.util.Iterator r6 = r6.iterator()
        L36:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L21
            java.lang.Object r3 = r6.next()
            OA1 r3 = (defpackage.OA1) r3
            boolean r4 = r3.b()
            if (r4 != 0) goto L36
            r3.a()
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4086fV0.u(java.lang.Object):java.lang.Object");
    }
}
