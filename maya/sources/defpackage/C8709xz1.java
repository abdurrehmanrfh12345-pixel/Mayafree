package defpackage;

/* renamed from: xz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8709xz1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C8709xz1) r((CS) obj2, (RC1) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, xz1] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.S = obj;
        return abstractC8122vd2;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x002b -> B:5:0x002e). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r6) {
        /*
            r5 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r5.R
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r5.S
            RC1 r1 = (defpackage.RC1) r1
            defpackage.LX2.c(r6)
            goto L2e
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            defpackage.LX2.c(r6)
            java.lang.Object r6 = r5.S
            RC1 r6 = (defpackage.RC1) r6
            r1 = r6
        L21:
            r5.S = r1
            r5.R = r2
            r3 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r6 = defpackage.AbstractC4040fJ2.d(r3, r5)
            if (r6 != r0) goto L2e
            return r0
        L2e:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r3)
            r1.setValue(r6)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8709xz1.u(java.lang.Object):java.lang.Object");
    }
}
