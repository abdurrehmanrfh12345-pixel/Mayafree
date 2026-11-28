package defpackage;

/* renamed from: Hr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0800Hr1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C1631Pr1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0800Hr1(C1631Pr1 c1631Pr1, CS cs) {
        super(2, cs);
        this.S = c1631Pr1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C0800Hr1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0800Hr1(this.S, cs);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0023 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064 A[LOOP:1: B:25:0x005e->B:27:0x0064, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0021 -> B:5:0x0024). Please report as a decompilation issue!!! */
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
            Pr1 r8 = r7.S
            M92 r1 = r8.i
            java.lang.Object r1 = r1.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r1.iterator()
        L37:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r1.next()
            r5 = r4
            os1 r5 = (defpackage.C6432os1) r5
            int r5 = r5.h
            r6 = 6
            if (r5 != r6) goto L37
            r3.add(r4)
            goto L37
        L4d:
            boolean r1 = r3.isEmpty()
            r1 = r1 ^ r2
            if (r1 == 0) goto L18
            boolean r1 = r8.j()
            if (r1 != 0) goto L18
            java.util.Iterator r1 = r3.iterator()
        L5e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L18
            java.lang.Object r3 = r1.next()
            os1 r3 = (defpackage.C6432os1) r3
            java.lang.String r3 = r3.a
            r8.s(r3)
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0800Hr1.u(java.lang.Object):java.lang.Object");
    }
}
