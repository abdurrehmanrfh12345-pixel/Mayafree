package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.BufferedReader;
import java.io.Serializable;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;

/* renamed from: Vs0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2258Vs0 implements InterfaceC2310Wf0, FB0, FU, InterfaceC3764eD1, GM1, InterfaceC5352kY1, N81, InterfaceC8119vd {
    public final /* synthetic */ int N;
    public Object O;

    public /* synthetic */ C2258Vs0(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    public static void A(Writer writer, String str) {
        writer.write(str + "\r\n");
        writer.flush();
    }

    public static final C3976f32 d(C2258Vs0 c2258Vs0, BufferedReader bufferedReader, Writer writer, String str) {
        C3976f32 q;
        c2258Vs0.getClass();
        boolean x = AbstractC1564Pa2.x(str, "PLAIN", true);
        boolean x2 = AbstractC1564Pa2.x(str, "LOGIN", true);
        L20 l20 = (L20) c2258Vs0.O;
        String str2 = l20.a;
        String str3 = l20.b;
        if (!x || x2) {
            C3976f32 q2 = q(bufferedReader, writer, "AUTH LOGIN", 334);
            if (q2 == null) {
                q2 = q(bufferedReader, writer, Base64.getEncoder().encodeToString(str2.getBytes(StandardCharsets.UTF_8)), 334);
            }
            q = q2 == null ? q(bufferedReader, writer, Base64.getEncoder().encodeToString(str3.getBytes(StandardCharsets.UTF_8)), 235) : q2;
        } else {
            q = q(bufferedReader, writer, "AUTH PLAIN ".concat(Base64.getEncoder().encodeToString(AbstractC3830eU.k("\u0000", str2, "\u0000", str3).getBytes(StandardCharsets.UTF_8))), 235);
        }
        if (q == null) {
            return null;
        }
        String str4 = q.a;
        return (AbstractC1564Pa2.x(str4, "535", false) || AbstractC1564Pa2.x(str4, "534", false) || AbstractC1564Pa2.x(str4, "password", true)) ? new C3976f32("Email ka login reject ho gaya. Normal account password kaam nahi karta — Gmail me 2-Step Verification on karke 'App password' banao aur wahi Settings → Email me daalo.", true) : q;
    }

    public static final C3976f32 g(C2258Vs0 c2258Vs0, String str) {
        c2258Vs0.getClass();
        return new C3976f32(str.concat(" ka TLS certificate us host ka nahi nikla — connection beech me koi pakad raha hai. Password NAHI bheja. Doosre network pe try karo (mobile data), aur Settings > Email me host/port dobara check karo."), true);
    }

    public static final String i(C2258Vs0 c2258Vs0, BufferedReader bufferedReader, Writer writer) {
        A(writer, "EHLO ".concat(AbstractC1564Pa2.h0(((L20) c2258Vs0.O).a, '@', "maya.local")));
        C1727Qp1 x = x(bufferedReader);
        int intValue = ((Number) x.N).intValue();
        String str = (String) x.O;
        if (intValue == 250) {
            return str;
        }
        return null;
    }

    public static final boolean l(C2258Vs0 c2258Vs0, String str, SSLSocket sSLSocket) {
        Object rk1;
        c2258Vs0.getClass();
        try {
            rk1 = Boolean.valueOf(HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSocket.getSession()));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            rk1 = Boolean.FALSE;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static C3976f32 q(BufferedReader bufferedReader, Writer writer, String str, int... iArr) {
        A(writer, str);
        return s(bufferedReader, Arrays.copyOf(iArr, iArr.length));
    }

    public static C3976f32 s(BufferedReader bufferedReader, int... iArr) {
        C1727Qp1 x = x(bufferedReader);
        int intValue = ((Number) x.N).intValue();
        String str = (String) x.O;
        if (AbstractC6140ni.J(iArr).contains(Integer.valueOf(intValue))) {
            return null;
        }
        String d = AT0.d(intValue, "SMTP ", ": ", AbstractC1564Pa2.p0(160, str));
        boolean z = false;
        if (500 <= intValue && intValue < 600) {
            z = true;
        }
        return new C3976f32(d, z);
    }

    private final void v(Throwable th) {
    }

    public static C1727Qp1 x(BufferedReader bufferedReader) {
        String readLine;
        Integer k;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        do {
            readLine = bufferedReader.readLine();
            if (readLine != null) {
                sb.append(readLine);
                sb.append('\n');
                if (readLine.length() >= 3 && (k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.p0(3, readLine))) != null) {
                    i = k.intValue();
                }
                if (readLine.length() < 4) {
                    break;
                }
            } else {
                break;
            }
        } while (readLine.charAt(3) == '-');
        return new C1727Qp1(Integer.valueOf(i), AbstractC4244g8.l(sb));
    }

    public void B(String str) {
        C5738m6 c5738m6;
        C8741y7 c8741y7 = (C8741y7) this.O;
        synchronized (c8741y7.C) {
            c5738m6 = c8741y7.Y;
            c8741y7.Y = null;
        }
        if (c5738m6 == null) {
            return;
        }
        c8741y7.d0(c5738m6, str, "");
    }

    public String C(String str) {
        return ((W7) this.O).a("sayWrap", new C1727Qp1("text", str));
    }

    @Override // defpackage.FU
    public Object a(InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        return ((FU) this.O).a(new C6760qB1(interfaceC0959Jf0, null), cs);
    }

    @Override // defpackage.GM1
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        C7230s40 c7230s40 = IM1.R;
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            Long valueOf = Long.valueOf(j);
            Map map = (Map) this.O;
            Set set = (Set) map.get(valueOf);
            if (set == null) {
                set = new HashSet();
                map.put(Long.valueOf(j), set);
            }
            set.add(new HM1(cursor.getString(1), cursor.getString(2)));
        }
        return null;
    }

    @Override // defpackage.InterfaceC3764eD1
    public void b(int i, Serializable serializable) {
        if (i == 6 || i == 7 || i == 8) {
        }
        ((ProfileInstallReceiver) this.O).setResultCode(i);
    }

    @Override // defpackage.FU
    public InterfaceC1047Kb0 c() {
        return ((FU) this.O).c();
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void e(Object obj) {
        switch (this.N) {
            case 0:
                return;
            case TYPE_ENUM_VALUE:
                String.format("Released audio source successfully: 0x%x", Integer.valueOf(((C4392gj) this.O).hashCode()));
                return;
            case 22:
                ((Runnable) this.O).run();
                return;
            default:
                return;
        }
    }

    @Override // defpackage.FB0
    public int f(KeyEvent keyEvent) {
        C4257gB0 c4257gB0 = new C4257gB0(keyEvent);
        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.O;
        if (!((Boolean) interfaceC0543Ff0.l(c4257gB0)).booleanValue() || !keyEvent.isShiftPressed()) {
            if (((Boolean) interfaceC0543Ff0.l(new C4257gB0(keyEvent))).booleanValue()) {
                long k = AbstractC4508hB0.k(keyEvent);
                if (!(ZA0.a(k, BP0.b) ? true : ZA0.a(k, BP0.q))) {
                    if (!ZA0.a(k, BP0.d)) {
                        if (!ZA0.a(k, BP0.f)) {
                            if (ZA0.a(k, BP0.a)) {
                                return 26;
                            }
                            if (!ZA0.a(k, BP0.e)) {
                                return ZA0.a(k, BP0.g) ? 46 : 0;
                            }
                        }
                        return 19;
                    }
                    return 18;
                }
                return 17;
            }
            if (keyEvent.isCtrlPressed()) {
                return 0;
            }
            if (keyEvent.isShiftPressed()) {
                long a = AbstractC7102rY2.a(keyEvent.getKeyCode());
                if (ZA0.a(a, BP0.i)) {
                    return 27;
                }
                if (ZA0.a(a, BP0.j)) {
                    return 28;
                }
                if (ZA0.a(a, BP0.k)) {
                    return 29;
                }
                if (ZA0.a(a, BP0.l)) {
                    return 30;
                }
                if (ZA0.a(a, BP0.m)) {
                    return 31;
                }
                if (ZA0.a(a, BP0.n)) {
                    return 32;
                }
                if (ZA0.a(a, BP0.o)) {
                    return 39;
                }
                if (ZA0.a(a, BP0.p)) {
                    return 40;
                }
                if (!ZA0.a(a, BP0.q)) {
                    return 0;
                }
            } else {
                long a2 = AbstractC7102rY2.a(keyEvent.getKeyCode());
                if (ZA0.a(a2, BP0.i)) {
                    return 1;
                }
                if (ZA0.a(a2, BP0.j)) {
                    return 2;
                }
                if (ZA0.a(a2, BP0.k)) {
                    return 11;
                }
                if (ZA0.a(a2, BP0.l)) {
                    return 12;
                }
                if (ZA0.a(a2, BP0.m)) {
                    return 13;
                }
                if (ZA0.a(a2, BP0.n)) {
                    return 14;
                }
                if (ZA0.a(a2, BP0.o)) {
                    return 7;
                }
                if (ZA0.a(a2, BP0.p)) {
                    return 8;
                }
                if (ZA0.a(a2, BP0.r)) {
                    return 44;
                }
                if (ZA0.a(a2, BP0.s)) {
                    return 20;
                }
                if (ZA0.a(a2, BP0.t)) {
                    return 21;
                }
                if (!ZA0.a(a2, BP0.u)) {
                    if (!ZA0.a(a2, BP0.v)) {
                        if (!ZA0.a(a2, BP0.w)) {
                            return ZA0.a(a2, BP0.x) ? 45 : 0;
                        }
                        return 17;
                    }
                    return 19;
                }
            }
            return 18;
        }
        if (!ZA0.a(AbstractC7102rY2.a(keyEvent.getKeyCode()), BP0.g)) {
            return 0;
        }
        return 47;
    }

    @Override // defpackage.InterfaceC8119vd
    public InterfaceC0215Cb0 get(int i) {
        return (C0423Eb0) this.O;
    }

    @Override // defpackage.N81
    public void h(MenuItem menuItem) {
        ((Toolbar) this.O).getClass();
    }

    @Override // defpackage.InterfaceC5352kY1
    public AbstractC3661do1 j(long j, HD0 hd0, PW pw) {
        return new C2910ao1((InterfaceC5424kq1) this.O);
    }

    @Override // defpackage.N81
    public void k(P81 p81) {
        C7221s2 c7221s2;
        Toolbar toolbar = (Toolbar) this.O;
        C7971v2 c7971v2 = toolbar.N.i0;
        if (c7971v2 == null || (c7221s2 = c7971v2.e0) == null || !c7221s2.b()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.w0.O).iterator();
            if (it.hasNext()) {
                AbstractC8232w42.l(it.next());
                throw null;
            }
        }
    }

    public void m(Object obj, Object obj2) {
        C0640Gd1 c0640Gd1 = (C0640Gd1) this.O;
        int d = c0640Gd1.d(obj);
        boolean z = d < 0;
        Object obj3 = z ? null : c0640Gd1.c[d];
        if (obj3 != null) {
            if (obj3 instanceof C1056Kd1) {
                ((C1056Kd1) obj3).a(obj2);
            } else if (obj3 != obj2) {
                C1056Kd1 c1056Kd1 = new C1056Kd1();
                c1056Kd1.a(obj3);
                c1056Kd1.a(obj2);
                obj2 = c1056Kd1;
            }
            obj2 = obj3;
        }
        if (!z) {
            c0640Gd1.c[d] = obj2;
            return;
        }
        int i = ~d;
        c0640Gd1.b[i] = obj;
        c0640Gd1.c[i] = obj2;
    }

    public C4744i71 n() {
        C6484p5 c6484p5 = (C6484p5) this.O;
        String str = ((Long) c6484p5.b) == null ? " fileSizeLimit" : "";
        if (((Long) c6484p5.c) == null) {
            str = str.concat(" durationLimitMillis");
        }
        if (((ContentResolver) c6484p5.d) == null) {
            str = AbstractC5894mj.j(str, " contentResolver");
        }
        if (((Uri) c6484p5.e) == null) {
            str = AbstractC5894mj.j(str, " collectionUri");
        }
        if (((ContentValues) c6484p5.f) == null) {
            str = AbstractC5894mj.j(str, " contentValues");
        }
        if (str.isEmpty()) {
            return new C4744i71(new C7651tl(((Long) c6484p5.b).longValue(), ((Long) c6484p5.c).longValue(), (ContentResolver) c6484p5.d, (Uri) c6484p5.e, (ContentValues) c6484p5.f));
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void o(Throwable th) {
        C8626xe2 c8626xe2;
        switch (this.N) {
            case 0:
                ((C2466Xs0) this.O).close();
                return;
            case TYPE_ENUM_VALUE:
                String.format("An error occurred while attempting to release audio source: 0x%x", Integer.valueOf(((C4392gj) this.O).hashCode()));
                return;
            case 22:
                return;
            default:
                C8626xe2 c8626xe22 = (C8626xe2) this.O;
                c8626xe22.m();
                C4911in1 c4911in1 = c8626xe22.b;
                Iterator it = c4911in1.l().iterator();
                while (it.hasNext() && (c8626xe2 = (C8626xe2) it.next()) != c8626xe22) {
                    c8626xe2.m();
                }
                synchronized (c4911in1.b) {
                    ((LinkedHashSet) c4911in1.e).remove(c8626xe22);
                }
                return;
        }
    }

    public float p(int i) {
        Object obj;
        DF0 h = ((JF0) this.O).h();
        if (h.j.isEmpty()) {
            return 0.0f;
        }
        List list = h.j;
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (((EF0) obj).a == i) {
                break;
            }
            i2++;
        }
        if (((EF0) obj) != null) {
            return r6.m;
        }
        int size2 = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size2; i4++) {
            i3 += ((EF0) list.get(i4)).n;
        }
        return ((i - t()) * ((i3 / list.size()) + h.p)) - r0.d.b();
    }

    public synchronized long r() {
        Set set = AbstractC4023fF1.a;
        return ((Long) SK.U(SK.m0(5, SK.q0((C3886ei) this.O)))) != null ? BU2.m(((long) Math.ceil((r0.longValue() * 1.5d) / 250)) * 250, 2000L, 5000L) : 2000L;
    }

    public int t() {
        return ((JF0) this.O).d.a();
    }

    public C1727Qp1 u(String str) {
        int i = 0;
        List d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(str).toString(), new char[]{' ', '\n', '\t'}, 0, 6);
        if (!d0.isEmpty()) {
            Iterator it = d0.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() > 0 && (i = i + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
        }
        W7 w7 = (W7) this.O;
        return i <= 1 ? new C1727Qp1(w7.a("sayRepeat", new C1727Qp1("text", str)), C(str)) : new C1727Qp1(C(str), w7.a("sayRepeat", new C1727Qp1("text", str)));
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:23:0x0061, B:28:0x0068, B:30:0x006c, B:31:0x0074, B:34:0x0083, B:36:0x0089, B:38:0x0092, B:40:0x0096, B:46:0x00a3, B:47:0x00a7, B:54:0x00e3, B:59:0x00ef, B:60:0x011a, B:99:0x00c3, B:103:0x00ce), top: B:22:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00de A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void w(int i, String str) {
        Object rk1;
        boolean z;
        boolean z2;
        char c;
        C5738m6 c5738m6;
        String str2;
        Object rk12;
        C8741y7 c8741y7 = (C8741y7) this.O;
        if (c8741y7.t0) {
            return;
        }
        c8741y7.T0();
        try {
            rk1 = (Boolean) c8741y7.t.a();
            rk1.getClass();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        boolean booleanValue = ((Boolean) rk1).booleanValue();
        C6484p5 c6484p5 = c8741y7.E;
        if (booleanValue && c6484p5 != null) {
            try {
                rk12 = (Boolean) C7294sK0.k0.a();
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            Object obj2 = Boolean.FALSE;
            if (rk12 instanceof RK1) {
                rk12 = obj2;
            }
            if (((Boolean) rk12).booleanValue()) {
                z = true;
                String str3 = "changed";
                synchronized (c8741y7.C) {
                    try {
                        if (c8741y7.t0) {
                            return;
                        }
                        if (i != c8741y7.Z) {
                            c8741y7.Z = i;
                            c8741y7.a0 = 0;
                        }
                        C5738m6 c5738m62 = c8741y7.Y;
                        boolean z3 = c8741y7.T.get();
                        boolean z4 = c8741y7.X != null;
                        if (c8741y7.h0() == null && !(!c8741y7.o0.isEmpty()) && c8741y7.F0 == null && c8741y7.z0.b == null) {
                            z2 = false;
                            String str4 = c5738m62 == null ? c5738m62.b : null;
                            int i2 = c8741y7.a0;
                            String m = G03.m(str);
                            c = booleanValue ? (char) 3 : !z3 ? (char) 4 : z4 ? (char) 5 : z2 ? (char) 6 : z ? (char) 7 : G03.i(m) < 2 ? '\b' : (str4 == null || !str4.equals(m)) ? i2 >= 3 ? '\t' : (char) 1 : (char) 2;
                            if (c != 2) {
                                return;
                            }
                            if (c5738m62 != null) {
                                c8741y7.Y = null;
                                if (c == 3) {
                                    str3 = "off";
                                }
                            } else {
                                c5738m62 = null;
                            }
                            if (c == 1) {
                                c8741y7.a0++;
                                C5738m6 c5738m63 = new C5738m6(str, G03.m(str), c8741y7.a0, new C2494Xz0((InterfaceC1974Sz0) c8741y7.B.N.P(C1779Rc1.S)));
                                c8741y7.Y = c5738m63;
                                c5738m6 = c5738m63;
                                c = 0;
                            } else {
                                c5738m6 = null;
                            }
                            int i3 = c8741y7.a0;
                            if (c5738m62 != null) {
                                c8741y7.d0(c5738m62, str3, "");
                            }
                            if (c != 0) {
                                if (c == 3 || c == 5) {
                                    c = 0;
                                }
                                if (c != 0) {
                                    InterfaceC0543Ff0 interfaceC0543Ff0 = c8741y7.r;
                                    switch (c) {
                                        case 1:
                                            str2 = "go";
                                            break;
                                        case 2:
                                            str2 = "same";
                                            break;
                                        case 3:
                                            str2 = "off";
                                            break;
                                        case 4:
                                            str2 = "first_turn";
                                            break;
                                        case 5:
                                            str2 = "turn_running";
                                            break;
                                        case 6:
                                            str2 = "picture";
                                            break;
                                        case 7:
                                            str2 = "room_busy";
                                            break;
                                        case '\b':
                                            str2 = "short";
                                            break;
                                        case '\t':
                                            str2 = "cap";
                                            break;
                                        default:
                                            throw null;
                                    }
                                    StringBuilder q = AbstractC5894mj.q("AGENTIC spec skipped why=", str.length(), str2, " chars=", " starts=");
                                    q.append(i3);
                                    interfaceC0543Ff0.l(q.toString());
                                }
                            }
                            if (c5738m6 != null) {
                                StringBuilder p = AbstractC5894mj.p(c5738m6.a.length(), G03.i(G03.m(c5738m6.a)), "AGENTIC spec start chars=", " words=", " n=");
                                p.append(c5738m6.c);
                                c8741y7.r.l(p.toString());
                                AS as = c8741y7.B;
                                KX2.d(as, null, 0, new R6(c8741y7, c5738m6, null), 3);
                                KX2.d(as, null, 0, new S6(c8741y7, c5738m6, null), 3);
                                return;
                            }
                            return;
                        }
                        z2 = true;
                        if (c5738m62 == null) {
                        }
                        int i22 = c8741y7.a0;
                        String m2 = G03.m(str);
                        if (booleanValue) {
                        }
                        if (c != 2) {
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        z = false;
        String str32 = "changed";
        synchronized (c8741y7.C) {
        }
    }

    public boolean y(Object obj, Object obj2) {
        C0640Gd1 c0640Gd1 = (C0640Gd1) this.O;
        Object e = c0640Gd1.e(obj);
        if (e == null) {
            return false;
        }
        if (!(e instanceof C1056Kd1)) {
            if (!e.equals(obj2)) {
                return false;
            }
            c0640Gd1.g(obj);
            return true;
        }
        C1056Kd1 c1056Kd1 = (C1056Kd1) e;
        boolean j = c1056Kd1.j(obj2);
        if (j && c1056Kd1.g()) {
            c0640Gd1.g(obj);
        }
        return j;
    }

    public void z(Object obj) {
        boolean z;
        C0640Gd1 c0640Gd1 = (C0640Gd1) this.O;
        long[] jArr = c0640Gd1.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = c0640Gd1.b[i4];
                        Object obj3 = c0640Gd1.c[i4];
                        if (obj3 instanceof C1056Kd1) {
                            C1056Kd1 c1056Kd1 = (C1056Kd1) obj3;
                            c1056Kd1.j(obj);
                            z = c1056Kd1.g();
                        } else {
                            z = obj3 == obj;
                        }
                        if (z) {
                            c0640Gd1.h(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public C2258Vs0(C6522pE1 c6522pE1) {
        this.N = 1;
        this.O = (C7946uw0) c6522pE1.b(C7946uw0.class);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [K62, java.lang.Object, Be0] */
    public C2258Vs0(View view) {
        this.N = 20;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? c0123Be0 = new C0123Be0(view, 27);
            c0123Be0.P = view;
            this.O = c0123Be0;
            return;
        }
        this.O = new C0123Be0(view, 27);
    }

    public C2258Vs0(int i) {
        Object c2366Wt0;
        int i2 = 8;
        this.N = i;
        switch (i) {
            case 10:
                if (Build.VERSION.SDK_INT >= 28) {
                    c2366Wt0 = new C5435kt0(i2);
                } else {
                    c2366Wt0 = new C2366Wt0(i2);
                }
                this.O = c2366Wt0;
                return;
            case 15:
                this.O = (I60) MX.a.b(I60.class);
                return;
            case 16:
                this.O = new LinkedHashSet();
                return;
            case TYPE_SINT64_VALUE:
                long[] jArr = VN1.a;
                this.O = new C0640Gd1();
                return;
            case 28:
                return;
            default:
                this.O = GB0.U;
                return;
        }
    }

    public C2258Vs0(List list) {
        this.N = 13;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).longValue() > 0) {
                arrayList.add(obj);
            }
        }
        this.O = new C3886ei(SK.m0(5, arrayList));
    }

    public C2258Vs0(ContentResolver contentResolver, Uri uri) {
        this.N = 7;
        C6484p5 c6484p5 = new C6484p5(4, false);
        c6484p5.b = 0L;
        c6484p5.c = 0L;
        AbstractC9082zT2.g(contentResolver, "Content resolver can't be null.");
        AbstractC9082zT2.g(uri, "Collection Uri can't be null.");
        this.O = c6484p5;
        c6484p5.d = contentResolver;
        c6484p5.e = uri;
        ContentValues contentValues = C4744i71.P;
        if (contentValues != null) {
            c6484p5.f = contentValues;
            return;
        }
        throw new NullPointerException("Null contentValues");
    }

    public C2258Vs0(ThreadFactoryC0909Is2 threadFactoryC0909Is2) {
        this.N = 24;
        this.O = new ThreadPoolExecutor(0, Reader.READ_DONE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactoryC0909Is2);
    }

    public C2258Vs0(float f, float f2) {
        this.N = 29;
        this.O = new C0423Eb0(f, f2, 0.01f);
    }
}
