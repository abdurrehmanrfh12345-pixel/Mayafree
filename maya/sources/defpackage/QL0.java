package defpackage;

import android.os.SystemClock;
import java.util.List;

/* loaded from: classes.dex */
public final class QL0 {
    public final C2035To1 b;
    public volatile String d;
    public volatile long e;
    public volatile byte[] f;
    public volatile long g;
    public final Object a = new Object();
    public volatile List c = H30.N;
    public final M92 h = AbstractC8066vP2.b(new SL0(EnumC1931So1.N, 1, 0.0f));

    public QL0(boolean z) {
        this.b = new C2035To1(SystemClock.elapsedRealtime(), z);
    }

    public final void a() {
        C2035To1 c2035To1 = this.b;
        SL0 sl0 = new SL0(c2035To1.d, c2035To1.e, c2035To1.f);
        M92 m92 = this.h;
        m92.getClass();
        m92.j(null, sl0);
    }
}
