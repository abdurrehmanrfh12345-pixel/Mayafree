package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class CT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ InterfaceC9036zI0 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CT0(InterfaceC9036zI0 interfaceC9036zI0, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = interfaceC9036zI0;
        this.U = context;
        this.V = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((CT0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new CT0(this.T, this.U, this.V, cs);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0082 -> B:16:0x0028). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r10) {
        /*
            r9 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r9.S
            android.content.Context r2 = r9.U
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L25
            if (r1 == r6) goto L21
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            goto L25
        L13:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1b:
            Nd1 r1 = r9.R
            defpackage.LX2.c(r10)
            goto L66
        L21:
            defpackage.LX2.c(r10)
            goto L48
        L25:
            defpackage.LX2.c(r10)
        L28:
            zI0 r10 = r9.T
            BI0 r10 = r10.f()
            nI0 r10 = r10.d
            nI0 r1 = defpackage.EnumC6037nI0.Q
            boolean r10 = r10.a(r1)
            if (r10 == 0) goto L78
            LV r10 = defpackage.AbstractC7349sY.b
            BT0 r1 = new BT0
            r1.<init>(r2, r5)
            r9.S = r6
            java.lang.Object r10 = defpackage.KX2.h(r10, r1, r9)
            if (r10 != r0) goto L48
            return r0
        L48:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            Nd1 r1 = r9.V
            if (r10 == 0) goto L70
            r9.R = r1
            r9.S = r4
            LV r10 = defpackage.AbstractC7349sY.b
            k r7 = new k
            java.lang.String r8 = "app_open"
            r7.<init>(r5, r2, r8)
            java.lang.Object r10 = defpackage.KX2.h(r10, r7, r9)
            if (r10 != r0) goto L66
            return r0
        L66:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 != 0) goto L70
            r10 = r6
            goto L71
        L70:
            r10 = 0
        L71:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r1.setValue(r10)
        L78:
            r9.R = r5
            r9.S = r3
            r7 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r10 = defpackage.AbstractC4040fJ2.d(r7, r9)
            if (r10 != r0) goto L28
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.CT0.u(java.lang.Object):java.lang.Object");
    }
}
