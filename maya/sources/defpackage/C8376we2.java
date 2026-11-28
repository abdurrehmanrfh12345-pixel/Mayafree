package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.List;

/* renamed from: we2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C8376we2 implements InterfaceC2269Vv, InterfaceC0138Bi {
    public final /* synthetic */ C5836mU1 N;
    public final /* synthetic */ List O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ C8376we2(N2 n2, CameraDevice cameraDevice, C5836mU1 c5836mU1, List list) {
        this.P = n2;
        this.Q = cameraDevice;
        this.N = c5836mU1;
        this.O = list;
    }

    @Override // defpackage.InterfaceC0138Bi
    public InterfaceFutureC8790yJ0 apply(Object obj) {
        return C8876ye2.s((C8876ye2) ((N2) this.P).O, (CameraDevice) this.Q, this.N, this.O);
    }

    @Override // defpackage.InterfaceC2269Vv
    public Object p(C2165Uv c2165Uv) {
        String str;
        C8626xe2 c8626xe2 = (C8626xe2) this.P;
        List list = this.O;
        CP cp = (CP) this.Q;
        C5836mU1 c5836mU1 = this.N;
        synchronized (c8626xe2.a) {
            synchronized (c8626xe2.a) {
                c8626xe2.m();
                if (!list.isEmpty()) {
                    int i = 0;
                    do {
                        try {
                            ((AbstractC4842iW) list.get(i)).d();
                            i++;
                        } catch (C4591hW e) {
                            for (int i2 = i - 1; i2 >= 0; i2--) {
                                ((AbstractC4842iW) list.get(i2)).b();
                            }
                            throw e;
                        }
                    } while (i < list.size());
                }
                c8626xe2.k = list;
            }
            AbstractC9082zT2.h("The openCaptureSessionCompleter can only set once!", c8626xe2.i == null);
            c8626xe2.i = c2165Uv;
            ((C9199zx) cp.O).d(c5836mU1);
            str = "openCaptureSession[session=" + c8626xe2 + "]";
        }
        return str;
    }

    public /* synthetic */ C8376we2(C8626xe2 c8626xe2, List list, CP cp, C5836mU1 c5836mU1) {
        this.P = c8626xe2;
        this.O = list;
        this.Q = cp;
        this.N = c5836mU1;
    }
}
