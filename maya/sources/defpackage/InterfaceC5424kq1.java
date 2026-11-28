package defpackage;

import android.graphics.RectF;

/* renamed from: kq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC5424kq1 {
    static void a(C0526Fb c0526Fb, WF1 wf1) {
        if (c0526Fb.b == null) {
            c0526Fb.b = new RectF();
        }
        RectF rectF = c0526Fb.b;
        float f = wf1.d;
        rectF.set(wf1.a, wf1.b, wf1.c, f);
        c0526Fb.a.addOval(c0526Fb.b, TS2.c(1));
    }

    static void b(InterfaceC5424kq1 interfaceC5424kq1, WF1 wf1) {
        C0526Fb c0526Fb = (C0526Fb) interfaceC5424kq1;
        float f = wf1.a;
        if (!Float.isNaN(f)) {
            float f2 = wf1.b;
            if (!Float.isNaN(f2)) {
                float f3 = wf1.c;
                if (!Float.isNaN(f3)) {
                    float f4 = wf1.d;
                    if (!Float.isNaN(f4)) {
                        if (c0526Fb.b == null) {
                            c0526Fb.b = new RectF();
                        }
                        c0526Fb.b.set(f, f2, f3, f4);
                        c0526Fb.a.addRect(c0526Fb.b, TS2.c(1));
                        return;
                    }
                }
            }
        }
        throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
    }

    static void c(InterfaceC5424kq1 interfaceC5424kq1, C5804mM1 c5804mM1) {
        C0526Fb c0526Fb = (C0526Fb) interfaceC5424kq1;
        if (c0526Fb.b == null) {
            c0526Fb.b = new RectF();
        }
        c0526Fb.b.set(c5804mM1.a, c5804mM1.b, c5804mM1.c, c5804mM1.d);
        if (c0526Fb.c == null) {
            c0526Fb.c = new float[8];
        }
        float[] fArr = c0526Fb.c;
        long j = c5804mM1.e;
        fArr[0] = AbstractC4579hT.b(j);
        fArr[1] = AbstractC4579hT.c(j);
        long j2 = c5804mM1.f;
        fArr[2] = AbstractC4579hT.b(j2);
        fArr[3] = AbstractC4579hT.c(j2);
        long j3 = c5804mM1.g;
        fArr[4] = AbstractC4579hT.b(j3);
        fArr[5] = AbstractC4579hT.c(j3);
        long j4 = c5804mM1.h;
        fArr[6] = AbstractC4579hT.b(j4);
        fArr[7] = AbstractC4579hT.c(j4);
        c0526Fb.a.addRoundRect(c0526Fb.b, c0526Fb.c, TS2.c(1));
    }

    static void d(C0526Fb c0526Fb, C0526Fb c0526Fb2) {
        c0526Fb.a.addPath(c0526Fb2.a, C7891ui1.e(0L), C7891ui1.f(0L));
    }
}
