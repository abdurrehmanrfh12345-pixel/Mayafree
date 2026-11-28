package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.SystemClock;
import android.service.wallpaper.WallpaperService;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;

/* loaded from: classes.dex */
public final class E61 extends WallpaperService.Engine {
    public static final /* synthetic */ int J = 0;
    public final V8 A;
    public volatile boolean B;
    public boolean C;
    public EnumC2336Wl2 D;
    public C7420sp2 E;
    public volatile boolean F;
    public boolean G;
    public String H;
    public final /* synthetic */ MayaWallpaperService I;
    public C4740i61 a;
    public volatile MediaPlayer b;
    public Surface c;
    public EnumC7155rm d;
    public EnumC7155rm e;
    public long f;
    public int g;
    public long h;
    public boolean i;
    public boolean j;
    public volatile C3808eO1 k;
    public final Semaphore l;
    public volatile long m;
    public String n;
    public boolean o;
    public RG p;
    public final C0264Cn1 q;
    public boolean r;
    public C6906qm s;
    public volatile boolean t;
    public EnumC5732m41 u;
    public EnumC1463Ob1 v;
    public float w;
    public final AS x;
    public volatile boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E61(MayaWallpaperService mayaWallpaperService) {
        super(mayaWallpaperService);
        this.I = mayaWallpaperService;
        this.l = new Semaphore(1);
        this.p = new RG(M30.N, 0L, 0L, null, null, 126);
        this.q = new C0264Cn1();
        this.u = EnumC5732m41.N;
        this.v = EnumC1463Ob1.O;
        C2192Vb2 a = AbstractC5565lP0.a();
        RV rv = AbstractC7349sY.a;
        this.x = AbstractC5815mP0.a(AbstractC6588pV.c(a, AbstractC5315kP0.a));
        this.A = new V8(new C2893ak0(this, 20), new C7450sx0(this, 14));
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0167, code lost:
    
        if (defpackage.TX2.b(r4, r7 != null ? r7.a : null) != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(E61 e61, CS cs) {
        C5240k61 c5240k61;
        EnumC7579tT enumC7579tT;
        int i;
        Object a;
        V41 v41;
        Object h;
        EnumC2336Wl2 enumC2336Wl2;
        E61 e612;
        String str;
        V41 v412;
        List list;
        QY1 qy1;
        E61 e613 = e61;
        e61.getClass();
        if (cs instanceof C5240k61) {
            c5240k61 = (C5240k61) cs;
            int i2 = c5240k61.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5240k61.X = i2 - Integer.MIN_VALUE;
                Object obj = c5240k61.V;
                enumC7579tT = EnumC7579tT.N;
                i = c5240k61.X;
                if (i != 0) {
                    LX2.c(obj);
                    IW1 d = IW1.g.d(e613.I.getApplicationContext());
                    c5240k61.Q = e613;
                    c5240k61.X = 1;
                    obj = AbstractC7070rQ2.i(d.f, c5240k61);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            V41 v413 = c5240k61.R;
                            E61 e614 = c5240k61.Q;
                            LX2.c(obj);
                            v41 = v413;
                            e613 = e614;
                            List list2 = (List) obj;
                            EnumC2336Wl2 enumC2336Wl22 = (EnumC2336Wl2) C4536hI0.w.r(e613.I.getApplicationContext()).p.N.getValue();
                            e613.D = enumC2336Wl22;
                            String str2 = v41.W;
                            String str3 = v41.V;
                            String str4 = v41.n;
                            e613.E = new C7420sp2(str2, str3, str4);
                            EnumC0392Dt1.O.getClass();
                            String str5 = C0555Fi0.j(str4).N;
                            LV lv = AbstractC7349sY.b;
                            C5490l61 c5490l61 = new C5490l61(str2, list2, v41, str5, enumC2336Wl22, e613.I, null);
                            c5240k61.Q = e613;
                            c5240k61.R = v41;
                            c5240k61.S = list2;
                            c5240k61.T = enumC2336Wl22;
                            c5240k61.U = str2;
                            c5240k61.X = 3;
                            h = KX2.h(lv, c5490l61, c5240k61);
                            if (h != enumC7579tT) {
                                return enumC7579tT;
                            }
                            enumC2336Wl2 = enumC2336Wl22;
                            e612 = e613;
                            str = str2;
                            v412 = v41;
                            list = list2;
                            obj = h;
                            qy1 = (QY1) obj;
                            if (AbstractC2396Xa2.p(str)) {
                            }
                            C0589Fq2 c0589Fq2 = C0589Fq2.a;
                            if (qy1 != null) {
                            }
                            return c0589Fq2;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = c5240k61.U;
                        enumC2336Wl2 = c5240k61.T;
                        list = c5240k61.S;
                        v412 = c5240k61.R;
                        e612 = c5240k61.Q;
                        LX2.c(obj);
                        qy1 = (QY1) obj;
                        if (AbstractC2396Xa2.p(str)) {
                            String str6 = v412.V;
                            if (AbstractC2396Xa2.p(str6)) {
                                str6 = "(default)";
                            }
                            str = "(follow)" + ((Object) str6);
                        }
                        C0589Fq2 c0589Fq22 = C0589Fq2.a;
                        if (qy1 != null) {
                            File file = W5.a;
                            String lowerCase = enumC2336Wl2.name().toLowerCase(Locale.ROOT);
                            int size = list.size();
                            StringBuilder o = AbstractC8195vw.o("WALLPAPER no usable pack — wanted=", str, ", tier=", lowerCase, ", catalog=");
                            o.append(size);
                            W5.c(o.toString());
                            if (e612.r) {
                                e612.b();
                            }
                        } else {
                            if (e612.r) {
                                String str7 = qy1.a.a;
                                C6906qm c6906qm = e612.s;
                            }
                            if (e612.r) {
                                e612.b();
                            }
                            e612.s = qy1.a;
                            e612.p = new RG(qy1.b, 45000L, 45000L, null, null, 114);
                            e612.r = true;
                            if (!e612.isPreview()) {
                                C6906qm c6906qm2 = MayaWallpaperService.N;
                                C6906qm c6906qm3 = qy1.a;
                                MayaWallpaperService.N = true ^ c6906qm3.i ? c6906qm3 : null;
                            }
                            File file2 = W5.a;
                            String str8 = qy1.a.a;
                            int size2 = qy1.b.size();
                            boolean z = qy1.a.i;
                            String lowerCase2 = enumC2336Wl2.name().toLowerCase(Locale.ROOT);
                            boolean isPreview = e612.isPreview();
                            StringBuilder q = AbstractC5894mj.q("WALLPAPER pack=", size2, str8, " clips=", " scene=");
                            q.append(z);
                            q.append(" wanted=");
                            q.append(str);
                            q.append(" tier=");
                            q.append(lowerCase2);
                            q.append(" preview=");
                            q.append(isPreview);
                            W5.c(q.toString());
                            e612.e();
                        }
                        return c0589Fq22;
                    }
                    e613 = c5240k61.Q;
                    LX2.c(obj);
                }
                V41 v414 = (V41) obj;
                C6656pm c6656pm = C6656pm.a;
                Context applicationContext = e613.I.getApplicationContext();
                c5240k61.Q = e613;
                c5240k61.R = v414;
                c5240k61.X = 2;
                a = c6656pm.a(applicationContext, c5240k61);
                if (a != enumC7579tT) {
                    return enumC7579tT;
                }
                v41 = v414;
                obj = a;
                List list22 = (List) obj;
                EnumC2336Wl2 enumC2336Wl222 = (EnumC2336Wl2) C4536hI0.w.r(e613.I.getApplicationContext()).p.N.getValue();
                e613.D = enumC2336Wl222;
                String str22 = v41.W;
                String str32 = v41.V;
                String str42 = v41.n;
                e613.E = new C7420sp2(str22, str32, str42);
                EnumC0392Dt1.O.getClass();
                String str52 = C0555Fi0.j(str42).N;
                LV lv2 = AbstractC7349sY.b;
                C5490l61 c5490l612 = new C5490l61(str22, list22, v41, str52, enumC2336Wl222, e613.I, null);
                c5240k61.Q = e613;
                c5240k61.R = v41;
                c5240k61.S = list22;
                c5240k61.T = enumC2336Wl222;
                c5240k61.U = str22;
                c5240k61.X = 3;
                h = KX2.h(lv2, c5490l612, c5240k61);
                if (h != enumC7579tT) {
                }
            }
        }
        c5240k61 = new C5240k61(e613, cs);
        Object obj2 = c5240k61.V;
        enumC7579tT = EnumC7579tT.N;
        i = c5240k61.X;
        if (i != 0) {
        }
        V41 v4142 = (V41) obj2;
        C6656pm c6656pm2 = C6656pm.a;
        Context applicationContext2 = e613.I.getApplicationContext();
        c5240k61.Q = e613;
        c5240k61.R = v4142;
        c5240k61.X = 2;
        a = c6656pm2.a(applicationContext2, c5240k61);
        if (a != enumC7579tT) {
        }
    }

