package defpackage;

import java.util.List;

/* renamed from: bY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3095bY implements InterfaceC8286wI0 {
    public final /* synthetic */ boolean N;
    public final /* synthetic */ List O;
    public final /* synthetic */ C1995Te1 P;

    public C3095bY(C1995Te1 c1995Te1, C6986r52 c6986r52, boolean z) {
        this.N = z;
        this.O = c6986r52;
        this.P = c1995Te1;
    }

    @Override // defpackage.InterfaceC8286wI0
    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        boolean z = this.N;
        C1995Te1 c1995Te1 = this.P;
        List list = this.O;
        if (z && !list.contains(c1995Te1)) {
            list.add(c1995Te1);
        }
        if (enumC5787mI0 == EnumC5787mI0.ON_START && !list.contains(c1995Te1)) {
            list.add(c1995Te1);
        }
        if (enumC5787mI0 == EnumC5787mI0.ON_STOP) {
            list.remove(c1995Te1);
        }
    }
}
