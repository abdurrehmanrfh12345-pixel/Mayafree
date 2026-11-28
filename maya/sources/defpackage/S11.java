package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class S11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ QY1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S11(MayaForegroundService mayaForegroundService, QY1 qy1, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = qy1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((S11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new S11(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Context applicationContext = this.R.getApplicationContext();
        QY1 qy1 = this.S;
        return new C0996Jo1(applicationContext, qy1.a, qy1.b);
    }
}
