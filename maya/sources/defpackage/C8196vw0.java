package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* renamed from: vw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8196vw0 implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i6)) != layout.getLineCount() - 1) {
            return;
        }
        C1704Qj2 c1704Qj2 = AbstractC2644Zk2.a;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float c = AbstractC5591lV2.c(layout, lineForOffset, paint) + AbstractC5591lV2.b(layout, lineForOffset, paint);
            if (c == 0.0f) {
                return;
            }
            canvas.translate(c, 0.0f);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return 0;
    }
}
