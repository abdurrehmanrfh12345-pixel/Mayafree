package defpackage;

import android.content.Context;

/* renamed from: dU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3581dU0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public int S;
    public int T;
    public long U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ InterfaceC9036zI0 Y;
    public final /* synthetic */ C4536hI0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3581dU0(Context context, InterfaceC9036zI0 interfaceC9036zI0, C4536hI0 c4536hI0, CS cs) {
        super(2, cs);
        this.X = context;
        this.Y = interfaceC9036zI0;
        this.Z = c4536hI0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C3581dU0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3581dU0 c3581dU0 = new C3581dU0(this.X, this.Y, this.Z, cs);
        c3581dU0.W = obj;
        return c3581dU0;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00aa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006b -> B:12:0x004c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008f -> B:12:0x004c). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            tT r1 = defpackage.EnumC7579tT.N
            int r2 = r0.V
            r3 = 1000(0x3e8, double:4.94E-321)
            android.content.Context r5 = r0.X
            r8 = 0
            r9 = 2
            r10 = 1
            if (r2 == 0) goto L3d
            if (r2 == r10) goto L2a
            if (r2 != r9) goto L22
            int r2 = r0.T
            int r11 = r0.S
            java.lang.String r12 = r0.R
            java.lang.Object r13 = r0.W
            sT r13 = (defpackage.InterfaceC7329sT) r13
            defpackage.LX2.c(r20)     // Catch: java.lang.Throwable -> La8
            goto La8
        L22:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2a:
            long r11 = r0.U
            int r2 = r0.S
            java.lang.String r13 = r0.R
            java.lang.Object r14 = r0.W
            sT r14 = (defpackage.InterfaceC7329sT) r14
            defpackage.LX2.c(r20)
            r18 = r14
            r14 = r2
            r2 = r18
            goto L5d
        L3d:
            defpackage.LX2.c(r20)
            java.lang.Object r2 = r0.W
            sT r2 = (defpackage.InterfaceC7329sT) r2
            java.lang.String r11 = defpackage.DU2.c(r5)
            r14 = r8
            r13 = r11
        L4a:
            r11 = 0
        L4c:
            r0.W = r2
            r0.R = r13
            r0.S = r14
            r0.U = r11
            r0.V = r10
            java.lang.Object r15 = defpackage.AbstractC4040fJ2.d(r3, r0)
            if (r15 != r1) goto L5d
            return r1
        L5d:
            zI0 r15 = r0.Y
            BI0 r15 = r15.f()
            nI0 r15 = r15.d
            nI0 r6 = defpackage.EnumC6037nI0.Q
            boolean r6 = r15.a(r6)
            if (r6 == 0) goto L4c
            long r11 = r11 + r3
            java.lang.String r6 = defpackage.DU2.c(r5)
            boolean r7 = defpackage.TX2.b(r6, r13)
            r7 = r7 ^ r10
            if (r7 != 0) goto L91
            if (r14 > 0) goto L7e
            r16 = 4000(0xfa0, double:1.9763E-320)
            goto L8a
        L7e:
            if (r14 != r10) goto L83
            r16 = 8000(0x1f40, double:3.9525E-320)
            goto L8a
        L83:
            if (r14 != r9) goto L88
            r16 = 15000(0x3a98, double:7.411E-320)
            goto L8a
        L88:
            r16 = 30000(0x7530, double:1.4822E-319)
        L8a:
            int r13 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r13 < 0) goto L8f
            goto L91
        L8f:
            r13 = r6
            goto L4c
        L91:
            hI0 r11 = r0.Z
            r0.W = r2     // Catch: java.lang.Throwable -> La4
            r0.R = r6     // Catch: java.lang.Throwable -> La4
            r0.S = r14     // Catch: java.lang.Throwable -> La4
            r0.T = r7     // Catch: java.lang.Throwable -> La4
            r0.V = r9     // Catch: java.lang.Throwable -> La4
            java.lang.Object r11 = r11.z(r0)     // Catch: java.lang.Throwable -> La4
            if (r11 != r1) goto La4
            return r1
        La4:
            r13 = r2
            r12 = r6
            r2 = r7
            r11 = r14
        La8:
            if (r2 == 0) goto Lac
            r14 = r8
            goto Lae
        Lac:
            int r11 = r11 + r10
            r14 = r11
        Lae:
            r2 = r13
            r13 = r12
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3581dU0.u(java.lang.Object):java.lang.Object");
    }
}
