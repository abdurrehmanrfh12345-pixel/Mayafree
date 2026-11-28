package defpackage;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* renamed from: gY1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4350gY1 extends CharacterStyle implements UpdateAppearance {
    public final AbstractC4099fY1 a;
    public final float b;
    public final C3419cq1 c = AbstractC6217o03.g(new C5716m02(9205357640488583168L), C7562tO2.d0);
    public final C2840aX d = AbstractC6217o03.e(new C5776mF1(this, 9));

    public C4350gY1(AbstractC4099fY1 abstractC4099fY1, float f) {
        this.a = abstractC4099fY1;
        this.b = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        AbstractC2827aT2.j(textPaint, this.b);
        textPaint.setShader((Shader) this.d.getValue());
    }
}
