package defpackage;

import android.content.Context;

/* renamed from: cU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3330cU0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public long S;
    public String T;
    public int U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC9036zI0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3330cU0(Context context, InterfaceC9036zI0 interfaceC9036zI0, CS cs) {
        super(2, cs);
        this.V = context;
        this.W = interfaceC9036zI0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C3330cU0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3330cU0(this.V, this.W, cs);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0038 -> B:5:0x003b). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r15) {
        /*
            r14 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r14.U
            r2 = 1
            r3 = 0
            r4 = 1000(0x3e8, double:4.94E-321)
            r6 = 0
            android.content.Context r8 = r14.V
            if (r1 == 0) goto L22
            if (r1 != r2) goto L1a
            long r9 = r14.S
            int r1 = r14.R
            java.lang.String r11 = r14.T
            defpackage.LX2.c(r15)
            goto L3b
        L1a:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L22:
            defpackage.LX2.c(r15)
            java.lang.String r15 = defpackage.DU2.c(r8)
            r11 = r15
            r1 = r3
        L2b:
            r9 = r6
        L2c:
            r14.T = r11
            r14.R = r1
            r14.S = r9
            r14.U = r2
            java.lang.Object r15 = defpackage.AbstractC4040fJ2.d(r4, r14)
            if (r15 != r0) goto L3b
            return r0
        L3b:
            zI0 r15 = r14.W
            BI0 r15 = r15.f()
            nI0 r15 = r15.d
            nI0 r12 = defpackage.EnumC6037nI0.Q
            boolean r15 = r15.a(r12)
            if (r15 == 0) goto L2c
            long r9 = r9 + r4
            java.lang.String r15 = defpackage.DU2.c(r8)
            boolean r11 = defpackage.TX2.b(r15, r11)
            r11 = r11 ^ r2
            if (r11 != 0) goto L70
            if (r1 > 0) goto L5c
            r12 = 4000(0xfa0, double:1.9763E-320)
            goto L69
        L5c:
            if (r1 != r2) goto L61
            r12 = 8000(0x1f40, double:3.9525E-320)
            goto L69
        L61:
            r12 = 2
            if (r1 != r12) goto L67
            r12 = 15000(0x3a98, double:7.411E-320)
            goto L69
        L67:
            r12 = 30000(0x7530, double:1.4822E-319)
        L69:
            int r12 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r12 < 0) goto L6e
            goto L70
        L6e:
            r11 = r15
            goto L2c
        L70:
            M92 r9 = com.getmaya.android.core.MayaForegroundService.M6
            java.lang.Object r9 = r9.getValue()
            z0 r9 = (defpackage.C8962z0) r9
            Ve0 r9 = r9.a
            Ve0 r10 = defpackage.EnumC2202Ve0.U
            if (r9 == r10) goto L7f
            goto L98
        L7f:
            java.util.concurrent.atomic.AtomicBoolean r9 = com.getmaya.android.core.MayaForegroundService.R6
            boolean r9 = r9.compareAndSet(r3, r2)
            if (r9 != 0) goto L88
            goto L98
        L88:
            android.content.Context r9 = r8.getApplicationContext()
            AS r10 = com.getmaya.android.core.MayaForegroundService.q5
            aW0 r12 = new aW0
            r13 = 0
            r12.<init>(r9, r13)
            r9 = 3
            defpackage.KX2.d(r10, r13, r3, r12, r9)
        L98:
            if (r11 == 0) goto L9c
            r1 = r3
            goto L9e
        L9c:
            int r1 = r1 + 1
        L9e:
            r11 = r15
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3330cU0.u(java.lang.Object):java.lang.Object");
    }
}
