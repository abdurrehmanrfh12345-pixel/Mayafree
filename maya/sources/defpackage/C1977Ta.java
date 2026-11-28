package defpackage;

/* renamed from: Ta, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1977Ta extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public /* synthetic */ Object Q;
    public final /* synthetic */ C2185Va R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1977Ta(C2185Va c2185Va, CS cs) {
        super(cs);
        this.R = c2185Va;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1977Ta) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1977Ta c1977Ta = new C1977Ta(this.R, cs);
        c1977Ta.Q = obj;
        return c1977Ta;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0070  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0058 -> B:6:0x005b). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r14) {
        /*
            r13 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r13.P
            r2 = 0
            r3 = 2
            r4 = 1
            Va r5 = r13.R
            if (r1 == 0) goto L27
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            java.lang.Object r1 = r13.Q
            Ad2 r1 = (defpackage.C0017Ad2) r1
            defpackage.LX2.c(r14)
            goto L5b
        L17:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1f:
            java.lang.Object r1 = r13.Q
            Ad2 r1 = (defpackage.C0017Ad2) r1
            defpackage.LX2.c(r14)
            goto L3a
        L27:
            defpackage.LX2.c(r14)
            java.lang.Object r14 = r13.Q
            r1 = r14
            Ad2 r1 = (defpackage.C0017Ad2) r1
            r13.Q = r1
            r13.P = r4
            java.lang.Object r14 = defpackage.AbstractC3380cg2.c(r1, r2, r13, r3)
            if (r14 != r0) goto L3a
            return r0
        L3a:
            OA1 r14 = (defpackage.OA1) r14
            long r6 = r14.a
            NA1 r8 = new NA1
            r8.<init>(r6)
            r5.T = r8
            ui1 r6 = new ui1
            long r7 = r14.c
            r6.<init>(r7)
            r5.N = r6
        L4e:
            r13.Q = r1
            r13.P = r3
            IA1 r14 = defpackage.IA1.O
            java.lang.Object r14 = r1.b(r14, r13)
            if (r14 != r0) goto L5b
            return r0
        L5b:
            HA1 r14 = (defpackage.HA1) r14
            java.util.List r14 = r14.a
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = r14.size()
            r6.<init>(r7)
            int r7 = r14.size()
            r8 = 0
            r9 = r8
        L6e:
            if (r9 >= r7) goto L81
            java.lang.Object r10 = r14.get(r9)
            r11 = r10
            OA1 r11 = (defpackage.OA1) r11
            boolean r11 = r11.d
            if (r11 == 0) goto L7e
            r6.add(r10)
        L7e:
            int r9 = r9 + 1
            goto L6e
        L81:
            int r14 = r6.size()
        L85:
            if (r8 >= r14) goto La0
            java.lang.Object r7 = r6.get(r8)
            r9 = r7
            OA1 r9 = (defpackage.OA1) r9
            long r9 = r9.a
            NA1 r11 = r5.T
            boolean r12 = r11 instanceof defpackage.NA1
            if (r12 != 0) goto L97
            goto L9d
        L97:
            long r11 = r11.a
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto La1
        L9d:
            int r8 = r8 + 1
            goto L85
        La0:
            r7 = r2
        La1:
            OA1 r7 = (defpackage.OA1) r7
            if (r7 != 0) goto Lac
            java.lang.Object r14 = defpackage.SK.M(r6)
            r7 = r14
            OA1 r7 = (defpackage.OA1) r7
        Lac:
            if (r7 == 0) goto Lc0
            NA1 r14 = new NA1
            long r8 = r7.a
            r14.<init>(r8)
            r5.T = r14
            ui1 r14 = new ui1
            long r7 = r7.c
            r14.<init>(r7)
            r5.N = r14
        Lc0:
            boolean r14 = r6.isEmpty()
            r14 = r14 ^ r4
            if (r14 != 0) goto L4e
            r5.T = r2
            Fq2 r14 = defpackage.C0589Fq2.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1977Ta.u(java.lang.Object):java.lang.Object");
    }
}