    public final void b() {
        this.r = false;
        if (!isPreview()) {
            C6906qm c6906qm = MayaWallpaperService.N;
            MayaWallpaperService.N = null;
        }
        this.s = null;
        this.p = new RG(M30.N, 0L, 0L, null, null, 126);
        c();
        this.d = null;
        this.o = false;
        this.A.n = 0;
        this.A.o = 0;
        this.A.p = false;
    }

    public final void c() {
        C3808eO1 c3808eO1 = this.k;
        if (c3808eO1 != null) {
            this.k = null;
            c3808eO1.R = true;
            c3808eO1.interrupt();
        }
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer == null) {
            return;
        }
        this.b = null;
        this.e = null;
        if (this.g == 0) {
            this.h = SystemClock.uptimeMillis();
        }
        this.g++;
        Thread thread = new Thread(new RunnableC4731i40(12, this, mediaPlayer));
        thread.setDaemon(true);
        thread.start();
    }

    public final void d(String str) {
        if (TX2.b(this.H, str)) {
            return;
        }
        this.H = str;
        File file = W5.a;
        YK1.d("WALLPAPER ", str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0282, code lost:
    
        if (r0 != null) goto L121;
     */
    /* JADX WARN: Type inference failed for: r0v65, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        Object rk1;
        StackTraceElement stackTraceElement;
        String str;
        String methodName;
        String x0;
        String str2;
        int i = 0;
        if (AbstractC3098bY2.a) {
            d("idle: light mode after a crash loop, no player started");
            return;
        }
        if (!this.r) {
            d("idle: no pack loaded yet");
            return;
        }
        C6906qm c6906qm = this.s;
        if (c6906qm == null) {
            d("idle: no character");
            return;
        }
        if (c6906qm.i) {
            if (this.t) {
                if (this.k != null && this.d != null) {
                    this.H = null;
                    return;
                }
                if (this.o) {
                    d("idle: scene " + c6906qm.a + " could not be played on this show");
                    return;
                }
                ConcurrentHashMap concurrentHashMap = AbstractC0570Fm.a;
                Context applicationContext = this.I.getApplicationContext();
                EnumC7155rm enumC7155rm = EnumC7155rm.Z;
                File c = AbstractC0570Fm.c(applicationContext, c6906qm, enumC7155rm);
                if (c == null) {
                    d("idle: scene " + c6906qm.a + " is not on the phone");
                    return;
                }
                this.H = null;
                Surface surface = this.c;
                if (surface == null) {
                    File file = W5.a;
                    AbstractC8195vw.v("WALLPAPER no surface yet — scene ", c6906qm.a, " deferred");
                    return;
                }
                c();
                int i2 = this.g;
                long j = this.h;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (i2 > 0 && uptimeMillis - j < 1500) {
                    this.d = null;
                    return;
                }
                this.A.p = true;
                long j2 = TX2.b(this.n, c6906qm.a) ? this.m : 0L;
                this.n = c6906qm.a;
                ?? obj = new Object();
                C3808eO1 c3808eO1 = new C3808eO1(c, surface, this.l, j2, new C1476Oe2(this, obj, c6906qm, this.I, 11));
                obj.N = c3808eO1;
                this.k = c3808eO1;
                this.d = enumC7155rm;
                Object obj2 = obj.N;
                (obj2 != null ? (C3808eO1) obj2 : null).start();
                return;
            }
            return;
        }
        this.H = null;
        int a = this.q.a(this.u, this.w);
        final EnumC7155rm e = this.p.e(a, this.v, SystemClock.uptimeMillis());
        if (e == null) {
            EnumC1463Ob1 enumC1463Ob1 = this.v;
            StringBuilder sb = new StringBuilder("idle: pack serves nothing for ");
            switch (a) {
                case 1:
                    str2 = "DORMANT";
                    break;
                case 2:
                    str2 = "WAKING";
                    break;
                case 3:
                    str2 = "HEARING";
                    break;
                case 4:
                    str2 = "THINKING";
                    break;
                case 5:
                    str2 = "SPEAKING";
                    break;
                case 6:
                    str2 = "FAULT";
                    break;
                default:
                    str2 = "null";
                    break;
            }
            sb.append(str2);
            sb.append("/");
            sb.append(enumC1463Ob1);
            d(sb.toString());
            return;
        }
        if (e == this.d) {
            return;
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        EnumC7155rm enumC7155rm2 = this.e;
        long j3 = this.f;
        if (!TX2.b(enumC7155rm2, e) || uptimeMillis2 - j3 >= 4000) {
            if (this.e == e) {
                File file2 = W5.a;
                AbstractC8195vw.y(AbstractC8195vw.n("WALLPAPER ", e.N, " was not ready after ", uptimeMillis2 - this.f), " ms, opening it again");
            }
            ConcurrentHashMap concurrentHashMap2 = AbstractC0570Fm.a;
            File c2 = AbstractC0570Fm.c(this.I.getApplicationContext(), c6906qm, e);
            if (c2 == null) {
                File file3 = W5.a;
                IB0.l("WALLPAPER clip missing: ", e.N, " in ", c6906qm.a);
                return;
            }
            Surface surface2 = this.c;
            if (surface2 == null) {
                if (this.i) {
                    return;
                }
                this.i = true;
                File file4 = W5.a;
                AbstractC8195vw.v("WALLPAPER no surface yet — ", e.N, " deferred");
                return;
            }
            c();
            long uptimeMillis3 = SystemClock.uptimeMillis();
            int i3 = this.g;
            long j4 = this.h;
            if (i3 > 0 && uptimeMillis3 - j4 < 1500) {
                this.d = null;
                return;
            }
            if (i3 > 0 && !this.j) {
                this.j = true;
                File file5 = W5.a;
                AbstractC8195vw.y(AbstractC8195vw.m("WALLPAPER the last player has not let go after ", uptimeMillis3 - j4, " ms, opening ", e.N), " anyway");
            }
            this.A.p = false;
            final MediaPlayer mediaPlayer = new MediaPlayer();
            this.b = mediaPlayer;
            MayaWallpaperService mayaWallpaperService = this.I;
            try {
                mediaPlayer.setDataSource(c2.getAbsolutePath());
                mediaPlayer.setSurface(surface2);
                mediaPlayer.setLooping(e.O);
                mediaPlayer.setOnVideoSizeChangedListener(new C3736e61(this, 0));
                mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener(mediaPlayer, e) { // from class: f61
                    public final /* synthetic */ EnumC7155rm b;

                    {
                        this.b = e;
                    }

                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer2) {
                        Object rk12;
                        E61 e61 = E61.this;
                        EnumC7155rm enumC7155rm3 = this.b;
                        if (mediaPlayer2 != e61.b) {
                            return;
                        }
                        e61.e = null;
                        try {
                            mediaPlayer2.start();
                            rk12 = C0589Fq2.a;
                        } catch (Throwable th) {
                            rk12 = new RK1(th);
                        }
                        if (!(rk12 instanceof RK1)) {
                            e61.d = enumC7155rm3;
                            File file6 = W5.a;
                            W5.c("WALLPAPER playing " + enumC7155rm3.N + " loops=" + enumC7155rm3.O);
                        }
                        Throwable a2 = SK1.a(rk12);
                        if (a2 != null) {
                            File file7 = W5.a;
                            IB0.l("WALLPAPER start refused ", enumC7155rm3.N, ": ", a2.getClass().getSimpleName());
                            e61.d = null;
                        }
                    }
                });
                mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: g61
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer2) {
                        RG rg = E61.this.p;
                        rg.j = false;
                        rg.k = false;
                        rg.o = true;
                    }
                });
                mediaPlayer.setOnErrorListener(new C4489h61(e, this, mayaWallpaperService, i));
                mediaPlayer.prepareAsync();
                this.e = e;
                this.f = SystemClock.uptimeMillis();
                rk1 = C0589Fq2.a;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Throwable a2 = SK1.a(rk1);
            if (a2 != null) {
                File file6 = W5.a;
                String str3 = e.N;
                String simpleName = a2.getClass().getSimpleName();
                String message = a2.getMessage();
                if (message == null) {
                    message = "";
                }
                String p0 = AbstractC1564Pa2.p0(90, message);
                StackTraceElement[] stackTrace = a2.getStackTrace();
                int length = stackTrace.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        stackTraceElement = null;
                        break;
                    }
                    stackTraceElement = stackTrace[i4];
                    if (AbstractC2396Xa2.u(stackTraceElement.getClassName(), "android.media.", false)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (stackTraceElement != null && (methodName = stackTraceElement.getMethodName()) != null && (x0 = AbstractC1564Pa2.x0(methodName, '_')) != null) {
                    str = AbstractC1564Pa2.p0(32, x0);
                    if (str.length() == 0) {
                        str = null;
                    }
                }
                str = "?";
                StringBuilder o = AbstractC8195vw.o("WALLPAPER cannot open ", str3, ": ", simpleName, " ");
                o.append(p0);
                o.append(" at=");
                o.append(str);
                W5.c(o.toString());
                this.d = null;
                c();
            }
        }
    }

    public final void f(boolean z) {
        if (z) {
            this.C = true;
        }
        if (this.B) {
            return;
        }
        if (!this.r || this.C) {
            this.B = true;
            this.C = false;
            KX2.d(this.x, null, 0, new D61(this, null), 3);
        }
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onCreate(SurfaceHolder surfaceHolder) {
        Object value;
        super.onCreate(surfaceHolder);
        setTouchEventsEnabled(true);
        File file = W5.a;
        boolean isPreview = isPreview();
        MayaWallpaperService mayaWallpaperService = this.I;
        W5.c("WALLPAPER engine created preview=" + isPreview + " lowRam=" + AbstractC3211c03.a(mayaWallpaperService.getApplicationContext()));
        if (!isPreview()) {
            this.z = true;
            M92 m92 = MayaWallpaperService.O;
            do {
                value = m92.getValue();
            } while (!m92.h(value, Integer.valueOf(((Number) value).intValue() + 1)));
        }
        C4740i61 c4740i61 = new C4740i61(this, mayaWallpaperService);
        c4740i61.setEGLContextClientVersion(2);
        c4740i61.setEGLConfigChooser(8, 8, 8, 8, 0, 0);
        c4740i61.setRenderer(this.A);
        c4740i61.setRenderMode(1);
        this.a = c4740i61;
        f(false);
        C5990n61 c5990n61 = new C5990n61(mayaWallpaperService, this, null);
        AS as = this.x;
        KX2.d(as, null, 0, c5990n61, 3);
        KX2.d(as, null, 0, new C6740q61(mayaWallpaperService, this, null), 3);
        KX2.d(as, null, 0, new C6989r61(this, null), 3);
        KX2.d(as, null, 0, new C7239s61(this, null), 3);
        KX2.d(as, null, 0, new C7489t61(this, null), 3);
        KX2.d(as, null, 0, new C7739u61(this, null), 3);
        KX2.d(as, null, 0, new C7989v61(this, null), 3);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onDestroy() {
        Object value;
        int intValue;
        if (!isPreview()) {
            C6906qm c6906qm = MayaWallpaperService.N;
            MayaWallpaperService.N = null;
        }
        if (this.z) {
            this.z = false;
            M92 m92 = MayaWallpaperService.O;
            do {
                value = m92.getValue();
                intValue = ((Number) value).intValue() - 1;
                if (intValue < 0) {
                    intValue = 0;
                }
            } while (!m92.h(value, Integer.valueOf(intValue)));
        }
        c();
        C4740i61 c4740i61 = this.a;
        if (c4740i61 != null) {
            c4740i61.a();
        }
        this.a = null;
        Surface surface = this.c;
        if (surface != null) {
            surface.release();
        }
        this.c = null;
        AbstractC5815mP0.b(this.x, null);
        super.onDestroy();
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
        c();
        C4740i61 c4740i61 = this.a;
        if (c4740i61 != null) {
            c4740i61.onPause();
        }
        super.onSurfaceDestroyed(surfaceHolder);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.p.v = true;
            e();
        }
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onVisibilityChanged(boolean z) {
        File file = W5.a;
        AT0.l("WALLPAPER visible=", z);
        this.t = z;
        boolean z2 = false;
        if (z) {
            C4740i61 c4740i61 = this.a;
            if (c4740i61 != null) {
                c4740i61.onResume();
            }
            if (!this.G) {
                this.G = true;
                KX2.d(this.x, AbstractC7349sY.b, 0, new C4989j61(this.I, null), 2);
            }
            f(true);
            MediaPlayer mediaPlayer = this.b;
            if (mediaPlayer != null) {
                try {
                    mediaPlayer.start();
                } catch (Throwable unused) {
                }
            }
            this.o = false;
            e();
            return;
        }
        c();
        this.d = null;
        C6906qm c6906qm = this.s;
        if (c6906qm != null && c6906qm.i) {
            z2 = true;
        }
        C4740i61 c4740i612 = this.a;
        if (c4740i612 != null) {
            c4740i612.setPreserveEGLContextOnPause(z2);
        }
        C4740i61 c4740i613 = this.a;
        if (c4740i613 != null) {
            c4740i613.onPause();
        }
        if (z2) {
            return;
        }
        Surface surface = this.c;
        if (surface != null) {
            surface.release();
        }
        this.c = null;
    }
}
