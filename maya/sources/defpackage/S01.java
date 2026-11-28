package defpackage;

import android.telephony.PhoneStateListener;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class S01 extends PhoneStateListener {
    public final /* synthetic */ MayaForegroundService a;

    public S01(MayaForegroundService mayaForegroundService) {
        this.a = mayaForegroundService;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i, String str) {
        MayaForegroundService.f0(this.a, i);
    }
}
