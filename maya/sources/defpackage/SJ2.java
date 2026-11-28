package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes.dex */
public abstract class SJ2 {
    public static final char[] a = {'/', '\\', '?', '#', '@'};

    public static final void a(C1995Te1 c1995Te1, C3554dN1 c3554dN1, C5802mM c5802mM, TO to, int i) {
        to.d0(-1579360880);
        AbstractC8466x03.b(new SD1[]{AbstractC7798uL0.a.a(c1995Te1), AndroidCompositionLocals_androidKt.getLocalLifecycleOwner().a(c1995Te1), AndroidCompositionLocals_androidKt.e.a(c1995Te1)}, AbstractC1416Np2.j(-52928304, to, new C2099Ue1(c3554dN1, c5802mM, i, 0)), to, 56);
        C5276kF1 v = to.v();
        if (v == null) {
            return;
        }
        v.d = new C3835eV0(c1995Te1, c3554dN1, c5802mM, i, 7);
    }

    public static final void b(C3554dN1 c3554dN1, C5802mM c5802mM, TO to, int i) {
        C1121Kt2 c1121Kt2;
        to.d0(1211832233);
        to.c0(1729797275);
        InterfaceC0713Gv2 a2 = AbstractC7798uL0.a(to);
        if (a2 == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        boolean z = a2 instanceof InterfaceC0467Em0;
        CP2 d = z ? ((InterfaceC0467Em0) a2).d() : NT.O;
        to.c0(-1566358618);
        WF a3 = AbstractC5784mH1.a(C8659xn.class);
        if (z) {
            c1121Kt2 = new C1121Kt2(a2.e(), ((InterfaceC0467Em0) a2).c(), d);
        } else {
            c1121Kt2 = new C1121Kt2(a2.e(), z ? ((InterfaceC0467Em0) a2).c() : C3838eW.a, z ? ((InterfaceC0467Em0) a2).d() : NT.O);
        }
        AbstractC0089Av2 d2 = c1121Kt2.d(a3);
        to.r(false);
        to.r(false);
        C8659xn c8659xn = (C8659xn) d2;
        c8659xn.d = new WeakReference(c3554dN1);
        c3554dN1.e(c8659xn.c, c5802mM, to, (i & 112) | 520);
        C5276kF1 v = to.v();
        if (v == null) {
            return;
        }
        v.d = new C2099Ue1(c3554dN1, c5802mM, i, 1);
    }

    public static String c(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return null;
        }
        for (int i = 0; i < obj.length(); i++) {
            if (AbstractC5857mZ2.c(obj.charAt(i))) {
                return null;
            }
        }
        char[] cArr = a;
        for (int i2 = 0; i2 < 5; i2++) {
            if (AbstractC1564Pa2.K(obj, cArr[i2], 0, false, 6) >= 0) {
                return null;
            }
        }
        if (!AbstractC2396Xa2.u(obj, "[", false)) {
            if (AbstractC1564Pa2.K(obj, '%', 0, false, 6) >= 0) {
                return null;
            }
            int length = obj.length();
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (obj.charAt(i4) == ':') {
                    i3++;
                }
            }
            return i3 >= 2 ? AbstractC1815Rl1.g("http://[", obj, "]") : "http://".concat(obj);
        }
        int K = AbstractC1564Pa2.K(obj, ']', 0, false, 6);
        if (K < 1) {
            return null;
        }
        String substring = obj.substring(1, K);
        String substring2 = obj.substring(K + 1);
        if (substring.length() == 0 || AbstractC1564Pa2.K(substring, '%', 0, false, 6) >= 0) {
            return null;
        }
        if (substring2.length() <= 0 || AbstractC2396Xa2.u(substring2, ":", false)) {
            return AbstractC3830eU.k("http://[", substring, "]", substring2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(Context context, Uri uri, String str) {
        Cursor cursor;
        Throwable th;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursor.moveToFirst() || cursor.isNull(0)) {
                        try {
                            cursor.close();
                        } catch (RuntimeException e) {
                            throw e;
                        } catch (Exception unused) {
                        }
                        return null;
                    }
                    String string = cursor.getString(0);
                    try {
                        cursor.close();
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                    }
                    return string;
                } catch (Exception e3) {
                    e = e3;
                    e.toString();
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (RuntimeException e4) {
                            throw e4;
                        } catch (Exception unused3) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (RuntimeException e5) {
                        throw e5;
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            cursor = null;
        } catch (Throwable th3) {
            cursor = null;
            th = th3;
            if (cursor != null) {
            }
            throw th;
        }
    }

    public static String e(int i, String str, String str2, List list, boolean z) {
        String str3 = z ? "(Ye wahi command hai jo pehle se chal rahi thi — maine ise dobara nahi chalaya.)\n" : "";
        String R = SK.R(list, ", ", null, null, null, 62);
        String concat = "kill ".concat(SK.R(list, " ", null, null, null, 62));
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append("'");
        sb.append(str);
        sb.append("' ");
        sb.append(i);
        AbstractC3637di0.o(sb, " second baad bhi ", str2, " me chal rahi hai — maine dekha, iska process zinda hai (PID ", R);
        return AbstractC5894mj.k("). Ye fail NAHI hui hai, bas abhi khatam nahi hui; iska output mujhe tabhi milega jab ye khatam hogi.\n\nAB KYA KARNA HAI — do me se ek:\n1. Lamba par khatam hone wala kaam hai (install, build, download): user ko ek chhote vaakya me batao ki abhi chal raha hai, phir YAHI command bilkul waise hi dobara bhejo. Main ise dobara nahi chalaungi — usi ke khatam hone ka intezaar karungi. Zyada der rukna ho to timeout_sec badha do.\n2. Server ya koi aisi cheez hai jo khud kabhi khatam nahi hoti: pehle ise band karo — `", concat, "` — phir wahi command background=true ke saath chalao. Tab PID, port ka check aur log turant milega.", sb);
    }

    public static String f(String str, String str2, String str3, int i, boolean z) {
        String str4 = z ? "zabardasti " : "";
        String concat = AbstractC2396Xa2.p(str3) ? " Rukne se pehle kuch print nahi hua tha." : "\n\nRukne se pehle ka output:\n".concat(str3);
        StringBuilder o = AbstractC8195vw.o("User ne Maya ke Terminal page pe STOP daba ke '", str, "' ko ", str4, "rok diya (");
        AbstractC6454oy.h(i, str2, ", exit ", "). Ye galti NAHI hai aur command me kuch theek nahi karna — ise apne aap dobara MAT chalao. User ko ek chhote vaakya me batao ki command ruk gayi, aur poochho aage kya karna hai.", o);
        o.append(concat);
        return o.toString();
    }
}
