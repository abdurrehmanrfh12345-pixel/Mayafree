package defpackage;

import android.text.TextPaint;

/* renamed from: Ij0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0871Ij0 extends RS2 {
    public final CharSequence N;
    public final TextPaint O;

    public C0871Ij0(CharSequence charSequence, TextPaint textPaint) {
        this.N = charSequence;
        this.O = textPaint;
    }

    @Override // defpackage.RS2
    public final int g(int i) {
        int textRunCursor;
        CharSequence charSequence = this.N;
        textRunCursor = this.O.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
        return textRunCursor;
    }

    @Override // defpackage.RS2
    public final int i(int i) {
        int textRunCursor;
        CharSequence charSequence = this.N;
        textRunCursor = this.O.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
        return textRunCursor;
    }
}
