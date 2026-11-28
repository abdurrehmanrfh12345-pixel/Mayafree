package defpackage;

import android.graphics.PathMeasure;

/* renamed from: Hb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0734Hb {
    public final PathMeasure a;

    public C0734Hb(PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    public final void a(float f, float f2, InterfaceC5424kq1 interfaceC5424kq1) {
        if (!(interfaceC5424kq1 instanceof C0526Fb)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        this.a.getSegment(f, f2, ((C0526Fb) interfaceC5424kq1).a, true);
    }
}
