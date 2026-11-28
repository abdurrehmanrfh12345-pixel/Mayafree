package defpackage;

import android.os.SystemClock;
import android.view.Window;
import android.view.WindowManager;
import com.getmaya.android.ui.facelock.WatchmanActivity;

/* loaded from: classes.dex */
public final class AA2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ WatchmanActivity P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AA2(WatchmanActivity watchmanActivity, int i) {
        super(0);
        this.O = i;
        this.P = watchmanActivity;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.P.finish();
                return C0589Fq2.a;
            default:
                WatchmanActivity watchmanActivity = WatchmanActivity.p0;
                WatchmanActivity watchmanActivity2 = this.P;
                Window window = watchmanActivity2.getWindow();
                WindowManager.LayoutParams attributes = watchmanActivity2.getWindow().getAttributes();
                attributes.screenBrightness = -1.0f;
                window.setAttributes(attributes);
                watchmanActivity2.m0 = SystemClock.elapsedRealtime() + 8000;
                return C0589Fq2.a;
        }
    }
}
