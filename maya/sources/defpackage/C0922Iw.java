package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.view.Surface;
import com.getmaya.android.ui.facelock.WatchmanActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Iw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0922Iw implements InterfaceC2269Vv, InterfaceC7438su0, InterfaceC0138Bi, InterfaceC1115Ks0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;

    public /* synthetic */ C0922Iw(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    @Override // defpackage.InterfaceC0138Bi
    public InterfaceFutureC8790yJ0 apply(Object obj) {
        List list = (List) obj;
        ((C8626xe2) this.O).toString();
        if (list.contains(null)) {
            return new C5196jw0(new C4591hW((AbstractC4842iW) ((List) this.P).get(list.indexOf(null)), "Surface closed"), 1);
        }
        return list.isEmpty() ? new C5196jw0(new IllegalArgumentException("Unable to open capture session without surfaces"), 1) : OJ2.f(list);
    }

    @Override // defpackage.InterfaceC7438su0
    public void c(InterfaceC7688tu0 interfaceC7688tu0) {
        switch (this.N) {
            case 3:
                C7700tx0 c7700tx0 = (C7700tx0) this.O;
                c7700tx0.getClass();
                ((InterfaceC7438su0) this.P).c(c7700tx0);
                return;
            default:
                NM1 nm1 = (NM1) this.O;
                nm1.getClass();
                ((InterfaceC7438su0) this.P).c(nm1);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0112 A[Catch: all -> 0x0102, TRY_ENTER, TryCatch #1 {all -> 0x0102, blocks: (B:23:0x007a, B:24:0x0082, B:27:0x009e, B:28:0x00b9, B:30:0x00bf, B:32:0x00cf, B:34:0x00d5, B:39:0x00e1, B:43:0x00e9, B:49:0x00f0, B:51:0x00fb, B:55:0x0105, B:58:0x0112, B:60:0x011a, B:63:0x013e, B:65:0x0147, B:66:0x014a), top: B:22:0x007a, outer: #0 }] */
    @Override // defpackage.InterfaceC1115Ks0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(C8335wU1 c8335wU1) {
        long elapsedRealtime;
        Object rk1;
        Bitmap createBitmap;
        Object value;
        boolean z;
        DA2 b;
        Bitmap bitmap;
        WatchmanActivity watchmanActivity = (WatchmanActivity) this.O;
        String str = (String) this.P;
        WatchmanActivity watchmanActivity2 = WatchmanActivity.p0;
        try {
            elapsedRealtime = SystemClock.elapsedRealtime();
        } catch (Throwable th) {
            th = th;
            try {
                File file = W5.a;
                W5.c("WATCHMAN frame failed " + th.getClass().getSimpleName());
            } finally {
                c8335wU1.close();
            }
        }
        if (elapsedRealtime - watchmanActivity.l0 >= 1000) {
            watchmanActivity.l0 = elapsedRealtime;
            D70 b2 = D70.m.b(watchmanActivity.getApplicationContext());
            if (b2 != null) {
                try {
                    rk1 = c8335wU1.A();
                } catch (Throwable th2) {
                    rk1 = new RK1(th2);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                Bitmap bitmap2 = (Bitmap) rk1;
                if (bitmap2 == null) {
                    createBitmap = null;
                } else {
                    try {
                        int a = c8335wU1.R.a();
                        if (a == 0) {
                            createBitmap = bitmap2;
                        } else {
                            int width = bitmap2.getWidth();
                            int height = bitmap2.getHeight();
                            Matrix matrix = new Matrix();
                            matrix.postRotate(a);
                            createBitmap = Bitmap.createBitmap(bitmap2, 0, 0, width, height, matrix, true);
                            if (createBitmap != bitmap2) {
                                bitmap2.recycle();
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        File file2 = W5.a;
                        W5.c("WATCHMAN frame failed " + th.getClass().getSimpleName());
                    }
                }
                if (createBitmap != null) {
                    try {
                        ArrayList b3 = D70.b(b2, createBitmap, watchmanActivity.k0);
                        M92 m92 = watchmanActivity.h0;
                        do {
                            value = m92.getValue();
                        } while (!m92.h(value, C8006vA2.a((C8006vA2) value, 0, 0, null, b3.size(), null, 23)));
                        C7996v80 F = C7996v80.b.F(watchmanActivity.getApplicationContext());
                        C4581hT1 c4581hT1 = watchmanActivity.j0;
                        ArrayList arrayList = new ArrayList(UK.t(b3, 10));
                        Iterator it = b3.iterator();
                        while (it.hasNext()) {
                            O80 o80 = ((C70) it.next()).b;
                            M80 m80 = o80.a;
                            N80 n80 = o80.b;
                            String str2 = n80 != null ? n80.a : null;
                            String str3 = n80 != null ? n80.b : null;
                            if (str3 == null) {
                                str3 = "";
                            }
                            String str4 = n80 != null ? n80.c : null;
                            if (str4 == null) {
                                str4 = "";
                            }
                            arrayList.add(new FA2(m80, str2, str3, str4));
                        }
                        if (!F.a.getBoolean("watch_known", false) && !watchmanActivity.o0) {
                            z = false;
                            b = c4581hT1.b(arrayList, elapsedRealtime, z);
                            if (b != null) {
                                if (TX2.b(str, "front")) {
                                    int width2 = createBitmap.getWidth();
                                    int height2 = createBitmap.getHeight();
                                    Matrix matrix2 = new Matrix();
                                    matrix2.preScale(-1.0f, 1.0f);
                                    bitmap = Bitmap.createBitmap(createBitmap, 0, 0, width2, height2, matrix2, true);
                                } else {
                                    bitmap = null;
                                }
                                byte[] z2 = C8356wZ2.z(bitmap == null ? createBitmap : bitmap, 1080, 4);
                                if (bitmap != null) {
                                    bitmap.recycle();
                                }
                                KX2.d(watchmanActivity.i0, null, 0, new C8756yA2(watchmanActivity, b, z2, null), 3);
                            }
                            createBitmap.recycle();
                        }
                        z = true;
                        b = c4581hT1.b(arrayList, elapsedRealtime, z);
                        if (b != null) {
                        }
                        createBitmap.recycle();
                    } catch (Throwable th4) {
                        createBitmap.recycle();
                        throw th4;
                    }
                }
            }
        }
    }

    @Override // defpackage.InterfaceC2269Vv
    public Object p(C2165Uv c2165Uv) {
        switch (this.N) {
            case 0:
                ((C1233Lw) this.O).getClass();
                ((C5207jz) this.P).b(new C1130Kw(c2165Uv, 0));
                return "submitStillCapture";
            case 1:
                C0722Gy c0722Gy = (C0722Gy) this.O;
                Executor executor = c0722Gy.d;
                executor.execute(new RunnableC5199jx(1, SystemClock.elapsedRealtime(), c0722Gy, (Context) this.P, executor, c2165Uv));
                return "CameraX initInternal";
            case 2:
            case 3:
            case 5:
            case 7:
            default:
                ((C0397Du2) this.O).getClass();
                Integer valueOf = Integer.valueOf(c2165Uv.hashCode());
                C4083fU1 c4083fU1 = (C4083fU1) this.P;
                c4083fU1.b.g.a.put("androidx.camera.video.VideoCapture.streamUpdate", valueOf);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                C0085Au2 c0085Au2 = new C0085Au2(atomicBoolean, c2165Uv, c4083fU1);
                c2165Uv.a(new RunnableC3221c3(atomicBoolean, c4083fU1, c0085Au2, 22), AbstractC7102rY2.k());
                c4083fU1.b.b(c0085Au2);
                return String.format("%s[0x%x]", "androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(c2165Uv.hashCode()));
            case 4:
                EC1 ec1 = (EC1) this.O;
                C0722Gy c0722Gy2 = (C0722Gy) this.P;
                synchronized (ec1.a) {
                    C2414Xf0 b = C2414Xf0.b(C5196jw0.P);
                    N2 n2 = new N2(c0722Gy2, 21);
                    ExecutorC5600lY k = AbstractC7102rY2.k();
                    b.getClass();
                    OJ2.a(OJ2.j(b, n2, k), new C6527pF2(c2165Uv, c0722Gy2, false, 11), AbstractC7102rY2.k());
                }
                return "ProcessCameraProvider-initializeCameraX";
            case 6:
                C5373kd2 c5373kd2 = (C5373kd2) this.O;
                c5373kd2.getClass();
                ((AtomicReference) this.P).set(c2165Uv);
                return "SurfaceRequest-surface-recreation(" + c5373kd2.hashCode() + ")";
            case 8:
                C9154zl2 c9154zl2 = (C9154zl2) this.O;
                C5373kd2 c5373kd22 = c9154zl2.h;
                ExecutorC5600lY k2 = AbstractC7102rY2.k();
                C1653Px c1653Px = new C1653Px(c2165Uv, 5);
                Surface surface = (Surface) this.P;
                c5373kd22.b(surface, k2, c1653Px);
                return "provideSurface[request=" + c9154zl2.h + " surface=" + surface + "]";
        }
    }
}
