package defpackage;

import android.telephony.TelephonyCallback;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class R01 extends TelephonyCallback implements TelephonyCallback.CallStateListener {
    public final /* synthetic */ MayaForegroundService a;

    public R01(MayaForegroundService mayaForegroundService) {
        this.a = mayaForegroundService;
    }

    public final void onCallStateChanged(int i) {
        MayaForegroundService.f0(this.a, i);
    }
}
