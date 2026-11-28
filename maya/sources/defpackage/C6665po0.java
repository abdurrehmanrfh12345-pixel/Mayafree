package defpackage;

/* renamed from: po0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6665po0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6915qo0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6665po0(C6915qo0 c6915qo0, CS cs) {
        super(2, cs);
        this.S = c6915qo0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6665po0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6665po0(this.S, cs);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0021 -> B:5:0x0024). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r8) {
        /*
            r7 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r7.R
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            defpackage.LX2.c(r8)
            goto L24
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L15:
            defpackage.LX2.c(r8)
        L18:
            r7.R = r2
            r3 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r8 = defpackage.AbstractC4040fJ2.d(r3, r7)
            if (r8 != r0) goto L24
            return r0
        L24:
            long r3 = android.os.SystemClock.elapsedRealtime()
            qo0 r8 = r7.S
            long r5 = r8.k
            long r3 = r3 - r5
            r5 = 300000(0x493e0, double:1.482197E-318)
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 <= 0) goto L18
            qo0 r8 = r7.S
            java.util.concurrent.ConcurrentHashMap r8 = r8.n
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L18
            qo0 r8 = r7.S
            AS r0 = r8.b
            oo0 r1 = new oo0
            r2 = 0
            r1.<init>(r8, r2)
            r8 = 3
            r3 = 0
            defpackage.KX2.d(r0, r2, r3, r1, r8)
            Fq2 r8 = defpackage.C0589Fq2.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6665po0.u(java.lang.Object):java.lang.Object");
    }
}
