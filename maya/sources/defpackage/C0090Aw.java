package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: Aw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0090Aw implements InterfaceC0822Hx {
    public final String a;
    public final C7199rx b;
    public final C4804iM1 c;
    public C6446ow e;
    public final C9195zw f;
    public final C6522pE1 h;
    public final C8909yn i;
    public final Object d = new Object();
    public ArrayList g = null;

    public C0090Aw(String str, C4452gy c4452gy) {
        str.getClass();
        this.a = str;
        C7199rx b = c4452gy.b(str);
        this.b = b;
        this.c = new C4804iM1(this, 11);
        this.h = AbstractC6353oY2.b(b);
        this.i = new C8909yn(str);
        this.f = new C9195zw(new C2017Tk(5, null));
    }

    @Override // defpackage.InterfaceC0822Hx
    public final Set a() {
        return ((Z10) C4804iM1.x(this.b).O).a();
    }

    @Override // defpackage.InterfaceC0822Hx
    public final int b() {
        return h(0);
    }

    @Override // defpackage.InterfaceC0822Hx
    public final int c() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.LENS_FACING);
        AbstractC9082zT2.d("Unable to get the lens facing of the camera.", num != null);
        int intValue = num.intValue();
        if (intValue == 0) {
            return 0;
        }
        if (intValue == 1) {
            return 1;
        }
        if (intValue == 2) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC5894mj.i("The given lens facing integer: ", intValue, " can not be recognized."));
    }

    @Override // defpackage.InterfaceC0822Hx
    public final int d() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE);
        num.getClass();
        return num.intValue() != 1 ? 1 : 2;
    }

    @Override // defpackage.InterfaceC0822Hx
    public final String e() {
        return this.a;
    }

    @Override // defpackage.InterfaceC0822Hx
    public final String f() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        return num.intValue() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // defpackage.InterfaceC0822Hx
    public final List g(int i) {
        C1476Oe2 b = this.b.b();
        HashMap hashMap = (HashMap) b.R;
        Size[] sizeArr = null;
        if (!hashMap.containsKey(Integer.valueOf(i))) {
            Size[] a = AbstractC0837Ia2.a((StreamConfigurationMap) ((C2258Vs0) b.O).O, i);
            if (a != null && a.length > 0) {
                a = ((WW) b.P).c(a, i);
            }
            hashMap.put(Integer.valueOf(i), a);
            if (a != null) {
                sizeArr = (Size[]) a.clone();
            }
        } else if (((Size[]) hashMap.get(Integer.valueOf(i))) != null) {
            sizeArr = (Size[]) ((Size[]) hashMap.get(Integer.valueOf(i))).clone();
        }
        return sizeArr != null ? Arrays.asList(sizeArr) : Collections.emptyList();
    }

    @Override // defpackage.InterfaceC0822Hx
    public final int h(int i) {
        Integer num = (Integer) this.b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        num.getClass();
        return AbstractC6103nY2.b(AbstractC6103nY2.c(i), num.intValue(), 1 == c());
    }

    @Override // defpackage.InterfaceC0822Hx
    public final void j(ExecutorC5600lY executorC5600lY, C5696lw c5696lw) {
        synchronized (this.d) {
            try {
                C6446ow c6446ow = this.e;
                if (c6446ow != null) {
                    c6446ow.O.execute(new RunnableC3221c3(c6446ow, executorC5600lY, c5696lw, 4));
                } else {
                    if (this.g == null) {
                        this.g = new ArrayList();
                    }
                    this.g.add(new Pair(c5696lw, executorC5600lY));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC0822Hx
    public final InterfaceC6231o40 k() {
        return this.i;
    }

    @Override // defpackage.InterfaceC0822Hx
    public final C6522pE1 l() {
        return this.h;
    }

    @Override // defpackage.InterfaceC0822Hx
    public final List m(int i) {
        Size[] q = this.b.b().q(i);
        return q != null ? Arrays.asList(q) : Collections.emptyList();
    }

    @Override // defpackage.InterfaceC0822Hx
    public final void n(AbstractC3195bx abstractC3195bx) {
        synchronized (this.d) {
            try {
                C6446ow c6446ow = this.e;
                if (c6446ow != null) {
                    c6446ow.O.execute(new D7(9, c6446ow, abstractC3195bx));
                    return;
                }
                ArrayList arrayList = this.g;
                if (arrayList == null) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Pair) it.next()).first == abstractC3195bx) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(C6446ow c6446ow) {
        synchronized (this.d) {
            try {
                this.e = c6446ow;
                ArrayList arrayList = this.g;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        C6446ow c6446ow2 = this.e;
                        Executor executor = (Executor) pair.second;
                        AbstractC3195bx abstractC3195bx = (AbstractC3195bx) pair.first;
                        c6446ow2.getClass();
                        c6446ow2.O.execute(new RunnableC3221c3(c6446ow2, executor, abstractC3195bx, 4));
                    }
                    this.g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).getClass();
    }
}
