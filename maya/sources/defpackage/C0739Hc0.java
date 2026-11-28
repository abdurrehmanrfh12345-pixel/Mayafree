package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import java.util.Collections;

/* renamed from: Hc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0739Hc0 {
    public static final MeteringRectangle[] i = new MeteringRectangle[0];
    public final C6446ow a;
    public volatile boolean b = false;
    public int c = 1;
    public C0635Gc0 d = null;
    public MeteringRectangle[] e;
    public MeteringRectangle[] f;
    public MeteringRectangle[] g;
    public C2165Uv h;

    public C0739Hc0(C6446ow c6446ow) {
        MeteringRectangle[] meteringRectangleArr = i;
        this.e = meteringRectangleArr;
        this.f = meteringRectangleArr;
        this.g = meteringRectangleArr;
        this.h = null;
        this.a = c6446ow;
    }

    public final void a(boolean z, boolean z2) {
        if (this.b) {
            C5207jz c5207jz = new C5207jz();
            c5207jz.f = true;
            c5207jz.c = this.c;
            C0120Bd1 g = C0120Bd1.g();
            if (z) {
                g.p(C2377Ww.D(CaptureRequest.CONTROL_AF_TRIGGER), 2);
            }
            if (z2) {
                g.p(C2377Ww.D(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 2);
            }
            c5207jz.c(new C4804iM1(C7411sn1.e(g), 17));
            this.a.p(Collections.singletonList(c5207jz.d()));
        }
    }
}
