package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: k90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5251k90 {
    public final Context a;
    public final WindowManager b;
    public final Handler c;
    public LinearLayout d;
    public C6264oC1 e;
    public C3246c90 f;
    public TextView g;
    public C1237Lx h;
    public EC1 i;
    public ExecutorService j;
    public ZB1 k;
    public C1634Ps0 l;
    public volatile String m;
    public volatile List n;
    public volatile long o;
    public volatile boolean p;
    public final C1265Me q;
    public volatile C2035To1 r;
    public volatile String s;
    public volatile long t;
    public volatile int u;
    public final RunnableC3497d90 v;

    public C5251k90(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = (WindowManager) applicationContext.getSystemService(WindowManager.class);
        this.c = new Handler(Looper.getMainLooper());
        this.m = "back";
        this.n = H30.N;
        this.q = new C1265Me(5, 3, 1);
        this.v = new RunnableC3497d90(this, 1);
    }

    public static String g(C70 c70) {
        String str;
        int ordinal = c70.b.a.ordinal();
        O80 o80 = c70.b;
        if (ordinal == 0) {
            N80 n80 = o80.b;
            return (n80 == null || (str = n80.b) == null) ? "?" : str;
        }
        if (ordinal == 1) {
            N80 n802 = o80.b;
            return AbstractC5894mj.s("Maybe ", n802 != null ? n802.b : null);
        }
        if (ordinal == 2) {
            return "Unknown";
        }
        if (ordinal == 3) {
            return "Too far";
        }
        throw new RuntimeException();
    }

    public static /* synthetic */ boolean j(C5251k90 c5251k90, String str, List list, String str2, int i) {
        if ((i & 4) != 0) {
            str2 = "Maya · face scan";
        }
        return c5251k90.i(str, list, str2, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, CS cs) {
        C4249g90 c4249g90;
        EnumC7579tT enumC7579tT;
        int i;
        C5251k90 c5251k90;
        long elapsedRealtime;
        C1265Me c1265Me;
        if (cs instanceof C4249g90) {
            c4249g90 = (C4249g90) cs;
            int i2 = c4249g90.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4249g90.U = i2 - Integer.MIN_VALUE;
                Object obj = c4249g90.S;
                enumC7579tT = EnumC7579tT.N;
                i = c4249g90.U;
                if (i != 0) {
                    LX2.c(obj);
                    c5251k90 = this;
                    elapsedRealtime = SystemClock.elapsedRealtime() + j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    elapsedRealtime = c4249g90.R;
                    c5251k90 = c4249g90.Q;
                    LX2.c(obj);
                }
                do {
                    c1265Me = c5251k90.q;
                    if (c1265Me.d() >= c1265Me.O || SystemClock.elapsedRealtime() >= elapsedRealtime) {
                        return c5251k90.q.h();
                    }
                    c4249g90.Q = c5251k90;
                    c4249g90.R = elapsedRealtime;
                    c4249g90.U = 1;
                } while (AbstractC4040fJ2.d(120L, c4249g90) != enumC7579tT);
                return enumC7579tT;
            }
        }
        c4249g90 = new C4249g90(this, cs);
        Object obj2 = c4249g90.S;
        enumC7579tT = EnumC7579tT.N;
        i = c4249g90.U;
        if (i != 0) {
        }
        do {
            c1265Me = c5251k90.q;
            if (c1265Me.d() >= c1265Me.O) {
                c4249g90.Q = c5251k90;
                c4249g90.R = elapsedRealtime;
                c4249g90.U = 1;
            }
            return c5251k90.q.h();
        } while (AbstractC4040fJ2.d(120L, c4249g90) != enumC7579tT);
        return enumC7579tT;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[LOOP:0: B:11:0x003d->B:20:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, CS cs) {
        C4500h90 c4500h90;
        EnumC7579tT enumC7579tT;
        int i;
        C5251k90 c5251k90;
        long elapsedRealtime;
        if (cs instanceof C4500h90) {
            c4500h90 = (C4500h90) cs;
            int i2 = c4500h90.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4500h90.U = i2 - Integer.MIN_VALUE;
                Object obj = c4500h90.S;
                enumC7579tT = EnumC7579tT.N;
                i = c4500h90.U;
                if (i != 0) {
                    LX2.c(obj);
                    c5251k90 = this;
                    elapsedRealtime = SystemClock.elapsedRealtime() + j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    elapsedRealtime = c4500h90.R;
                    c5251k90 = c4500h90.Q;
                    LX2.c(obj);
                }
                while (c5251k90.u == 0 && SystemClock.elapsedRealtime() < elapsedRealtime) {
                    c4500h90.Q = c5251k90;
                    c4500h90.R = elapsedRealtime;
                    c4500h90.U = 1;
                    if (AbstractC4040fJ2.d(100L, c4500h90) != enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return Boolean.valueOf(c5251k90.u > 0);
            }
        }
        c4500h90 = new C4500h90(this, cs);
        Object obj2 = c4500h90.S;
        enumC7579tT = EnumC7579tT.N;
        i = c4500h90.U;
        if (i != 0) {
        }
        while (c5251k90.u == 0) {
            c4500h90.Q = c5251k90;
            c4500h90.R = elapsedRealtime;
            c4500h90.U = 1;
            if (AbstractC4040fJ2.d(100L, c4500h90) != enumC7579tT) {
            }
        }
        return Boolean.valueOf(c5251k90.u > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum c(long j, CS cs) {
        C4751i90 c4751i90;
        int i;
        C2035To1 c2035To1;
        long elapsedRealtime;
        EnumC1931So1 enumC1931So1;
        EnumC1931So1 b;
        if (cs instanceof C4751i90) {
            c4751i90 = (C4751i90) cs;
            int i2 = c4751i90.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4751i90.U = i2 - Integer.MIN_VALUE;
                Object obj = c4751i90.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4751i90.U;
                if (i != 0) {
                    LX2.c(obj);
                    C2035To1 c2035To12 = this.r;
                    if (c2035To12 == null) {
                        return EnumC1931So1.S;
                    }
                    c2035To1 = c2035To12;
                    elapsedRealtime = SystemClock.elapsedRealtime() + j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    elapsedRealtime = c4751i90.R;
                    c2035To1 = c4751i90.Q;
                    LX2.c(obj);
                }
                while (SystemClock.elapsedRealtime() < elapsedRealtime) {
                    synchronized (c2035To1) {
                        b = c2035To1.b(SystemClock.elapsedRealtime());
                    }
                    if (b.a()) {
                        return b;
                    }
                    c4751i90.Q = c2035To1;
                    c4751i90.R = elapsedRealtime;
                    c4751i90.U = 1;
                    if (AbstractC4040fJ2.d(150L, c4751i90) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                synchronized (c2035To1) {
                    enumC1931So1 = c2035To1.d.a() ? c2035To1.d : EnumC1931So1.S;
                }
                return enumC1931So1;
            }
        }
        c4751i90 = new C4751i90(this, cs);
        Object obj2 = c4751i90.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4751i90.U;
        if (i != 0) {
        }
        while (SystemClock.elapsedRealtime() < elapsedRealtime) {
        }
        synchronized (c2035To1) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs) {
        C5000j90 c5000j90;
        int i;
        C6264oC1 c6264oC1;
        C5251k90 c5251k90;
        EC1 ec1;
        boolean z = false;
        if (cs instanceof C5000j90) {
            c5000j90 = (C5000j90) cs;
            int i2 = c5000j90.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5000j90.U = i2 - Integer.MIN_VALUE;
                Object obj = c5000j90.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5000j90.U;
                if (i != 0) {
                    LX2.c(obj);
                    C6264oC1 c6264oC12 = this.e;
                    if (c6264oC12 == null) {
                        return Boolean.FALSE;
                    }
                    c5000j90.Q = this;
                    c5000j90.R = c6264oC12;
                    c5000j90.U = 1;
                    Context context = this.a;
                    SM1 sm1 = new SM1(UX2.b(c5000j90));
                    try {
                        RunnableC3508dC b = EC1.b(context);
                        b.a(new RunnableC1549Ox(sm1, this, b), RQ2.c(context));
                    } catch (Throwable unused) {
                        sm1.k(null);
                    }
                    Object a = sm1.a();
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6264oC1 = c6264oC12;
                    obj = a;
                    c5251k90 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6264oC1 = c5000j90.R;
                    c5251k90 = c5000j90.Q;
                    LX2.c(obj);
                }
                ec1 = (EC1) obj;
                if (ec1 != null) {
                    return Boolean.FALSE;
                }
                try {
                    C1237Lx c1237Lx = new C1237Lx(1);
                    c1237Lx.O.g(EnumC6037nI0.R);
                    ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                    ZB1 e = new C1322Ms0(2).e();
                    e.E(c6264oC1.getSurfaceProvider());
                    C1322Ms0 c1322Ms0 = new C1322Ms0(0);
                    c1322Ms0.f();
                    c1322Ms0.g();
                    C1634Ps0 c = c1322Ms0.c();
                    c.F(newSingleThreadExecutor, new N2(c5251k90, 11));
                    ec1.a(c1237Lx, TX2.b(c5251k90.m, "front") ? C6204ny.b : C6204ny.c, e, c);
                    c5251k90.h = c1237Lx;
                    c5251k90.i = ec1;
                    c5251k90.j = newSingleThreadExecutor;
                    c5251k90.k = e;
                    c5251k90.l = c;
                    z = true;
                } catch (Exception e2) {
                    File file = W5.a;
                    String simpleName = e2.getClass().getSimpleName();
                    String message = e2.getMessage();
                    IB0.l("FACE overlay bind failed ", simpleName, ": ", message != null ? AbstractC1564Pa2.p0(120, message) : null);
                }
                return Boolean.valueOf(z);
            }
        }
        c5000j90 = new C5000j90(this, cs);
        Object obj2 = c5000j90.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5000j90.U;
        if (i != 0) {
        }
        ec1 = (EC1) obj2;
        if (ec1 != null) {
        }
    }

    public final void e() {
        if (!TX2.b(Looper.myLooper(), Looper.getMainLooper())) {
            this.c.post(new RunnableC3497d90(this, 0));
            return;
        }
        this.c.removeCallbacks(this.v);
        this.p = true;
        h();
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            try {
                this.b.removeView(linearLayout);
            } catch (Throwable unused) {
            }
        }
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
    }

    public final void f() {
        Object rk1;
        C6264oC1 c6264oC1 = this.e;
        if (c6264oC1 == null) {
            return;
        }
        try {
            rk1 = c6264oC1.getBitmap();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        Bitmap bitmap = (Bitmap) rk1;
        if (bitmap == null) {
            return;
        }
        ViewParent parent = c6264oC1.getParent();
        FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout == null) {
            return;
        }
        ImageView imageView = new ImageView(this.a);
        imageView.setImageBitmap(bitmap);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        frameLayout.addView(imageView, 1, new FrameLayout.LayoutParams(-1, -1));
        h();
    }

    public final void h() {
        EC1 ec1;
        try {
            C1634Ps0 c1634Ps0 = this.l;
            if (c1634Ps0 != null) {
                c1634Ps0.C();
            }
        } catch (Throwable unused) {
        }
        try {
            ZB1 zb1 = this.k;
            C1634Ps0 c1634Ps02 = this.l;
            if (zb1 != null && c1634Ps02 != null && (ec1 = this.i) != null) {
                ec1.d(zb1, c1634Ps02);
            }
        } catch (Throwable unused2) {
        }
        try {
            C1237Lx c1237Lx = this.h;
            if (c1237Lx != null) {
                c1237Lx.O.g(EnumC6037nI0.N);
            }
        } catch (Throwable unused3) {
        }
        try {
            ExecutorService executorService = this.j;
            if (executorService != null) {
                executorService.shutdown();
            }
        } catch (Throwable unused4) {
        }
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
    }

    public final boolean i(String str, List list, String str2, C2035To1 c2035To1, String str3) {
        if (this.d != null) {
            e();
        }
        this.m = str;
        this.n = list;
        C1265Me c1265Me = this.q;
        synchronized (c1265Me) {
            ((C3886ei) c1265Me.P).clear();
        }
        this.u = 0;
        this.p = false;
        this.r = c2035To1;
        this.s = str3;
        this.t = 0L;
        float f = this.a.getResources().getDisplayMetrics().density;
        int i = (int) (10 * f);
        int min = ((int) Math.min(r4.widthPixels * 0.92f, ((r4.heightPixels * 0.62f) * 3.0f) / 4.0f)) - (i * 2);
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(i, i, i, i);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(22 * f);
        gradientDrawable.setColor(-234024159);
        gradientDrawable.setStroke((int) (2 * f), -11567873);
        linearLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textView = new TextView(this.a);
        textView.setText(str2);
        textView.setTextColor(-1);
        textView.setTextSize(2, 13.0f);
        textView.getPaint().setFakeBoldText(true);
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = new TextView(this.a);
        textView2.setText("✕");
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 18.0f);
        int i2 = i / 2;
        textView2.setPadding(i, 0, 0, i2);
        textView2.setOnClickListener(new ViewOnClickListenerC3747e90(this, 0));
        textView2.setContentDescription("Close face scan");
        linearLayout2.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.a);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(16 * f);
        gradientDrawable2.setColor(-16777216);
        frameLayout.setBackground(gradientDrawable2);
        frameLayout.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        frameLayout.setClipToOutline(true);
        C6264oC1 c6264oC1 = new C6264oC1(this.a);
        c6264oC1.setImplementationMode(EnumC5264kC1.COMPATIBLE);
        c6264oC1.setScaleType(EnumC5764mC1.FILL_CENTER);
        C3246c90 c3246c90 = new C3246c90(this.a);
        frameLayout.addView(c6264oC1, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(c3246c90, new FrameLayout.LayoutParams(-1, -1));
        TextView textView3 = new TextView(this.a);
        textView3.setText("Looking…");
        textView3.setTextColor(-1);
        textView3.setTextSize(2, 19.0f);
        textView3.getPaint().setFakeBoldText(true);
        textView3.setGravity(17);
        textView3.setPadding(0, i, 0, 0);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(min, (min * 4) / 3);
        layoutParams.topMargin = i2;
        linearLayout.addView(frameLayout, layoutParams);
        linearLayout.addView(textView3, new LinearLayout.LayoutParams(-1, -2));
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-2, -2, 2038, 264, -3);
        layoutParams2.gravity = 17;
        try {
            this.b.addView(linearLayout, layoutParams2);
            this.d = linearLayout;
            this.e = c6264oC1;
            this.f = c3246c90;
            this.g = textView3;
            c3246c90.setScanning(true);
            this.c.postDelayed(this.v, 25000L);
            return true;
        } catch (Exception e) {
            File file = W5.a;
            String simpleName = e.getClass().getSimpleName();
            String message = e.getMessage();
            IB0.l("FACE overlay add failed ", simpleName, ": ", message != null ? AbstractC1564Pa2.p0(100, message) : null);
            return false;
        }
    }

    public final void k(List list, long j) {
        String str;
        this.p = true;
        f();
        C3246c90 c3246c90 = this.f;
        if (c3246c90 != null) {
            c3246c90.setScanning(false);
            c3246c90.setProgress(1.0f);
            if (list.isEmpty()) {
                str = "NO FACE";
            } else {
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((C70) it.next()).b.a == M80.N) {
                            str = "MATCH FOUND";
                            break;
                        }
                    }
                }
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((C70) it2.next()).b.a == M80.O) {
                            str = "POSSIBLE MATCH";
                            break;
                        }
                    }
                }
                str = "NO MATCH";
            }
            c3246c90.setVerdict(str);
        }
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(list.isEmpty() ? "No face found" : SK.R(list, "   ", null, null, new I(this, 24), 30));
        }
        this.c.removeCallbacks(this.v);
        this.c.postDelayed(this.v, j);
    }
}
