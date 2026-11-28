package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* loaded from: classes.dex */
public final class CE0 {
    public int a;
    public int b;
    public boolean c;
    public boolean d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public long a(int i, int i2) {
        int i3;
        IE0 ie0 = (IE0) this.e;
        if (i2 == 1) {
            i3 = ie0.a[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr = ie0.b;
            i3 = (iArr[i4] + ie0.a[i4]) - iArr[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (this.c) {
            if (i3 >= 0) {
                return I03.j(i3, i3, 0, Reader.READ_DONE);
            }
            DX2.b("width(" + i3 + ") must be >= 0");
            throw null;
        }
        if (i3 >= 0) {
            return I03.j(0, Reader.READ_DONE, i3, i3);
        }
        DX2.b("height(" + i3 + ") must be >= 0");
        throw null;
    }

    public GE0 b(int i) {
        LE0 c = ((ME0) this.h).c(i);
        List list = c.a;
        int size = list.size();
        int i2 = c.b;
        int i3 = (size == 0 || i2 + size == this.a) ? 0 : this.b;
        FE0[] fe0Arr = new FE0[size];
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            int i6 = (int) ((C2430Xj0) list.get(i5)).a;
            FE0 a = ((BE0) this.g).a(i2 + i5, i4, i6, i3, a(i4, i6));
            i4 += i6;
            fe0Arr[i5] = a;
        }
        return new GE0(i, fe0Arr, (IE0) this.f, c.a, this.d, i3);
    }

    public void c(Size size, int i) {
        if (h()) {
            Matrix matrix = new Matrix();
            e(size, i).invert(matrix);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(new RectF(0.0f, 0.0f, ((Size) this.e).getWidth(), ((Size) this.e).getHeight()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
            matrix.postConcat(matrix2);
        }
    }

    public Size d() {
        return AbstractC0373Do2.c(this.a) ? new Size(((Rect) this.f).height(), ((Rect) this.f).width()) : new Size(((Rect) this.f).width(), ((Rect) this.f).height());
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Matrix e(Size size, int i) {
        Matrix.ScaleToFit scaleToFit;
        RectF rectF;
        AbstractC9082zT2.h(null, h());
        if (AbstractC0373Do2.d(size, true, d())) {
            rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        } else {
            RectF rectF2 = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
            Size d = d();
            RectF rectF3 = new RectF(0.0f, 0.0f, d.getWidth(), d.getHeight());
            Matrix matrix = new Matrix();
            EnumC5764mC1 enumC5764mC1 = (EnumC5764mC1) this.h;
            int ordinal = enumC5764mC1.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            if (ordinal != 4) {
                                if (ordinal != 5) {
                                    enumC5764mC1.toString();
                                    scaleToFit = Matrix.ScaleToFit.FILL;
                                    if (enumC5764mC1 != EnumC5764mC1.FIT_CENTER || enumC5764mC1 == EnumC5764mC1.FIT_START || enumC5764mC1 == EnumC5764mC1.FIT_END) {
                                        matrix.setRectToRect(rectF3, rectF2, scaleToFit);
                                    } else {
                                        matrix.setRectToRect(rectF2, rectF3, scaleToFit);
                                        matrix.invert(matrix);
                                    }
                                    matrix.mapRect(rectF3);
                                    if (i != 1) {
                                        float width = size.getWidth() / 2.0f;
                                        float f = width + width;
                                        rectF = new RectF(f - rectF3.right, rectF3.top, f - rectF3.left, rectF3.bottom);
                                    } else {
                                        rectF = rectF3;
                                    }
                                }
                            }
                        }
                    }
                    scaleToFit = Matrix.ScaleToFit.END;
                    if (enumC5764mC1 != EnumC5764mC1.FIT_CENTER) {
                    }
                    matrix.setRectToRect(rectF3, rectF2, scaleToFit);
                    matrix.mapRect(rectF3);
                    if (i != 1) {
                    }
                }
                scaleToFit = Matrix.ScaleToFit.CENTER;
                if (enumC5764mC1 != EnumC5764mC1.FIT_CENTER) {
                }
                matrix.setRectToRect(rectF3, rectF2, scaleToFit);
                matrix.mapRect(rectF3);
                if (i != 1) {
                }
            }
            scaleToFit = Matrix.ScaleToFit.START;
            if (enumC5764mC1 != EnumC5764mC1.FIT_CENTER) {
            }
            matrix.setRectToRect(rectF3, rectF2, scaleToFit);
            matrix.mapRect(rectF3);
            if (i != 1) {
            }
        }
        Matrix a = AbstractC0373Do2.a(new RectF((Rect) this.f), rectF, this.a, false);
        if (this.c && this.d) {
            if (AbstractC0373Do2.c(this.a)) {
                a.preScale(1.0f, -1.0f, ((Rect) this.f).centerX(), ((Rect) this.f).centerY());
            } else {
                a.preScale(-1.0f, 1.0f, ((Rect) this.f).centerX(), ((Rect) this.f).centerY());
            }
        }
        return a;
    }

    public Matrix f() {
        AbstractC9082zT2.h(null, h());
        RectF rectF = new RectF(0.0f, 0.0f, ((Size) this.e).getWidth(), ((Size) this.e).getHeight());
        return AbstractC0373Do2.a(rectF, rectF, !this.d ? this.a : -AbstractC6103nY2.c(this.b), false);
    }

    public RectF g(Size size, int i) {
        AbstractC9082zT2.h(null, h());
        Matrix e = e(size, i);
        RectF rectF = new RectF(0.0f, 0.0f, ((Size) this.e).getWidth(), ((Size) this.e).getHeight());
        e.mapRect(rectF);
        return rectF;
    }

    public boolean h() {
        return (((Rect) this.f) == null || ((Size) this.e) == null || !(!this.d || this.b != -1)) ? false : true;
    }
}
