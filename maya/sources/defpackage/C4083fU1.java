package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;

/* renamed from: fU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4083fU1 extends AbstractC3832eU1 {
    /* JADX WARN: Type inference failed for: r1v5, types: [eU1, fU1] */
    public static C4083fU1 e(InterfaceC6683ps2 interfaceC6683ps2, Size size) {
        int i = 17;
        if (((C2481Xw) interfaceC6683ps2.d(InterfaceC6683ps2.E, null)) == null) {
            throw new IllegalStateException("Implementation is missing option unpacker for " + ((String) interfaceC6683ps2.d(InterfaceC5134jg2.z, interfaceC6683ps2.toString())));
        }
        ?? abstractC3832eU1 = new AbstractC3832eU1();
        C4836iU1 c4836iU1 = (C4836iU1) interfaceC6683ps2.d(InterfaceC6683ps2.C, null);
        InterfaceC5814mP interfaceC5814mP = C7411sn1.P;
        int i2 = C4836iU1.a().f.c;
        ArrayList arrayList = abstractC3832eU1.d;
        ArrayList arrayList2 = abstractC3832eU1.c;
        C5207jz c5207jz = abstractC3832eU1.b;
        if (c4836iU1 != null) {
            C5458kz c5458kz = c4836iU1.f;
            i2 = c5458kz.c;
            for (CameraDevice.StateCallback stateCallback : c4836iU1.b) {
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback2 : c4836iU1.c) {
                if (!arrayList.contains(stateCallback2)) {
                    arrayList.add(stateCallback2);
                }
            }
            c5207jz.a(c5458kz.e);
            interfaceC5814mP = c5458kz.b;
        }
        c5207jz.getClass();
        c5207jz.b = C0120Bd1.m(interfaceC5814mP);
        if (interfaceC6683ps2 instanceof C2758aC1) {
            Rational rational = AbstractC3510dC1.a;
            if (((C3760eC1) MX.a.b(C3760eC1.class)) != null) {
                if (!AbstractC3510dC1.a.equals(new Rational(size.getWidth(), size.getHeight()))) {
                    C0120Bd1 g = C0120Bd1.g();
                    g.p(C2377Ww.D(CaptureRequest.TONEMAP_MODE), 2);
                    c5207jz.c(new C4804iM1(C7411sn1.e(g), i));
                }
            }
        }
        c5207jz.c = ((Integer) interfaceC6683ps2.d(C2377Ww.V, Integer.valueOf(i2))).intValue();
        CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) interfaceC6683ps2.d(C2377Ww.X, new CameraDevice.StateCallback());
        if (!arrayList2.contains(stateCallback3)) {
            arrayList2.add(stateCallback3);
        }
        CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) interfaceC6683ps2.d(C2377Ww.Y, new CameraCaptureSession.StateCallback());
        if (!arrayList.contains(stateCallback4)) {
            arrayList.add(stateCallback4);
        }
        C4956iz c4956iz = new C4956iz((CameraCaptureSession.CaptureCallback) interfaceC6683ps2.d(C2377Ww.Z, new CameraCaptureSession.CaptureCallback()));
        c5207jz.b(c4956iz);
        ArrayList arrayList3 = abstractC3832eU1.f;
        if (!arrayList3.contains(c4956iz)) {
            arrayList3.add(c4956iz);
        }
        C0120Bd1 g2 = C0120Bd1.g();
        C2641Zk c2641Zk = C2377Ww.a0;
        g2.p(c2641Zk, (C0510Ex) interfaceC6683ps2.d(c2641Zk, C0510Ex.a()));
        C2641Zk c2641Zk2 = C2377Ww.c0;
        g2.p(c2641Zk2, (String) interfaceC6683ps2.d(c2641Zk2, null));
        C2641Zk c2641Zk3 = C2377Ww.W;
        Long l = (Long) interfaceC6683ps2.d(c2641Zk3, -1L);
        l.getClass();
        g2.p(c2641Zk3, l);
        c5207jz.c(g2);
        c5207jz.c(new C4804iM1(C7411sn1.e(C2273Vw.c(interfaceC6683ps2).b), i));
        return abstractC3832eU1;
    }

    public final void a(InterfaceC4334gU1 interfaceC4334gU1) {
        this.e.add(interfaceC4334gU1);
    }

    public final void b(InterfaceC5814mP interfaceC5814mP) {
        this.b.c(interfaceC5814mP);
    }

    public final void c(AbstractC4842iW abstractC4842iW, V10 v10) {
        C6484p5 a = C0774Hl.a(abstractC4842iW);
        if (v10 == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        a.f = v10;
        this.a.add(a.h());
        this.b.a.add(abstractC4842iW);
    }

    public final C4836iU1 d() {
        return new C4836iU1(new ArrayList(this.a), new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.f), new ArrayList(this.e), this.b.d(), this.g);
    }
}
