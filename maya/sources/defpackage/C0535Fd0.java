package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: Fd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0535Fd0 extends MetricAffectingSpan {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ C0535Fd0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.b);
                return;
            default:
                textPaint.setTypeface((Typeface) this.b);
                return;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.b);
                return;
            default:
                textPaint.setTypeface((Typeface) this.b);
                return;
        }
    }
}
