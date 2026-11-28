package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import android.widget.FrameLayout;
import java.io.File;
import java.util.Iterator;

/* renamed from: vu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8190vu2 extends FrameLayout {
    public static final /* synthetic */ int h0 = 0;
    public InterfaceC0439Ef0 N;
    public InterfaceC0439Ef0 O;
    public InterfaceC0439Ef0 P;
    public String Q;
    public boolean R;
    public final C7940uu2 S;
    public final C7940uu2 T;
    public C7940uu2 U;
    public EnumC7155rm V;
    public File W;
    public boolean a0;
    public EnumC7155rm b0;
    public int c0;
    public long d0;
    public final C4877ie2 e0;
    public final Handler f0;
    public boolean g0;

    public C8190vu2(Context context) {
        super(context);
        this.Q = "home";
        C7940uu2 c7940uu2 = new C7940uu2(this, new C7440su2(context), "A");
        this.S = c7940uu2;
        C7940uu2 c7940uu22 = new C7940uu2(this, new C7440su2(context), "B");
        this.T = c7940uu22;
        this.U = c7940uu2;
        this.e0 = new C4877ie2();
        this.f0 = new Handler(Looper.getMainLooper());
        for (C7940uu2 c7940uu23 : TK.m(c7940uu2, c7940uu22)) {
            c7940uu23.a.setRenderer(c7940uu23.j);
            C7440su2 c7440su2 = c7940uu23.a;
            c7440su2.setAlpha(0.0f);
            addView(c7440su2, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public final void a() {
        final EnumC7155rm enumC7155rm;
        File file;
        String str;
        if (this.g0 || this.a0 || (enumC7155rm = this.V) == null || (file = this.W) == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        C7940uu2 c7940uu2 = this.U;
        C7940uu2 c7940uu22 = this.T;
        C7940uu2 c7940uu23 = this.S;
        final C7940uu2 c7940uu24 = c7940uu2 == c7940uu23 ? c7940uu22 : c7940uu23;
        long j = this.b0 == enumC7155rm ? this.d0 : 0L;
        EnumC7155rm enumC7155rm2 = c7940uu2.e;
        EnumC7155rm enumC7155rm3 = c7940uu24.e;
        boolean z = c7940uu24.f;
        long j2 = c7940uu24.g;
        long j3 = j;
        int C = AbstractC8195vw.C(TX2.b(enumC7155rm2, enumC7155rm) ? (!z || TX2.b(enumC7155rm3, enumC7155rm)) ? 1 : 2 : (TX2.b(enumC7155rm3, enumC7155rm) && z) ? uptimeMillis - j2 >= 4000 ? 4 : 3 : !(c7940uu24.d != null) ? 5 : ((c7940uu24.c != null) || z) ? 6 : (c7940uu24.h <= 0 || uptimeMillis - c7940uu24.i >= 1500) ? uptimeMillis < j3 ? 8 : 9 : 7);
        if (C == 1) {
            e(c7940uu24);
            return;
        }
        String str2 = enumC7155rm.N;
        String str3 = c7940uu24.b;
        if (C == 3) {
            long j4 = uptimeMillis - c7940uu24.g;
            String str4 = this.Q;
            StringBuilder n = AbstractC8195vw.n("AVATAR open failed clip=", str2, ": no answer at=prepare ms=", j4);
            n.append(" slot=");
            n.append(str3);
            n.append(" ");
            n.append(str4);
            W5.c(n.toString());
            e(c7940uu24);
            b(enumC7155rm, uptimeMillis);
            return;
        }
        if (C == 5) {
            e(c7940uu24);
            return;
        }
        if (C != 8) {
            return;
        }
        if (c7940uu24.h > 0) {
            StringBuilder n2 = AbstractC8195vw.n("AVATAR slot ", str3, " not let go after ", uptimeMillis - c7940uu24.i);
            n2.append(" ms, opening ");
            n2.append(str2);
            n2.append(" anyway");
            W5.c(n2.toString());
        }
        if (c7940uu24.c != null) {
            e(c7940uu24);
            return;
        }
        MediaPlayer mediaPlayer = new MediaPlayer();
        c7940uu24.e = enumC7155rm;
        c7940uu24.f = true;
        c7940uu24.g = uptimeMillis;
        String str5 = "setDataSource";
        try {
            mediaPlayer.setDataSource(file.getAbsolutePath());
            mediaPlayer.setSurface(c7940uu24.d);
            mediaPlayer.setLooping(enumC7155rm.O);
            mediaPlayer.setVolume(0.0f, 0.0f);
            mediaPlayer.setOnVideoSizeChangedListener(new C3736e61(c7940uu24, 1));
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: qu2
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    Object rk1;
                    String str6;
                    String str7;
                    EnumC7155rm enumC7155rm4;
                    String str8;
                    C8190vu2 c8190vu2 = this;
                    if (c8190vu2.g0) {
                        return;
                    }
                    C7940uu2 c7940uu25 = c7940uu24;
                    if (c7940uu25.c != mediaPlayer2) {
                        return;
                    }
                    c7940uu25.f = false;
                    long uptimeMillis2 = SystemClock.uptimeMillis() - c7940uu25.g;
                    try {
                        mediaPlayer2.start();
                        rk1 = C0589Fq2.a;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        Throwable a = SK1.a(rk1);
                        String simpleName = a != null ? a.getClass().getSimpleName() : null;
                        String str9 = c8190vu2.Q;
                        StringBuilder sb = new StringBuilder("AVATAR open failed clip=");
                        EnumC7155rm enumC7155rm5 = enumC7155rm;
                        AbstractC3637di0.o(sb, enumC7155rm5.N, ": ", simpleName, " at=start slot=");
                        sb.append(c7940uu25.b);
                        sb.append(" ");
                        sb.append(str9);
                        W5.c(sb.toString());
                        c8190vu2.e(c7940uu25);
                        c8190vu2.b(enumC7155rm5, SystemClock.uptimeMillis());
                        return;
                    }
                    C7940uu2 c7940uu26 = c8190vu2.U;
                    c8190vu2.U = c7940uu25;
                    if (c8190vu2.b0 == c7940uu25.e) {
                        c8190vu2.b0 = null;
                        c8190vu2.c0 = 0;
                    }
                    long uptimeMillis3 = SystemClock.uptimeMillis();
                    C4877ie2 c4877ie2 = c8190vu2.e0;
                    c4877ie2.c++;
                    c4877ie2.a(uptimeMillis3);
                    String str10 = "-";
                    if (c7940uu26 != c7940uu25 && (enumC7155rm4 = c7940uu26.e) != null && (str8 = enumC7155rm4.N) != null) {
                        str10 = str8;
                    }
                    EnumC7155rm enumC7155rm6 = c7940uu25.e;
                    String str11 = "?";
                    if (enumC7155rm6 == null || (str6 = enumC7155rm6.N) == null) {
                        str6 = "?";
                    }
                    String str12 = c8190vu2.Q;
                    StringBuilder o = AbstractC8195vw.o("AVATAR show ", str10, " -> ", str6, " ms=");
                    o.append(uptimeMillis2);
                    o.append(" ");
                    o.append(str12);
                    W5.c(o.toString());
                    if (!c8190vu2.R) {
                        c8190vu2.R = true;
                        EnumC7155rm enumC7155rm7 = c8190vu2.U.e;
                        if (enumC7155rm7 != null && (str7 = enumC7155rm7.N) != null) {
                            str11 = str7;
                        }
                        W5.c("AVATAR first clip shown ".concat(str11));
                        InterfaceC0439Ef0 interfaceC0439Ef0 = c8190vu2.P;
                        if (interfaceC0439Ef0 != null) {
                            interfaceC0439Ef0.a();
                        }
                    }
                    c7940uu25.a.animate().alpha(1.0f).setDuration(220L).start();
                    if (c7940uu26 != c7940uu25) {
                        c7940uu26.a.animate().alpha(0.0f).setDuration(220L).withEndAction(new RunnableC3221c3(c7940uu26.c, c7940uu26, c8190vu2, 20)).start();
                    }
                }
            });
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: ru2
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    InterfaceC0439Ef0 interfaceC0439Ef0;
                    if (c7940uu24.c != mediaPlayer2 || enumC7155rm.O || (interfaceC0439Ef0 = this.N) == null) {
                        return;
                    }
                    interfaceC0439Ef0.a();
                }
            });
            mediaPlayer.setOnErrorListener(new C4489h61(enumC7155rm, c7940uu24, this));
            c7940uu24.c = mediaPlayer;
            str5 = "prepareAsync";
            mediaPlayer.prepareAsync();
        } catch (Throwable th) {
            file.getName();
            C7940uu2 c7940uu25 = c7940uu23;
            if (c7940uu24 == c7940uu25) {
                c7940uu25 = c7940uu22;
            }
            String name = file.getName();
            String simpleName = th.getClass().getSimpleName();
            Surface surface = c7940uu24.d;
            String valueOf = surface != null ? Boolean.valueOf(surface.isValid()) : "none";
            int i = c7940uu24.h;
            EnumC7155rm enumC7155rm4 = c7940uu25.e;
            if (enumC7155rm4 == null || (str = enumC7155rm4.N) == null) {
                str = "-";
            }
            String str6 = this.Q;
            StringBuilder o = AbstractC8195vw.o("AVATAR open failed clip=", str2, " file=", name, ": ");
            AbstractC3637di0.o(o, simpleName, " at=", str5, " slot=");
            o.append(str3);
            o.append(" surf=");
            o.append(valueOf);
            o.append(" rel=");
            AbstractC8195vw.t(i, " other=", str, " ", o);
            AbstractC8195vw.y(o, str6);
            c7940uu24.c = null;
            c7940uu24.e = null;
            c7940uu24.f = false;
            c(c7940uu24, mediaPlayer);
            if (c7940uu24 != this.U) {
                b(enumC7155rm, SystemClock.uptimeMillis());
                return;
            }
            InterfaceC0439Ef0 interfaceC0439Ef0 = this.O;
            if (interfaceC0439Ef0 != null) {
                interfaceC0439Ef0.a();
            }
        }
    }

    public final void b(EnumC7155rm enumC7155rm, long j) {
        long i;
        this.e0.d++;
        if (this.b0 == enumC7155rm) {
            this.c0++;
        } else {
            this.b0 = enumC7155rm;
            this.c0 = 1;
        }
        int i2 = this.c0;
        if (i2 <= 0) {
            i = 0;
        } else {
            int i3 = i2 - 1;
            if (i3 > 10) {
                i3 = 10;
            }
            i = BU2.i(250 << i3, 8000L);
        }
        this.d0 = j + i;
        boolean z = enumC7155rm.O;
        int i4 = this.c0;
        if (z || i4 < 3) {
            return;
        }
        String str = this.Q;
        StringBuilder sb = new StringBuilder("AVATAR gave up clip=");
        AbstractC6454oy.h(i4, enumC7155rm.N, " after ", " fails ", sb);
        AbstractC8195vw.y(sb, str);
        this.c0 = 0;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.N;
        if (interfaceC0439Ef0 != null) {
            interfaceC0439Ef0.a();
        }
    }

    public final void c(C7940uu2 c7940uu2, MediaPlayer mediaPlayer) {
        if (c7940uu2.h == 0) {
            c7940uu2.i = SystemClock.uptimeMillis();
        }
        c7940uu2.h++;
        AbstractC3312cP2.h("avatar-clip-release", new C5241k62(this, mediaPlayer, c7940uu2, 9));
    }

    public final void d() {
        String str;
        long uptimeMillis = SystemClock.uptimeMillis();
        C4877ie2 c4877ie2 = this.e0;
        String str2 = null;
        if (c4877ie2.b >= 0) {
            String b = c4877ie2.b(uptimeMillis);
            c4877ie2.b = -1L;
            c4877ie2.c = 0;
            c4877ie2.d = 0;
            c4877ie2.e = 0L;
            c4877ie2.f = null;
            str2 = b;
        }
        if (str2 != null) {
            EnumC7155rm enumC7155rm = this.U.e;
            if (enumC7155rm == null || (str = enumC7155rm.N) == null) {
                str = "-";
            }
            AbstractC8195vw.y(AbstractC8195vw.o("AVATAR stats ", str2, " front=", str, " "), this.Q);
        }
    }

    public final void e(C7940uu2 c7940uu2) {
        MediaPlayer mediaPlayer = c7940uu2.c;
        c7940uu2.c = null;
        c7940uu2.e = null;
        c7940uu2.f = false;
        if (mediaPlayer != null) {
            c(c7940uu2, mediaPlayer);
        }
    }

    public final void f() {
        C3128bg0 c3128bg0;
        for (C7940uu2 c7940uu2 : TK.m(this.S, this.T)) {
            MediaPlayer mediaPlayer = c7940uu2.c;
            if (mediaPlayer != null) {
                try {
                    if (mediaPlayer.isPlaying()) {
                        mediaPlayer.pause();
                    }
                } catch (Throwable unused) {
                }
            }
            C7440su2 c7440su2 = c7940uu2.a;
            int i = c7440su2.P;
            if (i > 0) {
                c7440su2.P = i - 1;
            }
            if (c7440su2.P == 0 && (c3128bg0 = c7440su2.O) != null) {
                synchronized (c3128bg0.Q) {
                    c3128bg0.W = true;
                    c3128bg0.Q.notifyAll();
                }
            }
        }
    }

    public final void g() {
        Iterator it = TK.m(this.S, this.T).iterator();
        while (it.hasNext()) {
            C7440su2 c7440su2 = ((C7940uu2) it.next()).a;
            c7440su2.P++;
            C3128bg0 c3128bg0 = c7440su2.O;
            if (c3128bg0 != null) {
                synchronized (c3128bg0.Q) {
                    c3128bg0.W = false;
                    c3128bg0.Q.notifyAll();
                }
            }
        }
        MediaPlayer mediaPlayer = this.U.c;
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    return;
                }
                mediaPlayer.start();
            } catch (Throwable unused) {
            }
        }
    }

    public final InterfaceC0439Ef0 getOnFailed() {
        return this.O;
    }

    public final InterfaceC0439Ef0 getOnFirstClipStarted() {
        return this.P;
    }

    public final InterfaceC0439Ef0 getOnOneShotFinished() {
        return this.N;
    }

    public final String getTraceTag() {
        return this.Q;
    }

    public final void h(EnumC7155rm enumC7155rm, File file) {
        String str;
        String str2;
        if (this.g0) {
            return;
        }
        this.a0 = false;
        this.V = enumC7155rm;
        this.W = file;
        long uptimeMillis = SystemClock.uptimeMillis();
        EnumC7155rm enumC7155rm2 = this.U.e;
        C4877ie2 c4877ie2 = this.e0;
        if (c4877ie2.b < 0) {
            c4877ie2.b = uptimeMillis;
        }
        if (enumC7155rm.equals(enumC7155rm2)) {
            c4877ie2.a(uptimeMillis);
        } else if (!TX2.b(c4877ie2.f, enumC7155rm)) {
            c4877ie2.a(uptimeMillis);
            c4877ie2.f = enumC7155rm;
            c4877ie2.g = uptimeMillis;
        }
        long j = c4877ie2.b;
        if (j < 0 || uptimeMillis - j < c4877ie2.a) {
            str = null;
        } else {
            str = c4877ie2.b(uptimeMillis);
            c4877ie2.b = uptimeMillis;
            c4877ie2.c = 0;
            c4877ie2.d = 0;
            c4877ie2.e = 0L;
            if (c4877ie2.f != null) {
                c4877ie2.g = uptimeMillis;
            }
        }
        if (str != null) {
            EnumC7155rm enumC7155rm3 = this.U.e;
            if (enumC7155rm3 == null || (str2 = enumC7155rm3.N) == null) {
                str2 = "-";
            }
            AbstractC8195vw.y(AbstractC8195vw.o("AVATAR stats ", str, " front=", str2, " "), this.Q);
        }
        a();
    }

    public final void i() {
        if (!this.g0) {
            d();
        }
        this.g0 = true;
        this.V = null;
        this.W = null;
        for (C7940uu2 c7940uu2 : TK.m(this.S, this.T)) {
            e(c7940uu2);
            Surface surface = c7940uu2.d;
            if (surface != null) {
                surface.release();
            }
            c7940uu2.d = null;
            C7440su2 c7440su2 = c7940uu2.a;
            C3128bg0 c3128bg0 = c7440su2.O;
            if (c3128bg0 != null) {
                synchronized (c3128bg0.Q) {
                    c3128bg0.Z = false;
                    c3128bg0.Q.notifyAll();
                }
            }
            c7440su2.O = null;
        }
    }

    public final void j() {
        if (this.g0) {
            return;
        }
        this.a0 = true;
        d();
        Iterator it = TK.m(this.S, this.T).iterator();
        while (it.hasNext()) {
            e((C7940uu2) it.next());
        }
    }

    public final void setOnFailed(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.O = interfaceC0439Ef0;
    }

    public final void setOnFirstClipStarted(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.P = interfaceC0439Ef0;
    }

    public final void setOnOneShotFinished(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.N = interfaceC0439Ef0;
    }

    public final void setTraceTag(String str) {
        this.Q = str;
    }

    public final void setVoiceLevel(float f) {
        float k = (BU2.k(f, 0.0f, 1.0f) * 0.018f) + 1.0f;
        float k2 = BU2.k(f, 0.0f, 1.0f) * (-4.0f) * getResources().getDisplayMetrics().density;
        for (C7940uu2 c7940uu2 : TK.m(this.S, this.T)) {
            c7940uu2.a.setScaleX(k);
            C7440su2 c7440su2 = c7940uu2.a;
            c7440su2.setScaleY(k);
            c7440su2.setTranslationY(k2);
        }
    }
}
