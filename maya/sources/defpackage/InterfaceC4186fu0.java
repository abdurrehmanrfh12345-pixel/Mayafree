package defpackage;

import android.util.Size;
import java.util.List;

/* renamed from: fu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC4186fu0 extends JE1 {
    public static final C2641Zk l = new C2641Zk(null, "camerax.core.imageOutput.targetAspectRatio", AbstractC6890qi.class);
    public static final C2641Zk m;
    public static final C2641Zk n;
    public static final C2641Zk o;
    public static final C2641Zk p;
    public static final C2641Zk q;
    public static final C2641Zk r;
    public static final C2641Zk s;
    public static final C2641Zk t;
    public static final C2641Zk u;

    static {
        Class cls = Integer.TYPE;
        m = new C2641Zk(null, "camerax.core.imageOutput.targetRotation", cls);
        n = new C2641Zk(null, "camerax.core.imageOutput.appTargetRotation", cls);
        o = new C2641Zk(null, "camerax.core.imageOutput.mirrorMode", cls);
        p = new C2641Zk(null, "camerax.core.imageOutput.targetResolution", Size.class);
        q = new C2641Zk(null, "camerax.core.imageOutput.defaultResolution", Size.class);
        r = new C2641Zk(null, "camerax.core.imageOutput.maxResolution", Size.class);
        s = new C2641Zk(null, "camerax.core.imageOutput.supportedResolutions", List.class);
        t = new C2641Zk(null, "camerax.core.imageOutput.resolutionSelector", C5546lK1.class);
        u = new C2641Zk(null, "camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    static void s(InterfaceC4186fu0 interfaceC4186fu0) {
        boolean a = interfaceC4186fu0.a(l);
        boolean z = ((Size) interfaceC4186fu0.d(p, null)) != null;
        if (a && z) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (((C5546lK1) interfaceC4186fu0.d(t, null)) != null) {
            if (a || z) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }
}
