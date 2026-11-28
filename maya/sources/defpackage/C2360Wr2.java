package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.core.content.FileProvider;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: Wr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2360Wr2 {
    public static final C0555Fi0 m = new Object();
    public static volatile C2360Wr2 n;
    public final Context a;
    public final IW1 b;
    public final M92 c;
    public final M92 d;
    public final M92 e;
    public final M92 f;
    public long g;
    public final AS h;
    public F82 i;
    public final C0021Ae2 j;
    public volatile boolean k;
    public volatile EB1 l;

    public C2360Wr2(Context context) {
        this.a = context;
        this.b = IW1.g.d(context);
        M92 b = AbstractC8066vP2.b(null);
        this.c = b;
        this.d = b;
        M92 b2 = AbstractC8066vP2.b(FZ.a);
        this.e = b2;
        this.f = b2;
        this.h = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        this.j = new C0021Ae2(C5253k92.p0);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00c2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01ac -> B:16:0x011e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0186 -> B:14:0x004b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C2360Wr2 c2360Wr2, C0801Hr2 c0801Hr2, CS cs) {
        C1632Pr2 c1632Pr2;
        int i;
        C0801Hr2 c0801Hr22;
        File c;
        int i2;
        File file;
        Throwable th;
        C2360Wr2 c2360Wr22;
        C0801Hr2 c0801Hr23;
        File file2;
        int i3;
        C2360Wr2 c2360Wr23;
        File file3;
        File file4;
        Throwable th2;
        C1009Jr2 c1009Jr2;
        int i4;
        File file5;
        C0801Hr2 c0801Hr24;
        C2360Wr2 c2360Wr24;
        int i5;
        C2360Wr2 c2360Wr25 = c2360Wr2;
        c2360Wr2.getClass();
        if (cs instanceof C1632Pr2) {
            c1632Pr2 = (C1632Pr2) cs;
            int i6 = c1632Pr2.Y;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c1632Pr2.Y = i6 - Integer.MIN_VALUE;
                Object obj = c1632Pr2.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1632Pr2.Y;
                Throwable th3 = null;
                if (i != 0) {
                    LX2.c(obj);
                    File p = c2360Wr2.p(c0801Hr2);
                    if (p != null) {
                        return p;
                    }
                    c0801Hr22 = c0801Hr2;
                    if (System.currentTimeMillis() - c0801Hr22.g > 900000) {
                        c1632Pr2.Q = c2360Wr25;
                        c1632Pr2.Y = 1;
                        obj = c2360Wr25.d(true, c1632Pr2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    c2360Wr25.getClass();
                    File file6 = new File(c2360Wr25.o(), AbstractC5894mj.i("maya-", c0801Hr22.a, ".apk.part"));
                    c = c2360Wr25.c(c0801Hr22);
                    i2 = 0;
                    file = file6;
                    th = null;
                    if (i2 < 3) {
                    }
                } else if (i == 1) {
                    c2360Wr25 = c1632Pr2.Q;
                    LX2.c(obj);
                } else if (i == 2) {
                    int i7 = c1632Pr2.V;
                    th = c1632Pr2.U;
                    File file7 = (File) c1632Pr2.T;
                    File file8 = c1632Pr2.S;
                    C0801Hr2 c0801Hr25 = (C0801Hr2) c1632Pr2.R;
                    C2360Wr2 c2360Wr26 = c1632Pr2.Q;
                    LX2.c(obj);
                    c0801Hr24 = c0801Hr25;
                    i5 = i7;
                    c = file7;
                    c2360Wr24 = c2360Wr26;
                    file3 = file8;
                    c1632Pr2.Q = c2360Wr24;
                    c1632Pr2.R = c0801Hr24;
                    c1632Pr2.S = file3;
                    c1632Pr2.T = c;
                    c1632Pr2.U = th;
                    c1632Pr2.V = i5;
                    c1632Pr2.Y = 3;
                    if (c2360Wr24.m(c0801Hr24, file3, c1632Pr2) != enumC7579tT) {
                    }
                } else if (i == 3) {
                    int i8 = c1632Pr2.V;
                    th2 = c1632Pr2.U;
                    file4 = (File) c1632Pr2.T;
                    file3 = c1632Pr2.S;
                    c0801Hr24 = (C0801Hr2) c1632Pr2.R;
                    c2360Wr24 = c1632Pr2.Q;
                    try {
                        LX2.c(obj);
                    } catch (C1009Jr2 e) {
                        c2360Wr23 = c2360Wr24;
                        c1009Jr2 = e;
                        i4 = i8;
                        if (c1009Jr2.N == 2) {
                            throw c1009Jr2;
                        }
                        if (i4 >= 3) {
                            throw c1009Jr2;
                        }
                        c1632Pr2.Q = c2360Wr23;
                        c1632Pr2.R = file3;
                        c1632Pr2.S = file4;
                        c1632Pr2.T = th2;
                        c1632Pr2.U = c1009Jr2;
                        c1632Pr2.V = i4;
                        c1632Pr2.Y = 4;
                        obj = c2360Wr23.d(true, c1632Pr2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        int i9 = i4;
                        file = file3;
                        c2360Wr25 = c2360Wr23;
                        c0801Hr22 = (C0801Hr2) obj;
                        if (c0801Hr22 != null) {
                        }
                    } catch (IOException e2) {
                        c = file4;
                        file2 = file3;
                        c0801Hr23 = c0801Hr24;
                        c2360Wr22 = c2360Wr24;
                        th = e2;
                        i3 = i8;
                        c1632Pr2.Q = c2360Wr22;
                        c1632Pr2.R = c0801Hr23;
                        c1632Pr2.S = file2;
                        c1632Pr2.T = c;
                        c1632Pr2.U = th;
                        c1632Pr2.V = i3;
                        c1632Pr2.Y = 5;
                        if (AbstractC4040fJ2.d(i3 * 1500, c1632Pr2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        file = file2;
                        c0801Hr22 = c0801Hr23;
                        i2 = i3;
                        c2360Wr25 = c2360Wr22;
                        th3 = null;
                        if (i2 < 3) {
                        }
                    }
                    c2360Wr25 = c2360Wr24;
                    th = th3;
                    file5 = file4;
                    file = file3;
                    c0801Hr22 = c0801Hr24;
                    if (th != null) {
                    }
                } else if (i == 4) {
                    i4 = c1632Pr2.V;
                    c1009Jr2 = (C1009Jr2) c1632Pr2.U;
                    th2 = (Throwable) c1632Pr2.T;
                    file4 = c1632Pr2.S;
                    file3 = (File) c1632Pr2.R;
                    c2360Wr23 = c1632Pr2.Q;
                    LX2.c(obj);
                    int i92 = i4;
                    file = file3;
                    c2360Wr25 = c2360Wr23;
                    c0801Hr22 = (C0801Hr2) obj;
                    if (c0801Hr22 != null) {
                        throw c1009Jr2;
                    }
                    th = th2;
                    c = file4;
                    i2 = i92;
                    th3 = null;
                    if (i2 < 3) {
                    }
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c1632Pr2.V;
                    th = c1632Pr2.U;
                    c = (File) c1632Pr2.T;
                    file2 = c1632Pr2.S;
                    c0801Hr23 = (C0801Hr2) c1632Pr2.R;
                    c2360Wr22 = c1632Pr2.Q;
                    LX2.c(obj);
                    file = file2;
                    c0801Hr22 = c0801Hr23;
                    i2 = i3;
                    c2360Wr25 = c2360Wr22;
                    th3 = null;
                    if (i2 < 3) {
                        i5 = i2 + 1;
                        c1632Pr2.Q = c2360Wr25;
                        c1632Pr2.R = c0801Hr22;
                        c1632Pr2.S = file;
                        c1632Pr2.T = c;
                        c1632Pr2.U = th;
                        c1632Pr2.V = i5;
                        c1632Pr2.Y = 2;
                        c2360Wr25.getClass();
                        AbstractC3599dY2.d(c1632Pr2.O);
                        if (C0589Fq2.a == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c0801Hr24 = c0801Hr22;
                        file3 = file;
                        c2360Wr24 = c2360Wr25;
                        try {
                        } catch (C1009Jr2 e3) {
                            c2360Wr23 = c2360Wr24;
                            Throwable th4 = th;
                            c1009Jr2 = e3;
                            i4 = i5;
                            file4 = c;
                            th2 = th4;
                            if (c1009Jr2.N == 2) {
                            }
                        } catch (IOException e4) {
                            th = e4;
                            i3 = i5;
                            file2 = file3;
                            c0801Hr23 = c0801Hr24;
                            c2360Wr22 = c2360Wr24;
                            c1632Pr2.Q = c2360Wr22;
                            c1632Pr2.R = c0801Hr23;
                            c1632Pr2.S = file2;
                            c1632Pr2.T = c;
                            c1632Pr2.U = th;
                            c1632Pr2.V = i3;
                            c1632Pr2.Y = 5;
                            if (AbstractC4040fJ2.d(i3 * 1500, c1632Pr2) == enumC7579tT) {
                            }
                            file = file2;
                            c0801Hr22 = c0801Hr23;
                            i2 = i3;
                            c2360Wr25 = c2360Wr22;
                            th3 = null;
                            if (i2 < 3) {
                            }
                        }
                        c1632Pr2.Q = c2360Wr24;
                        c1632Pr2.R = c0801Hr24;
                        c1632Pr2.S = file3;
                        c1632Pr2.T = c;
                        c1632Pr2.U = th;
                        c1632Pr2.V = i5;
                        c1632Pr2.Y = 3;
                        if (c2360Wr24.m(c0801Hr24, file3, c1632Pr2) != enumC7579tT) {
                            return enumC7579tT;
                        }
                        file4 = c;
                        c2360Wr25 = c2360Wr24;
                        th = th3;
                        file5 = file4;
                        file = file3;
                        c0801Hr22 = c0801Hr24;
                        if (th != null) {
                            throw new C1009Jr2(AbstractC8320wQ2.h(c2360Wr25.a, R.string.system_update_err_interrupted, new Object[0]), 1, th.getMessage());
                        }
                        M92 m92 = c2360Wr25.e;
                        IZ iz = IZ.a;
                        m92.getClass();
                        m92.j(null, iz);
                        String k = c2360Wr25.k(file, true);
                        if (k == null || !k.equalsIgnoreCase(c0801Hr22.e)) {
                            file.delete();
                            throw new C1009Jr2(AbstractC8320wQ2.h(c2360Wr25.a, R.string.system_update_err_corrupt, new Object[0]), 3, null);
                        }
                        int C = AbstractC8195vw.C(c2360Wr25.l(file));
                        if (C == 1) {
                            file.delete();
                            int[] iArr = C0723Gy0.a;
                            C0723Gy0.c = true;
                            throw new C1009Jr2(AbstractC8320wQ2.h(c2360Wr25.a, R.string.system_update_err_not_ours, new Object[0]), 4, null);
                        }
                        if (C == 2) {
                            file5.delete();
                            if (!file.renameTo(file5)) {
                                AbstractC1250Ma0.e(file, file5, true);
                                file.delete();
                            }
                            throw new C1009Jr2(AbstractC8320wQ2.h(c2360Wr25.a, R.string.system_update_err_unverified, new Object[0]), 5, null);
                        }
                        file5.delete();
                        if (file.renameTo(file5)) {
                            return file5;
                        }
                        AbstractC1250Ma0.e(file, file5, true);
                        file.delete();
                        return file5;
                    }
                    file5 = c;
                    if (th != null) {
                    }
                }
                c0801Hr22 = (C0801Hr2) obj;
                if (c0801Hr22 == null) {
                    throw new C1009Jr2(AbstractC8320wQ2.h(c2360Wr25.a, R.string.system_update_err_no_link, new Object[0]), 1, null);
                }
                c2360Wr25.getClass();
                File file62 = new File(c2360Wr25.o(), AbstractC5894mj.i("maya-", c0801Hr22.a, ".apk.part"));
                c = c2360Wr25.c(c0801Hr22);
                i2 = 0;
                file = file62;
                th = null;
                if (i2 < 3) {
                }
            }
        }
        c1632Pr2 = new C1632Pr2(c2360Wr25, cs);
        Object obj2 = c1632Pr2.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1632Pr2.Y;
        Throwable th32 = null;
        if (i != 0) {
        }
        c0801Hr22 = (C0801Hr2) obj2;
        if (c0801Hr22 == null) {
        }
        c2360Wr25.getClass();
        File file622 = new File(c2360Wr25.o(), AbstractC5894mj.i("maya-", c0801Hr22.a, ".apk.part"));
        c = c2360Wr25.c(c0801Hr22);
        i2 = 0;
        file = file622;
        th = null;
        if (i2 < 3) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x005d, code lost:
    
        if (r9 == r1) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(C2360Wr2 c2360Wr2, File file, Context context, CS cs) {
        C1736Qr2 c1736Qr2;
        int i;
        boolean b;
        Object rk1;
        c2360Wr2.getClass();
        if (cs instanceof C1736Qr2) {
            c1736Qr2 = (C1736Qr2) cs;
            int i2 = c1736Qr2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1736Qr2.V = i2 - Integer.MIN_VALUE;
                Object obj = c1736Qr2.T;
                Object obj2 = EnumC7579tT.N;
                i = c1736Qr2.V;
                if (i != 0) {
                    LX2.c(obj);
                    C0801Hr2 c0801Hr2 = (C0801Hr2) c2360Wr2.c.getValue();
                    String str = c0801Hr2 != null ? c0801Hr2.e : null;
                    LV lv = AbstractC7349sY.b;
                    C1840Rr2 c1840Rr2 = new C1840Rr2(c2360Wr2, file, str, null);
                    c1736Qr2.Q = c2360Wr2;
                    c1736Qr2.R = file;
                    c1736Qr2.S = context;
                    c1736Qr2.V = 1;
                    obj = KX2.h(lv, c1840Rr2, c1736Qr2);
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    context = c1736Qr2.S;
                    file = c1736Qr2.R;
                    c2360Wr2 = c1736Qr2.Q;
                    LX2.c(obj);
                }
                String str2 = (String) obj;
                b = TX2.b(str2, "signer-unread");
                obj2 = C0589Fq2.a;
                if (!b) {
                    M92 m92 = c2360Wr2.e;
                    EZ ez = new EZ(5, AbstractC8320wQ2.h(c2360Wr2.a, R.string.system_update_err_unverified, new Object[0]));
                    m92.getClass();
                    m92.j(null, ez);
                } else if (str2.length() > 0) {
                    try {
                        file.delete();
                    } catch (Throwable unused) {
                    }
                    c2360Wr2.l = null;
                    if (str2.equals("signer")) {
                        int[] iArr = C0723Gy0.a;
                        C0723Gy0.c = true;
                    }
                    M92 m922 = c2360Wr2.e;
                    EZ ez2 = new EZ(str2.equals("signer") ? 4 : 3, str2.equals("signer") ? AbstractC8320wQ2.h(c2360Wr2.a, R.string.system_update_err_not_ours, new Object[0]) : AbstractC8320wQ2.h(c2360Wr2.a, R.string.system_update_err_bad_file, new Object[0]));
                    m922.getClass();
                    m922.j(null, ez2);
                } else {
                    Context context2 = c2360Wr2.a;
                    try {
                        rk1 = FileProvider.d(context2, context2.getPackageName() + ".fileprovider", file);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    Uri uri = (Uri) rk1;
                    M92 m923 = c2360Wr2.e;
                    if (uri == null) {
                        EZ ez3 = new EZ(8, AbstractC8320wQ2.h(context2, R.string.system_update_err_installer, new Object[0]));
                        m923.getClass();
                        m923.j(null, ez3);
                    } else {
                        GZ gz = GZ.a;
                        m923.getClass();
                        m923.j(null, gz);
                        if (AbstractC8082vT2.q(context2, uri, context)) {
                            c2360Wr2.g("installer opened from=" + (context != null ? "app" : "background") + " canInstall=" + (c2360Wr2.a.getPackageManager().canRequestPackageInstalls() ? "yes" : "no"));
                            if (context == null) {
                                c2360Wr2.h();
                            }
                        } else {
                            c2360Wr2.g("installer could not be opened");
                            m923.j(null, new HZ(file));
                            c2360Wr2.h();
                        }
                    }
                }
                return obj2;
            }
        }
        c1736Qr2 = new C1736Qr2(c2360Wr2, cs);
        Object obj3 = c1736Qr2.T;
        Object obj22 = EnumC7579tT.N;
        i = c1736Qr2.V;
        if (i != 0) {
        }
        String str22 = (String) obj3;
        b = TX2.b(str22, "signer-unread");
        obj22 = C0589Fq2.a;
        if (!b) {
        }
        return obj22;
    }

    public static void n(String str) {
        try {
            W5.c(str);
        } catch (Throwable unused) {
        }
    }

    public final File c(C0801Hr2 c0801Hr2) {
        return new File(o(), AbstractC5894mj.i("maya-", c0801Hr2.a, ".apk"));
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(boolean z, CS cs) {
        C1216Lr2 c1216Lr2;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        C2360Wr2 c2360Wr2;
        String str;
        String string;
        String string2;
        C2360Wr2 c2360Wr22;
        JSONObject jSONObject;
        C0801Hr2 c0801Hr2;
        C0801Hr2 c0801Hr22;
        Object rk1;
        Object rk12;
        File file;
        if (cs instanceof C1216Lr2) {
            c1216Lr2 = (C1216Lr2) cs;
            int i2 = c1216Lr2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1216Lr2.U = i2 - Integer.MIN_VALUE;
                obj = c1216Lr2.S;
                enumC7579tT = EnumC7579tT.N;
                i = c1216Lr2.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (!z && System.currentTimeMillis() - this.g < 10800000) {
                        return this.c.getValue();
                    }
                    IW1 iw1 = this.b;
                    c1216Lr2.Q = this;
                    c1216Lr2.U = 1;
                    obj = iw1.k(c1216Lr2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2360Wr2 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c0801Hr22 = (C0801Hr2) c1216Lr2.Q;
                                LX2.c(obj);
                                return c0801Hr22;
                            }
                            c0801Hr22 = c1216Lr2.R;
                            c2360Wr22 = (C2360Wr2) c1216Lr2.Q;
                            LX2.c(obj);
                            file = (File) obj;
                            if (file == null) {
                                M92 m92 = c2360Wr22.e;
                                HZ hz = new HZ(file);
                                m92.getClass();
                                m92.j(null, hz);
                            } else {
                                LV lv = AbstractC7349sY.b;
                                C1320Mr2 c1320Mr2 = new C1320Mr2(c2360Wr22, c0801Hr22, null);
                                c1216Lr2.Q = c0801Hr22;
                                c1216Lr2.R = null;
                                c1216Lr2.U = 4;
                                if (KX2.h(lv, c1320Mr2, c1216Lr2) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                            return c0801Hr22;
                        }
                        c2360Wr22 = (C2360Wr2) c1216Lr2.Q;
                        LX2.c(obj);
                        AbstractC1054Kd abstractC1054Kd = (AbstractC1054Kd) obj;
                        C0742Hd c0742Hd = !(abstractC1054Kd instanceof C0742Hd) ? (C0742Hd) abstractC1054Kd : null;
                        jSONObject = c0742Hd == null ? c0742Hd.a : null;
                        c2360Wr22.k = jSONObject == null;
                        if (jSONObject != null) {
                            c2360Wr22.g = System.currentTimeMillis();
                            return c2360Wr22.c.getValue();
                        }
                        if (jSONObject.optBoolean("success", false) && jSONObject.optBoolean("update_available", false)) {
                            String optString = jSONObject.optString("apk_url");
                            String lowerCase = jSONObject.optString("apk_sha256").toLowerCase(Locale.ROOT);
                            if (!AbstractC2396Xa2.p(optString) && lowerCase.length() == 64) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 < lowerCase.length()) {
                                        char charAt = lowerCase.charAt(i3);
                                        if (('0' > charAt || charAt >= ':') && ('a' > charAt || charAt >= 'g')) {
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        try {
                                            rk1 = Uri.parse(optString);
                                        } catch (Throwable th) {
                                            rk1 = new RK1(th);
                                        }
                                        if (rk1 instanceof RK1) {
                                            rk1 = null;
                                        }
                                        Uri uri = (Uri) rk1;
                                        if (uri != null && AbstractC2396Xa2.o(uri.getScheme(), "https")) {
                                            try {
                                                rk12 = Uri.parse(C4536hI0.x).getHost();
                                            } catch (Throwable th2) {
                                                rk12 = new RK1(th2);
                                            }
                                            if (rk12 instanceof RK1) {
                                                rk12 = null;
                                            }
                                            String str2 = (String) rk12;
                                            if (str2 != null && str2.length() != 0 && AbstractC2396Xa2.o(uri.getHost(), str2)) {
                                                c0801Hr2 = new C0801Hr2(jSONObject.optInt("latest_version_code", 0), jSONObject.optString("latest_version_name"), jSONObject.optString("release_notes"), optString, lowerCase, jSONObject.optBoolean("mandatory", false));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        c0801Hr2 = null;
                        c2360Wr22.g = System.currentTimeMillis();
                        C0801Hr2 c0801Hr23 = (C0801Hr2) c2360Wr22.c.getValue();
                        c2360Wr22.c.i(c0801Hr2);
                        if (c0801Hr2 != null && (c0801Hr23 == null || c0801Hr23.a != c0801Hr2.a)) {
                            Context context = c2360Wr22.a;
                            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                            notificationManager.createNotificationChannel(new NotificationChannel("maya_updates", AbstractC8320wQ2.h(c2360Wr22.a, R.string.system_channel_updates, new Object[0]), 3));
                            C6888qh1 c6888qh1 = new C6888qh1(context, "maya_updates");
                            c6888qh1.v.icon = R.drawable.ic_stat_maya;
                            c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.system_update_available_title, new Object[0]));
                            c6888qh1.f = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.system_update_available_text, c0801Hr2.b));
                            c6888qh1.d(16);
                            c6888qh1.g = c2360Wr22.j();
                            try {
                                notificationManager.notify(8, c6888qh1.b());
                            } catch (Throwable unused) {
                            }
                        }
                        if (c0801Hr2 == null || !(c2360Wr22.e.getValue() instanceof FZ)) {
                            return c0801Hr2;
                        }
                        c1216Lr2.Q = c2360Wr22;
                        c1216Lr2.R = c0801Hr2;
                        c1216Lr2.U = 3;
                        Object h = KX2.h(AbstractC7349sY.b, new C2256Vr2(c2360Wr22, c0801Hr2, null), c1216Lr2);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c0801Hr22 = c0801Hr2;
                        obj = h;
                        file = (File) obj;
                        if (file == null) {
                        }
                        return c0801Hr22;
                    }
                    C2360Wr2 c2360Wr23 = (C2360Wr2) c1216Lr2.Q;
                    LX2.c(obj);
                    c2360Wr2 = c2360Wr23;
                }
                str = (String) obj;
                JSONObject jSONObject2 = new JSONObject();
                if (str.length() > 0) {
                    jSONObject2.put("license_key", str);
                }
                string = Settings.Secure.getString(c2360Wr2.a.getContentResolver(), "android_id");
                if (string == null) {
                    string = "unknown";
                }
                jSONObject2.put("device_id", string);
                jSONObject2.put("current_version_code", MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                C0868Ii1 c0868Ii1 = UY1.a;
                string2 = Settings.Secure.getString(c2360Wr2.a.getContentResolver(), "android_id");
                if (string2 == null) {
                    string2 = "unknown";
                }
                c1216Lr2.Q = c2360Wr2;
                c1216Lr2.U = 2;
                obj = UY1.d("/api/license/android-update-check", jSONObject2, string2, 0L, c1216Lr2, 248);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                c2360Wr22 = c2360Wr2;
                AbstractC1054Kd abstractC1054Kd2 = (AbstractC1054Kd) obj;
                if (!(abstractC1054Kd2 instanceof C0742Hd)) {
                }
                if (c0742Hd == null) {
                }
                c2360Wr22.k = jSONObject == null;
                if (jSONObject != null) {
                }
            }
        }
        c1216Lr2 = new C1216Lr2(this, cs);
        obj = c1216Lr2.S;
        enumC7579tT = EnumC7579tT.N;
        i = c1216Lr2.U;
        if (i != 0) {
        }
        str = (String) obj;
        JSONObject jSONObject22 = new JSONObject();
        if (str.length() > 0) {
        }
        string = Settings.Secure.getString(c2360Wr2.a.getContentResolver(), "android_id");
        if (string == null) {
        }
        jSONObject22.put("device_id", string);
        jSONObject22.put("current_version_code", MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        C0868Ii1 c0868Ii12 = UY1.a;
        string2 = Settings.Secure.getString(c2360Wr2.a.getContentResolver(), "android_id");
        if (string2 == null) {
        }
        c1216Lr2.Q = c2360Wr2;
        c1216Lr2.U = 2;
        obj = UY1.d("/api/license/android-update-check", jSONObject22, string2, 0L, c1216Lr2, 248);
        if (obj != enumC7579tT) {
        }
    }

    public final void e(Context context) {
        M92 m92 = this.e;
        JZ jz = (JZ) m92.getValue();
        if (jz instanceof DZ ? true : TX2.b(jz, IZ.a)) {
            return;
        }
        boolean z = jz instanceof HZ;
        AS as = this.h;
        if (z) {
            KX2.d(as, null, 0, new C1424Nr2(this, (HZ) jz, context, null), 3);
            return;
        }
        C0801Hr2 c0801Hr2 = (C0801Hr2) this.c.getValue();
        if (c0801Hr2 == null) {
            return;
        }
        F82 f82 = this.i;
        if (f82 != null) {
            f82.g(null);
        }
        DZ dz = new DZ(0.0f, 0L, -1L);
        m92.getClass();
        m92.j(null, dz);
        this.i = KX2.d(as, null, 0, new C1528Or2(this, c0801Hr2, context, null), 3);
    }

    public final long f() {
        Object rk1;
        try {
            rk1 = Long.valueOf(o().getUsableSpace());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = Long.MAX_VALUE;
        }
        return ((Number) rk1).longValue();
    }

    public final void g(String str) {
        C0801Hr2 c0801Hr2 = (C0801Hr2) this.c.getValue();
        n("UPDATE install v" + (c0801Hr2 != null ? c0801Hr2.a : 0) + ": " + str);
    }

    public final void h() {
        Context context = this.a;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.createNotificationChannel(new NotificationChannel("maya_updates", AbstractC8320wQ2.h(context, R.string.system_channel_updates, new Object[0]), 3));
        C0801Hr2 c0801Hr2 = (C0801Hr2) this.c.getValue();
        String str = c0801Hr2 != null ? c0801Hr2.b : null;
        if (str == null) {
            str = "";
        }
        C6888qh1 c6888qh1 = new C6888qh1(context, "maya_updates");
        c6888qh1.v.icon = R.drawable.ic_stat_maya;
        c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.system_update_downloaded_title, str));
        c6888qh1.f = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.system_update_downloaded_text, new Object[0]));
        c6888qh1.d(16);
        c6888qh1.g = j();
        try {
            notificationManager.notify(8, c6888qh1.b());
        } catch (Throwable unused) {
        }
    }

    public final void i() {
        M92 m92 = this.e;
        if (((JZ) m92.getValue()) instanceof GZ) {
            C0801Hr2 c0801Hr2 = (C0801Hr2) this.c.getValue();
            FZ fz = FZ.a;
            m92.getClass();
            m92.j(null, fz);
            g("back in the app without installing");
            if (c0801Hr2 == null) {
                return;
            }
            KX2.d(this.h, null, 0, new C2048Tr2(this, c0801Hr2, null), 3);
        }
    }

    public final PendingIntent j() {
        Context context = this.a;
        return PendingIntent.getActivity(context, 8, new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", "license").addFlags(335544320), 201326592);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String k(File file, boolean z) {
        Object rk1;
        Object rk12;
        Object rk13;
        String str;
        EB1 eb1;
        try {
            rk1 = Long.valueOf(file.length());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = -1L;
        }
        long longValue = ((Number) rk1).longValue();
        try {
            rk12 = Long.valueOf(file.lastModified());
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            rk12 = -1L;
        }
        long longValue2 = ((Number) rk12).longValue();
        if (!z && longValue > 0 && (eb1 = this.l) != null && TX2.b((String) eb1.P, file.getAbsolutePath()) && eb1.N == longValue && eb1.O == longValue2) {
            return (String) eb1.Q;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read <= 0) {
                            break;
                        }
                        messageDigest.update(bArr, 0, read);
                    }
                    PZ2.s(fileInputStream, null);
                    rk13 = AbstractC6140ni.y(messageDigest.digest(), "", null, null, C5917mo2.Z, 30);
                } finally {
                }
            } catch (Throwable th3) {
                th = th3;
                rk13 = new RK1(th);
                str = (String) (rk13 instanceof RK1 ? null : rk13);
                if (str != null) {
                    this.l = new EB1(longValue, longValue2, file.getAbsolutePath(), str);
                }
                return str;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        str = (String) (rk13 instanceof RK1 ? null : rk13);
        if (str != null && longValue > 0) {
            this.l = new EB1(longValue, longValue2, file.getAbsolutePath(), str);
        }
        return str;
    }

    public final int l(File file) {
        Signature[] signatureArr;
        SigningInfo signingInfo;
        SigningInfo signingInfo2;
        boolean hasMultipleSigners;
        int[] iArr = C0723Gy0.a;
        String absolutePath = file.getAbsolutePath();
        Context context = this.a;
        List e = C0723Gy0.e(context);
        ArrayList arrayList = new ArrayList(UK.t(e, 10));
        Iterator it = e.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            int[] iArr2 = C0723Gy0.a;
            if (!hasNext) {
                break;
            }
            arrayList.add(C0723Gy0.f(C0723Gy0.c((byte[]) it.next())));
        }
        Set t0 = SK.t0(arrayList);
        try {
            PackageManager packageManager = context.getPackageManager();
            int i = Build.VERSION.SDK_INT;
            PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(absolutePath, i >= 28 ? 134217792 : 64);
            if (packageArchiveInfo == null) {
                signatureArr = null;
            } else {
                if (i >= 28) {
                    signingInfo = packageArchiveInfo.signingInfo;
                    if (signingInfo != null) {
                        signingInfo2 = packageArchiveInfo.signingInfo;
                        hasMultipleSigners = signingInfo2.hasMultipleSigners();
                        signatureArr = hasMultipleSigners ? signingInfo2.getApkContentsSigners() : signingInfo2.getSigningCertificateHistory();
                    }
                }
                signatureArr = packageArchiveInfo.signatures;
            }
            Set set = t0;
            boolean z = packageArchiveInfo != null;
            boolean b = TX2.b(packageArchiveInfo != null ? packageArchiveInfo.packageName : null, context.getPackageName());
            if (signatureArr == null) {
                signatureArr = new Signature[0];
            }
            ArrayList arrayList2 = new ArrayList(signatureArr.length);
            for (Signature signature : signatureArr) {
                arrayList2.add(C0723Gy0.f(C0723Gy0.c(signature.toByteArray())));
            }
            return GZ2.y(set, z, b, arrayList2);
        } catch (Exception unused) {
            return 3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0154 A[Catch: all -> 0x0044, TryCatch #4 {all -> 0x0044, blocks: (B:12:0x003f, B:13:0x014e, B:15:0x0154, B:17:0x016f, B:19:0x017c, B:20:0x0187, B:22:0x012c), top: B:11:0x003f, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x014d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [TG1] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x014b -> B:13:0x014e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(C0801Hr2 c0801Hr2, File file, CS cs) {
        C2152Ur2 c2152Ur2;
        int i;
        Throwable th;
        JK1 jk1;
        long j;
        RandomAccessFile randomAccessFile;
        Throwable th2;
        C2360Wr2 c2360Wr2;
        ?? obj;
        byte[] bArr;
        TG1 tg1;
        InputStream c;
        RandomAccessFile randomAccessFile2;
        JK1 jk12;
        RandomAccessFile randomAccessFile3;
        Closeable closeable;
        ?? r10;
        ?? r9;
        TG1 tg12;
        int read;
        try {
            if (cs instanceof C2152Ur2) {
                c2152Ur2 = (C2152Ur2) cs;
                int i2 = c2152Ur2.c0;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c2152Ur2.c0 = i2 - Integer.MIN_VALUE;
                    Object obj2 = c2152Ur2.a0;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = c2152Ur2.c0;
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    if (i != 0) {
                        LX2.c(obj2);
                        long length = file.exists() ? file.length() : 0L;
                        OJ1 oj1 = new OJ1();
                        oj1.f(c0801Hr2.d);
                        if (length > 0) {
                            oj1.c.p("Range", AbstractC1815Rl1.f(length, "bytes=", "-"));
                        }
                        jk1 = ((C0868Ii1) this.j.getValue()).b(oj1.a()).f();
                        Context context = this.a;
                        int i3 = jk1.Q;
                        if (i3 != 200 && i3 != 206) {
                            if (i3 == 401 || i3 == 403) {
                                throw new C1009Jr2(AbstractC8320wQ2.h(context, R.string.system_update_err_expired, new Object[0]), 2, "http " + i3);
                            }
                            if (i3 == 416) {
                                file.delete();
                                throw new IOException("range not satisfiable");
                            }
                            if (500 <= i3 && i3 < 600) {
                                throw new IOException("server " + i3);
                            }
                            throw new C1009Jr2(AbstractC8320wQ2.h(context, R.string.system_update_err_refused, String.valueOf(i3)), 9, "http " + i3);
                        }
                        YE1 ye1 = jk1.T;
                        if (ye1 == null) {
                            throw new IOException("empty body");
                        }
                        boolean z = i3 == 206 && length > 0;
                        long g = ye1.g();
                        if (g > 0) {
                            j = g + (z ? length : 0L);
                        } else {
                            j = -1;
                        }
                        if (j > 0) {
                            if (f() < (j - (z ? length : 0L)) + 20971520) {
                                throw new C1009Jr2(AbstractC8320wQ2.h(context, R.string.system_update_err_no_space, new Object[0]), 6, null);
                            }
                        }
                        randomAccessFile = new RandomAccessFile(file, "rw");
                        try {
                            if (z) {
                                randomAccessFile.seek(length);
                            } else {
                                randomAccessFile.setLength(0L);
                            }
                            ?? obj3 = new Object();
                            if (!z) {
                                length = 0;
                            }
                            obj3.N = length;
                            byte[] bArr2 = new byte[65536];
                            c2360Wr2 = this;
                            obj = new Object();
                            bArr = bArr2;
                            tg1 = obj3;
                            c = ye1.c();
                            randomAccessFile2 = randomAccessFile;
                            jk12 = jk1;
                            randomAccessFile3 = randomAccessFile2;
                            closeable = c;
                            c2152Ur2.Q = c2360Wr2;
                            c2152Ur2.R = jk12;
                            c2152Ur2.S = randomAccessFile3;
                            c2152Ur2.T = randomAccessFile2;
                            c2152Ur2.U = tg1;
                            c2152Ur2.V = obj;
                            c2152Ur2.W = bArr;
                            c2152Ur2.X = closeable;
                            c2152Ur2.Y = c;
                            c2152Ur2.Z = j;
                            c2152Ur2.c0 = 1;
                            c2360Wr2.getClass();
                            AbstractC3599dY2.d(c2152Ur2.O);
                            r9 = randomAccessFile3;
                            r10 = jk12;
                            tg12 = obj;
                            if (c0589Fq2 == enumC7579tT) {
                            }
                            read = c.read(bArr);
                            if (read > 0) {
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j = c2152Ur2.Z;
                        c = c2152Ur2.Y;
                        closeable = c2152Ur2.X;
                        bArr = c2152Ur2.W;
                        TG1 tg13 = c2152Ur2.V;
                        tg1 = c2152Ur2.U;
                        randomAccessFile2 = c2152Ur2.T;
                        r9 = c2152Ur2.S;
                        r10 = c2152Ur2.R;
                        c2360Wr2 = c2152Ur2.Q;
                        try {
                            try {
                                LX2.c(obj2);
                                r9 = r9;
                                r10 = r10;
                                tg12 = tg13;
                                read = c.read(bArr);
                                if (read > 0) {
                                    randomAccessFile2.write(bArr, 0, read);
                                    InputStream inputStream = c;
                                    C2152Ur2 c2152Ur22 = c2152Ur2;
                                    EnumC7579tT enumC7579tT2 = enumC7579tT;
                                    long j2 = tg1.N + read;
                                    tg1.N = j2;
                                    if (j2 - tg12.N >= 524288) {
                                        tg12.N = j2;
                                        M92 m92 = c2360Wr2.e;
                                        DZ dz = new DZ(j > 0 ? BU2.k(((float) tg1.N) / ((float) j), 0.0f, 1.0f) : 0.0f, tg1.N, j);
                                        m92.getClass();
                                        m92.j(null, dz);
                                    }
                                    c = inputStream;
                                    c2152Ur2 = c2152Ur22;
                                    enumC7579tT = enumC7579tT2;
                                    randomAccessFile3 = r9;
                                    jk12 = r10;
                                    obj = tg12;
                                    c2152Ur2.Q = c2360Wr2;
                                    c2152Ur2.R = jk12;
                                    c2152Ur2.S = randomAccessFile3;
                                    c2152Ur2.T = randomAccessFile2;
                                    c2152Ur2.U = tg1;
                                    c2152Ur2.V = obj;
                                    c2152Ur2.W = bArr;
                                    c2152Ur2.X = closeable;
                                    c2152Ur2.Y = c;
                                    c2152Ur2.Z = j;
                                    c2152Ur2.c0 = 1;
                                    c2360Wr2.getClass();
                                    AbstractC3599dY2.d(c2152Ur2.O);
                                    r9 = randomAccessFile3;
                                    r10 = jk12;
                                    tg12 = obj;
                                    if (c0589Fq2 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    read = c.read(bArr);
                                    if (read > 0) {
                                        PZ2.s(closeable, null);
                                        if (j > 0 && tg1.N < j) {
                                            throw new IOException("short read " + tg1.N + "/" + j);
                                        }
                                        try {
                                            PZ2.s(r9, null);
                                            PZ2.s(r10, null);
                                            return c0589Fq2;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            jk1 = r10;
                                            try {
                                                throw th;
                                            } finally {
                                            }
                                        }
                                    }
                                }
                            } finally {
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            randomAccessFile = r9;
                            jk1 = r10;
                            try {
                                throw th2;
                            } finally {
                            }
                        }
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th6) {
            th = th6;
            throw th;
        }
        c2152Ur2 = new C2152Ur2(this, cs);
        Object obj22 = c2152Ur2.a0;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        i = c2152Ur2.c0;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
    }

    public final File o() {
        Object rk1;
        Context context = this.a;
        try {
            rk1 = context.getExternalFilesDir("updates");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        File file = (File) rk1;
        if (file == null) {
            file = new File(context.getFilesDir(), "updates");
        }
        file.mkdirs();
        return file;
    }

    public final File p(C0801Hr2 c0801Hr2) {
        File c = c(c0801Hr2);
        if (!c.exists() || c.length() == 0) {
            return null;
        }
        boolean z = false;
        String k = k(c, false);
        if (k != null && k.equalsIgnoreCase(c0801Hr2.e)) {
            z = true;
        }
        if (!z) {
            c.delete();
        }
        if (z) {
            return c;
        }
        return null;
    }
}
