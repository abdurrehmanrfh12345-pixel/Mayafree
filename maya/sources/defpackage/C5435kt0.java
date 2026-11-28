package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.util.Size;
import android.view.KeyEvent;
import com.getmaya.android.ui.UnlockActivity;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Locale;

/* renamed from: kt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5435kt0 implements FB0, InterfaceC1443Nw1, CT, DY1, InterfaceC4551hM, HN2, InterfaceC0152Bl1 {
    public final /* synthetic */ int N;

    public /* synthetic */ C5435kt0(int i) {
        this.N = i;
    }

    public static Z51 j(String str) {
        Object obj;
        C2980b50 c2980b50 = Z51.U;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                obj = null;
                break;
            }
            obj = j.next();
            if (TX2.b(((Z51) obj).N, str)) {
                break;
            }
        }
        Z51 z51 = (Z51) obj;
        return z51 == null ? Z51.S : z51;
    }

    public static Typeface k(String str, C3370ce0 c3370ce0, int i) {
        Typeface create;
        if (C2510Yd0.a(i, 0) && TX2.b(c3370ce0, C3370ce0.R) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        create = Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), c3370ce0.N, C2510Yd0.a(i, 1));
        return create;
    }

    public static EnumC2668Zq2 l(Context context) {
        try {
            Object systemService = context.getSystemService("keyguard");
            KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
            if (keyguardManager == null) {
                return null;
            }
            if (!keyguardManager.isDeviceSecure()) {
                return null;
            }
            CC0 cc0 = CC0.a;
            if (!C0900Iq1.a.b(context)) {
                return null;
            }
            C2172Uw2 c2172Uw2 = C2172Uw2.a;
            return C2172Uw2.K("GUARD proof");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:
    
        if (r3.equals("duckduckgo") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0050, code lost:
    
        r2 = defpackage.H30.N;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        if (r3.equals("auto") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r3.equals("ddg") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r3.equals("") == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static YQ1 n(String str, String str2, String str3, String str4) {
        Collection m = TK.m(new C1837Rr(str, 2), new C1837Rr(str2, 0), new C1837Rr(str3, 1));
        String lowerCase = str4.toLowerCase(Locale.ROOT);
        int hashCode = lowerCase.hashCode();
        if (hashCode != 0) {
            if (hashCode != 99303) {
                if (hashCode != 3005871) {
                    if (hashCode == 696911194) {
                    }
                }
                m = SK.k0(m, new C0654Gh(str4, 1));
            }
        }
        return new YQ1(SK.e0(new M10(), m));
    }

    @Override // defpackage.DY1
    public InterfaceC1047Kb0 a(C1880Sb2 c1880Sb2) {
        return new C1774Rb0();
    }

    @Override // defpackage.CT
    public Object b(BT bt) {
        return RU1.Q.l(bt);
    }

    @Override // defpackage.InterfaceC1443Nw1
    public Typeface c(int i, C3370ce0 c3370ce0) {
        return k(null, c3370ce0, i);
    }

    @Override // defpackage.InterfaceC1443Nw1
    public Typeface d(C1694Qh0 c1694Qh0, C3370ce0 c3370ce0, int i) {
        return k(c1694Qh0.S, c3370ce0, i);
    }

    public Object e(Object obj) {
        Y50 y50;
        C0046Al c0046Al = (C0046Al) obj;
        InterfaceC7188ru0 interfaceC7188ru0 = c0046Al.b;
        boolean z = true;
        if (interfaceC7188ru0.h() == 256) {
            try {
                C6866qc c6866qc = Y50.b;
                ByteBuffer r = interfaceC7188ru0.k()[0].r();
                r.rewind();
                byte[] bArr = new byte[r.capacity()];
                r.get(bArr);
                y50 = new Y50(new C4988j60(new ByteArrayInputStream(bArr)));
                interfaceC7188ru0.k()[0].r().rewind();
            } catch (IOException e) {
                throw new C4182ft0(1, "Failed to extract EXIF data.", e);
            }
        } else {
            y50 = null;
        }
        if (((C5935mt0) JX.a.b(C5935mt0.class)) != null) {
            C2641Zk c2641Zk = C5458kz.i;
            z = false;
        }
        MC1 mc1 = c0046Al.a;
        if (!z || interfaceC7188ru0.h() != 256) {
            Rect rect = mc1.b;
            InterfaceC4197fx interfaceC4197fx = ((C4448gx) interfaceC7188ru0.p()).a;
            Size size = new Size(interfaceC7188ru0.b(), interfaceC7188ru0.a());
            if (interfaceC7188ru0.h() == 256) {
                AbstractC9082zT2.g(y50, "JPEG image must have Exif.");
            }
            return new C8651xl(interfaceC7188ru0, y50, interfaceC7188ru0.h(), size, rect, mc1.c, mc1.e, interfaceC4197fx);
        }
        AbstractC9082zT2.g(y50, "JPEG image must have exif.");
        Size size2 = new Size(interfaceC7188ru0.b(), interfaceC7188ru0.a());
        int b = mc1.c - y50.b();
        Size size3 = AbstractC0373Do2.c(((b % 360) + 360) % 360) ? new Size(size2.getHeight(), size2.getWidth()) : size2;
        Matrix a = AbstractC0373Do2.a(new RectF(0.0f, 0.0f, size2.getWidth(), size2.getHeight()), new RectF(0.0f, 0.0f, size3.getWidth(), size3.getHeight()), b, false);
        RectF rectF = new RectF(mc1.b);
        a.mapRect(rectF);
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        int b2 = y50.b();
        Matrix matrix = new Matrix(mc1.e);
        matrix.postConcat(a);
        InterfaceC4197fx interfaceC4197fx2 = ((C4448gx) interfaceC7188ru0.p()).a;
        interfaceC7188ru0.h();
        return new C8651xl(interfaceC7188ru0, y50, interfaceC7188ru0.h(), size3, rect2, b2, matrix, interfaceC4197fx2);
    }

    @Override // defpackage.FB0
    public int f(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
            long a = AbstractC7102rY2.a(keyEvent.getKeyCode());
            if (ZA0.a(a, BP0.i)) {
                i = 41;
            } else if (ZA0.a(a, BP0.j)) {
                i = 42;
            } else if (ZA0.a(a, BP0.k)) {
                i = 33;
            } else if (ZA0.a(a, BP0.l)) {
                i = 34;
            }
        } else if (keyEvent.isAltPressed()) {
            long a2 = AbstractC7102rY2.a(keyEvent.getKeyCode());
            if (ZA0.a(a2, BP0.i)) {
                i = 9;
            } else if (ZA0.a(a2, BP0.j)) {
                i = 10;
            } else if (ZA0.a(a2, BP0.k)) {
                i = 15;
            } else if (ZA0.a(a2, BP0.l)) {
                i = 16;
            }
        }
        return i == 0 ? HB0.a.f(keyEvent) : i;
    }

    @Override // defpackage.HN2
    public C4813iO2 g(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0128 A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #1 {all -> 0x006b, blocks: (B:19:0x005a, B:22:0x00e3, B:25:0x00fa, B:28:0x0107, B:32:0x0128, B:40:0x016c, B:45:0x0113, B:48:0x011c, B:53:0x0105), top: B:18:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0105 A[Catch: all -> 0x006b, TryCatch #1 {all -> 0x006b, blocks: (B:19:0x005a, B:22:0x00e3, B:25:0x00fa, B:28:0x0107, B:32:0x0128, B:40:0x016c, B:45:0x0113, B:48:0x011c, B:53:0x0105), top: B:18:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0184 -> B:21:0x0186). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Enum h(long j, CS cs, Context context, String str) {
        C1005Jq2 c1005Jq2;
        int i;
        EnumC4427gr2 enumC4427gr2;
        EnumC4427gr2 enumC4427gr22;
        Context context2;
        String str2;
        long elapsedRealtime;
        long j2;
        long j3;
        EnumC4427gr2 enumC4427gr23;
        long j4 = j;
        Context context3 = context;
        String str3 = str;
        if (cs instanceof C1005Jq2) {
            c1005Jq2 = (C1005Jq2) cs;
            int i2 = c1005Jq2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1005Jq2.X = i2 - Integer.MIN_VALUE;
                Object obj = c1005Jq2.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1005Jq2.X;
                enumC4427gr2 = EnumC4427gr2.TIMED_OUT;
                enumC4427gr22 = EnumC4427gr2.UNLOCKED;
                if (i != 0) {
                    LX2.c(obj);
                    if (j4 <= 0) {
                        try {
                            Object systemService = context3.getSystemService("keyguard");
                            KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
                            if (keyguardManager != null) {
                                if (keyguardManager.isKeyguardLocked()) {
                                    return enumC4427gr2;
                                }
                            }
                        } catch (Exception unused) {
                        }
                        return enumC4427gr22;
                    }
                    File file = W5.a;
                    AbstractC8195vw.y(AbstractC8195vw.n("UNLOCK waiting for the owner why=", str3, " budget_ms=", j4), " - shown on the lock screen");
                    c1005Jq2.Q = context3;
                    c1005Jq2.R = str3;
                    c1005Jq2.S = j4;
                    c1005Jq2.X = 1;
                    Context applicationContext = context.getApplicationContext();
                    NQ2.a = false;
                    Object h = KX2.h(AbstractC7349sY.b, new C4928ir2(applicationContext, j4, null), c1005Jq2);
                    if (h != enumC7579tT) {
                        h = C0589Fq2.a;
                    }
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (i == 1) {
                    j4 = c1005Jq2.S;
                    String str4 = c1005Jq2.R;
                    Context context4 = (Context) c1005Jq2.Q;
                    LX2.c(obj);
                    str3 = str4;
                    context3 = context4;
                } else {
                    if (i == 2) {
                        EnumC4427gr2 enumC4427gr24 = (EnumC4427gr2) c1005Jq2.Q;
                        LX2.c(obj);
                        return enumC4427gr24;
                    }
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th = (Throwable) c1005Jq2.Q;
                        LX2.c(obj);
                        throw th;
                    }
                    long j5 = c1005Jq2.U;
                    elapsedRealtime = c1005Jq2.T;
                    long j6 = c1005Jq2.S;
                    String str5 = c1005Jq2.R;
                    context2 = (Context) c1005Jq2.Q;
                    try {
                        LX2.c(obj);
                        char c = 2;
                        String str6 = str5;
                        j4 = j6;
                        j2 = j5;
                        str2 = str6;
                        long elapsedRealtime2 = SystemClock.elapsedRealtime();
                        if (WZ2.d(context2)) {
                            j3 = 0;
                            if (j2 == 0) {
                                j2 = elapsedRealtime2;
                            }
                        } else {
                            j2 = 0;
                            j3 = 0;
                        }
                        String str7 = str2;
                        long j7 = elapsedRealtime2 - elapsedRealtime;
                        enumC4427gr23 = WZ2.c(context2) ? !NQ2.a ? ((j2 > j3 ? 1 : (j2 == j3 ? 0 : -1)) != 0 ? j3 : elapsedRealtime2 - j2) < 1500 ? j7 >= j4 ? enumC4427gr2 : null : EnumC4427gr2.SCREEN_OFF : EnumC4427gr2.CANCELLED : enumC4427gr22;
                        if (enumC4427gr23 == null) {
                            File file2 = W5.a;
                            W5.c("UNLOCK wait ended end=" + enumC4427gr23.N + " after_ms=" + j7 + " why=" + str7);
                            C0652Gg1 c0652Gg1 = C0652Gg1.O;
                            C1109Kq2 c1109Kq2 = new C1109Kq2(context2, null);
                            c1005Jq2.Q = enumC4427gr23;
                            c1005Jq2.R = null;
                            c1005Jq2.X = 2;
                            return KX2.h(c0652Gg1, c1109Kq2, c1005Jq2) == enumC7579tT ? enumC7579tT : enumC4427gr23;
                        }
                        str6 = str7;
                        c = 2;
                        c1005Jq2.Q = context2;
                        c1005Jq2.R = str6;
                        c1005Jq2.S = j4;
                        c1005Jq2.T = elapsedRealtime;
                        c1005Jq2.U = j2;
                        c1005Jq2.X = 3;
                        long j8 = elapsedRealtime;
                        if (AbstractC4040fJ2.d(400L, c1005Jq2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        elapsedRealtime = j8;
                        str2 = str6;
                        long elapsedRealtime22 = SystemClock.elapsedRealtime();
                        if (WZ2.d(context2)) {
                        }
                        if ((j2 > j3 ? 1 : (j2 == j3 ? 0 : -1)) != 0) {
                        }
                        String str72 = str2;
                        long j72 = elapsedRealtime22 - elapsedRealtime;
                        if (WZ2.c(context2)) {
                        }
                        if (enumC4427gr23 == null) {
                        }
                    } catch (Throwable th2) {
                        C0652Gg1 c0652Gg12 = C0652Gg1.O;
                        C1109Kq2 c1109Kq22 = new C1109Kq2(context2, null);
                        c1005Jq2.Q = th2;
                        c1005Jq2.R = null;
                        c1005Jq2.X = 4;
                        if (KX2.h(c0652Gg12, c1109Kq22, c1005Jq2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        throw th2;
                    }
                }
                context2 = context3;
                str2 = str3;
                elapsedRealtime = SystemClock.elapsedRealtime();
                j2 = 0;
                long elapsedRealtime222 = SystemClock.elapsedRealtime();
                if (WZ2.d(context2)) {
                }
                if ((j2 > j3 ? 1 : (j2 == j3 ? 0 : -1)) != 0) {
                }
                String str722 = str2;
                long j722 = elapsedRealtime222 - elapsedRealtime;
                if (WZ2.c(context2)) {
                }
                if (enumC4427gr23 == null) {
                }
            }
        }
        c1005Jq2 = new C1005Jq2(this, cs);
        Object obj2 = c1005Jq2.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1005Jq2.X;
        enumC4427gr2 = EnumC4427gr2.TIMED_OUT;
        enumC4427gr22 = EnumC4427gr2.UNLOCKED;
        if (i != 0) {
        }
        context2 = context3;
        str2 = str3;
        elapsedRealtime = SystemClock.elapsedRealtime();
        j2 = 0;
        long elapsedRealtime2222 = SystemClock.elapsedRealtime();
        if (WZ2.d(context2)) {
        }
        if ((j2 > j3 ? 1 : (j2 == j3 ? 0 : -1)) != 0) {
        }
        String str7222 = str2;
        long j7222 = elapsedRealtime2222 - elapsedRealtime;
        if (WZ2.c(context2)) {
        }
        if (enumC4427gr23 == null) {
        }
    }

    @Override // defpackage.InterfaceC4551hM
    public Object i(OK1 ok1) {
        return new WQ2((C0732Ha1) ok1.e(C0732Ha1.class));
    }

    @Override // defpackage.InterfaceC0152Bl1
    public void m(Exception exc) {
    }

    public C5888mh1 o(Context context) {
        C5888mh1 c5888mh1 = C5888mh1.m;
        if (c5888mh1 == null) {
            synchronized (this) {
                c5888mh1 = C5888mh1.m;
                if (c5888mh1 == null) {
                    c5888mh1 = new C5888mh1(context.getApplicationContext());
                    C5888mh1.m = c5888mh1;
                }
            }
        }
        return c5888mh1;
    }

    public C1631Pr1 p(Context context) {
        C1631Pr1 c1631Pr1 = C1631Pr1.t;
        if (c1631Pr1 == null) {
            synchronized (this) {
                c1631Pr1 = C1631Pr1.t;
                if (c1631Pr1 == null) {
                    c1631Pr1 = new C1631Pr1(context.getApplicationContext());
                    C1631Pr1.t = c1631Pr1;
                }
            }
        }
        return c1631Pr1;
    }

    @Override // defpackage.HN2
    public boolean q(Class cls) {
        return false;
    }

    public DC1 r(Context context) {
        DC1 dc1 = DC1.i;
        if (dc1 == null) {
            synchronized (this) {
                dc1 = DC1.i;
                if (dc1 == null) {
                    dc1 = new DC1(context.getApplicationContext(), 1);
                    DC1.i = dc1;
                }
            }
        }
        return dc1;
    }

    public CM1 s(Context context) {
        CM1 cm1 = CM1.f;
        if (cm1 == null) {
            synchronized (this) {
                cm1 = CM1.f;
                if (cm1 == null) {
                    cm1 = new CM1(context.getApplicationContext());
                    CM1.f = cm1;
                }
            }
        }
        return cm1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object t(Context context, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        C1213Lq2 c1213Lq2;
        int i;
        if (cs instanceof C1213Lq2) {
            c1213Lq2 = (C1213Lq2) cs;
            int i2 = c1213Lq2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1213Lq2.S = i2 - Integer.MIN_VALUE;
                Object obj = c1213Lq2.Q;
                Object obj2 = EnumC7579tT.N;
                i = c1213Lq2.S;
                if (i != 0) {
                    LX2.c(obj);
                    c1213Lq2.S = 1;
                    obj = u(context, z, interfaceC0439Ef0, c1213Lq2);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return Boolean.valueOf(obj == EnumC4427gr2.UNLOCKED);
            }
        }
        c1213Lq2 = new C1213Lq2(this, cs);
        Object obj3 = c1213Lq2.Q;
        Object obj22 = EnumC7579tT.N;
        i = c1213Lq2.S;
        if (i != 0) {
        }
        return Boolean.valueOf(obj3 == EnumC4427gr2.UNLOCKED);
    }

    public String toString() {
        switch (this.N) {
            case TYPE_ENUM_VALUE:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Enum u(Context context, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        C1316Mq2 c1316Mq2;
        EnumC7579tT enumC7579tT;
        int i;
        C4625he1 c4625he1;
        InterfaceC3872ee1 interfaceC3872ee1;
        Object v;
        try {
            if (cs instanceof C1316Mq2) {
                c1316Mq2 = (C1316Mq2) cs;
                int i2 = c1316Mq2.W;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c1316Mq2.W = i2 - Integer.MIN_VALUE;
                    Object obj = c1316Mq2.U;
                    enumC7579tT = EnumC7579tT.N;
                    i = c1316Mq2.W;
                    if (i != 0) {
                        LX2.c(obj);
                        c4625he1 = UnlockActivity.Q;
                        c1316Mq2.Q = context;
                        c1316Mq2.R = interfaceC0439Ef0;
                        c1316Mq2.S = c4625he1;
                        c1316Mq2.T = z;
                        c1316Mq2.W = 1;
                        if (c4625he1.d(c1316Mq2, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = (InterfaceC3872ee1) c1316Mq2.Q;
                            try {
                                LX2.c(obj);
                                EnumC4427gr2 enumC4427gr2 = (EnumC4427gr2) obj;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return enumC4427gr2;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        z = c1316Mq2.T;
                        C4625he1 c4625he12 = c1316Mq2.S;
                        interfaceC0439Ef0 = c1316Mq2.R;
                        Context context2 = (Context) c1316Mq2.Q;
                        LX2.c(obj);
                        c4625he1 = c4625he12;
                        context = context2;
                    }
                    C5435kt0 c5435kt0 = UnlockActivity.O;
                    c1316Mq2.Q = c4625he1;
                    c1316Mq2.R = null;
                    c1316Mq2.S = null;
                    c1316Mq2.W = 2;
                    v = c5435kt0.v(context, z, interfaceC0439Ef0, c1316Mq2);
                    if (v != enumC7579tT) {
                        return enumC7579tT;
                    }
                    C4625he1 c4625he13 = c4625he1;
                    obj = v;
                    interfaceC3872ee1 = c4625he13;
                    EnumC4427gr2 enumC4427gr22 = (EnumC4427gr2) obj;
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return enumC4427gr22;
                }
            }
            C5435kt0 c5435kt02 = UnlockActivity.O;
            c1316Mq2.Q = c4625he1;
            c1316Mq2.R = null;
            c1316Mq2.S = null;
            c1316Mq2.W = 2;
            v = c5435kt02.v(context, z, interfaceC0439Ef0, c1316Mq2);
            if (v != enumC7579tT) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee1 = c4625he1;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        c1316Mq2 = new C1316Mq2(this, cs);
        Object obj2 = c1316Mq2.U;
        enumC7579tT = EnumC7579tT.N;
        i = c1316Mq2.W;
        if (i != 0) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:127|(2:129|(8:131|(1:161)(1:134)|(1:137)|138|139|140|141|(2:143|144)(1:(2:146|(1:148)(7:149|105|106|107|(1:109)(1:120)|(3:111|112|(2:114|(1:116)(3:117|98|(1:100)(2:101|(1:103)(1:96)))))|119))(5:150|(1:157)|152|153|(1:155)(7:156|25|(1:27)(1:94)|28|29|(4:32|33|(1:35)(1:92)|(3:37|38|(2:40|(1:42)(5:43|(2:45|(7:(3:60|61|(6:63|49|50|(1:52)|53|(1:55)))|48|49|50|(0)|53|(0)))|(1:(1:89)(1:90))(1:65)|66|(2:68|(2:70|(1:(2:73|74)(2:75|76))(2:77|78))(2:79|(1:81)(1:13)))(2:82|(1:84)(3:85|17|(2:19|20)(2:21|(1:23)(1:15))))))))|31)))))|162|(0)|161|(1:137)|138|139|140|141|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x00e8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x00e9, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0032. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x016f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0136 A[Catch: Exception -> 0x018c, TryCatch #1 {Exception -> 0x018c, blocks: (B:107:0x012e, B:109:0x0136, B:111:0x013c), top: B:106:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013c A[Catch: Exception -> 0x018c, TRY_LEAVE, TryCatch #1 {Exception -> 0x018c, blocks: (B:107:0x012e, B:109:0x0136, B:111:0x013c), top: B:106:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, QG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object v(Context context, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        C1420Nq2 c1420Nq2;
        int i;
        boolean z2;
        Throwable a;
        long j;
        EnumC7262sC0 enumC7262sC0;
        EnumC4427gr2 enumC4427gr2;
        QG1 qg1;
        long j2;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        Context context2;
        boolean z3;
        C5435kt0 c5435kt0;
        ML ml;
        C5435kt0 c5435kt02;
        long j3;
        KeyguardManager keyguardManager;
        C5435kt0 c5435kt03;
        EnumC7262sC0 enumC7262sC02;
        Boolean bool;
        boolean z4;
        C5435kt0 c5435kt04;
        boolean z5;
        Object rk1;
        EnumC7262sC0 enumC7262sC03;
        Context context3 = context;
        if (cs instanceof C1420Nq2) {
            c1420Nq2 = (C1420Nq2) cs;
            int i2 = c1420Nq2.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1420Nq2.Z = i2 - Integer.MIN_VALUE;
                C1420Nq2 c1420Nq22 = c1420Nq2;
                Object obj = c1420Nq22.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1420Nq22.Z;
                EnumC7262sC0 enumC7262sC04 = EnumC7262sC0.N;
                C0900Iq1 c0900Iq1 = C0900Iq1.a;
                EnumC4427gr2 enumC4427gr22 = EnumC4427gr2.UNLOCKED;
                boolean z6 = false;
                switch (i) {
                    case 0:
                        LX2.c(obj);
                        if (!WZ2.c(context) && WZ2.d(context)) {
                            return enumC4427gr22;
                        }
                        boolean e = WZ2.e(context);
                        if (e) {
                            CC0 cc0 = CC0.a;
                            if (c0900Iq1.b(context3)) {
                                z2 = true;
                                boolean z7 = !z2 && z;
                                if (z2 && !z) {
                                    W5.c("UNLOCK credential withheld - the system prompt instead");
                                }
                                NL a2 = AbstractC6717q03.a();
                                UnlockActivity.P = a2;
                                UnlockActivity.R = z7;
                                context3.startActivity(new Intent(context3, (Class<?>) UnlockActivity.class).addFlags(268435456).addFlags(65536).addFlags(8388608));
                                Object rk12 = C0589Fq2.a;
                                a = SK1.a(rk12);
                                if (a == null) {
                                    C5435kt0 c5435kt05 = UnlockActivity.O;
                                    UnlockActivity.P = null;
                                    UnlockActivity.R = false;
                                    File file = W5.a;
                                    YK1.d("UNLOCK could not start activity: ", a.getMessage());
                                    return EnumC4427gr2.NOT_SHOWN;
                                }
                                if (z7) {
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    ml = null;
                                    C1524Oq2 c1524Oq2 = new C1524Oq2(a2, null);
                                    c1420Nq22.Q = this;
                                    c1420Nq22.R = context3;
                                    c1420Nq22.U = elapsedRealtime;
                                    c1420Nq22.Z = 1;
                                    if (AbstractC6067nP2.e(3000L, c1524Oq2, c1420Nq22) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c5435kt02 = this;
                                    j3 = elapsedRealtime;
                                    UnlockActivity.P = ml;
                                    UnlockActivity.R = false;
                                    try {
                                        Object systemService = context3.getSystemService("keyguard");
                                        keyguardManager = !(systemService instanceof KeyguardManager) ? (KeyguardManager) systemService : null;
                                        if (keyguardManager != null) {
                                            if (keyguardManager.isKeyguardLocked()) {
                                                CC0 cc02 = CC0.a;
                                                c1420Nq22.Q = c5435kt02;
                                                c1420Nq22.R = context3;
                                                c1420Nq22.U = j3;
                                                c1420Nq22.Z = 2;
                                                Enum c = cc02.c(context3, c1420Nq22);
                                                if (c == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                c5435kt03 = c5435kt02;
                                                obj = c;
                                                enumC7262sC02 = (EnumC7262sC0) obj;
                                                File file2 = W5.a;
                                                W5.c("UNLOCK keyguard outcome=" + enumC7262sC02);
                                                if (enumC7262sC02 != enumC7262sC04) {
                                                    return enumC4427gr22;
                                                }
                                                long elapsedRealtime2 = 30000 - (SystemClock.elapsedRealtime() - j3);
                                                c1420Nq22.Q = null;
                                                c1420Nq22.R = null;
                                                c1420Nq22.Z = 3;
                                                obj = c5435kt03.h(elapsedRealtime2, c1420Nq22, context3, "after_draw");
                                                return obj == enumC7579tT ? enumC7579tT : obj;
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                    return enumC4427gr22;
                                }
                                j = e ? 30000L : 6000L;
                                enumC7262sC0 = enumC7262sC04;
                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                ?? obj2 = new Object();
                                enumC4427gr2 = enumC4427gr22;
                                C1628Pq2 c1628Pq2 = new C1628Pq2(a2, null);
                                c1420Nq22.Q = this;
                                c1420Nq22.R = context3;
                                c1420Nq22.S = interfaceC0439Ef0;
                                c1420Nq22.T = obj2;
                                c1420Nq22.W = e;
                                c1420Nq22.U = j;
                                c1420Nq22.V = elapsedRealtime3;
                                c1420Nq22.Z = 4;
                                Object e2 = AbstractC6067nP2.e(j, c1628Pq2, c1420Nq22);
                                if (e2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                qg1 = obj2;
                                j2 = elapsedRealtime3;
                                interfaceC0439Ef02 = interfaceC0439Ef0;
                                obj = e2;
                                context2 = context3;
                                z3 = e;
                                c5435kt0 = this;
                                bool = (Boolean) obj;
                                if (bool == null) {
                                    z4 = bool.booleanValue();
                                } else {
                                    File file3 = W5.a;
                                    W5.c("UNLOCK timed out after " + j + "ms");
                                    qg1.N = true;
                                    z4 = false;
                                }
                                UnlockActivity.P = null;
                                if (!z4) {
                                    try {
                                        Object systemService2 = context2.getSystemService("keyguard");
                                        KeyguardManager keyguardManager2 = systemService2 instanceof KeyguardManager ? (KeyguardManager) systemService2 : null;
                                        if (keyguardManager2 != null) {
                                            if (keyguardManager2.isKeyguardLocked()) {
                                                boolean z8 = qg1.N;
                                                EnumC4427gr2 enumC4427gr23 = EnumC4427gr2.TIMED_OUT;
                                                if (z8) {
                                                    return enumC4427gr23;
                                                }
                                                long elapsedRealtime4 = SystemClock.elapsedRealtime() - j2;
                                                if (z3) {
                                                    CC0 cc03 = CC0.a;
                                                    if (c0900Iq1.b(context2)) {
                                                        if (interfaceC0439Ef02 != null) {
                                                            try {
                                                            } catch (Throwable th) {
                                                                rk1 = new RK1(th);
                                                            }
                                                            if (((Boolean) interfaceC0439Ef02.a()).booleanValue()) {
                                                                z5 = true;
                                                                rk1 = Boolean.valueOf(z5);
                                                                Object obj3 = Boolean.FALSE;
                                                                if (rk1 instanceof RK1) {
                                                                    rk1 = obj3;
                                                                }
                                                                if (((Boolean) rk1).booleanValue()) {
                                                                    z6 = true;
                                                                }
                                                            }
                                                        }
                                                        z5 = false;
                                                        rk1 = Boolean.valueOf(z5);
                                                        Object obj32 = Boolean.FALSE;
                                                        if (rk1 instanceof RK1) {
                                                        }
                                                        if (((Boolean) rk1).booleanValue()) {
                                                        }
                                                    }
                                                }
                                                int C = AbstractC8195vw.C((z3 && elapsedRealtime4 < 2000) ? z6 ? 1 : 2 : 3);
                                                if (C != 0) {
                                                    if (C != 1) {
                                                        if (C == 2) {
                                                            return z3 ? EnumC4427gr2.CANCELLED : enumC4427gr23;
                                                        }
                                                        throw new RuntimeException();
                                                    }
                                                    File file4 = W5.a;
                                                    W5.c("UNLOCK answered no in " + elapsedRealtime4 + "ms - too fast for a person, waiting for the owner");
                                                    c1420Nq22.Q = null;
                                                    c1420Nq22.R = null;
                                                    c1420Nq22.S = null;
                                                    c1420Nq22.T = null;
                                                    c1420Nq22.Z = 7;
                                                    obj = c5435kt0.h(12000L, c1420Nq22, context2, "rom_no");
                                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                                }
                                                File file5 = W5.a;
                                                W5.c("UNLOCK answered no in " + elapsedRealtime4 + "ms - the saved credential is allowed now, entering it");
                                                CC0 cc04 = CC0.a;
                                                c1420Nq22.Q = c5435kt0;
                                                c1420Nq22.R = context2;
                                                c1420Nq22.S = null;
                                                c1420Nq22.T = null;
                                                c1420Nq22.Z = 5;
                                                obj = cc04.c(context2, c1420Nq22);
                                                if (obj == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                c5435kt04 = c5435kt0;
                                                enumC7262sC03 = (EnumC7262sC0) obj;
                                                File file6 = W5.a;
                                                W5.c("UNLOCK keyguard outcome=" + enumC7262sC03);
                                                if (enumC7262sC03 != enumC7262sC0) {
                                                    return enumC4427gr2;
                                                }
                                                c1420Nq22.Q = null;
                                                c1420Nq22.R = null;
                                                c1420Nq22.Z = 6;
                                                obj = c5435kt04.h(12000L, c1420Nq22, context2, "rom_no_after_draw");
                                                return obj == enumC7579tT ? enumC7579tT : obj;
                                            }
                                        }
                                    } catch (Exception unused2) {
                                    }
                                }
                                return enumC4427gr2;
                            }
                        }
                        z2 = false;
                        if (z2) {
                        }
                        if (z2) {
                            W5.c("UNLOCK credential withheld - the system prompt instead");
                        }
                        NL a22 = AbstractC6717q03.a();
                        UnlockActivity.P = a22;
                        UnlockActivity.R = z7;
                        context3.startActivity(new Intent(context3, (Class<?>) UnlockActivity.class).addFlags(268435456).addFlags(65536).addFlags(8388608));
                        Object rk122 = C0589Fq2.a;
                        a = SK1.a(rk122);
                        if (a == null) {
                        }
                        break;
                    case 1:
                        j3 = c1420Nq22.U;
                        context3 = c1420Nq22.R;
                        C5435kt0 c5435kt06 = c1420Nq22.Q;
                        LX2.c(obj);
                        c5435kt02 = c5435kt06;
                        ml = null;
                        UnlockActivity.P = ml;
                        UnlockActivity.R = false;
                        Object systemService3 = context3.getSystemService("keyguard");
                        if (!(systemService3 instanceof KeyguardManager)) {
                        }
                        if (keyguardManager != null) {
                        }
                        return enumC4427gr22;
                    case 2:
                        j3 = c1420Nq22.U;
                        context3 = c1420Nq22.R;
                        c5435kt03 = c1420Nq22.Q;
                        LX2.c(obj);
                        enumC7262sC02 = (EnumC7262sC0) obj;
                        File file22 = W5.a;
                        W5.c("UNLOCK keyguard outcome=" + enumC7262sC02);
                        if (enumC7262sC02 != enumC7262sC04) {
                        }
                        break;
                    case 3:
                        LX2.c(obj);
                    case 4:
                        long j4 = c1420Nq22.V;
                        j = c1420Nq22.U;
                        z3 = c1420Nq22.W;
                        qg1 = c1420Nq22.T;
                        interfaceC0439Ef02 = c1420Nq22.S;
                        Context context4 = c1420Nq22.R;
                        c5435kt0 = c1420Nq22.Q;
                        LX2.c(obj);
                        j2 = j4;
                        enumC7262sC0 = enumC7262sC04;
                        enumC4427gr2 = enumC4427gr22;
                        context2 = context4;
                        bool = (Boolean) obj;
                        if (bool == null) {
                        }
                        UnlockActivity.P = null;
                        if (!z4) {
                        }
                        return enumC4427gr2;
                    case 5:
                        Context context5 = c1420Nq22.R;
                        c5435kt04 = c1420Nq22.Q;
                        LX2.c(obj);
                        enumC7262sC0 = enumC7262sC04;
                        enumC4427gr2 = enumC4427gr22;
                        context2 = context5;
                        enumC7262sC03 = (EnumC7262sC0) obj;
                        File file62 = W5.a;
                        W5.c("UNLOCK keyguard outcome=" + enumC7262sC03);
                        if (enumC7262sC03 != enumC7262sC0) {
                        }
                        break;
                    case 6:
                        LX2.c(obj);
                    case 7:
                        LX2.c(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1420Nq2 = new C1420Nq2(this, cs);
        C1420Nq2 c1420Nq222 = c1420Nq2;
        Object obj4 = c1420Nq222.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1420Nq222.Z;
        EnumC7262sC0 enumC7262sC042 = EnumC7262sC0.N;
        C0900Iq1 c0900Iq12 = C0900Iq1.a;
        EnumC4427gr2 enumC4427gr222 = EnumC4427gr2.UNLOCKED;
        boolean z62 = false;
        switch (i) {
        }
    }
}
