package defpackage;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;

/* renamed from: Nw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1441Nw implements InterfaceC6196nw {
    public C2165Uv a;
    public final long c;
    public final C3229c5 d;
    public final C2477Xv b = AbstractC4853iY2.b(new N2(this, 8));
    public volatile Long e = null;

    public C1441Nw(long j, C3229c5 c3229c5) {
        this.c = j;
        this.d = c3229c5;
    }

    @Override // defpackage.InterfaceC6196nw
    public final boolean a(TotalCaptureResult totalCaptureResult) {
        Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l != null && this.e == null) {
            this.e = l;
        }
        Long l2 = this.e;
        if (0 != this.c && l2 != null && l != null && l.longValue() - l2.longValue() > this.c) {
            this.a.b(null);
            return true;
        }
        C3229c5 c3229c5 = this.d;
        if (c3229c5 != null && !c3229c5.e(totalCaptureResult)) {
            return false;
        }
        this.a.b(totalCaptureResult);
        return true;
    }
}
