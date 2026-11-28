package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: nJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6040nJ extends View {
    public InterfaceC0439Ef0 N;
    public InterfaceC0439Ef0 O;
    public InterfaceC0439Ef0 P;
    public boolean Q;
    public String R;
    public final String S;
    public final String T;
    public final String U;
    public final float V;
    public final Paint W;
    public final Paint a0;
    public final Paint b0;
    public final Paint c0;
    public final Paint d0;
    public LinearGradient e0;
    public float f0;
    public List g0;
    public long h0;
    public boolean i0;
    public double j0;
    public long k0;
    public final RectF l0;
    public final RectF m0;
    public final C8461x n0;
    public final ChoreographerFrameCallbackC4015fD1 o0;

    public C6040nJ(Context context) {
        super(context);
        this.R = AbstractC8320wQ2.h(context, R.string.shell_overlay_coding_title, new Object[0]);
        this.S = AbstractC8320wQ2.h(context, R.string.shell_overlay_minimize, new Object[0]);
        this.T = AbstractC8320wQ2.h(context, R.string.shell_overlay_stop, new Object[0]);
        this.U = AbstractC8320wQ2.h(context, R.string.shell_overlay_coding_pill, new Object[0]);
        float f = getResources().getDisplayMetrics().density;
        this.V = f;
        Typeface typeface = Typeface.MONOSPACE;
        Paint paint = new Paint(1);
        paint.setTypeface(typeface);
        float f2 = 12.5f * f;
        paint.setTextSize(f2);
        this.W = paint;
        Paint paint2 = new Paint(1);
        paint2.setTypeface(Typeface.create("sans-serif-light", 0));
        paint2.setTextSize(14.5f * f);
        paint2.setColor(-1);
        this.a0 = paint2;
        Paint paint3 = new Paint(1);
        paint3.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        paint3.setTextSize(f2);
        paint3.setColor(-1);
        this.b0 = paint3;
        this.c0 = new Paint(1);
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.STROKE);
        this.d0 = paint4;
        this.f0 = -1.0f;
        this.g0 = H30.N;
        this.h0 = -1L;
        this.l0 = new RectF();
        this.m0 = new RectF();
        this.n0 = new C8461x(this, 14);
        this.o0 = new ChoreographerFrameCallbackC4015fD1(this, 2);
    }

    private final float getLineHeight() {
        return this.W.getFontSpacing();
    }

    public final void a(Canvas canvas, RectF rectF, String str, int i, int i2, int i3, boolean z) {
        float height = rectF.height() / 2.0f;
        Paint paint = this.c0;
        paint.setColor(i);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (i3 != 0) {
            Paint paint2 = this.d0;
            paint2.setColor(i3);
            paint2.setStrokeWidth(1.2f * this.V);
            canvas.drawRoundRect(rectF, height, height, paint2);
        }
        Paint paint3 = z ? this.a0 : this.b0;
        paint3.setColor(i2);
        canvas.drawText(str, rectF.centerX() - (paint3.measureText(str) / 2.0f), (paint3.getTextSize() * 0.35f) + rectF.centerY(), paint3);
        paint3.setColor(-1);
    }

    public final boolean getCollapsed() {
        return this.Q;
    }

    public final InterfaceC0439Ef0 getOnExpand() {
        return this.P;
    }

    public final InterfaceC0439Ef0 getOnMinimize() {
        return this.O;
    }

    public final InterfaceC0439Ef0 getOnStop() {
        return this.N;
    }

    public final String getTitle() {
        return this.R;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C3031bI c3031bI = C3031bI.a;
        C3031bI.i.add(this.n0);
        if (this.i0) {
            return;
        }
        this.i0 = true;
        Choreographer.getInstance().postFrameCallback(this.o0);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        C3031bI c3031bI = C3031bI.a;
        C3031bI.i.remove(this.n0);
        Choreographer.getInstance().removeFrameCallback(this.o0);
        this.i0 = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        List q0;
        float f;
        C2780aI c2780aI;
        long length;
        int i;
        float f2;
        int i2;
        float f3;
        int i3;
        float f4;
        int i4;
        Canvas canvas2 = canvas;
        if (this.Q) {
            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
            float width = getWidth();
            float height = getHeight();
            float f5 = height / 2.0f;
            Paint paint = this.c0;
            paint.setColor(-233952172);
            canvas.drawRoundRect(0.0f, 0.0f, width, height, f5, f5, paint);
            Paint paint2 = this.d0;
            paint2.setColor(-13388289);
            float f6 = this.V;
            paint2.setStrokeWidth(1.2f * f6);
            float f7 = 0.6f * f6;
            canvas.drawRoundRect(f7, f7, width - f7, height - f7, f5, f5, paint2);
            paint.setColor(-13388289);
            canvas2.drawCircle(16.0f * f6, f5, 5.0f * f6, paint);
            Paint paint3 = this.b0;
            paint3.setColor(-3152897);
            canvas2.drawText(this.U, 30.0f * f6, (paint3.getTextSize() * 0.35f) + f5, paint3);
            return;
        }
        float width2 = getWidth();
        float height2 = getHeight();
        if (this.f0 != height2) {
            this.e0 = new LinearGradient(0.0f, 0.0f, 0.0f, height2, new int[]{-233952172, -234416338, -234682609}, new float[]{0.0f, 0.35f, 1.0f}, Shader.TileMode.CLAMP);
            this.f0 = height2;
        }
        this.c0.setShader(this.e0);
        canvas.drawRect(0.0f, 0.0f, width2, height2, this.c0);
        this.c0.setShader(null);
        float f8 = this.V;
        float f9 = 52.0f * f8;
        float f10 = height2 - (64.0f * f8);
        this.c0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f9, 858237183, 0, Shader.TileMode.CLAMP));
        float f11 = 16.0f * f8;
        canvas.drawRect(0.0f, 0.0f, width2, f9, this.c0);
        this.c0.setShader(null);
        float sin = (((float) Math.sin(System.nanoTime() / 3.2E8d)) * 0.5f) + 0.5f;
        this.c0.setColor(-13388289);
        this.c0.setAlpha(BU2.l((int) ((115 * sin) + 140), 0, 255));
        float f12 = this.V;
        canvas2.drawCircle((4.0f * f12) + f11, f9 * 0.5f, 4.5f * f12, this.c0);
        this.c0.setAlpha(255);
        this.a0.setColor(-3152897);
        canvas2.drawText(AbstractC1564Pa2.p0(38, this.R), (this.V * 16.0f) + f11, f9 * 0.62f, this.a0);
        this.d0.setColor(1428662527);
        this.d0.setStrokeWidth(this.V * 1.0f);
        canvas.drawLine(0.0f, f9, width2, f9, this.d0);
        RectF rectF = this.m0;
        float f13 = this.V;
        rectF.set(width2 - (112.0f * f13), 9.0f * f13, width2 - (16.0f * f13), 43.0f * f13);
        a(canvas, this.m0, this.S, 573024511, -13388289, -13388289, false);
        canvas.save();
        canvas2.clipRect(0.0f, f9, width2, f10);
        float f14 = width2 - (f11 * 2);
        C3031bI c3031bI = C3031bI.a;
        if (C3031bI.j == this.h0 && (!this.g0.isEmpty())) {
            f = f9;
        } else {
            this.h0 = C3031bI.j;
            ArrayList arrayList = new ArrayList();
            synchronized (c3031bI) {
                q0 = SK.q0(C3031bI.b);
            }
            synchronized (c3031bI) {
                try {
                    ZH zh = C3031bI.d;
                    if (zh != null) {
                        StringBuilder sb = C3031bI.e;
                        if (sb.length() != 0) {
                            String sb2 = sb.toString();
                            ZH zh2 = ZH.O;
                            if (zh == zh2) {
                                if (!C3031bI.g && !C3031bI.h) {
                                    zh = zh2;
                                }
                                zh = ZH.P;
                            }
                            f = f9;
                            c2780aI = new C2780aI(C3031bI.c, zh, sb2);
                        }
                    }
                    f = f9;
                    c2780aI = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (C2780aI c2780aI2 : SK.m0(200, SK.d0(TK.n(c2780aI), q0))) {
                String str = c2780aI2.c;
                ZH zh3 = c2780aI2.b;
                if (str.length() == 0) {
                    arrayList.add(new C5790mJ(zh3, ""));
                } else {
                    int i5 = 0;
                    while (i5 < str.length()) {
                        int breakText = this.W.breakText(str, i5, str.length(), true, f14, null) + i5;
                        int length2 = str.length();
                        if (breakText > length2) {
                            breakText = length2;
                        }
                        int i6 = i5 + 1;
                        if (breakText >= i6) {
                            i6 = breakText;
                        }
                        arrayList.add(new C5790mJ(zh3, str.substring(i5, i6)));
                        i5 = i6;
                    }
                }
            }
            this.g0 = arrayList;
        }
        synchronized (C3031bI.a) {
            length = C3031bI.f + C3031bI.e.length();
        }
        double d = length;
        long nanoTime = System.nanoTime();
        double j = this.k0 == 0 ? 0.016d : BU2.j((nanoTime - r3) / 1.0E9d, 0.0d, 0.05d);
        this.k0 = nanoTime;
        double j2 = (BU2.j(BU2.d(d - this.j0, 0.0d), 240.0d, 1800.0d) * j) + this.j0;
        if (j2 > d) {
            j2 = d;
        }
        this.j0 = j2;
        boolean z = j2 < d - 0.5d;
        Iterator it = this.g0.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            i7 += ((C5790mJ) it.next()).a.length() + 1;
        }
        double d2 = this.j0 - d;
        double d3 = i7;
        double j3 = BU2.j(d2 + d3, 0.0d, d3);
        int size = this.g0.size();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = -1;
        while (true) {
            if (i8 >= size) {
                i = i11;
                f2 = f11;
                break;
            }
            int length3 = ((C5790mJ) this.g0.get(i8)).a.length() + 1;
            f2 = f11;
            double d4 = i9;
            if (d4 >= j3) {
                i = i11;
                break;
            }
            i10 = BU2.l((int) (j3 - d4), 0, ((C5790mJ) this.g0.get(i8)).a.length());
            i9 += length3;
            i11 = i8;
            i8++;
            f11 = f2;
        }
        int i12 = i + 1;
        float f15 = 6.0f;
        float lineHeight = (f10 - (this.V * 6.0f)) - (i * getLineHeight());
        int i13 = 0;
        while (i13 < i12) {
            C5790mJ c5790mJ = (C5790mJ) this.g0.get(i13);
            String substring = (i13 != i || i10 >= c5790mJ.a.length()) ? c5790mJ.a : c5790mJ.a.substring(0, i10);
            if (lineHeight <= f - getLineHeight() || lineHeight >= getLineHeight() + f10 || substring.length() <= 0) {
                i2 = i13;
                f3 = lineHeight;
                i3 = i10;
                f4 = f2;
            } else {
                Paint paint4 = this.W;
                switch (c5790mJ.b.ordinal()) {
                    case 0:
                        i4 = -7696488;
                        break;
                    case 1:
                        i4 = -4590140;
                        break;
                    case 2:
                        i4 = -8585348;
                        break;
                    case 3:
                        i4 = -10497025;
                        break;
                    case 4:
                        i4 = -12976364;
                        break;
                    case 5:
                        i4 = -45747;
                        break;
                    case 6:
                        i4 = -1;
                        break;
                    case 7:
                        i4 = -15795;
                        break;
                    default:
                        throw new RuntimeException();
                }
                paint4.setColor(i4);
                float f16 = f2;
                canvas2.drawText(substring, f16, lineHeight, this.W);
                if (i13 == i && z && (nanoTime / 400000000) % 2 == 0) {
                    float measureText = this.W.measureText(substring) + f16;
                    this.W.setColor(-12976364);
                    float f17 = (this.V * 1.0f) + measureText;
                    float textSize = lineHeight - (this.W.getTextSize() * 0.8f);
                    float f18 = this.V;
                    f4 = f16;
                    i2 = i13;
                    f3 = lineHeight;
                    i3 = i10;
                    canvas.drawRect(f17, textSize, (f15 * f18) + measureText, (f18 * 2.0f) + lineHeight, this.W);
                    lineHeight = f3 + getLineHeight();
                    i13 = i2 + 1;
                    i10 = i3;
                    f2 = f4;
                    f15 = 6.0f;
                    canvas2 = canvas;
                } else {
                    f4 = f16;
                    i2 = i13;
                    f3 = lineHeight;
                    i3 = i10;
                }
            }
            lineHeight = f3 + getLineHeight();
            i13 = i2 + 1;
            i10 = i3;
            f2 = f4;
            f15 = 6.0f;
            canvas2 = canvas;
        }
        float f19 = f2;
        canvas.restore();
        if (z && !this.i0) {
            this.i0 = true;
            Choreographer.getInstance().postFrameCallback(this.o0);
        }
        float f20 = f + (46.0f * this.V);
        this.c0.setShader(new LinearGradient(0.0f, f, 0.0f, f20, -234416338, 0, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, f, width2, f20, this.c0);
        this.c0.setShader(null);
        RectF rectF2 = this.l0;
        float f21 = this.V;
        rectF2.set(f19, (12.0f * f21) + f10, width2 - f19, height2 - (16.0f * f21));
        a(canvas, this.l0, this.T, 872364878, -38022, 1728002894, true);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC0439Ef0 interfaceC0439Ef0;
        if (motionEvent.getAction() != 1) {
            return true;
        }
        if (this.Q) {
            InterfaceC0439Ef0 interfaceC0439Ef02 = this.P;
            if (interfaceC0439Ef02 != null) {
                interfaceC0439Ef02.a();
            }
            return true;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.l0.contains(x, y)) {
            InterfaceC0439Ef0 interfaceC0439Ef03 = this.N;
            if (interfaceC0439Ef03 != null) {
                interfaceC0439Ef03.a();
            }
        } else if (this.m0.contains(x, y) && (interfaceC0439Ef0 = this.O) != null) {
            interfaceC0439Ef0.a();
        }
        return true;
    }

    public final void setCollapsed(boolean z) {
        if (this.Q == z) {
            return;
        }
        this.Q = z;
        requestLayout();
        invalidate();
    }

    public final void setOnExpand(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.P = interfaceC0439Ef0;
    }

    public final void setOnMinimize(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.O = interfaceC0439Ef0;
    }

    public final void setOnStop(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.N = interfaceC0439Ef0;
    }

    public final void setTitle(String str) {
        this.R = str;
    }
}
