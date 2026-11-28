package defpackage;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* renamed from: d10, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3464d10 extends CharacterStyle implements UpdateAppearance {
    public final AbstractC3213c10 a;

    public C3464d10(AbstractC3213c10 abstractC3213c10) {
        this.a = abstractC3213c10;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            C1770Ra0 c1770Ra0 = C1770Ra0.a;
            AbstractC3213c10 abstractC3213c10 = this.a;
            if (TX2.b(abstractC3213c10, c1770Ra0)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (abstractC3213c10 instanceof C2500Ya2) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setStrokeWidth(((C2500Ya2) abstractC3213c10).a);
                textPaint.setStrokeMiter(((C2500Ya2) abstractC3213c10).b);
                int i = ((C2500Ya2) abstractC3213c10).d;
                textPaint.setStrokeJoin(AbstractC7583tU.b(i, 0) ? Paint.Join.MITER : AbstractC7583tU.b(i, 1) ? Paint.Join.ROUND : AbstractC7583tU.b(i, 2) ? Paint.Join.BEVEL : Paint.Join.MITER);
                int i2 = ((C2500Ya2) abstractC3213c10).c;
                textPaint.setStrokeCap(AbstractC1417Nq.g(i2, 0) ? Paint.Cap.BUTT : AbstractC1417Nq.g(i2, 1) ? Paint.Cap.ROUND : AbstractC1417Nq.g(i2, 2) ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
                C0630Gb c0630Gb = ((C2500Ya2) abstractC3213c10).e;
                textPaint.setPathEffect(c0630Gb != null ? c0630Gb.a : null);
            }
        }
    }
}
