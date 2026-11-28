package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseArray;
import androidx.camera.camera2.Camera2Config$DefaultProvider;
import androidx.camera.core.impl.MetadataHolderService;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;

/* renamed from: Gy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0722Gy {
    public static final Object l = new Object();
    public static final SparseArray m = new SparseArray();
    public final C5954my a = new C5954my(0);
    public final Object b = new Object();
    public final C0826Hy c;
    public final Executor d;
    public final Handler e;
    public C6402ol f;
    public C4275gF2 g;
    public C2585Yw h;
    public Context i;
    public final C2477Xv j;
    public int k;

    /* JADX WARN: Removed duplicated region for block: B:72:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0722Gy(Context context) {
        Camera2Config$DefaultProvider camera2Config$DefaultProvider;
        Object obj;
        Object obj2;
        C2477Xv b;
        String string;
        boolean z = true;
        this.k = 1;
        p13.b(context);
        try {
            Context a = p13.a(context);
            Bundle bundle = a.getPackageManager().getServiceInfo(new ComponentName(a, (Class<?>) MetadataHolderService.class), 640).metaData;
            string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException unused) {
        }
        if (string != null) {
            camera2Config$DefaultProvider = (Camera2Config$DefaultProvider) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
            if (camera2Config$DefaultProvider != null) {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
            C0826Hy cameraXConfig = camera2Config$DefaultProvider.getCameraXConfig();
            this.c = cameraXConfig;
            C2641Zk c2641Zk = C0826Hy.R;
            C7411sn1 c7411sn1 = cameraXConfig.N;
            c7411sn1.getClass();
            try {
                obj = c7411sn1.h(c2641Zk);
            } catch (IllegalArgumentException unused2) {
                obj = null;
            }
            Executor executor = (Executor) obj;
            C0826Hy c0826Hy = this.c;
            C2641Zk c2641Zk2 = C0826Hy.S;
            C7411sn1 c7411sn12 = c0826Hy.N;
            c7411sn12.getClass();
            try {
                obj2 = c7411sn12.h(c2641Zk2);
            } catch (IllegalArgumentException unused3) {
                obj2 = null;
            }
            Handler handler = (Handler) obj2;
            this.d = executor == null ? new ExecutorC0718Gx() : executor;
            if (handler == null) {
                HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
                handlerThread.start();
                this.e = DT2.b(handlerThread.getLooper());
            } else {
                this.e = handler;
            }
            Integer num = (Integer) this.c.d(C0826Hy.T, null);
            synchronized (l) {
                try {
                    if (num != null) {
                        AbstractC9082zT2.f(num.intValue(), 3, 6, "minLogLevel");
                        SparseArray sparseArray = m;
                        sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? ((Integer) sparseArray.get(num.intValue())).intValue() + 1 : 1));
                        if (sparseArray.size() == 0) {
                            YZ2.a = 3;
                        } else if (sparseArray.get(3) != null) {
                            YZ2.a = 3;
                        } else if (sparseArray.get(4) != null) {
                            YZ2.a = 4;
                        } else if (sparseArray.get(5) != null) {
                            YZ2.a = 5;
                        } else if (sparseArray.get(6) != null) {
                            YZ2.a = 6;
                        }
                    }
                } finally {
                }
            }
            synchronized (this.b) {
                if (this.k != 1) {
                    z = false;
                }
                AbstractC9082zT2.h("CameraX.initInternal() should only be called once per instance", z);
                this.k = 2;
                b = AbstractC4853iY2.b(new C0922Iw(1, this, context));
            }
            this.j = b;
            return;
        }
        camera2Config$DefaultProvider = null;
        if (camera2Config$DefaultProvider != null) {
        }
    }

    public final void a() {
        synchronized (this.b) {
            this.k = 4;
        }
    }
}
