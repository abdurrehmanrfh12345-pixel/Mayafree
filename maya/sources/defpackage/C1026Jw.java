package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Jw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1026Jw implements InterfaceC1337Mw {
    public final /* synthetic */ C1233Lw a;

    public C1026Jw(C1233Lw c1233Lw) {
        this.a = c1233Lw;
    }

    @Override // defpackage.InterfaceC1337Mw
    public final boolean a() {
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1337Mw) it.next()).a()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC1337Mw
    public final InterfaceFutureC8790yJ0 b(TotalCaptureResult totalCaptureResult) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1337Mw) it.next()).b(totalCaptureResult));
        }
        C6041nJ0 b = OJ2.b(arrayList);
        C0574Fn c0574Fn = new C0574Fn(2);
        return OJ2.j(b, new C0123Be0(c0574Fn, 1), AbstractC7102rY2.k());
    }

    @Override // defpackage.InterfaceC1337Mw
    public final void c() {
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            ((InterfaceC1337Mw) it.next()).c();
        }
    }
}
