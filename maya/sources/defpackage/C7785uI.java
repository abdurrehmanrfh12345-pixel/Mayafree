package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Range;
import android.view.WindowManager;

/* renamed from: uI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7785uI implements InterfaceC8413wo {
    public boolean N;
    public final Object O;
    public final Object P;
    public Object Q;
    public Object R;
    public Object S;

    public C7785uI(C0559Fj0 c0559Fj0, InterfaceC1469Od interfaceC1469Od, C6374oe c6374oe) {
        this.S = c0559Fj0;
        this.Q = null;
        this.R = null;
        this.N = false;
        this.O = interfaceC1469Od;
        this.P = c6374oe;
    }

    public static final void a(C7785uI c7785uI, boolean z) {
        C6040nJ c6040nJ;
        WindowManager.LayoutParams layoutParams;
        if (c7785uI.N == z || (c6040nJ = (C6040nJ) c7785uI.Q) == null || (layoutParams = (WindowManager.LayoutParams) c7785uI.R) == null) {
            return;
        }
        c7785uI.N = z;
        c6040nJ.setCollapsed(z);
        c7785uI.b(layoutParams, z);
        try {
            ((WindowManager) c7785uI.P).updateViewLayout(c6040nJ, layoutParams);
        } catch (Exception unused) {
        }
    }

    public void b(WindowManager.LayoutParams layoutParams, boolean z) {
        if (!z) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.gravity = 8388659;
            layoutParams.y = 0;
            return;
        }
        Context context = (Context) this.O;
        layoutParams.width = (int) (150 * context.getResources().getDisplayMetrics().density);
        layoutParams.height = (int) (40 * context.getResources().getDisplayMetrics().density);
        layoutParams.gravity = 49;
        layoutParams.y = (int) (38 * context.getResources().getDisplayMetrics().density);
    }

    @Override // defpackage.InterfaceC8413wo
    public void c(C8313wP c8313wP) {
        ((C0559Fj0) this.S).m.post(new RunnableC2622Zf0((Object) this, (Object) c8313wP, false, 18));
    }

    public void d(C8313wP c8313wP) {
        C7284sH2 c7284sH2 = (C7284sH2) ((C0559Fj0) this.S).j.get((C6374oe) this.P);
        if (c7284sH2 != null) {
            c7284sH2.q(c8313wP);
        }
    }

    public C7785uI(Context context) {
        this.O = context;
        this.P = (WindowManager) context.getSystemService("window");
    }

    public C7785uI(C6446ow c6446ow, C7199rx c7199rx) {
        Range range;
        InterfaceC4283gH2 c2501Yb;
        CameraCharacteristics.Key key;
        this.N = false;
        this.S = new C4032fH2(this);
        this.O = c6446ow;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                range = (Range) c7199rx.a(key);
            } catch (AssertionError unused) {
                range = null;
            }
            if (range != null) {
                c2501Yb = new C2501Yb(c7199rx);
                this.R = c2501Yb;
                C0536Fd1 c0536Fd1 = new C0536Fd1(c2501Yb.f(), c2501Yb.l());
                this.P = c0536Fd1;
                c0536Fd1.g();
                this.Q = new OJ0(new C5902ml(c0536Fd1.d(), c0536Fd1.b(), c0536Fd1.c(), c0536Fd1.a()));
                c6446ow.a((C4032fH2) this.S);
            }
        }
        c2501Yb = new CP(c7199rx, 20);
        this.R = c2501Yb;
        C0536Fd1 c0536Fd12 = new C0536Fd1(c2501Yb.f(), c2501Yb.l());
        this.P = c0536Fd12;
        c0536Fd12.g();
        this.Q = new OJ0(new C5902ml(c0536Fd12.d(), c0536Fd12.b(), c0536Fd12.c(), c0536Fd12.a()));
        c6446ow.a((C4032fH2) this.S);
    }
}
