package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: r5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6983r5 extends LinearLayout {
    public InterfaceC0543Ff0 N;
    public InterfaceC0959Jf0 O;
    public InterfaceC0439Ef0 P;
    public boolean Q;
    public boolean R;
    public final float S;
    public final ImageView T;
    public final TextView U;
    public final FrameLayout V;
    public final ImageView W;
    public final ObjectAnimator a0;
    public final ObjectAnimator b0;
    public final TextView c0;
    public final TextView d0;
    public final TextView e0;
    public final TextView f0;
    public final LinearLayout g0;
    public final LinearLayout h0;
    public final int i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public boolean n0;

    public C6983r5(Context context) {
        super(context);
        this.Q = true;
        this.S = getResources().getDisplayMetrics().density;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        this.T = imageView;
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTextSize(10.0f);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setGravity(17);
        textView.setPadding(b(5), b(1), b(5), b(1));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(b(8));
        gradientDrawable.setColor(-12868609);
        textView.setBackground(gradientDrawable);
        this.U = textView;
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(-267051985);
        gradientDrawable2.setStroke(b(2), -12868609);
        frameLayout.setBackground(gradientDrawable2);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(b(38), b(38), 17));
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-2, -2, 81));
        this.V = frameLayout;
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        this.W = imageView2;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "translationY", 0.0f, -b(3));
        ofFloat.setDuration(1300L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(2);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        this.a0 = ofFloat;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, "rotation", -5.0f, 5.0f);
        ofFloat2.setDuration(1700L);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.b0 = ofFloat2;
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1);
        textView2.setTextSize(13.0f);
        textView2.setTypeface(textView2.getTypeface(), 1);
        textView2.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.c0 = textView2;
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-460036);
        textView3.setTextSize(11.5f);
        textView3.setLineSpacing(b(2), 1.0f);
        this.d0 = textView3;
        TextView textView4 = new TextView(context);
        textView4.setTextColor(-7035976);
        textView4.setTextSize(11.0f);
        textView4.setMaxLines(2);
        textView4.setEllipsize(truncateAt);
        this.e0 = textView4;
        TextView textView5 = new TextView(context);
        textView5.setTextColor(-9524993);
        textView5.setTextSize(12.0f);
        textView5.setPadding(b(10), b(8), b(10), b(8));
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadius(b(10));
        gradientDrawable3.setColor(858141517);
        textView5.setBackground(gradientDrawable3);
        this.f0 = textView5;
        TextView c = c(-13730510, AbstractC8320wQ2.h(context, R.string.shell_overlay_confirm_post, new Object[0]));
        TextView c2 = c(-8773857, AbstractC8320wQ2.h(context, R.string.shell_overlay_cancel, new Object[0]));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.rightMargin = b(6);
        linearLayout.addView(c, layoutParams);
        linearLayout.addView(c2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.g0 = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(b(12), b(9), b(12), b(9));
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setCornerRadius(b(14));
        gradientDrawable4.setColor(-267051985);
        gradientDrawable4.setStroke(b(1), 1090519039);
        linearLayout2.setBackground(gradientDrawable4);
        this.h0 = linearLayout2;
        setOrientation(1);
        addView(frameLayout, new LinearLayout.LayoutParams(b(52), b(52)));
        I i = new I(this, 3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(b(22), b(22));
        layoutParams2.rightMargin = b(6);
        linearLayout3.addView(imageView2, layoutParams2);
        linearLayout3.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(linearLayout3, (ViewGroup.LayoutParams) i.l(0));
        linearLayout2.addView(textView3, (ViewGroup.LayoutParams) i.l(5));
        linearLayout2.addView(textView4, (ViewGroup.LayoutParams) i.l(4));
        linearLayout2.addView(textView5, (ViewGroup.LayoutParams) i.l(6));
        linearLayout2.addView(linearLayout, (ViewGroup.LayoutParams) i.l(8));
        addView(linearLayout2, new LinearLayout.LayoutParams(b(240), -2));
        final int i2 = 0;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: q5
            public final /* synthetic */ C6983r5 O;

            {
                this.O = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        InterfaceC0543Ff0 interfaceC0543Ff0 = this.O.N;
                        if (interfaceC0543Ff0 != null) {
                            interfaceC0543Ff0.l(Boolean.TRUE);
                            return;
                        }
                        return;
                    default:
                        InterfaceC0543Ff0 interfaceC0543Ff02 = this.O.N;
                        if (interfaceC0543Ff02 != null) {
                            interfaceC0543Ff02.l(Boolean.FALSE);
                            return;
                        }
                        return;
                }
            }
        });
        final int i3 = 1;
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: q5
            public final /* synthetic */ C6983r5 O;

            {
                this.O = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        InterfaceC0543Ff0 interfaceC0543Ff0 = this.O.N;
                        if (interfaceC0543Ff0 != null) {
                            interfaceC0543Ff0.l(Boolean.TRUE);
                            return;
                        }
                        return;
                    default:
                        InterfaceC0543Ff0 interfaceC0543Ff02 = this.O.N;
                        if (interfaceC0543Ff02 != null) {
                            interfaceC0543Ff02.l(Boolean.FALSE);
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.setVisibility(this.Q ? 0 : 8);
        linearLayout2.setVisibility(this.Q ? 8 : 0);
        this.i0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private final void setCollapsed(boolean z) {
        if (this.Q == z) {
            return;
        }
        this.Q = z;
        this.V.setVisibility(z ? 0 : 8);
        this.h0.setVisibility(this.Q ? 8 : 0);
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.P;
        if (interfaceC0439Ef0 != null) {
            interfaceC0439Ef0.a();
        }
    }

    public final void a(T5 t5) {
        int i;
        Object obj;
        Object obj2;
        Object obj3;
        String str;
        EnumC7733u5 a;
        List list = t5.b;
        EnumC4655hm enumC4655hm = null;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((C8233w5) it.next()).c == 3 && (i = i + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it2.next();
                if (((C8233w5) obj).c == 2) {
                    break;
                }
            }
        }
        C8233w5 c8233w5 = (C8233w5) obj;
        Iterator it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj2 = null;
                break;
            } else {
                obj2 = it3.next();
                if (((C8233w5) obj2).c == 4) {
                    break;
                }
            }
        }
        C8233w5 c8233w52 = (C8233w5) obj2;
        Iterator it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                obj3 = null;
                break;
            } else {
                obj3 = it4.next();
                if (((C8233w5) obj3).c == 1) {
                    break;
                }
            }
        }
        C8233w5 c8233w53 = (C8233w5) obj3;
        int i2 = t5.c;
        String str2 = t5.f;
        boolean z = i2 == 3 && str2 != null;
        this.R = z;
        if (z && this.Q) {
            setCollapsed(false);
        }
        C3419cq1 c3419cq1 = AbstractC4983j5.a;
        EnumC4655hm a2 = AbstractC4983j5.a(getContext());
        String str3 = (String) SK.T((List) MayaForegroundService.s6.N.getValue());
        if (str3 != null && (a = AbstractC7983v5.a(str3)) != null) {
            enumC4655hm = a.N;
        }
        if (a2 == null) {
            a2 = enumC4655hm == null ? EnumC4655hm.Z : enumC4655hm;
        }
        int f = AbstractC8324wR2.f(a2);
        this.T.setImageResource(f);
        this.W.setImageResource(f);
        TextView textView = this.U;
        if (this.R) {
            str = "!";
        } else if (c8233w52 != null) {
            str = "✕";
        } else if (true ^ list.isEmpty()) {
            str = i + "/" + list.size();
        } else {
            str = "";
        }
        textView.setText(str);
        CharSequence text = textView.getText();
        textView.setVisibility((text == null || text.length() == 0) ? 8 : 0);
        TextView textView2 = this.c0;
        String str4 = t5.a;
        if (AbstractC2396Xa2.p(str4)) {
            str4 = AbstractC8320wQ2.h(getContext(), R.string.shell_overlay_task, new Object[0]);
        }
        textView2.setText(str4);
        TextView textView3 = this.d0;
        C5040jJ0 c5040jJ0 = new C5040jJ0();
        if (i > 0) {
            c5040jJ0.add(AbstractC8320wQ2.h(getContext(), R.string.shell_overlay_steps_done, i + "/" + list.size()));
        }
        if (c8233w5 != null) {
            c5040jJ0.add("⏳ " + c8233w5.a + ". " + AbstractC1564Pa2.p0(60, c8233w5.b));
        }
        if (c8233w52 != null) {
            c5040jJ0.add("❌ " + c8233w52.a + ". " + AbstractC1564Pa2.p0(60, c8233w52.b));
        }
        if (c8233w53 != null) {
            c5040jJ0.add("◻️ " + c8233w53.a + ". " + AbstractC1564Pa2.p0(60, c8233w53.b));
        }
        textView3.setText(SK.R(AbstractC4716i03.e(c5040jJ0), "\n", null, null, null, 62));
        textView3.setVisibility(list.isEmpty() ? 8 : 0);
        TextView textView4 = this.e0;
        String str5 = t5.d;
        textView4.setText(str5);
        textView4.setVisibility(AbstractC2396Xa2.p(str5) ? 8 : 0);
        TextView textView5 = this.f0;
        if (str2 == null) {
            str2 = "";
        }
        textView5.setText(str2);
        textView5.setVisibility(this.R ? 0 : 8);
        this.g0.setVisibility(this.R ? 0 : 8);
    }

    public final int b(int i) {
        return (int) (i * this.S);
    }

    public final TextView c(int i, String str) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setTextSize(13.0f);
        textView.setGravity(17);
        textView.setPadding(b(10), b(9), b(10), b(9));
        textView.setClickable(true);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(b(12));
        gradientDrawable.setColor(i);
        textView.setBackground(gradientDrawable);
        return textView;
    }

    public final boolean getCollapsed() {
        return this.Q;
    }

    public final InterfaceC0543Ff0 getOnConfirm() {
        return this.N;
    }

    public final InterfaceC0439Ef0 getOnModeChanged() {
        return this.P;
    }

    public final InterfaceC0959Jf0 getOnMove() {
        return this.O;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0.start();
        this.b0.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.a0.cancel();
        this.b0.cancel();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.j0 = motionEvent.getRawX();
            this.k0 = motionEvent.getRawY();
            this.l0 = motionEvent.getRawX();
            this.m0 = motionEvent.getRawY();
            this.n0 = false;
        } else if (actionMasked == 2 && !this.n0) {
            float abs = Math.abs(motionEvent.getRawX() - this.j0);
            int i = this.i0;
            if (abs > i || Math.abs(motionEvent.getRawY() - this.k0) > i) {
                this.n0 = true;
            }
        }
        return this.n0;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.j0 = motionEvent.getRawX();
            this.k0 = motionEvent.getRawY();
            this.l0 = motionEvent.getRawX();
            this.m0 = motionEvent.getRawY();
            this.n0 = false;
        } else if (actionMasked == 1) {
            if (!this.n0 && (!this.R || this.Q)) {
                setCollapsed(!this.Q);
            }
            this.n0 = false;
        } else if (actionMasked == 2) {
            if (!this.n0) {
                float abs = Math.abs(motionEvent.getRawX() - this.j0);
                int i = this.i0;
                if (abs > i || Math.abs(motionEvent.getRawY() - this.k0) > i) {
                    this.n0 = true;
                }
            }
            if (this.n0) {
                InterfaceC0959Jf0 interfaceC0959Jf0 = this.O;
                if (interfaceC0959Jf0 != null) {
                    interfaceC0959Jf0.j(Integer.valueOf((int) (motionEvent.getRawX() - this.l0)), Integer.valueOf((int) (motionEvent.getRawY() - this.m0)));
                }
                this.l0 = motionEvent.getRawX();
                this.m0 = motionEvent.getRawY();
            }
        } else if (actionMasked == 3) {
            this.n0 = false;
        }
        return true;
    }

    public final void setOnConfirm(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.N = interfaceC0543Ff0;
    }

    public final void setOnModeChanged(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.P = interfaceC0439Ef0;
    }

    public final void setOnMove(InterfaceC0959Jf0 interfaceC0959Jf0) {
        this.O = interfaceC0959Jf0;
    }
}
