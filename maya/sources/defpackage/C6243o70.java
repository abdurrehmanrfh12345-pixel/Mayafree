package defpackage;

import android.os.SystemClock;

/* renamed from: o70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6243o70 implements InterfaceC8849yY {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C6458oz b;
    public final /* synthetic */ C2737a70 c;

    public C6243o70(boolean z, C6458oz c6458oz, C2737a70 c2737a70) {
        this.a = z;
        this.b = c6458oz;
        this.c = c2737a70;
    }

    @Override // defpackage.InterfaceC8849yY
    public final void a() {
        M92 m92 = AbstractC2988b70.a;
        AbstractC2988b70.b = false;
        if (!this.a || ((C8707xz) this.b.h.getValue()).f == EnumC2343Wn1.N) {
            return;
        }
        M92 m922 = AbstractC2988b70.c;
        Z60 z60 = Z60.Q;
        C2737a70 c2737a70 = this.c;
        Y60 y60 = new Y60(z60, c2737a70.b, c2737a70.c, SystemClock.elapsedRealtime());
        m922.getClass();
        m922.j(null, y60);
    }
}
