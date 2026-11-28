package defpackage;

import android.content.Context;
import java.io.IOException;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class TV2 implements BV2 {
    public final C6271oE0 a;
    public final C6271oE0 b;
    public final C8840yV2 c;

    public TV2(Context context, C8840yV2 c8840yV2) {
        this.c = c8840yV2;
        C2932au c2932au = C2932au.e;
        C2556Yo2.b(context);
        C0556Fi1 c = C2556Yo2.a().c(c2932au);
        if (C2932au.d.contains(new C7230s40("json"))) {
            this.a = new C6271oE0(new PV2(c, 0));
        }
        this.b = new C6271oE0(new PV2(c, 1));
    }

    public static C4149fl b(C8840yV2 c8840yV2, WW ww) {
        byte[] a;
        int i = c8840yV2.c;
        ((C6587pU2) ww.P).h = Boolean.valueOf(1 == (i ^ 1));
        C6587pU2 c6587pU2 = (C6587pU2) ww.P;
        c6587pU2.f = Boolean.FALSE;
        C8586xU2 c8586xU2 = new C8586xU2(c6587pU2);
        C0556Fi1 c0556Fi1 = (C0556Fi1) ww.O;
        c0556Fi1.O = c8586xU2;
        try {
            C3841eW2.M();
            UG ug = UG.d0;
            if (i == 0) {
                VR2 vr2 = new VR2(c0556Fi1);
                C8254wA0 c8254wA0 = new C8254wA0();
                ug.y(c8254wA0);
                c8254wA0.Q = true;
                StringWriter stringWriter = new StringWriter();
                try {
                    JA0 ja0 = new JA0(stringWriter, c8254wA0.N, c8254wA0.O, c8254wA0.P, c8254wA0.Q);
                    ja0.e(vr2);
                    ja0.g();
                    ja0.b.flush();
                } catch (IOException unused) {
                }
                a = stringWriter.toString().getBytes("utf-8");
            } else {
                VR2 vr22 = new VR2(c0556Fi1);
                C0556Fi1 c0556Fi12 = new C0556Fi1(19);
                ug.y(c0556Fi12);
                a = new TI2(new HashMap((HashMap) c0556Fi12.O), new HashMap((HashMap) c0556Fi12.P), (C7504tA0) c0556Fi12.Q).a(vr22);
            }
            return new C4149fl(a, EnumC7763uC1.O);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    @Override // defpackage.BV2
    public final void a(WW ww) {
        C8840yV2 c8840yV2 = this.c;
        if (c8840yV2.c != 0) {
            ((C2452Xo2) this.b.get()).a(b(c8840yV2, ww));
            return;
        }
        C6271oE0 c6271oE0 = this.a;
        if (c6271oE0 != null) {
            ((C2452Xo2) c6271oE0.get()).a(b(c8840yV2, ww));
        }
    }
}
