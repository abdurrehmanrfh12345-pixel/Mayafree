package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Set;

/* renamed from: Jo1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0996Jo1 {
    public static final C1310Mp0 p = new C1310Mp0(7);
    public final Context a;
    public final C6906qm b;
    public final C8190vu2 c;
    public final TextView d;
    public final FrameLayout e;
    public final RG f;
    public long g;
    public final C0264Cn1 h;
    public final C1941Sr i;
    public final Handler j;
    public EnumC5732m41 k;
    public EnumC1463Ob1 l;
    public float m;
    public boolean n;
    public final RunnableC3353ca o;

    public C0996Jo1(Context context, C6906qm c6906qm, Set set) {
        this.a = context;
        this.b = c6906qm;
        C8190vu2 c8190vu2 = new C8190vu2(context);
        c8190vu2.setTraceTag("overlay");
        this.c = c8190vu2;
        TextView textView = new TextView(context);
        textView.setText(AbstractC8320wQ2.h(textView.getContext(), R.string.shell_orb_mic_off, new Object[0]));
        textView.setTextColor(-1);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setTextSize(2, 10.0f);
        int a = a(10);
        int a2 = a(4);
        textView.setPadding(a, a2, a, a2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(a(12));
        gradientDrawable.setColor(Color.argb(190, 0, 0, 0));
        textView.setBackground(gradientDrawable);
        textView.setVisibility(8);
        this.d = textView;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(c8190vu2, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = a(6);
        frameLayout.addView(textView, layoutParams);
        this.e = frameLayout;
        this.f = new RG(set, 0L, 0L, C0892Io1.P, "overlay", 30);
        C7655tm c7655tm = (C7655tm) MayaForegroundService.l6.N.getValue();
        this.g = c7655tm != null ? c7655tm.a : 0L;
        this.h = new C0264Cn1();
        this.i = new C1941Sr();
        this.j = new Handler(Looper.getMainLooper());
        this.k = EnumC5732m41.N;
        this.l = EnumC1463Ob1.O;
        this.o = new RunnableC3353ca(this, 10);
        c8190vu2.setOnOneShotFinished(new C0684Go1(this, 0));
        c8190vu2.setOnFailed(new C0684Go1(this, 1));
    }

    public final int a(int i) {
        return (int) (i * this.a.getResources().getDisplayMetrics().density);
    }

    public final void b() {
        this.n = false;
        this.j.removeCallbacks(this.o);
        C8190vu2 c8190vu2 = this.c;
        c8190vu2.f();
        c8190vu2.j();
    }
}
