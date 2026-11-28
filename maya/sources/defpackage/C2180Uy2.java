package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Uy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2180Uy2 {
    public final boolean a;
    public final InterfaceFutureC8790yJ0 c;
    public C2165Uv d;
    public boolean e;
    public final Object b = new Object();
    public final C0194Bw f = new C0194Bw(this, 3);

    public C2180Uy2(C6522pE1 c6522pE1) {
        boolean a = c6522pE1.a(C8207vz.class);
        this.a = a;
        if (a) {
            this.c = AbstractC4853iY2.b(new C0805Hs2(this));
        } else {
            this.c = C5196jw0.P;
        }
    }

    public static C2414Xf0 a(CameraDevice cameraDevice, C5836mU1 c5836mU1, List list, ArrayList arrayList, N2 n2) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C8626xe2) it.next()).k());
        }
        C2414Xf0 b = C2414Xf0.b(OJ2.i(arrayList2));
        C8376we2 c8376we2 = new C8376we2(n2, cameraDevice, c5836mU1, list);
        ExecutorC5600lY k = AbstractC7102rY2.k();
        b.getClass();
        return OJ2.j(b, c8376we2, k);
    }
}
