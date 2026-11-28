package defpackage;

import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class S21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S21(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((S21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new S21(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return MayaForegroundService.v(this.R, Uri.parse(this.S));
    }
}
