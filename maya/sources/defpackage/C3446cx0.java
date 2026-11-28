package defpackage;

/* renamed from: cx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3446cx0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public RG1 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ C3696dx0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3446cx0(InterfaceC1367Nd1 interfaceC1367Nd1, C3696dx0 c3696dx0, CS cs) {
        super(2, cs);
        this.U = interfaceC1367Nd1;
        this.V = c3696dx0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C3446cx0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3446cx0 c3446cx0 = new C3446cx0(this.U, this.V, cs);
        c3446cx0.T = obj;
        return c3446cx0;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0064 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, RG1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [vd2, Jf0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x006a -> B:6:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0086 -> B:6:0x003a). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r8) {
        /*
            r7 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r7.S
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L2a
            if (r1 == r2) goto L1f
            if (r1 != r3) goto L17
            RG1 r1 = r7.R
            java.lang.Object r4 = r7.T
            sT r4 = (defpackage.InterfaceC7329sT) r4
            defpackage.LX2.c(r8)
            r8 = r4
            goto L3a
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1f:
            RG1 r1 = r7.R
            java.lang.Object r4 = r7.T
            sT r4 = (defpackage.InterfaceC7329sT) r4
            defpackage.LX2.c(r8)
            r8 = r4
            goto L65
        L2a:
            defpackage.LX2.c(r8)
            java.lang.Object r8 = r7.T
            sT r8 = (defpackage.InterfaceC7329sT) r8
            RG1 r1 = new RG1
            r1.<init>()
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.N = r4
        L3a:
            l4 r4 = new l4
            Nd1 r5 = r7.U
            dx0 r6 = r7.V
            r4.<init>(r5, r6, r1, r8)
            r7.T = r8
            r7.R = r1
            r7.S = r2
            lT r5 = r7.h()
            sb1 r6 = defpackage.C7363sb1.j0
            jT r5 = r5.P(r6)
            defpackage.AbstractC3637di0.n(r5)
            lT r5 = r7.h()
            Nb1 r5 = defpackage.AbstractC7542tJ2.f(r5)
            java.lang.Object r4 = r5.z(r4, r7)
            if (r4 != r0) goto L65
            return r0
        L65:
            float r4 = r1.N
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L3a
            EA r4 = new EA
            r5 = 5
            r4.<init>(r8, r5)
            Rb0 r4 = defpackage.AbstractC6217o03.n(r4)
            bx0 r5 = new bx0
            r6 = 0
            r5.<init>(r3, r6)
            r7.T = r8
            r7.R = r1
            r7.S = r3
            java.lang.Object r4 = defpackage.AbstractC7070rQ2.j(r4, r5, r7)
            if (r4 != r0) goto L3a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3446cx0.u(java.lang.Object):java.lang.Object");
    }
}
