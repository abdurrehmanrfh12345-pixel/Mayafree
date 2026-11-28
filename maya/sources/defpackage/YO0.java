package defpackage;

/* loaded from: classes.dex */
public final class YO0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ ZO0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YO0(ZO0 zo0, CS cs) {
        super(2, cs);
        this.S = zo0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((YO0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new YO0(this.S, cs);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0030 -> B:8:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x003a -> B:6:0x003d). Please report as a decompilation issue!!! */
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
            ZO0 r4 = r5.S
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            defpackage.LX2.c(r6)
            goto L3d
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            defpackage.LX2.c(r6)
            goto L2e
        L1e:
            defpackage.LX2.c(r6)
        L21:
            ft r6 = r4.r0
            if (r6 == 0) goto L2e
            r5.R = r3
            java.lang.Object r6 = r6.r(r5)
            if (r6 != r0) goto L2e
            return r0
        L2e:
            vw1 r6 = r4.m0
            if (r6 == 0) goto L21
            YG0 r6 = defpackage.YG0.d0
            r5.R = r2
            java.lang.Object r6 = defpackage.AbstractC7542tJ2.h(r6, r5)
            if (r6 != r0) goto L3d
            return r0
        L3d:
            vw1 r6 = r4.m0
            if (r6 == 0) goto L21
            xw1 r6 = (defpackage.C8697xw1) r6
            r6.d()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.YO0.u(java.lang.Object):java.lang.Object");
    }
}
