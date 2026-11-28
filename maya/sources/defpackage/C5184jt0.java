package defpackage;

import android.hardware.camera2.CaptureRequest;

/* renamed from: jt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5184jt0 extends C0402Dw {
    public static final C5184jt0 c = new C5184jt0(new C5435kt0(0));
    public final C5435kt0 b;

    public C5184jt0(C5435kt0 c5435kt0) {
        this.b = c5435kt0;
    }

    @Override // defpackage.C0402Dw
    public final void a(InterfaceC6683ps2 interfaceC6683ps2, C5207jz c5207jz) {
        super.a(interfaceC6683ps2, c5207jz);
        if (!(interfaceC6683ps2 instanceof C3931et0)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        C3931et0 c3931et0 = (C3931et0) interfaceC6683ps2;
        C0120Bd1 g = C0120Bd1.g();
        C2641Zk c2641Zk = C3931et0.O;
        if (c3931et0.a(c2641Zk)) {
            int intValue = ((Integer) c3931et0.h(c2641Zk)).intValue();
            this.b.getClass();
            if (((C5685lt0) MX.a.b(C5685lt0.class)) != null) {
                if (intValue == 0) {
                    CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
                    g.p(C2377Ww.D(key), Boolean.TRUE);
                } else if (intValue == 1) {
                    CaptureRequest.Key key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
                    g.p(C2377Ww.D(key2), Boolean.FALSE);
                }
            }
        }
        c5207jz.c(new C4804iM1(C7411sn1.e(g), 17));
    }
}
