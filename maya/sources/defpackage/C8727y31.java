package defpackage;

/* renamed from: y31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8727y31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C2723a32 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8727y31(C2723a32 c2723a32, CS cs) {
        super(2, cs);
        this.T = c2723a32;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C8727y31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8727y31 c8727y31 = new C8727y31(this.T, cs);
        c8727y31.S = obj;
        return c8727y31;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #0 {all -> 0x0049, blocks: (B:7:0x002e, B:16:0x0044, B:23:0x0020), top: B:22:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0043  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0053 -> B:6:0x002c). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r8) {
        /*
            r7 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r7.R
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r1 = r7.S
            sT r1 = (defpackage.InterfaceC7329sT) r1
            defpackage.LX2.c(r8)
            goto L2c
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            java.lang.Object r1 = r7.S
            sT r1 = (defpackage.InterfaceC7329sT) r1
            defpackage.LX2.c(r8)     // Catch: java.lang.Throwable -> L49
            goto L49
        L24:
            defpackage.LX2.c(r8)
            java.lang.Object r8 = r7.S
            sT r8 = (defpackage.InterfaceC7329sT) r8
            r1 = r8
        L2c:
            a32 r8 = r7.T
            r7.S = r1     // Catch: java.lang.Throwable -> L49
            r7.R = r3     // Catch: java.lang.Throwable -> L49
            r8.getClass()     // Catch: java.lang.Throwable -> L49
            LV r4 = defpackage.AbstractC7349sY.b     // Catch: java.lang.Throwable -> L49
            I22 r5 = new I22     // Catch: java.lang.Throwable -> L49
            r6 = 0
            r5.<init>(r8, r6)     // Catch: java.lang.Throwable -> L49
            java.lang.Object r8 = defpackage.KX2.h(r4, r5, r7)     // Catch: java.lang.Throwable -> L49
            if (r8 != r0) goto L44
            goto L46
        L44:
            Fq2 r8 = defpackage.C0589Fq2.a     // Catch: java.lang.Throwable -> L49
        L46:
            if (r8 != r0) goto L49
            return r0
        L49:
            r7.S = r1
            r7.R = r2
            r4 = 20000(0x4e20, double:9.8813E-320)
            java.lang.Object r8 = defpackage.AbstractC4040fJ2.d(r4, r7)
            if (r8 != r0) goto L2c
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8727y31.u(java.lang.Object):java.lang.Object");
    }
}
