package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* renamed from: Wj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2328Wj2 extends CharacterStyle {
    public final boolean a;
    public final boolean b;

    public C2328Wj2(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.a);
        textPaint.setStrikeThruText(this.b);
    }
}
