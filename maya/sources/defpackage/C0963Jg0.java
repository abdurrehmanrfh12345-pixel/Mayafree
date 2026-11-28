package defpackage;

/* renamed from: Jg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0963Jg0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C0204By1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0963Jg0(boolean z, C0204By1 c0204By1, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = z;
        this.T = c0204By1;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0963Jg0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0963Jg0(this.S, this.T, this.U, cs);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0046 -> B:6:0x002c). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r8) {
        /*
            r7 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r7.R
            Nd1 r2 = r7.U
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            defpackage.LX2.c(r8)
            goto L2c
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            defpackage.LX2.c(r8)
            goto L37
        L1e:
            defpackage.LX2.c(r8)
            boolean r8 = r7.S
            if (r8 != 0) goto L2c
            r8 = 0
            r2.setValue(r8)
            Fq2 r8 = defpackage.C0589Fq2.a
            return r8
        L2c:
            r7.R = r4
            By1 r8 = r7.T
            java.lang.Object r8 = r8.R(r7)
            if (r8 != r0) goto L37
            return r0
        L37:
            Fz1 r8 = (defpackage.C0624Fz1) r8
            if (r8 == 0) goto L3e
            r2.setValue(r8)
        L3e:
            r7.R = r3
            r5 = 20000(0x4e20, double:9.8813E-320)
            java.lang.Object r8 = defpackage.AbstractC4040fJ2.d(r5, r7)
            if (r8 != r0) goto L2c
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0963Jg0.u(java.lang.Object):java.lang.Object");
    }
}
