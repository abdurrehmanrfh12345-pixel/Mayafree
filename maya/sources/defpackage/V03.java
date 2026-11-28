package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class V03 {
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003e -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object a(defpackage.C0017Ad2 r8, defpackage.CS r9) {
        /*
            boolean r0 = r9 instanceof defpackage.C6076nS
            if (r0 == 0) goto L13
            r0 = r9
            nS r0 = (defpackage.C6076nS) r0
            int r1 = r0.S
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.S = r1
            goto L18
        L13:
            nS r0 = new nS
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.R
            tT r1 = defpackage.EnumC7579tT.N
            int r2 = r0.S
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            Ad2 r8 = r0.Q
            defpackage.LX2.c(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            defpackage.LX2.c(r9)
        L34:
            r0.Q = r8
            r0.S = r3
            IA1 r9 = defpackage.IA1.O
            java.lang.Object r9 = r8.b(r9, r0)
            if (r9 != r1) goto L41
            goto L6e
        L41:
            HA1 r9 = (defpackage.HA1) r9
            int r2 = r9.c
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.util.List r9 = r9.a
            int r2 = r9.size()
            r4 = 0
            r5 = r4
        L51:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r9.get(r5)
            OA1 r6 = (defpackage.OA1) r6
            boolean r7 = r6.b()
            if (r7 != 0) goto L34
            boolean r7 = r6.h
            if (r7 != 0) goto L34
            boolean r6 = r6.d
            if (r6 == 0) goto L34
            int r5 = r5 + 1
            goto L51
        L6a:
            java.lang.Object r1 = r9.get(r4)
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.V03.a(Ad2, CS):java.lang.Object");
    }

    public static AbstractC8504xA0 b(DA0 da0) {
        boolean z;
        try {
            try {
                da0.s0();
                z = false;
                try {
                    return AbstractC1312Mp2.a.read(da0);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return C9004zA0.N;
                    }
                    throw new RuntimeException(e);
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
        } catch (NumberFormatException e3) {
            throw new RuntimeException(e3);
        } catch (C6065nP0 e4) {
            throw new RuntimeException(e4);
        } catch (IOException e5) {
            throw new RuntimeException(e5);
        }
    }
}
