package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import java.util.Collections;

/* renamed from: Fw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0610Fw implements InterfaceC1337Mw {
    public final C6446ow a;
    public boolean b = false;

    public C0610Fw(C6446ow c6446ow) {
        this.a = c6446ow;
    }

    @Override // defpackage.InterfaceC1337Mw
    public final boolean a() {
        return true;
    }

    @Override // defpackage.InterfaceC1337Mw
    public final InterfaceFutureC8790yJ0 b(TotalCaptureResult totalCaptureResult) {
        Integer num;
        Integer num2;
        C5196jw0 f = OJ2.f(Boolean.TRUE);
        if (totalCaptureResult == null || (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) == null) {
            return f;
        }
        int intValue = num.intValue();
        if ((intValue == 1 || intValue == 2) && (num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE)) != null && num2.intValue() == 0) {
            this.b = true;
            C0739Hc0 c0739Hc0 = this.a.T;
            if (c0739Hc0.b) {
                C5207jz c5207jz = new C5207jz();
                c5207jz.c = c0739Hc0.c;
                c5207jz.f = true;
                C0120Bd1 g = C0120Bd1.g();
                g.p(C2377Ww.D(CaptureRequest.CONTROL_AF_TRIGGER), 1);
                c5207jz.c(new C4804iM1(C7411sn1.e(g), 17));
                c5207jz.b(new C1130Kw());
                c0739Hc0.a.p(Collections.singletonList(c5207jz.d()));
            }
        }
        return f;
    }

    @Override // defpackage.InterfaceC1337Mw
    public final void c() {
        if (this.b) {
            this.a.T.a(true, false);
        }
    }
}
