package defpackage;

import android.util.Range;

/* renamed from: ps2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC6683ps2 extends InterfaceC5134jg2, InterfaceC7682ts2, InterfaceC3684du0 {
    public static final C2641Zk C = new C2641Zk(null, "camerax.core.useCase.defaultSessionConfig", C4836iU1.class);
    public static final C2641Zk D = new C2641Zk(null, "camerax.core.useCase.defaultCaptureConfig", C5458kz.class);
    public static final C2641Zk E = new C2641Zk(null, "camerax.core.useCase.sessionConfigUnpacker", C2481Xw.class);
    public static final C2641Zk F = new C2641Zk(null, "camerax.core.useCase.captureConfigUnpacker", C0402Dw.class);
    public static final C2641Zk G = new C2641Zk(null, "camerax.core.useCase.surfaceOccupancyPriority", Integer.TYPE);
    public static final C2641Zk H = new C2641Zk(null, "camerax.core.useCase.cameraSelector", C6204ny.class);
    public static final C2641Zk I = new C2641Zk(null, "camerax.core.useCase.targetFrameRate", Range.class);
    public static final C2641Zk J;
    public static final C2641Zk K;
    public static final C2641Zk L;

    static {
        Class cls = Boolean.TYPE;
        J = new C2641Zk(null, "camerax.core.useCase.zslDisabled", cls);
        K = new C2641Zk(null, "camerax.core.useCase.highResolutionDisabled", cls);
        L = new C2641Zk(null, "camerax.core.useCase.captureType", EnumC7182rs2.class);
    }

    default EnumC7182rs2 l() {
        return (EnumC7182rs2) h(L);
    }
}
