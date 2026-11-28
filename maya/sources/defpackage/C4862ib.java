package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.ImageReader;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;

/* renamed from: ib, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4862ib implements InterfaceC7688tu0, InterfaceC2310Wf0 {
    public final /* synthetic */ int N;
    public boolean O;
    public Object P;
    public final Object Q;

    public C4862ib(C6553pM0 c6553pM0, C4275gF2 c4275gF2) {
        this.N = 6;
        this.P = c6553pM0;
        this.Q = c4275gF2;
    }

    public static final void c(C4862ib c4862ib) {
        ((C0640Gd1) c4862ib.P).a();
        int i = 0;
        c4862ib.O = false;
        C2199Vd1 c2199Vd1 = (C2199Vd1) c4862ib.Q;
        int i2 = c2199Vd1.P;
        if (i2 > 0) {
            Object[] objArr = c2199Vd1.N;
            do {
                ((InterfaceC0439Ef0) objArr[i]).a();
                i++;
            } while (i < i2);
        }
        c2199Vd1.h();
    }

    public static final void d(C4862ib c4862ib) {
        C0640Gd1 c0640Gd1 = (C0640Gd1) c4862ib.P;
        Object[] objArr = c0640Gd1.b;
        long[] jArr = c0640Gd1.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            C1882Sc0 c1882Sc0 = (C1882Sc0) objArr[(i << 3) + i3];
                            c1882Sc0.getClass();
                            EnumC1778Rc0 enumC1778Rc0 = (EnumC1778Rc0) ((C0640Gd1) KQ2.h(c1882Sc0).P).e(c1882Sc0);
                            if (enumC1778Rc0 == null) {
                                EX2.f("committing a node that was not updated in the current transaction");
                                throw null;
                            }
                            c1882Sc0.c0 = enumC1778Rc0;
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        c0640Gd1.a();
        c4862ib.O = false;
        ((C2199Vd1) c4862ib.Q).h();
    }

    public static boolean i(V10 v10, V10 v102) {
        AbstractC9082zT2.h("Fully specified range is not actually fully specified.", v102.b());
        int i = v10.a;
        int i2 = v102.a;
        if (i == 2 && i2 == 1) {
            return false;
        }
        if (i != 2 && i != 0 && i != i2) {
            return false;
        }
        int i3 = v10.b;
        return i3 == 0 || i3 == v102.b;
    }

    public static boolean j(V10 v10, V10 v102, HashSet hashSet) {
        if (hashSet.contains(v102)) {
            return i(v10, v102);
        }
        v10.toString();
        v102.toString();
        return false;
    }

    public static V10 n(V10 v10, LinkedHashSet linkedHashSet, HashSet hashSet) {
        if (v10.a == 1) {
            return null;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            V10 v102 = (V10) it.next();
            AbstractC9082zT2.g(v102, "Fully specified DynamicRange cannot be null.");
            AbstractC9082zT2.h("Fully specified DynamicRange must have fully defined encoding.", v102.b());
            if (v102.a != 1 && j(v10, v102, hashSet)) {
                return v102;
            }
        }
        return null;
    }

    public static void w(HashSet hashSet, V10 v10, C4804iM1 c4804iM1) {
        AbstractC9082zT2.h("Cannot update already-empty constraints.", !hashSet.isEmpty());
        Set b = ((Z10) c4804iM1.O).b(v10);
        if (b.isEmpty()) {
            return;
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet.retainAll(b);
        if (hashSet.isEmpty()) {
            throw new IllegalArgumentException("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  " + v10 + "\nConstraints:\n  " + TextUtils.join("\n  ", b) + "\nExisting constraints:\n  " + TextUtils.join("\n  ", hashSet2));
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public int a() {
        int height;
        synchronized (this.Q) {
            height = ((ImageReader) this.P).getHeight();
        }
        return height;
    }

    @Override // defpackage.InterfaceC7688tu0
    public int b() {
        int width;
        synchronized (this.Q) {
            width = ((ImageReader) this.P).getWidth();
        }
        return width;
    }

    @Override // defpackage.InterfaceC7688tu0
    public void close() {
        synchronized (this.Q) {
            ((ImageReader) this.P).close();
        }
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void e(Object obj) {
        int i;
        switch (this.N) {
            case 1:
                ArrayList arrayList = new ArrayList((List) obj);
                if (this.O) {
                    arrayList.removeAll(Collections.singleton(null));
                }
                ((C2165Uv) this.P).b(arrayList);
                ((ScheduledFuture) this.Q).cancel(true);
                return;
            default:
                C0397Du2 c0397Du2 = (C0397Du2) this.Q;
                if (((InterfaceFutureC8790yJ0) this.P) != c0397Du2.q || (i = c0397Du2.s) == 3) {
                    return;
                }
                int i2 = this.O ? 1 : 2;
                if (i2 != i) {
                    c0397Du2.s = i2;
                    c0397Du2.H().f(i2);
                    return;
                }
                return;
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public Surface f() {
        Surface surface;
        synchronized (this.Q) {
            surface = ((ImageReader) this.P).getSurface();
        }
        return surface;
    }

    public boolean g(long j) {
        Object obj;
        List list = (List) ((C4275gF2) this.Q).O;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (NA1.a(((QA1) obj).a, j)) {
                break;
            }
            i++;
        }
        QA1 qa1 = (QA1) obj;
        if (qa1 != null) {
            return qa1.h;
        }
        return false;
    }

    public void h(UD0 ud0) {
        if (!ud0.E()) {
            EX2.e("DepthSortedSet.add called on an unattached node");
            throw null;
        }
        if (this.O) {
            InterfaceC6021nE0 interfaceC6021nE0 = (InterfaceC6021nE0) this.P;
            Integer num = (Integer) ((Map) interfaceC6021nE0.getValue()).get(ud0);
            if (num == null) {
                ((Map) interfaceC6021nE0.getValue()).put(ud0, Integer.valueOf(ud0.X));
            } else {
                if (num.intValue() != ud0.X) {
                    EX2.e("invalid node depth");
                    throw null;
                }
            }
        }
        ((C3416cp2) this.Q).add(ud0);
    }

    @Override // defpackage.InterfaceC7688tu0
    public InterfaceC7188ru0 k() {
        Image image;
        synchronized (this.Q) {
            try {
                image = ((ImageReader) this.P).acquireLatestImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                image = null;
            }
            if (image == null) {
                return null;
            }
            return new C4360gb(image);
        }
    }

    public boolean l(UD0 ud0) {
        boolean contains = ((C3416cp2) this.Q).contains(ud0);
        if (!this.O || contains == ((Map) ((InterfaceC6021nE0) this.P).getValue()).containsKey(ud0)) {
            return contains;
        }
        EX2.e("inconsistency in TreeSet");
        throw null;
    }

    @Override // defpackage.InterfaceC7688tu0
    public int m() {
        int imageFormat;
        synchronized (this.Q) {
            imageFormat = ((ImageReader) this.P).getImageFormat();
        }
        return imageFormat;
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void o(Throwable th) {
        switch (this.N) {
            case 1:
                ((C2165Uv) this.P).b(Collections.unmodifiableList(Collections.emptyList()));
                ((ScheduledFuture) this.Q).cancel(true);
                return;
            default:
                boolean z = th instanceof CancellationException;
                return;
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public void p() {
        synchronized (this.Q) {
            this.O = true;
            ((ImageReader) this.P).setOnImageAvailableListener(null, null);
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public void q(final InterfaceC7438su0 interfaceC7438su0, final Executor executor) {
        synchronized (this.Q) {
            this.O = false;
            ((ImageReader) this.P).setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: hb
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    C4862ib c4862ib = C4862ib.this;
                    Executor executor2 = executor;
                    InterfaceC7438su0 interfaceC7438su02 = interfaceC7438su0;
                    synchronized (c4862ib.Q) {
                        try {
                            if (!c4862ib.O) {
                                executor2.execute(new D7(2, c4862ib, interfaceC7438su02));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, AbstractC5565lP0.b());
        }
    }

    public void r() {
        InterfaceC7057rN1 interfaceC7057rN1 = (InterfaceC7057rN1) this.P;
        BI0 f = interfaceC7057rN1.f();
        if (f.d != EnumC6037nI0.O) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        f.a(new VF1(interfaceC7057rN1, 0));
        ((H50) this.Q).d(f);
        this.O = true;
    }

    public void s(Bundle bundle) {
        if (!this.O) {
            r();
        }
        BI0 f = ((InterfaceC7057rN1) this.P).f();
        if (!(!f.d.a(EnumC6037nI0.Q))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + f.d).toString());
        }
        H50 h50 = (H50) this.Q;
        if (!h50.a) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!h50.b)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        h50.e = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        h50.b = true;
    }

    public void t(Bundle bundle) {
        H50 h50 = (H50) this.Q;
        h50.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) h50.e;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        XM1 xm1 = (XM1) h50.d;
        xm1.getClass();
        VM1 vm1 = new VM1(xm1);
        xm1.P.put(vm1, Boolean.FALSE);
        while (vm1.hasNext()) {
            Map.Entry entry = (Map.Entry) vm1.next();
            bundle2.putBundle((String) entry.getKey(), ((InterfaceC6808qN1) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public String toString() {
        switch (this.N) {
            case 2:
                return ((C3416cp2) this.Q).toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public int u() {
        int maxImages;
        synchronized (this.Q) {
            maxImages = ((ImageReader) this.P).getMaxImages();
        }
        return maxImages;
    }

    public boolean v(UD0 ud0) {
        if (!ud0.E()) {
            EX2.e("DepthSortedSet.remove called on an unattached node");
            throw null;
        }
        boolean remove = ((C3416cp2) this.Q).remove(ud0);
        if (this.O) {
            if (!TX2.b((Integer) ((Map) ((InterfaceC6021nE0) this.P).getValue()).remove(ud0), remove ? Integer.valueOf(ud0.X) : null)) {
                EX2.e("invalid node depth");
                throw null;
            }
        }
        return remove;
    }

    @Override // defpackage.InterfaceC7688tu0
    public InterfaceC7188ru0 x() {
        Image image;
        synchronized (this.Q) {
            try {
                image = ((ImageReader) this.P).acquireNextImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                image = null;
            }
            if (image == null) {
                return null;
            }
            return new C4360gb(image);
        }
    }

    public void y(IP2 ip2) {
        synchronized (this.Q) {
            try {
                if (((ArrayDeque) this.P) == null) {
                    this.P = new ArrayDeque();
                }
                ((ArrayDeque) this.P).add(ip2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z(C2966b13 c2966b13) {
        IP2 ip2;
        synchronized (this.Q) {
            if (((ArrayDeque) this.P) != null && !this.O) {
                this.O = true;
                while (true) {
                    synchronized (this.Q) {
                        try {
                            ip2 = (IP2) ((ArrayDeque) this.P).poll();
                            if (ip2 == null) {
                                this.O = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    ip2.a(c2966b13);
                }
            }
        }
    }

    public C4862ib(InterfaceC7057rN1 interfaceC7057rN1) {
        this.N = 7;
        this.P = interfaceC7057rN1;
        this.Q = new H50();
    }

    public C4862ib(int i) {
        this.N = i;
        switch (i) {
            case 4:
                long[] jArr = VN1.a;
                this.P = new C0640Gd1();
                this.Q = new C2199Vd1(new InterfaceC0439Ef0[16]);
                return;
            case 10:
                this.Q = new Object();
                return;
            default:
                this.O = false;
                this.P = AbstractC3102bZ2.d(C3309cP.e0);
                this.Q = new TreeSet(new IT(6));
                return;
        }
    }

    public C4862ib(String str, boolean z, C4138fi0 c4138fi0) {
        this.N = 5;
        this.P = str;
        this.O = z;
        this.Q = c4138fi0;
    }

    public C4862ib(ImageReader imageReader) {
        this.N = 0;
        this.Q = new Object();
        this.O = true;
        this.P = imageReader;
    }

    public C4862ib(C7199rx c7199rx) {
        this.N = 3;
        this.P = c7199rx;
        this.Q = C4804iM1.x(c7199rx);
        int[] iArr = (int[]) c7199rx.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z = false;
        if (iArr != null) {
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (iArr[i] == 18) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.O = z;
    }

    public C4862ib(C2165Uv c2165Uv, ScheduledFuture scheduledFuture) {
        this.N = 1;
        this.O = false;
        this.P = c2165Uv;
        this.Q = scheduledFuture;
    }

    public C4862ib(String str, String str2, boolean z) {
        this.N = 9;
        this.O = z;
        this.P = str;
        this.Q = str2;
    }

    public C4862ib(C0397Du2 c0397Du2, C2477Xv c2477Xv, boolean z) {
        this.N = 8;
        this.Q = c0397Du2;
        this.P = c2477Xv;
        this.O = z;
    }
}
