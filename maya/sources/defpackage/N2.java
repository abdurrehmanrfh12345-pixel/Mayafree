package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.os.SystemClock;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.widget.TextView;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.ScreenCapturePermissionActivity;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes.dex */
public final /* synthetic */ class N2 implements InterfaceC2269Vv, InterfaceC4139fi1, InterfaceC0138Bi, InterfaceC7438su0, InterfaceC1115Ks0, M91, InterfaceC6146nj1, InterfaceC5122jd2 {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;

    public /* synthetic */ N2(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    @Override // defpackage.M91
    public void a(byte[] bArr) {
        LinkedBlockingQueue linkedBlockingQueue = ((C1363Nc1) this.O).B;
        if (linkedBlockingQueue.size() < 50) {
            linkedBlockingQueue.offer(bArr);
        } else {
            linkedBlockingQueue.size();
        }
    }

    @Override // defpackage.InterfaceC0138Bi
    public InterfaceFutureC8790yJ0 apply(Object obj) {
        Object obj2 = this.O;
        switch (this.N) {
            case 7:
                C1233Lw c1233Lw = (C1233Lw) obj2;
                c1233Lw.getClass();
                if (!Boolean.TRUE.equals((Boolean) obj)) {
                    return C5196jw0.P;
                }
                long j = c1233Lw.f;
                C3229c5 c3229c5 = new C3229c5(1);
                Set set = C1753Qw.h;
                C1441Nw c1441Nw = new C1441Nw(j, c3229c5);
                c1233Lw.c.a(c1441Nw);
                return c1441Nw.b;
            case 20:
                return ((C4262gC1) obj2).d.g();
            default:
                return ((C0722Gy) obj2).j;
        }
    }

    @Override // defpackage.InterfaceC5122jd2
    public void b(C1813Rl c1813Rl) {
        for (Map.Entry entry : ((Map) this.O).entrySet()) {
            int i = c1813Rl.b - ((C1605Pl) entry.getKey()).f;
            if (((C1605Pl) entry.getKey()).g) {
                i = -i;
            }
            RectF rectF = AbstractC0373Do2.a;
            ((C2300Wc2) entry.getValue()).g(((i % 360) + 360) % 360, -1);
        }
    }

    @Override // defpackage.InterfaceC7438su0
    public void c(InterfaceC7688tu0 interfaceC7688tu0) {
        switch (this.N) {
            case 9:
                C6484p5 c6484p5 = (C6484p5) this.O;
                c6484p5.getClass();
                try {
                    InterfaceC7188ru0 k = interfaceC7688tu0.k();
                    if (k != null) {
                        c6484p5.u(k);
                    } else {
                        c6484p5.z(new C4182ft0(2, "Failed to acquire latest image", null));
                    }
                    return;
                } catch (IllegalStateException e) {
                    c6484p5.z(new C4182ft0(2, "Failed to acquire latest image", e));
                    return;
                }
            default:
                D91 d91 = (D91) this.O;
                synchronized (d91.N) {
                    d91.P++;
                }
                d91.g(interfaceC7688tu0);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object, UG1] */
    @Override // defpackage.InterfaceC1115Ks0
    public void d(C8335wU1 c8335wU1) {
        Object rk1;
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        RG1 rg1;
        C2035To1 c2035To1;
        String str;
        Object obj;
        Bitmap bitmap4;
        Object obj2;
        switch (this.N) {
            case 11:
                final C5251k90 c5251k90 = (C5251k90) this.O;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (!c5251k90.p && elapsedRealtime - c5251k90.o >= 250) {
                        c5251k90.o = elapsedRealtime;
                        D70 b = D70.m.b(c5251k90.a);
                        if (b != null) {
                            try {
                                rk1 = c8335wU1.A();
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            if (rk1 instanceof RK1) {
                                rk1 = null;
                            }
                            Bitmap bitmap5 = (Bitmap) rk1;
                            if (bitmap5 == null) {
                                bitmap = null;
                            } else {
                                int a = c8335wU1.R.a();
                                if (a == 0) {
                                    bitmap = bitmap5;
                                } else {
                                    int width = bitmap5.getWidth();
                                    int height = bitmap5.getHeight();
                                    Matrix matrix = new Matrix();
                                    matrix.postRotate(a);
                                    Bitmap createBitmap = Bitmap.createBitmap(bitmap5, 0, 0, width, height, matrix, true);
                                    if (createBitmap != bitmap5) {
                                        bitmap5.recycle();
                                    }
                                    bitmap = createBitmap;
                                }
                            }
                            if (bitmap != null) {
                                try {
                                    final ArrayList b2 = D70.b(b, bitmap, c5251k90.n);
                                    c5251k90.q.c(b2);
                                    c5251k90.u++;
                                    final int width2 = bitmap.getWidth();
                                    final int height2 = bitmap.getHeight();
                                    final boolean b3 = TX2.b(c5251k90.m, "front");
                                    C2035To1 c2035To12 = c5251k90.r;
                                    final ?? obj3 = new Object();
                                    Object obj4 = new Object();
                                    if (c2035To12 != null) {
                                        try {
                                            C1827Ro1 d = BQ2.d(c5251k90.s, b2);
                                            if (!d.a() || elapsedRealtime - c5251k90.t <= 1000) {
                                                bitmap3 = bitmap;
                                                rg1 = obj4;
                                                c2035To1 = c2035To12;
                                            } else {
                                                c5251k90.t = elapsedRealtime;
                                                if (b3) {
                                                    int width3 = bitmap.getWidth();
                                                    int height3 = bitmap.getHeight();
                                                    Matrix matrix2 = new Matrix();
                                                    matrix2.preScale(-1.0f, 1.0f);
                                                    obj = obj4;
                                                    Bitmap bitmap6 = bitmap;
                                                    bitmap3 = bitmap;
                                                    c2035To1 = c2035To12;
                                                    try {
                                                        bitmap4 = Bitmap.createBitmap(bitmap6, 0, 0, width3, height3, matrix2, true);
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        bitmap2 = bitmap3;
                                                        bitmap2.recycle();
                                                        throw th;
                                                    }
                                                } else {
                                                    bitmap3 = bitmap;
                                                    obj = obj4;
                                                    c2035To1 = c2035To12;
                                                    bitmap4 = null;
                                                }
                                                C8356wZ2.z(bitmap4 == null ? bitmap3 : bitmap4, 0, 6);
                                                c5251k90.getClass();
                                                rg1 = obj;
                                                if (bitmap4 != null) {
                                                    bitmap4.recycle();
                                                    rg1 = obj;
                                                }
                                            }
                                            synchronized (c2035To1) {
                                                c2035To1.a(d, elapsedRealtime);
                                                EnumC1931So1 enumC1931So1 = c2035To1.d;
                                                int i = c2035To1.e;
                                                int ordinal = enumC1931So1.ordinal();
                                                if (ordinal == 2) {
                                                    str = "Now turn your head to one side";
                                                } else if (ordinal == 3) {
                                                    str = "✓ It's you";
                                                } else if (ordinal == 4) {
                                                    str = "Not recognised";
                                                } else if (ordinal != 5) {
                                                    int C = AbstractC8195vw.C(i);
                                                    str = C != 0 ? C != 1 ? C != 4 ? "Hold still…" : "Looking for the owner…" : "Come a little closer" : "Look at the camera";
                                                } else {
                                                    str = "Couldn't see you clearly";
                                                }
                                                obj3.N = str;
                                                rg1.N = c2035To1.f;
                                            }
                                            obj2 = rg1;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            bitmap3 = bitmap;
                                        }
                                    } else {
                                        bitmap3 = bitmap;
                                        obj2 = obj4;
                                        c2035To1 = c2035To12;
                                    }
                                    final RG1 rg12 = obj2;
                                    final C2035To1 c2035To13 = c2035To1;
                                    bitmap2 = bitmap3;
                                    try {
                                        c5251k90.c.post(new Runnable() { // from class: f90
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                char c;
                                                int i2;
                                                boolean z;
                                                char c2;
                                                C5251k90 c5251k902 = C5251k90.this;
                                                C2035To1 c2035To14 = c2035To13;
                                                RG1 rg13 = rg12;
                                                List<C70> list = b2;
                                                int i3 = width2;
                                                int i4 = height2;
                                                boolean z2 = b3;
                                                UG1 ug1 = obj3;
                                                if (c5251k902.p) {
                                                    return;
                                                }
                                                C3246c90 c3246c90 = c5251k902.f;
                                                if (c3246c90 != null) {
                                                    c3246c90.setProgress(c2035To14 != null ? rg13.N : BU2.h(c5251k902.q.d() / 3, 1.0f));
                                                }
                                                C3246c90 c3246c902 = c5251k902.f;
                                                if (c3246c902 != null) {
                                                    ArrayList arrayList = new ArrayList(UK.t(list, 10));
                                                    for (C70 c70 : list) {
                                                        A70 a70 = c70.a;
                                                        float f = a70.b;
                                                        float f2 = a70.c;
                                                        RectF rectF = new RectF(f, f2, a70.d + f, a70.e + f2);
                                                        float[] fArr = c70.a.f;
                                                        String g = C5251k90.g(c70);
                                                        int ordinal2 = c70.b.a.ordinal();
                                                        if (ordinal2 == 0) {
                                                            c = 3;
                                                            i2 = -13315175;
                                                        } else if (ordinal2 == 1) {
                                                            c = 3;
                                                            i2 = -278748;
                                                        } else if (ordinal2 != 2) {
                                                            c = 3;
                                                            if (ordinal2 != 3) {
                                                                throw new RuntimeException();
                                                            }
                                                            i2 = -7035976;
                                                        } else {
                                                            c = 3;
                                                            i2 = -495247;
                                                        }
                                                        int i5 = i2;
                                                        if (c70.b.a == M80.N) {
                                                            c2 = c;
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                            c2 = c;
                                                        }
                                                        arrayList.add(new C2996b90(rectF, fArr, g, i5, z));
                                                    }
                                                    c3246c902.N = arrayList;
                                                    if (i3 < 1) {
                                                        i3 = 1;
                                                    }
                                                    c3246c902.P = i3;
                                                    if (i4 < 1) {
                                                        i4 = 1;
                                                    }
                                                    c3246c902.Q = i4;
                                                    c3246c902.R = z2;
                                                    c3246c902.invalidate();
                                                }
                                                TextView textView = c5251k902.g;
                                                if (textView == null) {
                                                    return;
                                                }
                                                String str2 = (String) ug1.N;
                                                if (str2 == null) {
                                                    str2 = list.isEmpty() ? "Looking…" : "Scanning…";
                                                }
                                                textView.setText(str2);
                                            }
                                        });
                                        bitmap2.recycle();
                                    } catch (Throwable th4) {
                                        th = th4;
                                        bitmap2.recycle();
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    bitmap2 = bitmap;
                                }
                            }
                        }
                        c8335wU1.close();
                        return;
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
                return;
            default:
                ((InterfaceC1115Ks0) this.O).d(c8335wU1);
                return;
        }
    }

    public Object e(CameraCharacteristics.Key key) {
        return ((C7199rx) this.O).a(key);
    }

    public void f(Object obj) {
        boolean z = false;
        switch (this.N) {
            case 0:
                ((InterfaceC0543Ff0) ((J92) this.O).getValue()).l(obj);
                return;
            case 2:
                G2 g2 = (G2) obj;
                BrowserActivity browserActivity = (BrowserActivity) this.O;
                ValueCallback valueCallback = browserActivity.m0;
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(g2.N, g2.O));
                }
                browserActivity.m0 = null;
                return;
            case 15:
                C1310Mp0 c1310Mp0 = MainActivity.k0;
                if (TX2.b(((Map) obj).get("android.permission.RECORD_AUDIO"), Boolean.TRUE)) {
                    MainActivity mainActivity = (MainActivity) this.O;
                    mainActivity.getClass();
                    KX2.d(AbstractC7356sZ2.b(mainActivity), null, 0, new C4815iP0(mainActivity, null), 3);
                    return;
                }
                return;
            default:
                ScreenCapturePermissionActivity screenCapturePermissionActivity = (ScreenCapturePermissionActivity) this.O;
                G2 g22 = (G2) obj;
                int i = ScreenCapturePermissionActivity.i0;
                if (g22.N == -1 && g22.O != null) {
                    z = true;
                }
                BD1.a.c(System.currentTimeMillis(), z ? EnumC8267wD1.Q : EnumC8267wD1.R, EnumC8267wD1.O, EnumC8267wD1.P);
                if (z) {
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    MayaForegroundService.Z6 = g22.O;
                    C3160bo0.E(screenCapturePermissionActivity, new Intent(screenCapturePermissionActivity, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.START_SCREEN_SHARE"));
                }
                screenCapturePermissionActivity.finish();
                return;
        }
    }

    public void g(int i, byte[] bArr) {
        ((ByteBuffer) this.O).put(bArr, 0, i);
    }

    @Override // defpackage.InterfaceC6146nj1
    public void i(C2966b13 c2966b13) {
        ((InterfaceC7188ru0) this.O).close();
    }

    @Override // defpackage.InterfaceC4139fi1
    public void n(Object obj) {
        ((C9195zw) this.O).h(obj);
    }

    @Override // defpackage.InterfaceC2269Vv
    public Object p(C2165Uv c2165Uv) {
        switch (this.N) {
            case 1:
                C4392gj c4392gj = (C4392gj) this.O;
                c4392gj.a.execute(new D7(6, c4392gj, c2165Uv));
                return "AudioSource-release";
            case 3:
                C6446ow c6446ow = (C6446ow) this.O;
                c6446ow.getClass();
                c6446ow.O.execute(new D7(10, c6446ow, c2165Uv));
                return "updateSessionConfigAsync";
            case 6:
                C0506Ew c0506Ew = (C0506Ew) this.O;
                C0739Hc0 c0739Hc0 = c0506Ew.a.T;
                if (c0739Hc0.b) {
                    C5207jz c5207jz = new C5207jz();
                    c5207jz.c = c0739Hc0.c;
                    c5207jz.f = true;
                    C0120Bd1 g = C0120Bd1.g();
                    g.p(C2377Ww.D(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 1);
                    c5207jz.c(new C4804iM1(C7411sn1.e(g), 17));
                    c5207jz.b(new C1130Kw(c2165Uv, 2));
                    c0739Hc0.a.p(Collections.singletonList(c5207jz.d()));
                } else {
                    c2165Uv.c(new Exception("Camera is not active."));
                }
                c0506Ew.b.b = true;
                return "AePreCapture";
            case 8:
                ((C1441Nw) this.O).a = c2165Uv;
                return "waitFor3AResult";
            case 12:
                ExecutorC5600lY k = AbstractC7102rY2.k();
                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = (InterfaceFutureC8790yJ0) this.O;
                OJ2.h(false, interfaceFutureC8790yJ0, c2165Uv, k);
                return "nonCancellationPropagating[" + interfaceFutureC8790yJ0 + "]";
            case TYPE_ENUM_VALUE:
                C4275gF2 c4275gF2 = (C4275gF2) this.O;
                c4275gF2.getClass();
                AbstractC7102rY2.n().execute(new RunnableC4731i40(9, c4275gF2, c2165Uv));
                return c4275gF2 + " [fetch@" + SystemClock.uptimeMillis() + "]";
            case 25:
                C2196Vc2 c2196Vc2 = (C2196Vc2) this.O;
                c2196Vc2.o = c2165Uv;
                return "SettableFuture hashCode: " + c2196Vc2.hashCode();
            case 26:
                ((C3619dd2) this.O).X = c2165Uv;
                return "SurfaceOutputImpl close future complete";
            default:
                ((C9154zl2) this.O).k.set(c2165Uv);
                return "textureViewImpl_waitForNextFrame";
        }
    }
}
