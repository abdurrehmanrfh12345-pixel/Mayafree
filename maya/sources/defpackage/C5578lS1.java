package defpackage;

/* renamed from: lS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5578lS1 extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5578lS1(InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        super(cs);
        this.R = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C5578lS1) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5578lS1 c5578lS1 = new C5578lS1(this.R, cs);
        c5578lS1.Q = obj;
        return c5578lS1;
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
            boolean r5 = defpackage.VY2.f(r5)
            r5 = r5 ^ r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            Ff0 r3 = r4.R
            r3.l(r5)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5578lS1.u(java.lang.Object):java.lang.Object");
    }
}
