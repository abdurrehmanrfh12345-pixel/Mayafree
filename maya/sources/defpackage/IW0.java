package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.Set;

/* loaded from: classes.dex */
public final class IW0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IW0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((IW0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new IW0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Set set = R90.a;
        String string = this.R.getApplicationContext().getSharedPreferences("maya_faith_note", 0).getString("faith_v1", null);
        if (string == null || AbstractC2396Xa2.p(string)) {
            return null;
        }
        return string;
    }
}
