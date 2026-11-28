package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: zx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C9199zx extends M0 {
    public void d(C5836mU1 c5836mU1) {
        CameraDevice cameraDevice = (CameraDevice) this.a;
        cameraDevice.getClass();
        InterfaceC5586lU1 interfaceC5586lU1 = c5836mU1.a;
        interfaceC5586lU1.c().getClass();
        List d = interfaceC5586lU1.d();
        if (d == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (interfaceC5586lU1.f() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        cameraDevice.getId();
        Iterator it = d.iterator();
        while (it.hasNext()) {
            ((C9165zo1) it.next()).a.d();
        }
        InterfaceC5586lU1 interfaceC5586lU12 = c5836mU1.a;
        C5700lx c5700lx = new C5700lx(interfaceC5586lU12.f(), interfaceC5586lU12.c());
        List d2 = interfaceC5586lU12.d();
        C0198Bx c0198Bx = (C0198Bx) this.b;
        c0198Bx.getClass();
        C6451ox0 e = interfaceC5586lU12.e();
        Handler handler = c0198Bx.a;
        try {
            if (e != null) {
                InputConfiguration inputConfiguration = e.a.a;
                inputConfiguration.getClass();
                cameraDevice.createReprocessableCaptureSessionByConfigurations(inputConfiguration, C5836mU1.a(d2), c5700lx, handler);
            } else {
                if (interfaceC5586lU12.b() != 1) {
                    cameraDevice.createCaptureSessionByOutputConfigurations(C5836mU1.a(d2), c5700lx, handler);
                    return;
                }
                ArrayList arrayList = new ArrayList(d2.size());
                Iterator it2 = d2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((C9165zo1) it2.next()).a.e());
                }
                cameraDevice.createConstrainedHighSpeedCaptureSession(arrayList, c5700lx, handler);
            }
        } catch (CameraAccessException e2) {
            throw new C2944ax(e2);
        }
    }
}
