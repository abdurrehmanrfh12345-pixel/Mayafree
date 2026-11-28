package defpackage;

/* renamed from: et0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3931et0 implements InterfaceC6683ps2, InterfaceC4186fu0, InterfaceC1039Jz0 {
    public static final C2641Zk O;
    public static final C2641Zk P;
    public static final C2641Zk Q;
    public static final C2641Zk R;
    public static final C2641Zk S;
    public static final C2641Zk T;
    public static final C2641Zk U;
    public static final C2641Zk V;
    public final C7411sn1 N;

    static {
        Class cls = Integer.TYPE;
        O = new C2641Zk(null, "camerax.core.imageCapture.captureMode", cls);
        P = new C2641Zk(null, "camerax.core.imageCapture.flashMode", cls);
        Q = new C2641Zk(null, "camerax.core.imageCapture.captureBundle", C4707hz.class);
        R = new C2641Zk(null, "camerax.core.imageCapture.bufferFormat", Integer.class);
        S = new C2641Zk(null, "camerax.core.imageCapture.imageReaderProxyProvider", InterfaceC7938uu0.class);
        T = new C2641Zk(null, "camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        U = new C2641Zk(null, "camerax.core.imageCapture.flashType", cls);
        V = new C2641Zk(null, "camerax.core.imageCapture.jpegCompressionQuality", cls);
    }

    public C3931et0(C7411sn1 c7411sn1) {
        this.N = c7411sn1;
    }

    @Override // defpackage.JE1
    public final InterfaceC5814mP c() {
        return this.N;
    }

    @Override // defpackage.InterfaceC3684du0
    public final int n() {
        return ((Integer) h(InterfaceC3684du0.j)).intValue();
    }
}
