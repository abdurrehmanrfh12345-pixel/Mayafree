package defpackage;

import android.content.Context;
import com.getmaya.android.automation.MayaNotificationListener;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: x11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8469x11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ C1531Os1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8469x11(MayaForegroundService mayaForegroundService, C1531Os1 c1531Os1, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = c1531Os1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8469x11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8469x11(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
        Context applicationContext = this.R.getApplicationContext();
        C1531Os1 c1531Os1 = this.S;
        return C1310Mp0.J(applicationContext, c1531Os1.a, c1531Os1.d);
    }
}
