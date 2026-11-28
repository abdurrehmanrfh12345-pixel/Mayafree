package defpackage;

import com.getmaya.android.ui.facelock.WatchmanActivity;

/* renamed from: xA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8506xA2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ WatchmanActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8506xA2(WatchmanActivity watchmanActivity, CS cs) {
        super(2, cs);
        this.S = watchmanActivity;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C8506xA2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8506xA2(this.S, cs);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0020 -> B:5:0x0023). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object u(java.lang.Object r10) {
        /*
            r9 = this;
            tT r0 = defpackage.EnumC7579tT.N
            int r1 = r9.R
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            defpackage.LX2.c(r10)
            goto L23
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L15:
            defpackage.LX2.c(r10)
        L18:
            r9.R = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r10 = defpackage.AbstractC4040fJ2.d(r3, r9)
            if (r10 != r0) goto L23
            return r0
        L23:
            com.getmaya.android.ui.facelock.WatchmanActivity r10 = r9.S
            long r3 = r10.m0
            r5 = 0
            int r10 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r10 <= 0) goto L18
            long r3 = android.os.SystemClock.elapsedRealtime()
            com.getmaya.android.ui.facelock.WatchmanActivity r10 = r9.S
            long r7 = r10.m0
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r10 <= 0) goto L18
            com.getmaya.android.ui.facelock.WatchmanActivity r10 = r9.S
            r10.m0 = r5
            android.view.Window r1 = r10.getWindow()
            android.view.Window r10 = r10.getWindow()
            android.view.WindowManager$LayoutParams r10 = r10.getAttributes()
            r3 = 1017370378(0x3ca3d70a, float:0.02)
            r10.screenBrightness = r3
            r1.setAttributes(r10)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8506xA2.u(java.lang.Object):java.lang.Object");
    }
}
