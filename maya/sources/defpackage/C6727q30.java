package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* renamed from: q30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6727q30 implements InputFilter {
    public final TextView a;
    public JV b;

    public C6727q30(TextView textView) {
        this.a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        TextView textView = this.a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int b = C4976j30.a().b();
        if (b != 0) {
            if (b == 1) {
                if ((i4 == 0 && i3 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i != 0 || i2 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i, i2);
                }
                return C4976j30.a().g(0, charSequence.length(), 0, charSequence);
            }
            if (b != 3) {
                return charSequence;
            }
        }
        C4976j30 a = C4976j30.a();
        if (this.b == null) {
            this.b = new JV(textView, this);
        }
        a.h(this.b);
        return charSequence;
    }
}
