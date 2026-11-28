package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* renamed from: tz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7707tz {
    public C9126ze2 e;
    public C8626xe2 f;
    public C4836iU1 g;
    public int l;
    public C2477Xv m;
    public C2165Uv n;
    public final C4804iM1 r;
    public final Object a = new Object();
    public final ArrayList b = new ArrayList();
    public final C7207rz c = new CameraCaptureSession.CaptureCallback();
    public C7411sn1 h = C7411sn1.P;
    public C0510Ex i = C0510Ex.a();
    public final HashMap j = new HashMap();
    public List k = Collections.emptyList();
    public Map o = new HashMap();
    public final C8655xm p = new C8655xm(5);
    public final C8655xm q = new C8655xm(7);
    public final C7457sz d = new C7457sz(this);

    /* JADX WARN: Type inference failed for: r0v2, types: [android.hardware.camera2.CameraCaptureSession$CaptureCallback, rz] */
    public C7707tz(C4804iM1 c4804iM1) {
        this.l = 1;
        this.l = 2;
        this.r = c4804iM1;
    }

    public static C0194Bw a(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        CameraCaptureSession.CaptureCallback c0194Bw;
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC3195bx abstractC3195bx = (AbstractC3195bx) it.next();
            if (abstractC3195bx == null) {
                c0194Bw = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                if (abstractC3195bx instanceof C4956iz) {
                    arrayList2.add(((C4956iz) abstractC3195bx).a);
                } else {
                    arrayList2.add(new C0194Bw(abstractC3195bx));
                }
                c0194Bw = arrayList2.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList2.get(0) : new C0194Bw(arrayList2);
            }
            arrayList.add(c0194Bw);
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return new C0194Bw(arrayList);
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C9165zo1 c9165zo1 = (C9165zo1) it.next();
            if (!arrayList2.contains(c9165zo1.a.e())) {
                arrayList2.add(c9165zo1.a.e());
                arrayList3.add(c9165zo1);
            }
        }
        return arrayList3;
    }

    public static C0120Bd1 h(ArrayList arrayList) {
        C0120Bd1 g = C0120Bd1.g();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC5814mP interfaceC5814mP = ((C5458kz) it.next()).b;
            for (C2641Zk c2641Zk : interfaceC5814mP.f()) {
                Object obj = null;
                Object d = interfaceC5814mP.d(c2641Zk, null);
                if (g.N.containsKey(c2641Zk)) {
                    try {
                        obj = g.h(c2641Zk);
                    } catch (IllegalArgumentException unused) {
                    }
                    if (!Objects.equals(obj, d)) {
                        String str = c2641Zk.a;
                        Objects.toString(d);
                        Objects.toString(obj);
                    }
                } else {
                    g.p(c2641Zk, d);
                }
            }
        }
        return g;
    }

    public final void b() {
        if (this.l == 8) {
            return;
        }
        this.l = 8;
        this.f = null;
        C2165Uv c2165Uv = this.n;
        if (c2165Uv != null) {
            c2165Uv.b(null);
            this.n = null;
        }
    }

    public final C9165zo1 c(C0774Hl c0774Hl, HashMap hashMap, String str) {
        long j;
        Surface surface = (Surface) hashMap.get(c0774Hl.a);
        AbstractC9082zT2.g(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        C9165zo1 c9165zo1 = new C9165zo1(c0774Hl.d, surface);
        C0164Bo1 c0164Bo1 = c9165zo1.a;
        if (str != null) {
            c0164Bo1.g(str);
        } else {
            c0164Bo1.g(c0774Hl.c);
        }
        List list = c0774Hl.b;
        if (!list.isEmpty()) {
            c0164Bo1.b();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Surface surface2 = (Surface) hashMap.get((AbstractC4842iW) it.next());
                AbstractC9082zT2.g(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                c0164Bo1.a(surface2);
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            C4804iM1 c4804iM1 = this.r;
            c4804iM1.getClass();
            AbstractC9082zT2.h("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", i >= 33);
            DynamicRangeProfiles c = ((Z10) c4804iM1.O).c();
            if (c != null) {
                V10 v10 = c0774Hl.e;
                Long a = W10.a(v10, c);
                if (a != null) {
                    j = a.longValue();
                    c0164Bo1.f(j);
                    return c9165zo1;
                }
                Objects.toString(v10);
            }
        }
        j = 1;
        c0164Bo1.f(j);
        return c9165zo1;
    }

    public final void e(List list) {
        InterfaceC4197fx interfaceC4197fx;
        synchronized (this.a) {
            try {
                if (this.l != 5) {
                    return;
                }
                if (list.isEmpty()) {
                    return;
                }
                try {
                    C5946mw c5946mw = new C5946mw();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        C5458kz c5458kz = (C5458kz) it.next();
                        if (!Collections.unmodifiableList(c5458kz.a).isEmpty()) {
                            Iterator it2 = Collections.unmodifiableList(c5458kz.a).iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    AbstractC4842iW abstractC4842iW = (AbstractC4842iW) it2.next();
                                    if (!this.j.containsKey(abstractC4842iW)) {
                                        Objects.toString(abstractC4842iW);
                                        break;
                                    }
                                } else {
                                    if (c5458kz.c == 2) {
                                        z = true;
                                    }
                                    C5207jz c5207jz = new C5207jz(c5458kz);
                                    if (c5458kz.c == 5 && (interfaceC4197fx = c5458kz.h) != null) {
                                        c5207jz.h = interfaceC4197fx;
                                    }
                                    C4836iU1 c4836iU1 = this.g;
                                    if (c4836iU1 != null) {
                                        c5207jz.c(c4836iU1.f.b);
                                    }
                                    c5207jz.c(this.h);
                                    c5207jz.c(c5458kz.b);
                                    C5458kz d = c5207jz.d();
                                    C8626xe2 c8626xe2 = this.f;
                                    c8626xe2.g.getClass();
                                    CaptureRequest c = AbstractC5102jY2.c(d, ((CameraCaptureSession) ((C6527pF2) c8626xe2.g.O).O).getDevice(), this.j);
                                    if (c == null) {
                                        return;
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    for (AbstractC3195bx abstractC3195bx : c5458kz.e) {
                                        if (abstractC3195bx instanceof C4956iz) {
                                            arrayList2.add(((C4956iz) abstractC3195bx).a);
                                        } else {
                                            arrayList2.add(new C0194Bw(abstractC3195bx));
                                        }
                                    }
                                    c5946mw.a(c, arrayList2);
                                    arrayList.add(c);
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        if (this.p.e(arrayList, z)) {
                            C8626xe2 c8626xe22 = this.f;
                            AbstractC9082zT2.g(c8626xe22.g, "Need to call openCaptureSession before using this API.");
                            ((CameraCaptureSession) ((C6527pF2) c8626xe22.g.O).O).stopRepeating();
                            c5946mw.c = new C6708pz(this);
                        }
                        if (this.q.d(arrayList, z)) {
                            c5946mw.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new C0194Bw(this, 2)));
                        }
                        C8626xe2 c8626xe23 = this.f;
                        AbstractC9082zT2.g(c8626xe23.g, "Need to call openCaptureSession before using this API.");
                        ((C6527pF2) c8626xe23.g.O).a(arrayList, c8626xe23.d, c5946mw);
                    }
                } catch (CameraAccessException e) {
                    e.getMessage();
                    Thread.dumpStack();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000b. Please report as an issue. */
    public final void f(List list) {
        synchronized (this.a) {
            try {
                switch (AbstractC8195vw.C(this.l)) {
                    case 0:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: ".concat(AbstractC6454oy.l(this.l)));
                    case 1:
                    case 2:
                    case 3:
                        this.b.addAll(list);
                        break;
                    case 4:
                        this.b.addAll(list);
                        ArrayList arrayList = this.b;
                        if (!arrayList.isEmpty()) {
                            try {
                                e(arrayList);
                                arrayList.clear();
                            } catch (Throwable th) {
                                arrayList.clear();
                                throw th;
                            }
                        }
                        break;
                    case 5:
                    case 6:
                    case 7:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                }
            } finally {
            }
        }
    }

    public final void g(C4836iU1 c4836iU1) {
        synchronized (this.a) {
            try {
            } catch (Throwable th) {
                throw th;
            }
            if (c4836iU1 == null) {
                return;
            }
            if (this.l != 5) {
                return;
            }
            C5458kz c5458kz = c4836iU1.f;
            if (Collections.unmodifiableList(c5458kz.a).isEmpty()) {
                try {
                    C8626xe2 c8626xe2 = this.f;
                    AbstractC9082zT2.g(c8626xe2.g, "Need to call openCaptureSession before using this API.");
                    ((CameraCaptureSession) ((C6527pF2) c8626xe2.g.O).O).stopRepeating();
                } catch (CameraAccessException e) {
                    e.getMessage();
                    Thread.dumpStack();
                }
                return;
            }
            try {
                C5207jz c5207jz = new C5207jz(c5458kz);
                C0510Ex c0510Ex = this.i;
                c0510Ex.getClass();
                List unmodifiableList = Collections.unmodifiableList(new ArrayList(c0510Ex.a));
                ArrayList arrayList = new ArrayList();
                Iterator it = unmodifiableList.iterator();
                while (it.hasNext()) {
                    AbstractC8232w42.l(it.next());
                    arrayList.add(null);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    AbstractC8232w42.l(it2.next());
                    throw null;
                }
                C0120Bd1 h = h(arrayList2);
                this.h = h;
                c5207jz.c(h);
                C5458kz d = c5207jz.d();
                C8626xe2 c8626xe22 = this.f;
                c8626xe22.g.getClass();
                CaptureRequest c = AbstractC5102jY2.c(d, ((CameraCaptureSession) ((C6527pF2) c8626xe22.g.O).O).getDevice(), this.j);
                if (c == null) {
                    return;
                }
                this.f.n(c, a(c5458kz.e, this.c));
                return;
            } catch (CameraAccessException e2) {
                e2.getMessage();
                Thread.dumpStack();
                return;
            }
            throw th;
        }
    }

    public final InterfaceFutureC8790yJ0 i(C4836iU1 c4836iU1, CameraDevice cameraDevice, C9126ze2 c9126ze2) {
        synchronized (this.a) {
            try {
                if (AbstractC8195vw.C(this.l) != 1) {
                    return new C5196jw0(new IllegalStateException("open() should not allow the state: ".concat(AbstractC6454oy.l(this.l))), 1);
                }
                this.l = 3;
                ArrayList arrayList = new ArrayList(c4836iU1.b());
                this.k = arrayList;
                this.e = c9126ze2;
                C2414Xf0 b = C2414Xf0.b(((C8626xe2) c9126ze2.O).o(arrayList));
                C6958qz c6958qz = new C6958qz(this, c4836iU1, cameraDevice, 0);
                Executor executor = ((C8626xe2) this.e.O).d;
                b.getClass();
                RunnableC3508dC j = OJ2.j(b, c6958qz, executor);
                OJ2.a(j, new CP(this, 16), ((C8626xe2) this.e.O).d);
                return OJ2.g(j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(C4836iU1 c4836iU1) {
        synchronized (this.a) {
            try {
                switch (AbstractC8195vw.C(this.l)) {
                    case 0:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: ".concat(AbstractC6454oy.l(this.l)));
                    case 1:
                    case 2:
                    case 3:
                        this.g = c4836iU1;
                        break;
                    case 4:
                        this.g = c4836iU1;
                        if (c4836iU1 != null) {
                            if (this.j.keySet().containsAll(c4836iU1.b())) {
                                g(this.g);
                                break;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    case 5:
                    case 6:
                    case 7:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } finally {
            }
        }
    }

    public final ArrayList k(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C5458kz c5458kz = (C5458kz) it.next();
            HashSet hashSet = new HashSet();
            C0120Bd1.g();
            Range range = C1086Kl.e;
            ArrayList arrayList3 = new ArrayList();
            C1679Qd1.a();
            hashSet.addAll(c5458kz.a);
            C0120Bd1 m = C0120Bd1.m(c5458kz.b);
            arrayList3.addAll(c5458kz.e);
            ArrayMap arrayMap = new ArrayMap();
            C8380wf2 c8380wf2 = c5458kz.g;
            for (String str : c8380wf2.a.keySet()) {
                arrayMap.put(str, c8380wf2.a.get(str));
            }
            C8380wf2 c8380wf22 = new C8380wf2(arrayMap);
            Iterator it2 = Collections.unmodifiableList(this.g.f.a).iterator();
            while (it2.hasNext()) {
                hashSet.add((AbstractC4842iW) it2.next());
            }
            ArrayList arrayList4 = new ArrayList(hashSet);
            C7411sn1 e = C7411sn1.e(m);
            ArrayList arrayList5 = new ArrayList(arrayList3);
            C8380wf2 c8380wf23 = C8380wf2.b;
            ArrayMap arrayMap2 = new ArrayMap();
            Map map = c8380wf22.a;
            for (String str2 : map.keySet()) {
                arrayMap2.put(str2, map.get(str2));
            }
            C8380wf2 c8380wf24 = new C8380wf2(arrayMap2);
            arrayList2.add(new C5458kz(arrayList4, e, 1, c5458kz.d, arrayList5, c5458kz.f, c8380wf24, null));
        }
        return arrayList2;
    }
}
