package defpackage;

import android.content.Context;

/* renamed from: k1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5217k1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ C2663Zp1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5217k1(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC1367Nd1;
        this.U = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C5217k1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5217k1(this.S, this.T, this.U, cs);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0020 -> B:5:0x0023). Please report as a decompilation issue!!! */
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
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            defpackage.LX2.c(r6)
            goto L23
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            defpackage.LX2.c(r6)
        L18:
            r5.R = r2
            r3 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r6 = defpackage.AbstractC4040fJ2.d(r3, r5)
            if (r6 != r0) goto L23
            return r0
        L23:
            e r6 = defpackage.C3707e.a
            android.content.Context r6 = r5.S
            p r6 = defpackage.C3707e.l(r6)
            Nd1 r1 = r5.T
            java.lang.Object r1 = r1.getValue()
            p r1 = (defpackage.EnumC6462p) r1
            if (r6 == r1) goto L18
            Zp1 r6 = r5.U
            defpackage.AbstractC4244g8.o(r2, r6)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5217k1.u(java.lang.Object):java.lang.Object");
    }
}
