package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* renamed from: Cx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0302Cx extends CameraDevice.StateCallback {
    public final /* synthetic */ int a;
    public final Object b;

    public C0302Cx(C4911in1 c4911in1) {
        this.a = 1;
        this.b = c4911in1;
    }

    private final void c(CameraDevice cameraDevice) {
    }

    public void a() {
        ArrayList l;
        synchronized (((C4911in1) this.b).b) {
            l = ((C4911in1) this.b).l();
            ((LinkedHashSet) ((C4911in1) this.b).e).clear();
            ((LinkedHashSet) ((C4911in1) this.b).c).clear();
            ((LinkedHashSet) ((C4911in1) this.b).d).clear();
        }
        Iterator it = l.iterator();
        while (it.hasNext()) {
            ((C8626xe2) it.next()).m();
        }
    }

    public void b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (((C4911in1) this.b).b) {
            linkedHashSet.addAll((LinkedHashSet) ((C4911in1) this.b).e);
            linkedHashSet.addAll((LinkedHashSet) ((C4911in1) this.b).c);
        }
        ((Executor) ((C4911in1) this.b).a).execute(new Q9(linkedHashSet, 12));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onClosed(cameraDevice);
                }
                return;
            default:
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onDisconnected(cameraDevice);
                }
                return;
            default:
                b();
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onError(cameraDevice, i);
                }
                return;
            default:
                b();
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onOpened(cameraDevice);
                }
                return;
            default:
                return;
        }
    }

    public C0302Cx(ArrayList arrayList) {
        this.a = 0;
        this.b = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CameraDevice.StateCallback stateCallback = (CameraDevice.StateCallback) it.next();
            if (!(stateCallback instanceof C0406Dx)) {
                ((ArrayList) this.b).add(stateCallback);
            }
        }
    }
}
