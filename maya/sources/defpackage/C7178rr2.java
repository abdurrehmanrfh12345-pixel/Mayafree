package defpackage;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* renamed from: rr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7178rr2 implements Spannable {
    public boolean N = false;
    public Spannable O;

    public C7178rr2(Spannable spannable) {
        this.O = spannable;
    }

    public final void a() {
        Spannable spannable = this.O;
        if (!this.N) {
            if ((Build.VERSION.SDK_INT < 28 ? new C2366Wt0(17) : new C2366Wt0(17)).o(spannable)) {
                this.O = new SpannableString(spannable);
            }
        }
        this.N = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.O.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.O.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.O.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.O.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.O.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.O.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.O.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.O.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.O.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.O.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        a();
        this.O.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.O.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.O.toString();
    }
}
