package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* renamed from: jY1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5101jY1 extends CharacterStyle {
    public final int a;
    public final float b;
    public final float c;
    public final float d;

    public C5101jY1(int i, float f, float f2, float f3) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.d, this.b, this.c, this.a);
    }
}
