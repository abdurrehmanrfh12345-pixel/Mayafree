package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.NoSuchElementException;

/* renamed from: Uk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2124Uk2 {
    public final TextPaint a;
    public final boolean b;
    public final boolean d;
    public C7866uc0 e;
    public final Layout f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;
    public final Paint.FontMetricsInt m;
    public final int n;
    public final MI0[] o;
    public C6484p5 q;
    public final boolean c = true;
    public final Rect p = new Rect();

    /* JADX WARN: Removed duplicated region for block: B:60:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0273 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x032b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2124Uk2(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, KD0 kd0) {
        boolean z2;
        W92 w92;
        Layout a;
        long j;
        MI0[] mi0Arr;
        int i9;
        Layout layout;
        int i10;
        Paint.FontMetricsInt fontMetricsInt;
        boolean a2;
        W92 w922;
        Layout a3;
        this.a = textPaint;
        this.b = z;
        int length = charSequence.length();
        TextDirectionHeuristic a4 = AbstractC2644Zk2.a(i2);
        Layout.Alignment alignment = AbstractC1600Pj2.a;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : AbstractC1600Pj2.b : AbstractC1600Pj2.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z3 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, C8913yo.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics a5 = kd0.a();
            double d = f;
            int ceil = (int) Math.ceil(d);
            W92 w923 = AbstractC8816yP2.a;
            if (a5 == null || kd0.b() > f || z3) {
                z2 = true;
                this.l = false;
                w92 = w923;
                a = w92.a(new C3106ba2(charSequence, 0, charSequence.length(), textPaint, ceil, a4, alignment2, i3, truncateAt, (int) Math.ceil(d), 1.0f, 0.0f, i8, z, true, i4, i5, i6, i7, null, null));
            } else {
                this.l = true;
                if (ceil < 0) {
                    throw new IllegalArgumentException("negative width".toString());
                }
                if (ceil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width".toString());
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    w922 = w923;
                    z2 = true;
                    a3 = AbstractC0898Iq.a(charSequence, textPaint, ceil, alignment2, 1.0f, 0.0f, a5, z, true, truncateAt, ceil);
                } else {
                    w922 = w923;
                    z2 = true;
                    a3 = AbstractC1002Jq.a(charSequence, textPaint, ceil, alignment2, 1.0f, 0.0f, a5, z, truncateAt, ceil);
                }
                a = a3;
                w92 = w922;
            }
            this.f = a;
            Trace.endSection();
            int min = Math.min(a.getLineCount(), i3);
            this.g = min;
            int i11 = min - 1;
            this.d = min >= i3 && (a.getEllipsisCount(i11) > 0 || a.getLineEnd(i11) != charSequence.length());
            long j2 = AbstractC2644Zk2.b;
            if (!z) {
                if (this.l) {
                    a2 = Build.VERSION.SDK_INT >= 33 ? AbstractC0898Iq.c((BoringLayout) a) : false;
                } else {
                    StaticLayout staticLayout = (StaticLayout) a;
                    int i12 = Build.VERSION.SDK_INT;
                    a2 = i12 >= 33 ? Z92.a(staticLayout) : i12 >= 28 ? z2 : false;
                }
                if (!a2) {
                    TextPaint paint = a.getPaint();
                    CharSequence text = a.getText();
                    Rect f2 = KQ2.f(paint, text, a.getLineStart(0), a.getLineEnd(0));
                    int lineAscent = a.getLineAscent(0);
                    int i13 = f2.top;
                    int topPadding = i13 < lineAscent ? lineAscent - i13 : a.getTopPadding();
                    f2 = min != 1 ? KQ2.f(paint, text, a.getLineStart(i11), a.getLineEnd(i11)) : f2;
                    int lineDescent = a.getLineDescent(i11);
                    int i14 = f2.bottom;
                    int bottomPadding = i14 > lineDescent ? i14 - lineDescent : a.getBottomPadding();
                    if (topPadding != 0 || bottomPadding != 0) {
                        j = (bottomPadding & 4294967295L) | (topPadding << 32);
                        mi0Arr = ((a.getText() instanceof Spanned) && (AbstractC8716y03.a((Spanned) a.getText(), MI0.class) || a.getText().length() <= 0)) ? (MI0[]) ((Spanned) a.getText()).getSpans(0, a.getText().length(), MI0.class) : null;
                        this.o = mi0Arr;
                        if (mi0Arr != null) {
                            int i15 = 0;
                            int i16 = 0;
                            for (MI0 mi0 : mi0Arr) {
                                int i17 = mi0.k;
                                i15 = i17 < 0 ? Math.max(i15, Math.abs(i17)) : i15;
                                int i18 = mi0.l;
                                if (i18 < 0) {
                                    i16 = Math.max(i15, Math.abs(i18));
                                }
                            }
                            j2 = (i15 == 0 && i16 == 0) ? AbstractC2644Zk2.b : (i15 << 32) | (i16 & 4294967295L);
                        }
                        this.h = Math.max((int) (j >> 32), (int) (j2 >> 32));
                        this.i = Math.max((int) (j & 4294967295L), (int) (j2 & 4294967295L));
                        TextPaint textPaint2 = this.a;
                        MI0[] mi0Arr2 = this.o;
                        i9 = this.g - 1;
                        layout = this.f;
                        if (layout.getLineStart(i9) == layout.getLineEnd(i9) || mi0Arr2 == null || mi0Arr2.length == 0) {
                            i10 = 0;
                            fontMetricsInt = null;
                        } else {
                            SpannableString spannableString = new SpannableString("\u200b");
                            if (mi0Arr2.length == 0) {
                                throw new NoSuchElementException("Array is empty.");
                            }
                            MI0 mi02 = mi0Arr2[0];
                            spannableString.setSpan(new MI0(mi02.a, spannableString.length(), (i9 == 0 || !mi02.e) ? mi02.e : false, mi02.e, mi02.f), 0, spannableString.length(), 33);
                            i10 = 0;
                            StaticLayout a6 = w92.a(new C3106ba2(spannableString, 0, spannableString.length(), textPaint2, Reader.READ_DONE, a4, FD0.a, Reader.READ_DONE, null, Reader.READ_DONE, 1.0f, 0.0f, 0, this.b, this.c, 0, 0, 0, 0, null, null));
                            fontMetricsInt = new Paint.FontMetricsInt();
                            fontMetricsInt.ascent = a6.getLineAscent(0);
                            fontMetricsInt.descent = a6.getLineDescent(0);
                            fontMetricsInt.top = a6.getLineTop(0);
                            fontMetricsInt.bottom = a6.getLineBottom(0);
                        }
                        this.n = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (e(i11) - g(i11))) : i10;
                        this.m = fontMetricsInt;
                        Layout layout2 = this.f;
                        this.j = AbstractC5591lV2.b(layout2, i11, layout2.getPaint());
                        Layout layout3 = this.f;
                        this.k = AbstractC5591lV2.c(layout3, i11, layout3.getPaint());
                    }
                }
            }
            j = j2;
            if (a.getText() instanceof Spanned) {
                this.o = mi0Arr;
                if (mi0Arr != null) {
                }
                this.h = Math.max((int) (j >> 32), (int) (j2 >> 32));
                this.i = Math.max((int) (j & 4294967295L), (int) (j2 & 4294967295L));
                TextPaint textPaint22 = this.a;
                MI0[] mi0Arr22 = this.o;
                i9 = this.g - 1;
                layout = this.f;
                if (layout.getLineStart(i9) == layout.getLineEnd(i9)) {
                }
                i10 = 0;
                fontMetricsInt = null;
                this.n = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (e(i11) - g(i11))) : i10;
                this.m = fontMetricsInt;
                Layout layout22 = this.f;
                this.j = AbstractC5591lV2.b(layout22, i11, layout22.getPaint());
                Layout layout32 = this.f;
                this.k = AbstractC5591lV2.c(layout32, i11, layout32.getPaint());
            }
            this.o = mi0Arr;
            if (mi0Arr != null) {
            }
            this.h = Math.max((int) (j >> 32), (int) (j2 >> 32));
            this.i = Math.max((int) (j & 4294967295L), (int) (j2 & 4294967295L));
            TextPaint textPaint222 = this.a;
            MI0[] mi0Arr222 = this.o;
            i9 = this.g - 1;
            layout = this.f;
            if (layout.getLineStart(i9) == layout.getLineEnd(i9)) {
            }
            i10 = 0;
            fontMetricsInt = null;
            this.n = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (e(i11) - g(i11))) : i10;
            this.m = fontMetricsInt;
            Layout layout222 = this.f;
            this.j = AbstractC5591lV2.b(layout222, i11, layout222.getPaint());
            Layout layout322 = this.f;
            this.k = AbstractC5591lV2.c(layout322, i11, layout322.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z = this.d;
        Layout layout = this.f;
        return (z ? layout.getLineBottom(this.g - 1) : layout.getHeight()) + this.h + this.i + this.n;
    }

    public final float b(int i) {
        if (i == this.g - 1) {
            return this.j + this.k;
        }
        return 0.0f;
    }

    public final C6484p5 c() {
        C6484p5 c6484p5 = this.q;
        if (c6484p5 != null) {
            return c6484p5;
        }
        C6484p5 c6484p52 = new C6484p5(this.f);
        this.q = c6484p52;
        return c6484p52;
    }

    public final float d(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.h + ((i != this.g + (-1) || (fontMetricsInt = this.m) == null) ? this.f.getLineBaseline(i) : g(i) - fontMetricsInt.ascent);
    }

    public final float e(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.g;
        int i3 = i2 - 1;
        Layout layout = this.f;
        if (i != i3 || (fontMetricsInt = this.m) == null) {
            return this.h + layout.getLineBottom(i) + (i == i2 + (-1) ? this.i : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i) {
        Layout layout = this.f;
        return layout.getEllipsisStart(i) == 0 ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final float g(int i) {
        return this.f.getLineTop(i) + (i == 0 ? 0 : this.h);
    }

    public final float h(int i, boolean z) {
        return b(this.f.getLineForOffset(i)) + c().n(i, true, z);
    }

    public final float i(int i, boolean z) {
        return b(this.f.getLineForOffset(i)) + c().n(i, false, z);
    }

    public final C7866uc0 j() {
        C7866uc0 c7866uc0 = this.e;
        if (c7866uc0 != null) {
            return c7866uc0;
        }
        Layout layout = this.f;
        C7866uc0 c7866uc02 = new C7866uc0(layout.getText(), layout.getText().length(), this.a.getTextLocale());
        this.e = c7866uc02;
        return c7866uc02;
    }
}
