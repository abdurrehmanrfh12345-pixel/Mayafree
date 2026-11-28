package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.SegmentFinder;

/* renamed from: lb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5612lb {
    public static final C5612lb a = new Object();

    /* JADX WARN: Type inference failed for: r0v2, types: [kb] */
    public final int[] a(C2124Uk2 c2124Uk2, RectF rectF, int i, final InterfaceC0959Jf0 interfaceC0959Jf0) {
        SegmentFinder f;
        int[] rangeForRect;
        if (i == 1) {
            f = C4121fe.a.a(new C6510pB1(19, c2124Uk2.f.getText(), c2124Uk2.j()));
        } else {
            AbstractC5111jb.m();
            f = AbstractC5111jb.f(AbstractC5111jb.e(c2124Uk2.f.getText(), c2124Uk2.a));
        }
        rangeForRect = c2124Uk2.f.getRangeForRect(rectF, f, new Layout.TextInclusionStrategy() { // from class: kb
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) InterfaceC0959Jf0.this.j(rectF2, rectF3)).booleanValue();
            }
        });
        return rangeForRect;
    }
}
