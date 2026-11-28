package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.util.ArrayMap;
import android.util.Range;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;

/* renamed from: Dw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0402Dw {
    public static final C0402Dw a = new Object();

    public void a(InterfaceC6683ps2 interfaceC6683ps2, C5207jz c5207jz) {
        C5458kz c5458kz = (C5458kz) interfaceC6683ps2.d(InterfaceC6683ps2.D, null);
        InterfaceC5814mP interfaceC5814mP = C7411sn1.P;
        C2641Zk c2641Zk = C5458kz.i;
        HashSet hashSet = new HashSet();
        C0120Bd1 g = C0120Bd1.g();
        Range range = C1086Kl.e;
        ArrayList arrayList = new ArrayList();
        C1679Qd1 a2 = C1679Qd1.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        C7411sn1 e = C7411sn1.e(g);
        ArrayList arrayList3 = new ArrayList(arrayList);
        C8380wf2 c8380wf2 = C8380wf2.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = a2.a;
        for (String str : map.keySet()) {
            arrayMap.put(str, map.get(str));
        }
        C8380wf2 c8380wf22 = new C8380wf2(arrayMap);
        int i = -1;
        new C5458kz(arrayList2, e, -1, range, arrayList3, false, c8380wf22, null);
        if (c5458kz != null) {
            c5207jz.a(c5458kz.e);
            i = c5458kz.c;
            interfaceC5814mP = c5458kz.b;
        }
        c5207jz.b = C0120Bd1.m(interfaceC5814mP);
        c5207jz.c = ((Integer) interfaceC6683ps2.d(C2377Ww.V, Integer.valueOf(i))).intValue();
        c5207jz.b(new C4956iz((CameraCaptureSession.CaptureCallback) interfaceC6683ps2.d(C2377Ww.Z, new CameraCaptureSession.CaptureCallback())));
        c5207jz.c(new C4804iM1(C7411sn1.e(C2273Vw.c(interfaceC6683ps2).b), 17));
    }
}
