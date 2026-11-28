package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import java.io.File;

/* loaded from: classes.dex */
public final class WS1 extends TU2 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ C4832iT1 b;

    public WS1(Context context, C4832iT1 c4832iT1) {
        this.a = context;
        this.b = c4832iT1;
    }

    @Override // defpackage.TU2
    public final void h(InterfaceC7188ru0 interfaceC7188ru0) {
        Object rk1;
        Object value;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            rk1 = XS1.g(this.a, interfaceC7188ru0);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        C4832iT1 c4832iT1 = this.b;
        if (!(rk1 instanceof RK1)) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) rk1;
            Bitmap bitmap = (Bitmap) c1727Qp1.N;
            String str = (String) c1727Qp1.O;
            File file = W5.a;
            YK1.d("SELFIE shot path=", str);
            c4832iT1.g = true;
            M92 m92 = c4832iT1.h;
            do {
                value = m92.getValue();
            } while (!m92.h(value, C5582lT1.a((C5582lT1) value, EnumC1120Kt1.Q, null, null, 0.0f, 0, bitmap, str, null, null, null, 926)));
            M92 m922 = JS1.e;
            FS1 fs1 = new FS1(1, elapsedRealtime, str, "");
            m922.getClass();
            m922.j(null, fs1);
        }
        C4832iT1 c4832iT12 = this.b;
        Throwable a = SK1.a(rk1);
        if (a != null) {
            File file2 = W5.a;
            String simpleName = a.getClass().getSimpleName();
            String message = a.getMessage();
            W5.c("SELFIE save failed " + simpleName + ": " + (message != null ? AbstractC1564Pa2.p0(120, message) : null));
            String message2 = a.getMessage();
            if (message2 == null) {
                message2 = a.getClass().getSimpleName();
            }
            XS1.f(c4832iT12, message2, elapsedRealtime);
        }
    }

    @Override // defpackage.TU2
    public final void i(C4182ft0 c4182ft0) {
        File file = W5.a;
        String message = c4182ft0.getMessage();
        String p0 = message != null ? AbstractC1564Pa2.p0(120, message) : null;
        StringBuilder sb = new StringBuilder("SELFIE capture failed ");
        int i = c4182ft0.N;
        sb.append(i);
        sb.append(": ");
        sb.append(p0);
        W5.c(sb.toString());
        String message2 = c4182ft0.getMessage();
        if (message2 == null) {
            message2 = AbstractC4244g8.j("capture ", i);
        }
        XS1.f(this.b, message2, SystemClock.elapsedRealtime());
    }
}
