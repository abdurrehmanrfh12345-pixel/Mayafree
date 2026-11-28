package defpackage;

import android.app.DownloadManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import org.json.JSONObject;

/* renamed from: cB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3256cB2 implements InterfaceC6659pm2 {
    public static final List d = TK.m("web_open", "web_read", "web_fill", "web_click", "web_submit", "web_close");
    public final Context a;
    public final List b = d;
    public final C4625he1 c = SN2.a();

    public C3256cB2(Context context) {
        this.a = context;
    }

    public static JSONObject i() {
        JSONObject s = AbstractC8195vw.s("success", "message", "Ye 'Sign in with Google' hai - Google apna sign-in kisi app ke andar wale browser me nahi chalne deta. User se poochho 'Chrome me kholun?'; haan pe web_open(in_chrome=true). Chrome me main sirf normal screen tools se madad kar sakti hun.", false);
        if (!AbstractC2396Xa2.p("blocked_by_os")) {
            s.put("_reason", "blocked_by_os");
        }
        return s;
    }

    public static String j(C3507dB2 c3507dB2, boolean z) {
        String str;
        if (z) {
            return "password";
        }
        int c = c3507dB2.c();
        if (c == 1) {
            str = "FIELD";
        } else if (c == 2) {
            str = "CHOICE";
        } else if (c == 3) {
            str = "SELECT";
        } else if (c == 4) {
            str = "BUTTON";
        } else {
            if (c != 5) {
                throw null;
            }
            str = "LINK";
        }
        StringBuilder i = AbstractC1815Rl1.i(str.toLowerCase(Locale.ROOT), "/");
        i.append(c3507dB2.c);
        return i.toString();
    }

    public static JSONObject k() {
        JSONObject s = AbstractC8195vw.s("success", "message", "Maya ka browser abhi khula nahi hai - pehle web_open se website kholo.", false);
        if (!AbstractC2396Xa2.p("nothing_to_do")) {
            s.put("_reason", "nothing_to_do");
        }
        return s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        if (r6.equals("stale") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r6.equals("missing") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
    
        r5 = defpackage.AbstractC5894mj.i("Page badal gaya, #", r5.a, " nahi mila - kuch dabaya nahi. web_read karo.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject o(C3507dB2 c3507dB2, String str) {
        String str2;
        String str3;
        String g;
        int hashCode = str.hashCode();
        if (hashCode != 109757337) {
            if (hashCode != 270940796) {
                if (hashCode == 1069449574) {
                }
            } else if (str.equals("disabled")) {
                str2 = c3507dB2.a();
                str3 = "' abhi band (disabled) hai - shayad koi zaroori field khaali hai. Kuch dabaya nahi.";
                g = AbstractC1815Rl1.g("'", str2, str3);
            }
            str2 = c3507dB2.a();
            str3 = "' daba nahi paayi (page ne jawab nahi diya).";
            g = AbstractC1815Rl1.g("'", str2, str3);
        }
        String str4 = str.equals("disabled") ? "nothing_to_do" : "stale";
        JSONObject s = AbstractC8195vw.s("success", "message", g, false);
        if (!AbstractC2396Xa2.p(str4)) {
            s.put("_reason", str4);
        }
        return s;
    }

    public static String p(String str, int i, String str2) {
        return AbstractC6454oy.g(AbstractC8195vw.l("#", i, " '", str, "' ("), str2, ") - ye field aap khud bharo. Maine use screen pe highlight kar diya hai. User se iski value BOLNE ko mat kaho aur khud kabhi mat bharna; bas bolo 'ye field aap khud bhar do', phir aage badho.");
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("web_open"), C0573Fm2.a("web_read"), C0573Fm2.a("web_fill"), C0573Fm2.a("web_click"), C0573Fm2.a("web_submit"), C0573Fm2.a("web_close"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x003a  */
    /* JADX WARN: Type inference failed for: r10v8, types: [RK1] */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        SA2 sa2;
        int i;
        Object obj;
        C3256cB2 c3256cB2;
        Iterator it;
        if (cs instanceof SA2) {
            sa2 = (SA2) cs;
            int i2 = sa2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sa2.T = i2 - Integer.MIN_VALUE;
                Object obj2 = sa2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = sa2.T;
                if (i != 0) {
                    LX2.c(obj2);
                    sa2.Q = this;
                    sa2.T = 1;
                    Object f = f(str, jSONObject, sa2);
                    if (f == enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj = f;
                    c3256cB2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C3256cB2 c3256cB22 = sa2.Q;
                    LX2.c(obj2);
                    obj = obj2;
                    c3256cB2 = c3256cB22;
                }
                JSONObject jSONObject2 = (JSONObject) obj;
                CopyOnWriteArrayList copyOnWriteArrayList = AbstractC0906Is.a;
                Context context = c3256cB2.a;
                CopyOnWriteArrayList copyOnWriteArrayList2 = AbstractC0906Is.a;
                ArrayList arrayList = new ArrayList();
                it = copyOnWriteArrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        r8 = arrayList.isEmpty() ? null : AbstractC1815Rl1.g("Download: ", SK.R(arrayList, "; ", null, null, null, 62), ".");
                        if (r8 != null) {
                            jSONObject2.put("message", jSONObject2.optString("message") + "\n\n" + r8);
                        }
                        return obj;
                    }
                    C0802Hs c0802Hs = (C0802Hs) it.next();
                    CopyOnWriteArrayList copyOnWriteArrayList3 = AbstractC0906Is.a;
                    String str2 = Build.VERSION.SDK_INT >= 29 ? "ho gaya, phone ke Download folder me hai" : "ho gaya, Maya app ke Download folder me hai";
                    if (c0802Hs.b < 0) {
                        Boolean bool = c0802Hs.c;
                        if (!TX2.b(bool, Boolean.TRUE)) {
                            if (TX2.b(bool, Boolean.FALSE)) {
                                str2 = "nahi hua (site ne file nahi di)";
                            } else {
                                if (bool != null) {
                                    throw new RuntimeException();
                                }
                                str2 = "save ho raha hai";
                            }
                        }
                    } else {
                        Object systemService = context.getSystemService("download");
                        DownloadManager downloadManager = systemService instanceof DownloadManager ? (DownloadManager) systemService : null;
                        if (downloadManager == null) {
                            str2 = "pata nahi";
                        } else {
                            try {
                                Cursor query = downloadManager.query(new DownloadManager.Query().setFilterById(c0802Hs.b));
                                if (query != null) {
                                    try {
                                        if (query.moveToFirst()) {
                                            int i3 = query.getInt(query.getColumnIndexOrThrow("status"));
                                            if (i3 == 4) {
                                                str2 = "ruka hua hai (network ka intezaar)";
                                            } else if (i3 != 8) {
                                                str2 = i3 != 16 ? "chal raha hai" : "fail ho gaya (site ne file nahi di ya network gaya)";
                                            }
                                        } else {
                                            str2 = "cancel ho gaya";
                                        }
                                        PZ2.s(query, null);
                                    } finally {
                                        try {
                                            break;
                                        } catch (Throwable th) {
                                        }
                                    }
                                } else {
                                    str2 = "pata nahi";
                                }
                            } catch (Throwable th2) {
                                str2 = new RK1(th2);
                            }
                            str2 = str2 instanceof RK1 ? "pata nahi" : str2;
                        }
                    }
                    if (!str2.equals(c0802Hs.d)) {
                        c0802Hs.d = str2;
                        r8 = AbstractC3830eU.k("'", c0802Hs.a, "' - ", str2);
                    }
                    if (r8 != null) {
                        arrayList.add(r8);
                    }
                }
            }
        }
        sa2 = new SA2(this, cs);
        Object obj22 = sa2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = sa2.T;
        if (i != 0) {
        }
        JSONObject jSONObject22 = (JSONObject) obj;
        CopyOnWriteArrayList copyOnWriteArrayList4 = AbstractC0906Is.a;
        Context context2 = c3256cB2.a;
        CopyOnWriteArrayList copyOnWriteArrayList22 = AbstractC0906Is.a;
        ArrayList arrayList2 = new ArrayList();
        it = copyOnWriteArrayList22.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0119 A[PHI: r1
      0x0119: PHI (r1v23 java.lang.Object) = (r1v22 java.lang.Object), (r1v1 java.lang.Object) binds: [B:20:0x0116, B:12:0x0030] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0118 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Integer num, CS cs) {
        PA2 pa2;
        int i;
        C3256cB2 c3256cB2;
        OA2 oa2;
        BB2 bb2;
        C3256cB2 c3256cB22;
        C3507dB2 c3507dB2;
        if (cs instanceof PA2) {
            pa2 = (PA2) cs;
            int i2 = pa2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pa2.V = i2 - Integer.MIN_VALUE;
                Object obj = pa2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = pa2.V;
                if (i != 0) {
                    LX2.c(obj);
                    pa2.Q = this;
                    pa2.V = 1;
                    obj = r(num, pa2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3256cB2 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        if (i != 3) {
                            if (i == 4) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c3507dB2 = pa2.S;
                        bb2 = pa2.R;
                        c3256cB22 = pa2.Q;
                        LX2.c(obj);
                        pa2.Q = null;
                        pa2.R = null;
                        pa2.S = null;
                        pa2.V = 4;
                        obj = c3256cB22.m(bb2, c3507dB2, pa2);
                        return obj != enumC7579tT ? enumC7579tT : obj;
                    }
                    c3256cB2 = pa2.Q;
                    LX2.c(obj);
                }
                oa2 = (OA2) obj;
                if (!(oa2 instanceof MA2)) {
                    return ((MA2) oa2).a;
                }
                NA2 na2 = (NA2) oa2;
                C3507dB2 c3507dB22 = na2.b;
                boolean b = c3507dB22.b();
                int i3 = c3507dB22.a;
                if (b && c3507dB22.c() != 2) {
                    JSONObject s = AbstractC8195vw.s("success", "message", AbstractC5894mj.i("#", i3, " field hai, button nahi - isme likhna ho to web_fill."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s.put("_reason", "needs_input");
                    }
                    return s;
                }
                Set set = AbstractC3108bb0.a;
                BB2 bb22 = na2.a;
                C2857ab0 a = AbstractC3108bb0.a(c3507dB22, bb22);
                if (a.a == 3) {
                    c3256cB2.getClass();
                    return i();
                }
                if (a.a()) {
                    if (a.b) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC5894mj.m(AbstractC8195vw.l("#", i3, " '", c3507dB22.a(), "' FINAL button hai - web_click se nahi dabaungi. web_submit(id="), i3, ") chalao: wo pehle user ko preview sunayega aur unki haan ke baad hi dabega."), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    pa2.Q = null;
                    pa2.V = 2;
                    obj = c3256cB2.n(bb22, c3507dB22, "cod", pa2);
                    return obj == enumC7579tT ? enumC7579tT : obj;
                }
                MV0 mv0 = MV0.a;
                Context context = c3256cB2.a;
                pa2.Q = c3256cB2;
                pa2.R = bb22;
                pa2.S = c3507dB22;
                pa2.V = 3;
                if (mv0.c(context, pa2) == enumC7579tT) {
                    return enumC7579tT;
                }
                bb2 = bb22;
                c3256cB22 = c3256cB2;
                c3507dB2 = c3507dB22;
                pa2.Q = null;
                pa2.R = null;
                pa2.S = null;
                pa2.V = 4;
                obj = c3256cB22.m(bb2, c3507dB2, pa2);
                if (obj != enumC7579tT) {
                }
            }
        }
        pa2 = new PA2(this, cs);
        Object obj2 = pa2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = pa2.V;
        if (i != 0) {
        }
        oa2 = (OA2) obj2;
        if (!(oa2 instanceof MA2)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(CS cs) {
        QA2 qa2;
        int i;
        boolean booleanValue;
        if (cs instanceof QA2) {
            qa2 = (QA2) cs;
            int i2 = qa2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qa2.S = i2 - Integer.MIN_VALUE;
                Object obj = qa2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = qa2.S;
                if (i != 0) {
                    LX2.c(obj);
                    MV0 mv0 = MV0.a;
                    qa2.S = 1;
                    obj = mv0.d(qa2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                booleanValue = ((Boolean) obj).booleanValue();
                File file = W5.a;
                AT0.l("WEB close was_open=", booleanValue);
                if (!booleanValue) {
                    return AbstractC8195vw.s("success", "message", "Browser band kar diya. Login wale sites yaad rahenge.", true);
                }
                JSONObject s = AbstractC8195vw.s("success", "message", "Browser pehle se band hai.", true);
                if (AbstractC2396Xa2.p("nothing_to_do")) {
                    return s;
                }
                s.put("_reason", "nothing_to_do");
                return s;
            }
        }
        qa2 = new QA2(this, cs);
        Object obj2 = qa2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = qa2.S;
        if (i != 0) {
        }
        booleanValue = ((Boolean) obj2).booleanValue();
        File file2 = W5.a;
        AT0.l("WEB close was_open=", booleanValue);
        if (!booleanValue) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:73:0x00d4. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0022. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x020d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0116 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x025f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v77 */
    /* JADX WARN: Type inference failed for: r7v78 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Type inference failed for: r7v83 */
    /* JADX WARN: Type inference failed for: r7v84 */
    /* JADX WARN: Type inference failed for: r7v86 */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, JSONObject jSONObject, CS cs) {
        RA2 ra2;
        C4625he1 c4625he1;
        C3256cB2 c3256cB2;
        C3256cB2 c3256cB22;
        Object obj;
        C4625he1 c4625he12;
        C3256cB2 c3256cB23;
        C4625he1 c4625he13;
        C3256cB2 c3256cB24;
        C3256cB2 c3256cB25;
        Object obj2;
        C4625he1 c4625he14;
        C3256cB2 c3256cB26;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                if (cs instanceof RA2) {
                                    ra2 = (RA2) cs;
                                    int i = ra2.V;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        ra2.V = i - Integer.MIN_VALUE;
                                        Object obj3 = ra2.T;
                                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                                        switch (ra2.V) {
                                            case 0:
                                                LX2.c(obj3);
                                                int hashCode = str.hashCode();
                                                C4625he1 c4625he15 = this.c;
                                                switch (hashCode) {
                                                    case -812964643:
                                                        if (str.equals("web_click")) {
                                                            ra2.Q = this;
                                                            ra2.R = jSONObject;
                                                            ra2.S = c4625he15;
                                                            ra2.V = 7;
                                                            if (c4625he15.d(ra2, null) == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            c4625he1 = c4625he15;
                                                            c3256cB2 = this;
                                                            Set set = AbstractC4510hB2.a;
                                                            Integer c = AbstractC4510hB2.c(jSONObject.opt("id"));
                                                            ra2.Q = c4625he1;
                                                            ra2.R = null;
                                                            ra2.S = null;
                                                            ra2.V = 8;
                                                            obj3 = c3256cB2.d(c, ra2);
                                                            str = c4625he1;
                                                            if (obj3 == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            return (JSONObject) obj3;
                                                        }
                                                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                                    case -812958387:
                                                        if (str.equals("web_close")) {
                                                            ra2.Q = this;
                                                            ra2.R = c4625he15;
                                                            ra2.V = 11;
                                                            if (c4625he15.d(ra2, null) == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            c3256cB22 = this;
                                                            obj = c4625he15;
                                                            ra2.Q = obj;
                                                            ra2.R = null;
                                                            ra2.V = 12;
                                                            obj3 = c3256cB22.e(ra2);
                                                            str = obj;
                                                            if (obj3 == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            return (JSONObject) obj3;
                                                        }
                                                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                                    case -718874738:
                                                        if (str.equals("web_fill")) {
                                                            ra2.Q = this;
                                                            ra2.R = jSONObject;
                                                            ra2.S = c4625he15;
                                                            ra2.V = 5;
                                                            if (c4625he15.d(ra2, null) == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            c4625he12 = c4625he15;
                                                            c3256cB23 = this;
                                                            ra2.Q = c4625he12;
                                                            ra2.R = null;
                                                            ra2.S = null;
                                                            ra2.V = 6;
                                                            obj3 = c3256cB23.g(jSONObject, ra2);
                                                            str = c4625he12;
                                                            if (obj3 == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            return (JSONObject) obj3;
                                                        }
                                                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                                    case -718600107:
                                                        if (str.equals("web_open")) {
                                                            ra2.Q = this;
                                                            ra2.R = jSONObject;
                                                            ra2.S = c4625he15;
                                                            ra2.V = 1;
                                                            if (c4625he15.d(ra2, null) == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            c4625he13 = c4625he15;
                                                            c3256cB24 = this;
                                                            String obj4 = AbstractC1564Pa2.s0(jSONObject.optString("url")).toString();
                                                            boolean optBoolean = jSONObject.optBoolean("in_chrome", false);
                                                            ra2.Q = c4625he13;
                                                            ra2.R = null;
                                                            ra2.S = null;
                                                            ra2.V = 2;
                                                            obj3 = c3256cB24.l(ra2, obj4, optBoolean);
                                                            str = c4625he13;
                                                            if (obj3 == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            return (JSONObject) obj3;
                                                        }
                                                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                                    case -718521439:
                                                        if (str.equals("web_read")) {
                                                            ra2.Q = this;
                                                            ra2.R = c4625he15;
                                                            ra2.V = 3;
                                                            if (c4625he15.d(ra2, null) == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            c3256cB25 = this;
                                                            obj2 = c4625he15;
                                                            ra2.Q = obj2;
                                                            ra2.R = null;
                                                            ra2.V = 4;
                                                            obj3 = c3256cB25.q(ra2);
                                                            str = obj2;
                                                            if (obj3 == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            return (JSONObject) obj3;
                                                        }
                                                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                                    case 1034079075:
                                                        if (str.equals("web_submit")) {
                                                            ra2.Q = this;
                                                            ra2.R = jSONObject;
                                                            ra2.S = c4625he15;
                                                            ra2.V = 9;
                                                            if (c4625he15.d(ra2, null) == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            c4625he14 = c4625he15;
                                                            c3256cB26 = this;
                                                            Set set2 = AbstractC4510hB2.a;
                                                            Integer c2 = AbstractC4510hB2.c(jSONObject.opt("id"));
                                                            boolean optBoolean2 = jSONObject.optBoolean("confirmed", false);
                                                            ra2.Q = c4625he14;
                                                            ra2.R = null;
                                                            ra2.S = null;
                                                            ra2.V = 10;
                                                            obj3 = c3256cB26.t(c2, optBoolean2, ra2);
                                                            str = c4625he14;
                                                            if (obj3 == enumC7579tT) {
                                                                return enumC7579tT;
                                                            }
                                                            return (JSONObject) obj3;
                                                        }
                                                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                                    default:
                                                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                                                }
                                            case 1:
                                                C4625he1 c4625he16 = ra2.S;
                                                jSONObject = (JSONObject) ra2.R;
                                                c3256cB24 = (C3256cB2) ra2.Q;
                                                LX2.c(obj3);
                                                c4625he13 = c4625he16;
                                                String obj42 = AbstractC1564Pa2.s0(jSONObject.optString("url")).toString();
                                                boolean optBoolean3 = jSONObject.optBoolean("in_chrome", false);
                                                ra2.Q = c4625he13;
                                                ra2.R = null;
                                                ra2.S = null;
                                                ra2.V = 2;
                                                obj3 = c3256cB24.l(ra2, obj42, optBoolean3);
                                                str = c4625he13;
                                                if (obj3 == enumC7579tT) {
                                                }
                                                return (JSONObject) obj3;
                                            case 2:
                                                InterfaceC3872ee1 interfaceC3872ee1 = (InterfaceC3872ee1) ra2.Q;
                                                LX2.c(obj3);
                                                str = interfaceC3872ee1;
                                                return (JSONObject) obj3;
                                            case 3:
                                                Object obj5 = (InterfaceC3872ee1) ra2.R;
                                                c3256cB25 = (C3256cB2) ra2.Q;
                                                LX2.c(obj3);
                                                obj2 = obj5;
                                                ra2.Q = obj2;
                                                ra2.R = null;
                                                ra2.V = 4;
                                                obj3 = c3256cB25.q(ra2);
                                                str = obj2;
                                                if (obj3 == enumC7579tT) {
                                                }
                                                return (JSONObject) obj3;
                                            case 4:
                                                InterfaceC3872ee1 interfaceC3872ee12 = (InterfaceC3872ee1) ra2.Q;
                                                LX2.c(obj3);
                                                str = interfaceC3872ee12;
                                                return (JSONObject) obj3;
                                            case 5:
                                                C4625he1 c4625he17 = ra2.S;
                                                jSONObject = (JSONObject) ra2.R;
                                                c3256cB23 = (C3256cB2) ra2.Q;
                                                LX2.c(obj3);
                                                c4625he12 = c4625he17;
                                                ra2.Q = c4625he12;
                                                ra2.R = null;
                                                ra2.S = null;
                                                ra2.V = 6;
                                                obj3 = c3256cB23.g(jSONObject, ra2);
                                                str = c4625he12;
                                                if (obj3 == enumC7579tT) {
                                                }
                                                return (JSONObject) obj3;
                                            case 6:
                                                InterfaceC3872ee1 interfaceC3872ee13 = (InterfaceC3872ee1) ra2.Q;
                                                LX2.c(obj3);
                                                str = interfaceC3872ee13;
                                                return (JSONObject) obj3;
                                            case 7:
                                                C4625he1 c4625he18 = ra2.S;
                                                jSONObject = (JSONObject) ra2.R;
                                                c3256cB2 = (C3256cB2) ra2.Q;
                                                LX2.c(obj3);
                                                c4625he1 = c4625he18;
                                                Set set3 = AbstractC4510hB2.a;
                                                Integer c3 = AbstractC4510hB2.c(jSONObject.opt("id"));
                                                ra2.Q = c4625he1;
                                                ra2.R = null;
                                                ra2.S = null;
                                                ra2.V = 8;
                                                obj3 = c3256cB2.d(c3, ra2);
                                                str = c4625he1;
                                                if (obj3 == enumC7579tT) {
                                                }
                                                return (JSONObject) obj3;
                                            case 8:
                                                InterfaceC3872ee1 interfaceC3872ee14 = (InterfaceC3872ee1) ra2.Q;
                                                LX2.c(obj3);
                                                str = interfaceC3872ee14;
                                                return (JSONObject) obj3;
                                            case 9:
                                                C4625he1 c4625he19 = ra2.S;
                                                jSONObject = (JSONObject) ra2.R;
                                                c3256cB26 = (C3256cB2) ra2.Q;
                                                LX2.c(obj3);
                                                c4625he14 = c4625he19;
                                                Set set22 = AbstractC4510hB2.a;
                                                Integer c22 = AbstractC4510hB2.c(jSONObject.opt("id"));
                                                boolean optBoolean22 = jSONObject.optBoolean("confirmed", false);
                                                ra2.Q = c4625he14;
                                                ra2.R = null;
                                                ra2.S = null;
                                                ra2.V = 10;
                                                obj3 = c3256cB26.t(c22, optBoolean22, ra2);
                                                str = c4625he14;
                                                if (obj3 == enumC7579tT) {
                                                }
                                                return (JSONObject) obj3;
                                            case 10:
                                                InterfaceC3872ee1 interfaceC3872ee15 = (InterfaceC3872ee1) ra2.Q;
                                                LX2.c(obj3);
                                                str = interfaceC3872ee15;
                                                return (JSONObject) obj3;
                                            case 11:
                                                Object obj6 = (InterfaceC3872ee1) ra2.R;
                                                c3256cB22 = (C3256cB2) ra2.Q;
                                                LX2.c(obj3);
                                                obj = obj6;
                                                ra2.Q = obj;
                                                ra2.R = null;
                                                ra2.V = 12;
                                                obj3 = c3256cB22.e(ra2);
                                                str = obj;
                                                if (obj3 == enumC7579tT) {
                                                }
                                                return (JSONObject) obj3;
                                            case 12:
                                                InterfaceC3872ee1 interfaceC3872ee16 = (InterfaceC3872ee1) ra2.Q;
                                                LX2.c(obj3);
                                                str = interfaceC3872ee16;
                                                return (JSONObject) obj3;
                                            default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                    }
                                }
                                switch (ra2.V) {
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
        ra2 = new RA2(this, cs);
        Object obj32 = ra2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0227 A[PHI: r2
      0x0227: PHI (r2v28 java.lang.Object) = (r2v27 java.lang.Object), (r2v1 java.lang.Object) binds: [B:19:0x0224, B:12:0x003a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0226 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0183 -> B:22:0x0188). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(JSONObject jSONObject, CS cs) {
        TA2 ta2;
        int i;
        Integer c;
        C3256cB2 c3256cB2;
        C3256cB2 c3256cB22;
        String str;
        ArrayList arrayList;
        Collection collection;
        Collection<String> collection2;
        StringBuilder sb;
        C3256cB2 c3256cB23;
        Iterator it;
        ?? r5;
        int i2;
        int i3;
        JSONObject jSONObject2 = jSONObject;
        if (cs instanceof TA2) {
            ta2 = (TA2) cs;
            int i4 = ta2.Y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ta2.Y = i4 - Integer.MIN_VALUE;
                Object obj = ta2.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ta2.Y;
                if (i != 0) {
                    String h = AT0.h(obj, jSONObject2, "text_lines");
                    int length = h.length();
                    Context context = this.a;
                    if (length <= 0 || jSONObject2.has("id")) {
                        Set set = AbstractC4510hB2.a;
                        c = AbstractC4510hB2.c(jSONObject2.opt("id"));
                        if (!jSONObject2.has("text")) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Kya bharna hai? 'text' me value bhejo (aur id).", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        MV0 mv0 = MV0.a;
                        ta2.Q = this;
                        ta2.R = jSONObject2;
                        ta2.S = c;
                        ta2.Y = 3;
                        if (mv0.c(context, ta2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3256cB2 = this;
                        String optString = jSONObject2.optString("text");
                        ta2.Q = null;
                        ta2.R = null;
                        ta2.S = null;
                        ta2.Y = 4;
                        obj = c3256cB2.h(ta2, c, optString);
                        if (obj != enumC7579tT) {
                        }
                    } else {
                        Set set2 = AbstractC4510hB2.a;
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = AbstractC1564Pa2.S(h).iterator();
                        while (it2.hasNext()) {
                            String obj2 = AbstractC1564Pa2.s0((String) it2.next()).toString();
                            if (obj2.length() != 0) {
                                C3577dT0 d2 = AbstractC4510hB2.f.d(obj2);
                                Integer k = (d2 == null || (str = (String) ((C3076bT0) d2.a()).get(1)) == null) ? null : AbstractC2292Wa2.k(10, str);
                                if (d2 == null || k == null || k.intValue() <= 0) {
                                    arrayList3.add(AbstractC1564Pa2.p0(40, obj2));
                                } else {
                                    arrayList2.add(new C1727Qp1(k, AbstractC1564Pa2.s0((String) ((C3076bT0) d2.a()).get(2)).toString()));
                                }
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "text_lines samajh nahi aaye. Har line me '#id = text' likho.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s2.put("_reason", "needs_input");
                            }
                            return s2;
                        }
                        MV0 mv02 = MV0.a;
                        ta2.Q = this;
                        ta2.R = arrayList2;
                        ta2.S = arrayList3;
                        ta2.Y = 1;
                        if (mv02.c(context, ta2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3256cB22 = this;
                        collection = arrayList3;
                        arrayList = arrayList2;
                        collection2 = collection;
                        sb = new StringBuilder();
                        c3256cB23 = c3256cB22;
                        it = arrayList.iterator();
                        r5 = 0;
                        if (it.hasNext()) {
                        }
                    }
                } else if (i == 1) {
                    Collection collection3 = (List) ta2.S;
                    ?? r52 = (List) ta2.R;
                    c3256cB22 = ta2.Q;
                    LX2.c(obj);
                    collection = collection3;
                    arrayList = r52;
                    collection2 = collection;
                    sb = new StringBuilder();
                    c3256cB23 = c3256cB22;
                    it = arrayList.iterator();
                    r5 = 0;
                    if (it.hasNext()) {
                        for (String str2 : collection2) {
                            sb.append("Ye line samajh nahi aayi: '");
                            sb.append(str2);
                            sb.append("'\n");
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC1564Pa2.u0(sb.toString()).toString(), r5);
                    }
                    C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
                    int intValue = ((Number) c1727Qp1.N).intValue();
                    String str3 = (String) c1727Qp1.O;
                    Integer num = new Integer(intValue);
                    ta2.Q = c3256cB23;
                    ta2.R = collection2;
                    ta2.S = sb;
                    ta2.T = it;
                    ta2.U = r5;
                    ta2.V = intValue;
                    ta2.Y = 2;
                    Object h2 = c3256cB23.h(ta2, num, str3);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj = h2;
                    i2 = intValue;
                    i3 = r5;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Integer num2 = (Integer) ta2.S;
                        JSONObject jSONObject3 = (JSONObject) ta2.R;
                        c3256cB2 = ta2.Q;
                        LX2.c(obj);
                        c = num2;
                        jSONObject2 = jSONObject3;
                        String optString2 = jSONObject2.optString("text");
                        ta2.Q = null;
                        ta2.R = null;
                        ta2.S = null;
                        ta2.Y = 4;
                        obj = c3256cB2.h(ta2, c, optString2);
                        return obj != enumC7579tT ? enumC7579tT : obj;
                    }
                    i2 = ta2.V;
                    int i5 = ta2.U;
                    it = ta2.T;
                    sb = (StringBuilder) ta2.S;
                    collection2 = (List) ta2.R;
                    c3256cB23 = ta2.Q;
                    LX2.c(obj);
                    i3 = i5;
                }
                JSONObject jSONObject4 = (JSONObject) obj;
                boolean z = i3 == 0 || jSONObject4.optBoolean("success");
                sb.append("#");
                sb.append(i2);
                sb.append(": ");
                sb.append(jSONObject4.optString("message"));
                sb.append('\n');
                r5 = z;
                if (it.hasNext()) {
                }
            }
        }
        ta2 = new TA2(this, cs);
        Object obj3 = ta2.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ta2.Y;
        if (i != 0) {
        }
        JSONObject jSONObject42 = (JSONObject) obj3;
        if (i3 == 0) {
        }
        sb.append("#");
        sb.append(i2);
        sb.append(": ");
        sb.append(jSONObject42.optString("message"));
        sb.append('\n');
        r5 = z;
        if (it.hasNext()) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0891, code lost:
    
        if (r2.equals(r4.toString()) != false) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x07ad, code lost:
    
        r11 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x07c0, code lost:
    
        if (r21 == null) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0969, code lost:
    
        if (r11.equals("missing") == false) goto L437;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0993, code lost:
    
        r0 = defpackage.AbstractC5894mj.i("Page badal gaya, #", r4, " nahi mila. web_read karke dobara karo.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0972, code lost:
    
        if (r11.equals("changed") != false) goto L438;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x098a, code lost:
    
        if (r11.equals("stale") == false) goto L437;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x07a8, code lost:
    
        if (r21 == null) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x07aa, code lost:
    
        r11 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x080e, code lost:
    
        if (r14 != false) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0810, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0812, code lost:
    
        r0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0825, code lost:
    
        if (r14 != false) goto L353;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x092d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0938  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0963  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x09a7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x096c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0986  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x093b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0934  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0414 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:479:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(CS cs, Integer num, String str) {
        UA2 ua2;
        int i;
        String str2;
        Object r;
        C3256cB2 c3256cB2;
        OA2 oa2;
        C3507dB2 c3507dB2;
        String str3;
        String str4;
        String str5;
        CharSequence charSequence;
        int i2;
        String str6;
        boolean z;
        String str7;
        String str8;
        boolean z2;
        C1486Oh0 c1486Oh0;
        String str9;
        String str10;
        String s;
        int length;
        EnumC4357ga0 enumC4357ga0;
        int i3;
        char charAt;
        int i4;
        int i5;
        String str11;
        String str12;
        String str13;
        C3507dB2 c3507dB22;
        UA2 ua22;
        C3256cB2 c3256cB22;
        String str14;
        EnumC7579tT enumC7579tT;
        String i6;
        C7004rA0 c7004rA0;
        C3507dB2 c3507dB23;
        boolean z3;
        String str15;
        C3256cB2 c3256cB23;
        String str16;
        int intValue;
        int i7;
        EnumC4357ga0 enumC4357ga02;
        C3256cB2 c3256cB24;
        String str17;
        C3507dB2 c3507dB24;
        EnumC4357ga0 enumC4357ga03;
        C3256cB2 c3256cB25;
        String str18;
        JSONObject a;
        int hashCode;
        String i8;
        String str19;
        CharSequence charSequence2;
        String str20;
        int i9;
        int i10;
        List list;
        if (cs instanceof UA2) {
            ua2 = (UA2) cs;
            int i11 = ua2.Y;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                ua2.Y = i11 - Integer.MIN_VALUE;
                Object obj = ua2.W;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = ua2.Y;
                String str21 = "blocked_by_policy";
                String str22 = "_reason";
                String str23 = "success";
                if (i != 0) {
                    LX2.c(obj);
                    ua2.Q = this;
                    str2 = str;
                    ua2.R = str2;
                    ua2.Y = 1;
                    r = r(num, ua2);
                    if (r == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                    c3256cB2 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            enumC4357ga03 = (EnumC4357ga0) ua2.T;
                            str18 = (String) ua2.S;
                            c3507dB2 = (C3507dB2) ua2.R;
                            c3256cB25 = (C3256cB2) ua2.Q;
                            LX2.c(obj);
                            File file = W5.a;
                            W5.c("WEB fill #" + c3507dB2.a + " REFUSED protected=" + enumC4357ga03.name());
                            c3256cB25.getClass();
                            JSONObject s2 = AbstractC8195vw.s("success", "message", p(str18, c3507dB2.a, enumC4357ga03.N), false);
                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                s2.put("_reason", "blocked_by_policy");
                            }
                            return s2;
                        }
                        if (i == 3) {
                            c3507dB24 = (C3507dB2) ua2.Q;
                            LX2.c(obj);
                            JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC5894mj.i("#", c3507dB24.a, " password field hai. User ne password bola nahi, to wo field pe tap karke apne password manager (autofill) se bhar le - maine field screen pe highlight kar diya hai."), false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s3.put("_reason", "needs_input");
                            }
                            return s3;
                        }
                        if (i == 4) {
                            enumC4357ga02 = (EnumC4357ga0) ua2.T;
                            str17 = (String) ua2.S;
                            c3507dB2 = (C3507dB2) ua2.R;
                            c3256cB24 = (C3256cB2) ua2.Q;
                            LX2.c(obj);
                            str9 = "success";
                            str7 = "blocked_by_policy";
                            str8 = "_reason";
                            File file2 = W5.a;
                            W5.c("WEB fill #" + c3507dB2.a + " REFUSED value=" + enumC4357ga02.name());
                            c3256cB24.getClass();
                            int i12 = c3507dB2.a;
                            String str24 = enumC4357ga02.N;
                            JSONObject s4 = AbstractC8195vw.s(str9, "message", AbstractC3830eU.k("Ye value ", str24, " jaisi hai - aisi cheez main kahin nahi bharti. ", p(str17, i12, str24)), false);
                            if (!AbstractC2396Xa2.p(str7)) {
                                s4.put(str8, str7);
                            }
                            return s4;
                        }
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z4 = ua2.V;
                        c7004rA0 = ua2.U;
                        str16 = (String) ua2.T;
                        C3507dB2 c3507dB25 = (C3507dB2) ua2.S;
                        str15 = (String) ua2.R;
                        c3256cB23 = (C3256cB2) ua2.Q;
                        LX2.c(obj);
                        str3 = " '";
                        c3507dB23 = c3507dB25;
                        str5 = "#";
                        str13 = "";
                        str14 = "WEB fill #";
                        str4 = null;
                        z3 = z4;
                        str11 = "_reason";
                        c7004rA0.getClass();
                        a = C7004rA0.a((String) obj);
                        if (a != null || !a.optBoolean("ok")) {
                            String str25 = str11;
                            String str26 = str14;
                            String str27 = str3;
                            String str28 = str5;
                            String optString = a == null ? a.optString("why") : str4;
                            String str29 = optString != null ? str13 : optString;
                            File file3 = W5.a;
                            int i13 = c3507dB23.a;
                            c3256cB23.getClass();
                            StringBuilder l = AbstractC8195vw.l(str26, i13, " kind=", j(c3507dB23, z3), " FAILED why=");
                            l.append(str29);
                            W5.c(l.toString());
                            hashCode = str29.hashCode();
                            int i14 = c3507dB23.a;
                            switch (hashCode) {
                                case 109757337:
                                    break;
                                case 270940796:
                                    if (str29.equals("disabled")) {
                                        i8 = AbstractC8195vw.i(str28, i14, str27, str16, "' band hai, isme nahi bhar sakti.");
                                        break;
                                    }
                                    i8 = AbstractC8195vw.i(str28, i14, str27, str16, "' me bhar nahi paayi (page ne jawab nahi diya).");
                                    break;
                                case 738943668:
                                    break;
                                case 1069449574:
                                    break;
                                default:
                                    i8 = AbstractC8195vw.i(str28, i14, str27, str16, "' me bhar nahi paayi (page ne jawab nahi diya).");
                                    break;
                            }
                            JSONObject s5 = AbstractC8195vw.s(str23, "message", i8, false);
                            if (!AbstractC2396Xa2.p("stale")) {
                                s5.put(str25, "stale");
                            }
                            return s5;
                        }
                        JSONObject optJSONObject = a.optJSONObject("el");
                        C3507dB2 r2 = optJSONObject != null ? AbstractC8082vT2.r(optJSONObject) : str4;
                        if (z3) {
                            boolean z5 = r2 != 0 && r2.m;
                            File file4 = W5.a;
                            W5.c(str14 + c3507dB23.a + " kind=password ok=" + z5);
                            int i15 = c3507dB23.a;
                            if (z5) {
                                return AbstractC8195vw.s(str23, "message", AbstractC8195vw.i(str5, i15, str3, str16, "' me password bhar diya. Password kabhi dohrana mat."), true);
                            }
                            JSONObject s6 = AbstractC8195vw.s(str23, "message", AbstractC8195vw.i(str5, i15, str3, str16, "' me password gaya nahi dikh raha. User se kaho khud bhar le."), false);
                            if (AbstractC2396Xa2.p("unverified")) {
                                return s6;
                            }
                            s6.put(str11, "unverified");
                            return s6;
                        }
                        String str30 = str14;
                        String str31 = str3;
                        String str32 = str5;
                        int C = AbstractC8195vw.C(c3507dB23.c());
                        if (C == 1) {
                            str19 = r2 != 0 ? TX2.b(r2.n, Boolean.TRUE) : false ? "tick" : "untick";
                        } else if (C != 2) {
                            if (r2 != 0) {
                                str4 = r2.l;
                            }
                        } else if (r2 != 0 && (list = r2.w) != null) {
                            str4 = (String) SK.N(r2.x, list);
                        }
                        if (r2 == 0) {
                            charSequence2 = "unverified";
                            str20 = str11;
                            i9 = 2;
                        } else if (c3507dB23.c() == 3 || c3507dB23.c() == 2) {
                            charSequence2 = "unverified";
                            str20 = str11;
                            i9 = 1;
                        } else {
                            String f = AbstractC4510hB2.f(c3507dB23, str15);
                            if (r2.c() != 2) {
                                C4608ha0 c4608ha0 = C4608ha0.a;
                                boolean c = C4608ha0.c(r2);
                                boolean z6 = r2.m;
                                if (!c) {
                                    String str33 = r2.l;
                                    String b = AbstractC4510hB2.b(str33);
                                    if (b.length() != 0) {
                                        String b2 = AbstractC4510hB2.b(f);
                                        if (!b.equals(b2)) {
                                            str20 = str11;
                                            charSequence2 = "unverified";
                                            if (b.length() < 200 || !AbstractC2396Xa2.u(b2, b, false)) {
                                                StringBuilder sb = new StringBuilder();
                                                int length2 = f.length();
                                                for (int i16 = 0; i16 < length2; i16++) {
                                                    char charAt2 = f.charAt(i16);
                                                    if (Character.isDigit(charAt2)) {
                                                        sb.append(charAt2);
                                                    }
                                                }
                                                String sb2 = sb.toString();
                                                if (sb2.length() >= 6) {
                                                    StringBuilder sb3 = new StringBuilder();
                                                    int length3 = str33.length();
                                                    for (int i17 = 0; i17 < length3; i17++) {
                                                        char charAt3 = str33.charAt(i17);
                                                        if (Character.isDigit(charAt3)) {
                                                            sb3.append(charAt3);
                                                        }
                                                    }
                                                }
                                                i10 = 3;
                                                i9 = i10;
                                            }
                                            i10 = 1;
                                            i9 = i10;
                                        }
                                    }
                                }
                                charSequence2 = "unverified";
                                str20 = str11;
                                i9 = i10;
                            }
                            charSequence2 = "unverified";
                            str20 = str11;
                            i10 = 1;
                            i9 = i10;
                        }
                        File file5 = W5.a;
                        c3256cB23.getClass();
                        String j = j(c3507dB23, false);
                        StringBuilder sb4 = new StringBuilder(str30);
                        int i18 = c3507dB23.a;
                        AbstractC8195vw.t(i18, " kind=", j, " verdict=", sb4);
                        sb4.append(i9 != 1 ? i9 != 2 ? i9 != 3 ? "null" : "DIFFERENT" : "EMPTY" : "OK");
                        W5.c(sb4.toString());
                        int C2 = AbstractC8195vw.C(i9);
                        if (C2 == 0) {
                            return AbstractC8195vw.s(str23, "message", AbstractC6454oy.g(AbstractC8195vw.l(str32, i18, str31, str16, "' = '"), str19, "' (field me ab yahi dikh raha hai)."), true);
                        }
                        if (C2 != 1) {
                            if (C2 != 2) {
                                throw new RuntimeException();
                            }
                            JSONObject s7 = AbstractC8195vw.s(str23, "message", AbstractC6454oy.g(AbstractC8195vw.l(str32, i18, str31, str16, "' me bhara, par field me ab '"), str19, "' dikh raha hai - jo bola tha wo nahi. User ko batao."), false);
                            if (AbstractC2396Xa2.p(charSequence2)) {
                                return s7;
                            }
                            s7.put(str20, charSequence2);
                            return s7;
                        }
                        CharSequence charSequence3 = charSequence2;
                        String str34 = str20;
                        JSONObject s8 = AbstractC8195vw.s(str23, "message", AbstractC8195vw.i(str32, i18, str31, str16, "' me bhara, par field khaali dikh raha hai - site ne value nahi li. User ko batao."), false);
                        if (AbstractC2396Xa2.p(charSequence3)) {
                            return s8;
                        }
                        s8.put(str34, charSequence3);
                        return s8;
                    }
                    String str35 = (String) ua2.R;
                    c3256cB2 = (C3256cB2) ua2.Q;
                    LX2.c(obj);
                    r = obj;
                    str2 = str35;
                }
                oa2 = (OA2) r;
                if (!(oa2 instanceof MA2)) {
                    return ((MA2) oa2).a;
                }
                NA2 na2 = (NA2) oa2;
                c3507dB2 = na2.b;
                String a2 = c3507dB2.a();
                boolean p = AbstractC2396Xa2.p(a2);
                int i19 = c3507dB2.a;
                if (p) {
                    a2 = AbstractC4244g8.j("#", i19);
                }
                String str36 = a2;
                if (!c3507dB2.b()) {
                    JSONObject s9 = AbstractC8195vw.s("success", "message", AbstractC8195vw.i("#", i19, " '", str36, "' field nahi, button/link hai - use web_click se dabao."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s9.put("_reason", "needs_input");
                    }
                    return s9;
                }
                str3 = " '";
                if (c3507dB2.q || c3507dB2.r) {
                    JSONObject s10 = AbstractC8195vw.s("success", "message", AbstractC8195vw.i("#", i19, str3, str36, "' band hai (disabled), isme kuch nahi bhar sakti."), false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s10.put("_reason", "nothing_to_do");
                    }
                    return s10;
                }
                BB2 bb2 = na2.a;
                ArrayList a3 = bb2.a(c3507dB2);
                C4608ha0 c4608ha02 = C4608ha0.a;
                EnumC4357ga0 b3 = C4608ha0.b(c3507dB2, a3);
                if (b3 != null) {
                    ua2.Q = c3256cB2;
                    ua2.R = c3507dB2;
                    ua2.S = str36;
                    ua2.T = b3;
                    ua2.Y = 2;
                    if (c3256cB2.s(bb2, c3507dB2, ua2) == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                    enumC4357ga03 = b3;
                    c3256cB25 = c3256cB2;
                    str18 = str36;
                    File file6 = W5.a;
                    W5.c("WEB fill #" + c3507dB2.a + " REFUSED protected=" + enumC4357ga03.name());
                    c3256cB25.getClass();
                    JSONObject s22 = AbstractC8195vw.s("success", "message", p(str18, c3507dB2.a, enumC4357ga03.N), false);
                    if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                    }
                    return s22;
                }
                boolean c2 = C4608ha0.c(c3507dB2);
                if (c2 && AbstractC2396Xa2.p(str2)) {
                    ua2.Q = c3507dB2;
                    ua2.R = null;
                    ua2.Y = 3;
                    if (c3256cB2.s(bb2, c3507dB2, ua2) == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                    c3507dB24 = c3507dB2;
                    JSONObject s32 = AbstractC8195vw.s("success", "message", AbstractC5894mj.i("#", c3507dB24.a, " password field hai. User ne password bola nahi, to wo field pe tap karke apne password manager (autofill) se bhar le - maine field screen pe highlight kar diya hai."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                    }
                    return s32;
                }
                str4 = null;
                str5 = "#";
                if (!C4608ha0.c(c3507dB2)) {
                    String obj2 = AbstractC1564Pa2.s0(str2).toString();
                    if (obj2.length() != 0) {
                        charSequence = "needs_input";
                        String d2 = BT2.d(c3507dB2.d());
                        i2 = i19;
                        if (C4608ha0.e.a(obj2)) {
                            enumC4357ga0 = EnumC4357ga0.PAN;
                            str6 = str2;
                            str9 = "success";
                            z = c2;
                            str7 = "blocked_by_policy";
                            str8 = "_reason";
                        } else {
                            str6 = str2;
                            if (!BT2.c(d2, "imei")) {
                                C1486Oh0 c1486Oh02 = new C1486Oh0(C6534pH1.c(C4608ha0.f, obj2));
                                while (c1486Oh02.hasNext()) {
                                    String group = ((C3577dT0) c1486Oh02.next()).a.group();
                                    C1486Oh0 c1486Oh03 = c1486Oh02;
                                    StringBuilder sb5 = new StringBuilder();
                                    z = c2;
                                    int length4 = group.length();
                                    str8 = str22;
                                    int i20 = 0;
                                    while (i20 < length4) {
                                        int i21 = length4;
                                        char charAt4 = group.charAt(i20);
                                        if (Character.isDigit(charAt4)) {
                                            sb5.append(charAt4);
                                        }
                                        i20++;
                                        length4 = i21;
                                    }
                                    String sb6 = sb5.toString();
                                    int length5 = sb6.length();
                                    if (13 <= length5 && length5 < 20 && sb6.length() != 0) {
                                        for (int i22 = 0; i22 < sb6.length(); i22++) {
                                            if (Character.isDigit(sb6.charAt(i22))) {
                                            }
                                        }
                                        int length6 = sb6.length() - 1;
                                        str7 = str21;
                                        if (length6 >= 0) {
                                            i5 = 0;
                                            int i23 = length6;
                                            boolean z7 = false;
                                            while (true) {
                                                int i24 = i23 - 1;
                                                int charAt5 = sb6.charAt(i23) - '0';
                                                if (z7 && (charAt5 = charAt5 * 2) > 9) {
                                                    charAt5 -= 9;
                                                }
                                                i5 += charAt5;
                                                z7 = !z7;
                                                if (i24 < 0) {
                                                    break;
                                                }
                                                i23 = i24;
                                            }
                                            i4 = 10;
                                        } else {
                                            i4 = 10;
                                            i5 = 0;
                                        }
                                        if (i5 % i4 == 0) {
                                            enumC4357ga0 = EnumC4357ga0.CARD;
                                            str9 = "success";
                                            break;
                                        }
                                        c1486Oh02 = c1486Oh03;
                                        c2 = z;
                                        str22 = str8;
                                        str21 = str7;
                                    }
                                    str7 = str21;
                                    c1486Oh02 = c1486Oh03;
                                    c2 = z;
                                    str22 = str8;
                                    str21 = str7;
                                }
                            }
                            z = c2;
                            str7 = str21;
                            str8 = str22;
                            if (!TX2.b(c3507dB2.c, "tel") && !TX2.b(c3507dB2.k, "tel")) {
                                List<String> h = BT2.h(c3507dB2.j);
                                if (!h.isEmpty()) {
                                    for (String str37 : h) {
                                        if (!TX2.b(str37, "tel") && !AbstractC2396Xa2.u(str37, "tel", false)) {
                                        }
                                    }
                                }
                                z2 = BT2.a(BT2.d(c3507dB2.d()), C7124re0.g);
                                c1486Oh0 = new C1486Oh0(C6534pH1.c(C4608ha0.g, obj2));
                                while (c1486Oh0.hasNext()) {
                                    Matcher matcher = ((C3577dT0) c1486Oh0.next()).a;
                                    String group2 = matcher.group();
                                    StringBuilder sb7 = new StringBuilder();
                                    C1486Oh0 c1486Oh04 = c1486Oh0;
                                    int length7 = group2.length();
                                    str9 = str23;
                                    int i25 = 0;
                                    while (i25 < length7) {
                                        int i26 = length7;
                                        char charAt6 = group2.charAt(i25);
                                        if (Character.isDigit(charAt6)) {
                                            sb7.append(charAt6);
                                        }
                                        i25++;
                                        length7 = i26;
                                    }
                                    String sb8 = sb7.toString();
                                    if (sb8.length() == 12 && '2' <= (charAt = sb8.charAt(0)) && charAt < ':') {
                                        boolean e = C4608ha0.h.e(matcher.group());
                                        EnumC4357ga0 enumC4357ga04 = EnumC4357ga0.AADHAAR;
                                        if (!e) {
                                            if (matcher.group().length() == 12 && !z2 && !AbstractC2396Xa2.u(sb8, "91", false) && sb8.length() != 0) {
                                                int i27 = 0;
                                                while (true) {
                                                    if (i27 >= sb8.length()) {
                                                        int length8 = new StringBuilder((CharSequence) sb8).reverse().toString().length();
                                                        int i28 = 0;
                                                        for (int i29 = 0; i29 < length8; i29++) {
                                                            i28 = C4608ha0.i[i28][C4608ha0.j[i29 % 8][r1.charAt(i29) - '0']];
                                                        }
                                                        if (i28 == 0) {
                                                        }
                                                    } else {
                                                        if (!Character.isDigit(sb8.charAt(i27))) {
                                                            break;
                                                        }
                                                        i27++;
                                                    }
                                                }
                                            }
                                        }
                                        enumC4357ga0 = enumC4357ga04;
                                    }
                                    c1486Oh0 = c1486Oh04;
                                    str23 = str9;
                                }
                                str9 = str23;
                                str10 = "";
                                s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(obj2, " ", str10, false), "-", str10, false);
                                length = s.length();
                                if (4 <= length && length < 9) {
                                    i3 = 0;
                                    while (true) {
                                        if (i3 >= s.length()) {
                                            if (!Character.isDigit(s.charAt(i3))) {
                                                break;
                                            }
                                            i3++;
                                        } else if (BT2.a(d2, C4608ha0.c) && !BT2.a(d2, C4608ha0.d)) {
                                            enumC4357ga0 = EnumC4357ga0.OTP;
                                        }
                                    }
                                }
                                enumC4357ga0 = null;
                                if (enumC4357ga0 == null) {
                                    ua2.Q = c3256cB2;
                                    ua2.R = c3507dB2;
                                    ua2.S = str36;
                                    ua2.T = enumC4357ga0;
                                    ua2.Y = 4;
                                    if (c3256cB2.s(bb2, c3507dB2, ua2) == enumC7579tT2) {
                                        return enumC7579tT2;
                                    }
                                    enumC4357ga02 = enumC4357ga0;
                                    c3256cB24 = c3256cB2;
                                    str17 = str36;
                                    File file22 = W5.a;
                                    W5.c("WEB fill #" + c3507dB2.a + " REFUSED value=" + enumC4357ga02.name());
                                    c3256cB24.getClass();
                                    int i122 = c3507dB2.a;
                                    String str242 = enumC4357ga02.N;
                                    JSONObject s42 = AbstractC8195vw.s(str9, "message", AbstractC3830eU.k("Ye value ", str242, " jaisi hai - aisi cheez main kahin nahi bharti. ", p(str17, i122, str242)), false);
                                    if (!AbstractC2396Xa2.p(str7)) {
                                    }
                                    return s42;
                                }
                                str11 = str8;
                                str23 = str9;
                                int C3 = AbstractC8195vw.C(c3507dB2.c());
                                String str38 = bb2.c;
                                if (C3 == 1) {
                                    str12 = str6;
                                    str13 = str10;
                                    c3507dB22 = c3507dB2;
                                    ua22 = ua2;
                                    c3256cB22 = c3256cB2;
                                    str14 = "WEB fill #";
                                    int i30 = i2;
                                    CharSequence charSequence4 = charSequence;
                                    enumC7579tT = enumC7579tT2;
                                    String b4 = AbstractC4510hB2.b(str12);
                                    Boolean bool = AbstractC4510hB2.a.contains(b4) ? Boolean.TRUE : AbstractC4510hB2.b.contains(b4) ? Boolean.FALSE : null;
                                    if (bool == null) {
                                        JSONObject s11 = AbstractC8195vw.s(str23, "message", AbstractC8195vw.i(str5, i30, str3, str36, "' checkbox hai - 'haan' (tick) ya 'nahi' bhejo."), false);
                                        if (!AbstractC2396Xa2.p(charSequence4)) {
                                            s11.put(str11, charSequence4);
                                        }
                                        return s11;
                                    }
                                    boolean booleanValue = bool.booleanValue();
                                    StringBuilder l2 = AbstractC8195vw.l("var f=find(", i30, ",", AbstractC7582tT2.h(str38), ");if(!f.el)return {ok:false,why:f.why};var el=f.el;if(el.disabled)return {ok:false,why:'disabled'};var cur=(el.tagName==='INPUT')?!!el.checked:A(el,'aria-checked')==='true';try{el.scrollIntoView({block:'center'});}catch(e){}if(cur!==");
                                    l2.append(booleanValue);
                                    l2.append(")el.click();return {ok:true,page:W.__mayaPage,el:desc(el,false)};");
                                    i6 = AbstractC7582tT2.i(l2.toString());
                                } else {
                                    if (C3 == 2) {
                                        str12 = str6;
                                        str13 = str10;
                                        int i31 = i2;
                                        String b5 = AbstractC4510hB2.b(str12);
                                        int length9 = b5.length();
                                        str14 = "WEB fill #";
                                        List list2 = c3507dB2.w;
                                        if (length9 == 0) {
                                            c3507dB22 = c3507dB2;
                                            ua22 = ua2;
                                            enumC7579tT = enumC7579tT2;
                                            c3256cB22 = c3256cB2;
                                        } else {
                                            enumC7579tT = enumC7579tT2;
                                            ArrayList arrayList = new ArrayList(UK.t(list2, 10));
                                            for (Iterator it = list2.iterator(); it.hasNext(); it = it) {
                                                arrayList.add(AbstractC4510hB2.b((String) it.next()));
                                            }
                                            Iterator it2 = arrayList.iterator();
                                            int i32 = 0;
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    i32 = -1;
                                                    break;
                                                }
                                                Iterator it3 = it2;
                                                if (TX2.b((String) it2.next(), b5)) {
                                                    break;
                                                }
                                                i32++;
                                                it2 = it3;
                                            }
                                            if (i32 < 0) {
                                                C9204zy0 k = TK.k(arrayList);
                                                c3507dB22 = c3507dB2;
                                                ArrayList arrayList2 = new ArrayList();
                                                C8954yy0 it4 = k.iterator();
                                                ua22 = ua2;
                                                while (it4.P) {
                                                    Object next = it4.next();
                                                    C8954yy0 c8954yy0 = it4;
                                                    C3256cB2 c3256cB26 = c3256cB2;
                                                    if (AbstractC2396Xa2.u((String) arrayList.get(((Number) next).intValue()), b5, false)) {
                                                        arrayList2.add(next);
                                                    }
                                                    it4 = c8954yy0;
                                                    c3256cB2 = c3256cB26;
                                                }
                                                c3256cB22 = c3256cB2;
                                                if (arrayList2.size() == 1) {
                                                    intValue = ((Number) arrayList2.get(0)).intValue();
                                                } else {
                                                    if (arrayList2.size() <= 1) {
                                                        C9204zy0 k2 = TK.k(arrayList);
                                                        ArrayList arrayList3 = new ArrayList();
                                                        C8954yy0 it5 = k2.iterator();
                                                        while (it5.P) {
                                                            Object next2 = it5.next();
                                                            C8954yy0 c8954yy02 = it5;
                                                            if (AbstractC1564Pa2.x((CharSequence) arrayList.get(((Number) next2).intValue()), b5, false)) {
                                                                arrayList3.add(next2);
                                                            }
                                                            it5 = c8954yy02;
                                                        }
                                                        int size = arrayList3.size();
                                                        if (size != 0) {
                                                            if (size == 1) {
                                                                intValue = ((Number) arrayList3.get(0)).intValue();
                                                            }
                                                        }
                                                    }
                                                    intValue = -2;
                                                }
                                                i7 = -2;
                                                if (intValue != i7) {
                                                }
                                                ArrayList arrayList4 = new ArrayList();
                                                while (r2.hasNext()) {
                                                }
                                                JSONObject s12 = AbstractC8195vw.s(str23, "message", AbstractC2628Zg2.l(intValue == -1 ? AT0.i("'", str12, "' option '", str36, "' me nahi mila.") : AbstractC1815Rl1.g("'", str12, "' kai options se milta hai."), " Options: ", SK.R(SK.l0(arrayList4, 15), ", ", null, null, null, 62), ". Sahi option ka naam bhejo."), false);
                                                if (!AbstractC2396Xa2.p(charSequence)) {
                                                }
                                                return s12;
                                            }
                                            ua22 = ua2;
                                            c3256cB22 = c3256cB2;
                                            i7 = -2;
                                            int i33 = i32;
                                            c3507dB22 = c3507dB2;
                                            intValue = i33;
                                            if (intValue != i7 || intValue == -1) {
                                                ArrayList arrayList42 = new ArrayList();
                                                for (Object obj3 : list2) {
                                                    if (!AbstractC2396Xa2.p((String) obj3)) {
                                                        arrayList42.add(obj3);
                                                    }
                                                }
                                                JSONObject s122 = AbstractC8195vw.s(str23, "message", AbstractC2628Zg2.l(intValue == -1 ? AT0.i("'", str12, "' option '", str36, "' me nahi mila.") : AbstractC1815Rl1.g("'", str12, "' kai options se milta hai."), " Options: ", SK.R(SK.l0(arrayList42, 15), ", ", null, null, null, 62), ". Sahi option ka naam bhejo."), false);
                                                if (!AbstractC2396Xa2.p(charSequence)) {
                                                    s122.put(str11, charSequence);
                                                }
                                                return s122;
                                            }
                                            String str39 = (String) list2.get(intValue);
                                            String h2 = AbstractC7582tT2.h(str38);
                                            String h3 = AbstractC7582tT2.h(str39);
                                            StringBuilder l3 = AbstractC8195vw.l("var f=find(", i31, ",", h2, ");if(!f.el)return {ok:false,why:f.why};var el=f.el;if(el.disabled)return {ok:false,why:'disabled'};if(!el.options||");
                                            AbstractC8195vw.x(l3, intValue, ">=el.options.length||T(el.options[", intValue, "].text,50)!==");
                                            AbstractC6454oy.h(intValue, h3, ")return {ok:false,why:'changed'};try{el.scrollIntoView({block:'center'});}catch(e){}var ds=Object.getOwnPropertyDescriptor(HTMLSelectElement.prototype,'value');if(ds&&ds.set)ds.set.call(el,el.options[", "].value);el.selectedIndex=", l3);
                                            l3.append(intValue);
                                            l3.append(";el.dispatchEvent(new Event('input',{bubbles:true}));el.dispatchEvent(new Event('change',{bubbles:true}));return {ok:true,page:W.__mayaPage,el:desc(el,false)};");
                                            i6 = AbstractC7582tT2.i(l3.toString());
                                        }
                                        intValue = -1;
                                        i7 = -2;
                                        if (intValue != i7) {
                                        }
                                        ArrayList arrayList422 = new ArrayList();
                                        while (r2.hasNext()) {
                                        }
                                        JSONObject s1222 = AbstractC8195vw.s(str23, "message", AbstractC2628Zg2.l(intValue == -1 ? AT0.i("'", str12, "' option '", str36, "' me nahi mila.") : AbstractC1815Rl1.g("'", str12, "' kai options se milta hai."), " Options: ", SK.R(SK.l0(arrayList422, 15), ", ", null, null, null, 62), ". Sahi option ka naam bhejo."), false);
                                        if (!AbstractC2396Xa2.p(charSequence)) {
                                        }
                                        return s1222;
                                    }
                                    str12 = str6;
                                    String f2 = z ? str12 : AbstractC4510hB2.f(c3507dB2, str12);
                                    String h4 = AbstractC7582tT2.h(str38);
                                    String h5 = AbstractC7582tT2.h(f2);
                                    str13 = str10;
                                    StringBuilder l4 = AbstractC8195vw.l("var f=find(", i2, ",", h4, ");if(!f.el)return {ok:false,why:f.why};var el=f.el,V=");
                                    l4.append(h5);
                                    l4.append(";if(el.disabled||el.readOnly)return {ok:false,why:'disabled'};try{el.scrollIntoView({block:'center'});}catch(e){}try{el.focus();}catch(e){}if(el.isContentEditable&&el.tagName!=='INPUT'&&el.tagName!=='TEXTAREA'){try{D.execCommand('selectAll',false,null);if(!D.execCommand('insertText',false,V))el.innerText=V;}catch(e){el.innerText=V;}el.dispatchEvent(new Event('input',{bubbles:true}));}else{var pr=el.tagName==='TEXTAREA'?HTMLTextAreaElement.prototype:HTMLInputElement.prototype;var ds=Object.getOwnPropertyDescriptor(pr,'value');if(ds&&ds.set)ds.set.call(el,V);else el.value=V;el.dispatchEvent(new Event('input',{bubbles:true}));el.dispatchEvent(new Event('change',{bubbles:true}));}try{el.blur();}catch(e){}return {ok:true,page:W.__mayaPage,el:desc(el,false)};");
                                    i6 = AbstractC7582tT2.i(l4.toString());
                                    c3507dB22 = c3507dB2;
                                    ua22 = ua2;
                                    enumC7579tT = enumC7579tT2;
                                    c3256cB22 = c3256cB2;
                                    str14 = "WEB fill #";
                                }
                                c7004rA0 = C7004rA0.a;
                                MV0 mv0 = MV0.a;
                                UA2 ua23 = ua22;
                                C3256cB2 c3256cB27 = c3256cB22;
                                ua23.Q = c3256cB27;
                                ua23.R = str12;
                                c3507dB23 = c3507dB22;
                                ua23.S = c3507dB23;
                                ua23.T = str36;
                                ua23.U = c7004rA0;
                                z3 = z;
                                ua23.V = z3;
                                ua23.Y = 5;
                                obj = MV0.j(mv0, i6, ua23);
                                EnumC7579tT enumC7579tT3 = enumC7579tT;
                                if (obj == enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                str15 = str12;
                                c3256cB23 = c3256cB27;
                                str16 = str36;
                                c7004rA0.getClass();
                                a = C7004rA0.a((String) obj);
                                if (a != null) {
                                }
                                String str252 = str11;
                                String str262 = str14;
                                String str272 = str3;
                                String str282 = str5;
                                if (a == null) {
                                }
                                if (optString != null) {
                                }
                                File file32 = W5.a;
                                int i132 = c3507dB23.a;
                                c3256cB23.getClass();
                                StringBuilder l5 = AbstractC8195vw.l(str262, i132, " kind=", j(c3507dB23, z3), " FAILED why=");
                                l5.append(str29);
                                W5.c(l5.toString());
                                hashCode = str29.hashCode();
                                int i142 = c3507dB23.a;
                                switch (hashCode) {
                                    case 109757337:
                                        break;
                                    case 270940796:
                                        break;
                                    case 738943668:
                                        break;
                                    case 1069449574:
                                        break;
                                }
                                JSONObject s52 = AbstractC8195vw.s(str23, "message", i8, false);
                                if (!AbstractC2396Xa2.p("stale")) {
                                }
                                return s52;
                            }
                            z2 = true;
                            c1486Oh0 = new C1486Oh0(C6534pH1.c(C4608ha0.g, obj2));
                            while (c1486Oh0.hasNext()) {
                            }
                            str9 = str23;
                            str10 = "";
                            s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(obj2, " ", str10, false), "-", str10, false);
                            length = s.length();
                            if (4 <= length) {
                                i3 = 0;
                                while (true) {
                                    if (i3 >= s.length()) {
                                    }
                                    i3++;
                                }
                            }
                            enumC4357ga0 = null;
                            if (enumC4357ga0 == null) {
                            }
                        }
                        str10 = "";
                        if (enumC4357ga0 == null) {
                        }
                    }
                }
                i2 = i19;
                str6 = str2;
                str9 = "success";
                z = c2;
                str7 = "blocked_by_policy";
                str8 = "_reason";
                charSequence = "needs_input";
                enumC4357ga0 = null;
                str10 = "";
                if (enumC4357ga0 == null) {
                }
            }
        }
        ua2 = new UA2(this, cs);
        Object obj4 = ua2.W;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i = ua2.Y;
        String str212 = "blocked_by_policy";
        String str222 = "_reason";
        String str232 = "success";
        if (i != 0) {
        }
        oa2 = (OA2) r;
        if (!(oa2 instanceof MA2)) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x00b6, code lost:
    
        if (defpackage.AbstractC2396Xa2.u(r6, "http", false) != false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0204 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(CS cs, String str, boolean z) {
        VA2 va2;
        EnumC7579tT enumC7579tT;
        int i;
        String str2;
        long elapsedRealtime;
        String str3;
        String str4;
        String str5;
        int ordinal;
        AbstractC8588xV0 abstractC8588xV0;
        String str6;
        String str7;
        Object i2;
        AbstractC8588xV0 abstractC8588xV02;
        String str8;
        BB2 bb2;
        List list;
        if (cs instanceof VA2) {
            va2 = (VA2) cs;
            int i3 = va2.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                va2.W = i3 - Integer.MIN_VALUE;
                Object obj = va2.U;
                enumC7579tT = EnumC7579tT.N;
                i = va2.W;
                if (i != 0) {
                    LX2.c(obj);
                    Context context = this.a;
                    if (z) {
                        if (!AbstractC2396Xa2.p(str)) {
                            AbstractC5833mT2 e = AbstractC4510hB2.e(str);
                            C4259gB2 c4259gB2 = e instanceof C4259gB2 ? (C4259gB2) e : null;
                            if (c4259gB2 != null) {
                                str4 = c4259gB2.a;
                                if (str4 != null) {
                                    JSONObject s = AbstractC8195vw.s("success", "message", "Chrome me kya kholna hai? Website ka naam ya link batao.", false);
                                    if (!AbstractC2396Xa2.p("needs_input")) {
                                        s.put("_reason", "needs_input");
                                    }
                                    return s;
                                }
                                MV0 mv0 = MV0.a;
                                va2.Q = str4;
                                va2.W = 1;
                                obj = mv0.h(va2, context, str4);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str5 = str4;
                            }
                            str4 = null;
                            if (str4 != null) {
                            }
                        } else {
                            str4 = ((C8838yV0) MV0.c.N.getValue()).a;
                        }
                        EnumC7588tV0 enumC7588tV0 = (EnumC7588tV0) obj;
                        File file = W5.a;
                        W5.c("WEB chrome host=" + AbstractC4510hB2.a(str5) + " -> " + enumC7588tV0);
                        ordinal = enumC7588tV0.ordinal();
                        if (ordinal != 0) {
                        }
                    } else {
                        AbstractC5833mT2 e2 = AbstractC4510hB2.e(str);
                        if (e2 instanceof C4008fB2) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC2396Xa2.p(str) ? "Kaunsi website kholni hai? Naam, link ya kya dhoondhna hai, batao." : AbstractC6454oy.g(new StringBuilder("Ye address nahi khol sakti ("), ((C4008fB2) e2).a, "). Website ka naam ya https link do."), false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s2.put("_reason", "needs_input");
                            }
                            return s2;
                        }
                        if (!(e2 instanceof C4259gB2)) {
                            throw new RuntimeException();
                        }
                        str2 = "_reason";
                        elapsedRealtime = SystemClock.elapsedRealtime();
                        MV0 mv02 = MV0.a;
                        str3 = ((C4259gB2) e2).a;
                        va2.Q = str3;
                        va2.T = elapsedRealtime;
                        va2.W = 2;
                        obj = mv02.g(va2, context, str3);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        abstractC8588xV0 = (AbstractC8588xV0) obj;
                        if (!(abstractC8588xV0 instanceof C8088vV0)) {
                        }
                    }
                } else {
                    if (i == 1) {
                        str5 = va2.Q;
                        LX2.c(obj);
                        EnumC7588tV0 enumC7588tV02 = (EnumC7588tV0) obj;
                        File file2 = W5.a;
                        W5.c("WEB chrome host=" + AbstractC4510hB2.a(str5) + " -> " + enumC7588tV02);
                        ordinal = enumC7588tV02.ordinal();
                        if (ordinal != 0) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Chrome me khol diya (", AbstractC4510hB2.a(str5), "). Chrome me main sirf normal screen tools (read_screen_elements, tap_element) se madad kar sakti hun - mere browser wale web_* tools wahan kaam nahi karte. Google sign-in user khud karega."), true);
                        }
                        if (ordinal == 1) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", "Chrome me kholne ko bhej diya, par screen dekh ke confirm nahi kar saki. Chrome me main sirf normal screen tools (read_screen_elements, tap_element) se madad kar sakti hun - mere browser wale web_* tools wahan kaam nahi karte. Google sign-in user khud karega.", true);
                            if (AbstractC2396Xa2.p("unverified")) {
                                return s3;
                            }
                            s3.put("_reason", "unverified");
                            return s3;
                        }
                        if (ordinal == 2) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", "Chrome khulne ko bheja, par screen pe aaya nahi. User se poochho ki Chrome khula ya nahi.", false);
                            if (AbstractC2396Xa2.p("unverified")) {
                                return s4;
                            }
                            s4.put("_reason", "unverified");
                            return s4;
                        }
                        if (ordinal != 3) {
                            throw new RuntimeException();
                        }
                        JSONObject s5 = AbstractC8195vw.s("success", "message", "Is phone pe link kholne wala koi browser nahi mila.", false);
                        if (AbstractC2396Xa2.p("blocked_by_os")) {
                            return s5;
                        }
                        s5.put("_reason", "blocked_by_os");
                        return s5;
                    }
                    if (i == 2) {
                        long j = va2.T;
                        String str9 = va2.Q;
                        LX2.c(obj);
                        str3 = str9;
                        str2 = "_reason";
                        elapsedRealtime = j;
                        abstractC8588xV0 = (AbstractC8588xV0) obj;
                        if (!(abstractC8588xV0 instanceof C8088vV0)) {
                            File file3 = W5.a;
                            C8088vV0 c8088vV0 = (C8088vV0) abstractC8588xV0;
                            IB0.l("WEB open host=", AbstractC4510hB2.a(str3), " NOT_SHOWN why=", c8088vV0.a);
                            String str10 = c8088vV0.a;
                            JSONObject s6 = AbstractC8195vw.s("success", "message", str10 != null ? AbstractC1815Rl1.g("Mera browser is phone pe nahi khul paya (WebView kaam nahi kar raha: ", str10, "). User se kaho Play Store se 'Android System WebView' update kar le, ya web_open(in_chrome=true) se Chrome me khol do.") : "Browser ki screen samne nahi aa payi (phone ne background se kholne nahi diya). User se kaho Maya app ek baar khol le, phir dobara try karo.", false);
                            if (!AbstractC2396Xa2.p("blocked_by_os")) {
                                s6.put(str2, "blocked_by_os");
                            }
                            return s6;
                        }
                        va2.Q = str3;
                        va2.R = abstractC8588xV0;
                        va2.T = elapsedRealtime;
                        va2.W = 3;
                        str6 = "WEB open host=";
                        if (AbstractC4040fJ2.d(600L, va2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            long j2 = va2.T;
                            String str11 = va2.S;
                            abstractC8588xV02 = va2.R;
                            str8 = va2.Q;
                            LX2.c(obj);
                            str6 = "WEB open host=";
                            str7 = str11;
                            str2 = "_reason";
                            elapsedRealtime = j2;
                            bb2 = (BB2) obj;
                            File file4 = W5.a;
                            String a = AbstractC4510hB2.a(str8);
                            C8338wV0 c8338wV0 = (C8338wV0) abstractC8588xV02;
                            int size = (bb2 != null || (list = bb2.f) == null) ? -1 : list.size();
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            StringBuilder g = AbstractC8232w42.g(str6, a, " loaded=");
                            boolean z2 = c8338wV0.a;
                            g.append(z2);
                            g.append(" els=");
                            g.append(size);
                            g.append(" ms=");
                            g.append(elapsedRealtime2);
                            W5.c(g.toString());
                            if (bb2 == null) {
                                return AbstractC8195vw.s("success", "message", UG.N(bb2, (str7 == null || !bb2.f.isEmpty()) ? !z2 ? "Page abhi poora load nahi hua, jo dikh raha hai wo ye hai." : "Maya ke browser me khul gaya." : AbstractC1815Rl1.g("Page load me dikkat: ", str7, ".")), true);
                            }
                            String g2 = str7 != null ? AbstractC1815Rl1.g("Page load nahi hua: ", str7, ". Internet check karke dobara try karo.") : "Browser khul gaya par page abhi padh nahi paayi (load ho raha hai). Thodi der me web_read karo.";
                            String str12 = str7 != null ? "unreachable" : "unverified";
                            JSONObject s7 = AbstractC8195vw.s("success", "message", g2, false);
                            if (!AbstractC2396Xa2.p(str12)) {
                                s7.put(str2, str12);
                            }
                            return s7;
                        }
                        long j3 = va2.T;
                        AbstractC8588xV0 abstractC8588xV03 = va2.R;
                        String str13 = va2.Q;
                        LX2.c(obj);
                        abstractC8588xV0 = abstractC8588xV03;
                        str6 = "WEB open host=";
                        str2 = "_reason";
                        elapsedRealtime = j3;
                        str3 = str13;
                    }
                }
                MV0 mv03 = MV0.a;
                str7 = ((C8838yV0) MV0.c.N.getValue()).e;
                va2.Q = str3;
                va2.R = abstractC8588xV0;
                va2.S = str7;
                va2.T = elapsedRealtime;
                va2.W = 4;
                i2 = mv03.i(va2);
                if (i2 != enumC7579tT) {
                    return enumC7579tT;
                }
                String str14 = str3;
                abstractC8588xV02 = abstractC8588xV0;
                obj = i2;
                str8 = str14;
                bb2 = (BB2) obj;
                File file42 = W5.a;
                String a2 = AbstractC4510hB2.a(str8);
                C8338wV0 c8338wV02 = (C8338wV0) abstractC8588xV02;
                if (bb2 != null) {
                }
                long elapsedRealtime22 = SystemClock.elapsedRealtime() - elapsedRealtime;
                StringBuilder g3 = AbstractC8232w42.g(str6, a2, " loaded=");
                boolean z22 = c8338wV02.a;
                g3.append(z22);
                g3.append(" els=");
                g3.append(size);
                g3.append(" ms=");
                g3.append(elapsedRealtime22);
                W5.c(g3.toString());
                if (bb2 == null) {
                }
            }
        }
        va2 = new VA2(this, cs);
        Object obj2 = va2.U;
        enumC7579tT = EnumC7579tT.N;
        i = va2.W;
        if (i != 0) {
        }
        MV0 mv032 = MV0.a;
        str7 = ((C8838yV0) MV0.c.N.getValue()).e;
        va2.Q = str3;
        va2.R = abstractC8588xV0;
        va2.S = str7;
        va2.T = elapsedRealtime;
        va2.W = 4;
        i2 = mv032.i(va2);
        if (i2 != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0104 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(BB2 bb2, C3507dB2 c3507dB2, CS cs) {
        WA2 wa2;
        int i;
        C7004rA0 c7004rA0;
        long j;
        C3256cB2 c3256cB2;
        JSONObject a;
        String optString;
        BB2 bb22;
        C3507dB2 c3507dB22;
        long j2;
        BB2 bb23;
        BB2 bb24;
        String a2;
        String str;
        BB2 bb25 = bb2;
        C3507dB2 c3507dB23 = c3507dB2;
        if (cs instanceof WA2) {
            wa2 = (WA2) cs;
            int i2 = wa2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wa2.X = i2 - Integer.MIN_VALUE;
                Object obj = wa2.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = wa2.X;
                if (i != 0) {
                    LX2.c(obj);
                    MV0 mv0 = MV0.a;
                    long j3 = MV0.i.get();
                    c7004rA0 = C7004rA0.a;
                    String c = AbstractC7582tT2.c(c3507dB23.a, bb25.c);
                    wa2.Q = this;
                    wa2.R = bb25;
                    wa2.S = c3507dB23;
                    wa2.T = c7004rA0;
                    wa2.U = j3;
                    wa2.X = 1;
                    obj = MV0.j(mv0, c, wa2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    j = j3;
                    c3256cB2 = this;
                } else if (i == 1) {
                    long j4 = wa2.U;
                    c7004rA0 = wa2.T;
                    C3507dB2 c3507dB24 = wa2.S;
                    BB2 bb26 = (BB2) wa2.R;
                    C3256cB2 c3256cB22 = (C3256cB2) wa2.Q;
                    LX2.c(obj);
                    c3507dB23 = c3507dB24;
                    bb25 = bb26;
                    c3256cB2 = c3256cB22;
                    j = j4;
                } else if (i == 2) {
                    j2 = wa2.U;
                    c3507dB22 = (C3507dB2) wa2.R;
                    bb22 = (BB2) wa2.Q;
                    LX2.c(obj);
                    wa2.Q = bb22;
                    wa2.R = c3507dB22;
                    wa2.U = j2;
                    wa2.X = 3;
                    if (AbstractC4040fJ2.d(600L, wa2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    MV0 mv02 = MV0.a;
                    wa2.Q = bb22;
                    wa2.R = c3507dB22;
                    wa2.U = j2;
                    wa2.X = 4;
                    obj = mv02.i(wa2);
                    if (obj == enumC7579tT) {
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j2 = wa2.U;
                        c3507dB22 = (C3507dB2) wa2.R;
                        bb23 = (BB2) wa2.Q;
                        LX2.c(obj);
                        bb24 = (BB2) obj;
                        File file = W5.a;
                        AbstractC8452wx2.k(AbstractC8195vw.l("WEB click #", c3507dB22.a, " host=", bb23.b(), " navigated="), MV0.i.get() <= j2);
                        if (bb24 != null) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", c3507dB22.a(), "' daba diya; naya page abhi load ho raha hai - thodi der me web_read karo."), true);
                        }
                        if (TX2.b(bb24.c, bb23.c) && TX2.b(bb24.e, bb23.e) && bb24.f.size() == bb23.f.size()) {
                            a2 = c3507dB22.a();
                            str = "' daba diya, par page pe kuch badla nahi dikha.";
                        } else {
                            a2 = c3507dB22.a();
                            str = "' daba diya.";
                        }
                        return AbstractC8195vw.s("success", "message", UG.N(bb24, AbstractC1815Rl1.g("'", a2, str)), true);
                    }
                    j2 = wa2.U;
                    c3507dB22 = (C3507dB2) wa2.R;
                    bb22 = (BB2) wa2.Q;
                    LX2.c(obj);
                    MV0 mv022 = MV0.a;
                    wa2.Q = bb22;
                    wa2.R = c3507dB22;
                    wa2.U = j2;
                    wa2.X = 4;
                    obj = mv022.i(wa2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bb23 = bb22;
                    bb24 = (BB2) obj;
                    File file2 = W5.a;
                    AbstractC8452wx2.k(AbstractC8195vw.l("WEB click #", c3507dB22.a, " host=", bb23.b(), " navigated="), MV0.i.get() <= j2);
                    if (bb24 != null) {
                    }
                }
                c7004rA0.getClass();
                a = C7004rA0.a((String) obj);
                if (a != null || !a.optBoolean("ok")) {
                    optString = a != null ? a.optString("why") : null;
                    if (optString == null) {
                        optString = "";
                    }
                    c3256cB2.getClass();
                    return o(c3507dB23, optString);
                }
                MV0 mv03 = MV0.a;
                wa2.Q = bb25;
                wa2.R = c3507dB23;
                wa2.S = null;
                wa2.T = null;
                wa2.U = j;
                wa2.X = 2;
                long j5 = j;
                if (mv03.b(j, 6000L, wa2) == enumC7579tT) {
                    return enumC7579tT;
                }
                bb22 = bb25;
                c3507dB22 = c3507dB23;
                j2 = j5;
                wa2.Q = bb22;
                wa2.R = c3507dB22;
                wa2.U = j2;
                wa2.X = 3;
                if (AbstractC4040fJ2.d(600L, wa2) == enumC7579tT) {
                }
                MV0 mv0222 = MV0.a;
                wa2.Q = bb22;
                wa2.R = c3507dB22;
                wa2.U = j2;
                wa2.X = 4;
                obj = mv0222.i(wa2);
                if (obj == enumC7579tT) {
                }
            }
        }
        wa2 = new WA2(this, cs);
        Object obj2 = wa2.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = wa2.X;
        if (i != 0) {
        }
        c7004rA0.getClass();
        a = C7004rA0.a((String) obj2);
        if (a != null) {
        }
        if (a != null) {
        }
        if (optString == null) {
        }
        c3256cB2.getClass();
        return o(c3507dB23, optString);
    }

    /* JADX WARN: Code restructure failed: missing block: B:245:0x0344, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0346, code lost:
    
        if (r5 == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x030b, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0112 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0216  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0195 -> B:13:0x019b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x04f4 -> B:16:0x01a1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(BB2 bb2, C3507dB2 c3507dB2, String str, CS cs) {
        XA2 xa2;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        BB2 bb22;
        C3507dB2 c3507dB22;
        String str2;
        C3256cB2 c3256cB2;
        BB2 bb23;
        C7004rA0 c7004rA0;
        C3507dB2 c3507dB23;
        String str3;
        long j;
        JSONObject a;
        long elapsedRealtime;
        C1464Ob2 c1464Ob2;
        int i2;
        BB2 bb24;
        String str4;
        String a2;
        int C;
        XA2 xa22;
        boolean z;
        Iterator it;
        EnumC7579tT enumC7579tT2;
        Object obj2;
        String str5;
        Iterator it2;
        long j2;
        Object obj3;
        String str6;
        String str7;
        boolean z2;
        C3507dB2 c3507dB24;
        H30 h30;
        Object obj4;
        Object obj5;
        String g;
        int i3;
        C1464Ob2 c1464Ob22;
        int i4;
        if (cs instanceof XA2) {
            xa2 = (XA2) cs;
            int i5 = xa2.a0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                xa2.a0 = i5 - Integer.MIN_VALUE;
                obj = xa2.Y;
                enumC7579tT = EnumC7579tT.N;
                i = xa2.a0;
                String str8 = "";
                if (i != 0) {
                    LX2.c(obj);
                    MV0 mv0 = MV0.a;
                    xa2.Q = this;
                    bb22 = bb2;
                    xa2.R = bb22;
                    c3507dB22 = c3507dB2;
                    xa2.S = c3507dB22;
                    str2 = str;
                    xa2.T = str2;
                    xa2.a0 = 1;
                    if (mv0.c(this.a, xa2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3256cB2 = this;
                } else if (i == 1) {
                    String str9 = (String) xa2.T;
                    c3507dB22 = (C3507dB2) xa2.S;
                    BB2 bb25 = (BB2) xa2.R;
                    C3256cB2 c3256cB22 = (C3256cB2) xa2.Q;
                    LX2.c(obj);
                    c3256cB2 = c3256cB22;
                    str2 = str9;
                    bb22 = bb25;
                } else if (i == 2) {
                    j = xa2.V;
                    c7004rA0 = (C7004rA0) xa2.U;
                    str3 = (String) xa2.T;
                    c3507dB23 = (C3507dB2) xa2.S;
                    bb23 = (BB2) xa2.R;
                    c3256cB2 = (C3256cB2) xa2.Q;
                    LX2.c(obj);
                    c7004rA0.getClass();
                    a = C7004rA0.a((String) obj);
                    if (a != null || !a.optBoolean("ok")) {
                        String optString = a == null ? a.optString("why") : null;
                        String str10 = optString != null ? "" : optString;
                        c3256cB2.getClass();
                        return o(c3507dB23, str10);
                    }
                    elapsedRealtime = SystemClock.elapsedRealtime() + 12000;
                    c1464Ob2 = new C1464Ob2(7);
                    i2 = 0;
                    bb24 = null;
                    if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                    }
                } else if (i == 3) {
                    int i6 = xa2.X;
                    long j3 = xa2.W;
                    long j4 = xa2.V;
                    BB2 bb26 = (BB2) xa2.U;
                    C1464Ob2 c1464Ob23 = (C1464Ob2) xa2.T;
                    String str11 = (String) xa2.S;
                    C3507dB2 c3507dB25 = (C3507dB2) xa2.R;
                    BB2 bb27 = (BB2) xa2.Q;
                    LX2.c(obj);
                    bb23 = bb27;
                    elapsedRealtime = j3;
                    c1464Ob2 = c1464Ob23;
                    str3 = str11;
                    c3507dB23 = c3507dB25;
                    bb24 = bb26;
                    i2 = i6;
                    j = j4;
                    MV0 mv02 = MV0.a;
                    if (((C8838yV0) MV0.c.N.getValue()).c) {
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i7 = xa2.X;
                    long j5 = xa2.W;
                    long j6 = xa2.V;
                    bb24 = (BB2) xa2.U;
                    C1464Ob2 c1464Ob24 = (C1464Ob2) xa2.T;
                    String str12 = (String) xa2.S;
                    C3507dB2 c3507dB26 = (C3507dB2) xa2.R;
                    BB2 bb28 = (BB2) xa2.Q;
                    LX2.c(obj);
                    XA2 xa23 = xa2;
                    long j7 = j5;
                    i2 = i7;
                    j = j6;
                    c1464Ob2 = c1464Ob24;
                    c3507dB23 = c3507dB26;
                    str3 = str12;
                    bb23 = bb28;
                    BB2 bb29 = (BB2) obj;
                    if (bb29 != null) {
                        elapsedRealtime = j7;
                        xa2 = xa23;
                        if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                            xa2.Q = bb23;
                            xa2.R = c3507dB23;
                            xa2.S = str3;
                            xa2.T = c1464Ob2;
                            xa2.U = bb24;
                            xa2.V = j;
                            xa2.W = elapsedRealtime;
                            xa2.X = i2;
                            xa2.a0 = 3;
                            long j8 = elapsedRealtime;
                            if (AbstractC4040fJ2.d(700L, xa2) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            elapsedRealtime = j8;
                            MV0 mv022 = MV0.a;
                            if (((C8838yV0) MV0.c.N.getValue()).c) {
                                xa2.Q = bb23;
                                xa2.R = c3507dB23;
                                xa2.S = str3;
                                xa2.T = c1464Ob2;
                                xa2.U = bb24;
                                xa2.V = j;
                                xa2.W = elapsedRealtime;
                                xa2.X = i2;
                                xa2.a0 = 4;
                                Object i8 = mv022.i(xa2);
                                if (i8 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                long j9 = elapsedRealtime;
                                obj = i8;
                                xa23 = xa2;
                                j7 = j9;
                                BB2 bb292 = (BB2) obj;
                                if (bb292 != null) {
                                    List list = AbstractC1568Pb2.a;
                                    if (TX2.b(bb292.c, bb23.c)) {
                                        Set set = AbstractC4510hB2.a;
                                        String str13 = bb292.a;
                                        String l0 = AbstractC1564Pa2.l0(str13, '#', str13);
                                        xa22 = xa23;
                                        String str14 = bb23.a;
                                        if (l0.equals(AbstractC1564Pa2.l0(str14, '#', str14))) {
                                            z = false;
                                            String str15 = bb23.e;
                                            String d2 = BT2.d(str15);
                                            long j10 = j7;
                                            String str16 = bb292.e;
                                            String d3 = BT2.d(str16);
                                            it = AbstractC1568Pb2.b.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    enumC7579tT2 = enumC7579tT;
                                                    obj2 = null;
                                                    break;
                                                }
                                                obj2 = it.next();
                                                enumC7579tT2 = enumC7579tT;
                                                String str17 = (String) obj2;
                                                if (BT2.c(d3, str17) && !BT2.c(d2, str17)) {
                                                    break;
                                                }
                                                enumC7579tT = enumC7579tT2;
                                            }
                                            str5 = (String) obj2;
                                            it2 = AbstractC1568Pb2.a.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    j2 = j;
                                                    obj3 = null;
                                                    break;
                                                }
                                                obj3 = it2.next();
                                                j2 = j;
                                                String str18 = (String) obj3;
                                                if (BT2.c(d3, str18) && !BT2.c(d2, str18)) {
                                                    break;
                                                }
                                                j = j2;
                                            }
                                            str6 = (String) obj3;
                                            if (str5 == null && str6 == null) {
                                                c1464Ob22 = new C1464Ob2(4, AbstractC1568Pb2.a(str16, str5));
                                            } else if (str6 == null) {
                                                c1464Ob22 = new C1464Ob2(1, AbstractC1568Pb2.a(str16, str6));
                                            } else {
                                                ArrayList a3 = bb23.a(c3507dB23);
                                                ArrayList arrayList = new ArrayList(UK.t(a3, 10));
                                                Iterator it3 = a3.iterator();
                                                while (it3.hasNext()) {
                                                    arrayList.add(AbstractC4510hB2.d((C3507dB2) it3.next()));
                                                }
                                                Set t0 = SK.t0(arrayList);
                                                ArrayList arrayList2 = new ArrayList();
                                                List list2 = bb292.f;
                                                for (Object obj6 : list2) {
                                                    if (((C3507dB2) obj6).b()) {
                                                        arrayList2.add(obj6);
                                                    }
                                                }
                                                str7 = str3;
                                                ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
                                                Iterator it4 = arrayList2.iterator();
                                                while (it4.hasNext()) {
                                                    arrayList3.add(AbstractC4510hB2.d((C3507dB2) it4.next()));
                                                }
                                                Set t02 = SK.t0(arrayList3);
                                                if (!list2.isEmpty()) {
                                                    Iterator it5 = list2.iterator();
                                                    while (it5.hasNext()) {
                                                        C3507dB2 c3507dB27 = (C3507dB2) it5.next();
                                                        Iterator it6 = it5;
                                                        if (c3507dB27.c() == c3507dB23.c() && BT2.h(c3507dB27.a()).equals(BT2.h(c3507dB23.a()))) {
                                                            break;
                                                        }
                                                        it5 = it6;
                                                    }
                                                }
                                                boolean z3 = false;
                                                if (!t0.isEmpty()) {
                                                    Set set2 = t0;
                                                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                                        Iterator it7 = set2.iterator();
                                                        while (it7.hasNext()) {
                                                            if (t02.contains((String) it7.next())) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    z2 = true;
                                                }
                                                ArrayList arrayList4 = new ArrayList();
                                                List list3 = bb23.f;
                                                Iterator it8 = list3.iterator();
                                                while (true) {
                                                    boolean hasNext = it8.hasNext();
                                                    c3507dB24 = c3507dB23;
                                                    h30 = H30.N;
                                                    if (!hasNext) {
                                                        break;
                                                    }
                                                    Object next = it8.next();
                                                    Iterator it9 = it8;
                                                    C4608ha0 c4608ha0 = C4608ha0.a;
                                                    if (C4608ha0.b((C3507dB2) next, h30) != null) {
                                                        arrayList4.add(next);
                                                    }
                                                    c3507dB23 = c3507dB24;
                                                    it8 = it9;
                                                }
                                                str4 = str8;
                                                ArrayList arrayList5 = new ArrayList(UK.t(arrayList4, 10));
                                                Iterator it10 = arrayList4.iterator();
                                                while (it10.hasNext()) {
                                                    arrayList5.add(AbstractC4510hB2.d((C3507dB2) it10.next()));
                                                }
                                                Set t03 = SK.t0(arrayList5);
                                                Iterator it11 = list2.iterator();
                                                while (true) {
                                                    if (!it11.hasNext()) {
                                                        obj4 = null;
                                                        break;
                                                    }
                                                    obj4 = it11.next();
                                                    C3507dB2 c3507dB28 = (C3507dB2) obj4;
                                                    if (c3507dB28.b()) {
                                                        C4608ha0 c4608ha02 = C4608ha0.a;
                                                        if (C4608ha0.b(c3507dB28, h30) != null && !t03.contains(AbstractC4510hB2.d(c3507dB28))) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                C3507dB2 c3507dB29 = (C3507dB2) obj4;
                                                ArrayList arrayList6 = new ArrayList();
                                                for (Object obj7 : list3) {
                                                    if (AbstractC3108bb0.a((C3507dB2) obj7, bb23).a()) {
                                                        arrayList6.add(obj7);
                                                    }
                                                }
                                                ArrayList arrayList7 = new ArrayList(UK.t(arrayList6, 10));
                                                Iterator it12 = arrayList6.iterator();
                                                while (it12.hasNext()) {
                                                    arrayList7.add(BT2.h(((C3507dB2) it12.next()).a()));
                                                }
                                                Set t04 = SK.t0(arrayList7);
                                                Iterator it13 = list2.iterator();
                                                while (true) {
                                                    if (!it13.hasNext()) {
                                                        obj5 = null;
                                                        break;
                                                    }
                                                    obj5 = it13.next();
                                                    C3507dB2 c3507dB210 = (C3507dB2) obj5;
                                                    if (AbstractC3108bb0.a(c3507dB210, bb292).a() && !t04.contains(BT2.h(c3507dB210.a()))) {
                                                        break;
                                                    }
                                                }
                                                C3507dB2 c3507dB211 = (C3507dB2) obj5;
                                                if ((z || z2) && !(c3507dB29 == null && c3507dB211 == null)) {
                                                    if (c3507dB29 == null || (g = AbstractC1815Rl1.g("naya field: '", c3507dB29.a(), "'")) == null) {
                                                        g = AbstractC1815Rl1.g("naya button: '", c3507dB211.a(), "'");
                                                    }
                                                    i3 = 3;
                                                    c1464Ob22 = new C1464Ob2(3, g);
                                                    i4 = c1464Ob22.a;
                                                    if (i4 != 1 && i4 != 4 && i4 != i3) {
                                                        i2 = (i4 == c1464Ob2.a || !TX2.b(bb292.d, "complete")) ? 0 : i2 + 1;
                                                        if ((i4 != 2 && i4 != 5) || i2 < 2) {
                                                            xa2 = xa22;
                                                            c1464Ob2 = c1464Ob22;
                                                            bb24 = bb292;
                                                            str3 = str7;
                                                            enumC7579tT = enumC7579tT2;
                                                            j = j2;
                                                            c3507dB23 = c3507dB24;
                                                            str8 = str4;
                                                            elapsedRealtime = j10;
                                                            if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                                                                str4 = str8;
                                                                File file = W5.a;
                                                                int i9 = c3507dB23.a;
                                                                String b = bb23.b();
                                                                boolean z4 = MV0.i.get() <= j;
                                                                int i10 = c1464Ob2.a;
                                                                StringBuilder l = AbstractC8195vw.l("WEB submit #", i9, " host=", b, " pressed via=");
                                                                l.append(str3);
                                                                l.append(" navigated=");
                                                                l.append(z4);
                                                                l.append(" verdict=");
                                                                l.append(AbstractC8232w42.r(i10));
                                                                W5.c(l.toString());
                                                                a2 = c3507dB23.a();
                                                                if (AbstractC2396Xa2.p(a2)) {
                                                                    a2 = "#" + c3507dB23.a;
                                                                }
                                                                String str19 = str4;
                                                                String s = bb24 == null ? AbstractC5894mj.s("\n\n", UG.N(bb24, str19)) : null;
                                                                String str20 = s != null ? str19 : s;
                                                                C = AbstractC8195vw.C(c1464Ob2.a);
                                                                String str21 = c1464Ob2.b;
                                                                switch (C) {
                                                                    case 0:
                                                                        StringBuilder o = AbstractC8195vw.o("'", a2, "' daba diya aur ho gaya - page pe likha hai: \"", str21, "\".");
                                                                        o.append(str20);
                                                                        return AbstractC8195vw.s("success", "message", o.toString(), true);
                                                                    case 1:
                                                                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", a2, "' daba diya - form page se hat gaya, koi error nahi dikha, isliye ho gaya maan rahi hun. Page ka text user ko suna do, wahi pakka batayega.", str20), true);
                                                                    case 2:
                                                                        StringBuilder o2 = AbstractC8195vw.o("'", a2, "' daba diya, par abhi poora nahi hua - agla step khula hai (", str21, "). PROTECTED field ho to user khud bharega. 'Ho gaya' mat bolna.");
                                                                        o2.append(str20);
                                                                        JSONObject s2 = AbstractC8195vw.s("success", "message", o2.toString(), false);
                                                                        if (AbstractC2396Xa2.p("next_step")) {
                                                                            return s2;
                                                                        }
                                                                        s2.put("_reason", "next_step");
                                                                        return s2;
                                                                    case 3:
                                                                        StringBuilder o3 = AbstractC8195vw.o("'", a2, "' daba diya, par page pe error aaya: \"", str21, "\". Ho nahi paya - user ko batao kya theek karna hai.");
                                                                        o3.append(str20);
                                                                        JSONObject s3 = AbstractC8195vw.s("success", "message", o3.toString(), false);
                                                                        if (AbstractC2396Xa2.p("error")) {
                                                                            return s3;
                                                                        }
                                                                        s3.put("_reason", "error");
                                                                        return s3;
                                                                    case 4:
                                                                        JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", a2, "' daba diya aur page badla, par success ka koi likha nahi mila - ho gaya ye CONFIRM nahi hai. Page dekh ke user ko batao.", str20), false);
                                                                        if (AbstractC2396Xa2.p("unverified")) {
                                                                            return s4;
                                                                        }
                                                                        s4.put("_reason", "unverified");
                                                                        return s4;
                                                                    case 5:
                                                                        JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", a2, "' daba diya, par page pe kuch nahi badla - ho gaya ye CONFIRM nahi hai. Shayad koi zaroori field khaali hai; web_read karke dekho."), false);
                                                                        if (AbstractC2396Xa2.p("unverified")) {
                                                                            return s5;
                                                                        }
                                                                        s5.put("_reason", "unverified");
                                                                        return s5;
                                                                    case 6:
                                                                        JSONObject s6 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", a2, "' daba diya, par agla page padh nahi paayi - ho gaya ye CONFIRM nahi hai. Thodi der me web_read karo."), false);
                                                                        if (AbstractC2396Xa2.p("unverified")) {
                                                                            return s6;
                                                                        }
                                                                        s6.put("_reason", "unverified");
                                                                        return s6;
                                                                    default:
                                                                        throw new RuntimeException();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    c1464Ob2 = c1464Ob22;
                                                    bb24 = bb292;
                                                    str3 = str7;
                                                    j = j2;
                                                    c3507dB23 = c3507dB24;
                                                    File file2 = W5.a;
                                                    int i92 = c3507dB23.a;
                                                    String b2 = bb23.b();
                                                    if (MV0.i.get() <= j) {
                                                    }
                                                    int i102 = c1464Ob2.a;
                                                    StringBuilder l2 = AbstractC8195vw.l("WEB submit #", i92, " host=", b2, " pressed via=");
                                                    l2.append(str3);
                                                    l2.append(" navigated=");
                                                    l2.append(z4);
                                                    l2.append(" verdict=");
                                                    l2.append(AbstractC8232w42.r(i102));
                                                    W5.c(l2.toString());
                                                    a2 = c3507dB23.a();
                                                    if (AbstractC2396Xa2.p(a2)) {
                                                    }
                                                    String str192 = str4;
                                                    if (bb24 == null) {
                                                    }
                                                    if (s != null) {
                                                    }
                                                    C = AbstractC8195vw.C(c1464Ob2.a);
                                                    String str212 = c1464Ob2.b;
                                                    switch (C) {
                                                    }
                                                } else {
                                                    c1464Ob22 = !z2 ? !z ? !BT2.h(str16).equals(BT2.h(str15)) ? new C1464Ob2(5, AbstractC1564Pa2.p0(160, str16)) : new C1464Ob2(6) : new C1464Ob2(5, AbstractC1564Pa2.p0(160, str16)) : new C1464Ob2(2, AbstractC1564Pa2.p0(160, str16));
                                                    i3 = 3;
                                                    i4 = c1464Ob22.a;
                                                    if (i4 != 1) {
                                                        if (i4 == c1464Ob2.a) {
                                                        }
                                                        if (i4 != 2) {
                                                            xa2 = xa22;
                                                            c1464Ob2 = c1464Ob22;
                                                            bb24 = bb292;
                                                            str3 = str7;
                                                            enumC7579tT = enumC7579tT2;
                                                            j = j2;
                                                            c3507dB23 = c3507dB24;
                                                            str8 = str4;
                                                            elapsedRealtime = j10;
                                                            if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                                                            }
                                                        }
                                                        xa2 = xa22;
                                                        c1464Ob2 = c1464Ob22;
                                                        bb24 = bb292;
                                                        str3 = str7;
                                                        enumC7579tT = enumC7579tT2;
                                                        j = j2;
                                                        c3507dB23 = c3507dB24;
                                                        str8 = str4;
                                                        elapsedRealtime = j10;
                                                        if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                                                        }
                                                    }
                                                    c1464Ob2 = c1464Ob22;
                                                    bb24 = bb292;
                                                    str3 = str7;
                                                    j = j2;
                                                    c3507dB23 = c3507dB24;
                                                    File file22 = W5.a;
                                                    int i922 = c3507dB23.a;
                                                    String b22 = bb23.b();
                                                    if (MV0.i.get() <= j) {
                                                    }
                                                    int i1022 = c1464Ob2.a;
                                                    StringBuilder l22 = AbstractC8195vw.l("WEB submit #", i922, " host=", b22, " pressed via=");
                                                    l22.append(str3);
                                                    l22.append(" navigated=");
                                                    l22.append(z4);
                                                    l22.append(" verdict=");
                                                    l22.append(AbstractC8232w42.r(i1022));
                                                    W5.c(l22.toString());
                                                    a2 = c3507dB23.a();
                                                    if (AbstractC2396Xa2.p(a2)) {
                                                    }
                                                    String str1922 = str4;
                                                    if (bb24 == null) {
                                                    }
                                                    if (s != null) {
                                                    }
                                                    C = AbstractC8195vw.C(c1464Ob2.a);
                                                    String str2122 = c1464Ob2.b;
                                                    switch (C) {
                                                    }
                                                }
                                            }
                                            str7 = str3;
                                            c3507dB24 = c3507dB23;
                                            str4 = str8;
                                            i3 = 3;
                                            i4 = c1464Ob22.a;
                                            if (i4 != 1) {
                                            }
                                            c1464Ob2 = c1464Ob22;
                                            bb24 = bb292;
                                            str3 = str7;
                                            j = j2;
                                            c3507dB23 = c3507dB24;
                                            File file222 = W5.a;
                                            int i9222 = c3507dB23.a;
                                            String b222 = bb23.b();
                                            if (MV0.i.get() <= j) {
                                            }
                                            int i10222 = c1464Ob2.a;
                                            StringBuilder l222 = AbstractC8195vw.l("WEB submit #", i9222, " host=", b222, " pressed via=");
                                            l222.append(str3);
                                            l222.append(" navigated=");
                                            l222.append(z4);
                                            l222.append(" verdict=");
                                            l222.append(AbstractC8232w42.r(i10222));
                                            W5.c(l222.toString());
                                            a2 = c3507dB23.a();
                                            if (AbstractC2396Xa2.p(a2)) {
                                            }
                                            String str19222 = str4;
                                            if (bb24 == null) {
                                            }
                                            if (s != null) {
                                            }
                                            C = AbstractC8195vw.C(c1464Ob2.a);
                                            String str21222 = c1464Ob2.b;
                                            switch (C) {
                                            }
                                        }
                                    } else {
                                        xa22 = xa23;
                                    }
                                    z = true;
                                    String str152 = bb23.e;
                                    String d22 = BT2.d(str152);
                                    long j102 = j7;
                                    String str162 = bb292.e;
                                    String d32 = BT2.d(str162);
                                    it = AbstractC1568Pb2.b.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                        }
                                        enumC7579tT = enumC7579tT2;
                                    }
                                    str5 = (String) obj2;
                                    it2 = AbstractC1568Pb2.a.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                        }
                                        j = j2;
                                    }
                                    str6 = (String) obj3;
                                    if (str5 == null) {
                                    }
                                    if (str6 == null) {
                                    }
                                }
                            } else if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                            }
                        }
                    }
                }
                MV0 mv03 = MV0.a;
                long j11 = MV0.i.get();
                C7004rA0 c7004rA02 = C7004rA0.a;
                String c = AbstractC7582tT2.c(c3507dB22.a, bb22.c);
                xa2.Q = c3256cB2;
                xa2.R = bb22;
                xa2.S = c3507dB22;
                xa2.T = str2;
                xa2.U = c7004rA02;
                xa2.V = j11;
                xa2.a0 = 2;
                obj = MV0.j(mv03, c, xa2);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                bb23 = bb22;
                c7004rA0 = c7004rA02;
                c3507dB23 = c3507dB22;
                str3 = str2;
                j = j11;
                c7004rA0.getClass();
                a = C7004rA0.a((String) obj);
                if (a != null) {
                }
                if (a == null) {
                }
                if (optString != null) {
                }
                c3256cB2.getClass();
                return o(c3507dB23, str10);
            }
        }
        xa2 = new XA2(this, cs);
        obj = xa2.Y;
        enumC7579tT = EnumC7579tT.N;
        i = xa2.a0;
        String str82 = "";
        if (i != 0) {
        }
        MV0 mv032 = MV0.a;
        long j112 = MV0.i.get();
        C7004rA0 c7004rA022 = C7004rA0.a;
        String c2 = AbstractC7582tT2.c(c3507dB22.a, bb22.c);
        xa2.Q = c3256cB2;
        xa2.R = bb22;
        xa2.S = c3507dB22;
        xa2.T = str2;
        xa2.U = c7004rA022;
        xa2.V = j112;
        xa2.a0 = 2;
        obj = MV0.j(mv032, c2, xa2);
        if (obj != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(CS cs) {
        YA2 ya2;
        EnumC7579tT enumC7579tT;
        int i;
        BB2 bb2;
        MV0 mv0;
        Object i2;
        BB2 bb22;
        if (cs instanceof YA2) {
            ya2 = (YA2) cs;
            int i3 = ya2.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ya2.T = i3 - Integer.MIN_VALUE;
                Object obj = ya2.R;
                enumC7579tT = EnumC7579tT.N;
                i = ya2.T;
                if (i != 0) {
                    LX2.c(obj);
                    MV0 mv02 = MV0.a;
                    if (MV0.e() == null) {
                        return k();
                    }
                    ya2.T = 1;
                    obj = mv02.i(ya2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (i == 1) {
                    LX2.c(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bb22 = ya2.Q;
                        LX2.c(obj);
                        bb2 = (BB2) obj;
                        if (bb2 == null) {
                            bb2 = bb22;
                        }
                        if (bb2 == null) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Page abhi padh nahi paayi (load ho raha hai). Thodi der me dobara web_read karo.", false);
                            if (!AbstractC2396Xa2.p("unverified")) {
                                s.put("_reason", "unverified");
                            }
                            return s;
                        }
                        File file = W5.a;
                        StringBuilder q = AbstractC5894mj.q("WEB read host=", bb2.f.size(), bb2.b(), " els=", " frames=");
                        q.append(bb2.h);
                        W5.c(q.toString());
                        return AbstractC8195vw.s("success", "message", UG.N(bb2, ""), true);
                    }
                    BB2 bb23 = ya2.Q;
                    LX2.c(obj);
                    bb2 = bb23;
                    MV0 mv03 = MV0.a;
                    ya2.Q = bb2;
                    ya2.T = 3;
                    i2 = mv03.i(ya2);
                    if (i2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bb22 = bb2;
                    obj = i2;
                    bb2 = (BB2) obj;
                    if (bb2 == null) {
                    }
                    if (bb2 == null) {
                    }
                }
                bb2 = (BB2) obj;
                if (bb2 != null || TX2.b(bb2.d, "loading")) {
                    mv0 = MV0.a;
                    ya2.Q = bb2;
                    ya2.T = 2;
                    if (mv0.a(6000L, ya2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    MV0 mv032 = MV0.a;
                    ya2.Q = bb2;
                    ya2.T = 3;
                    i2 = mv032.i(ya2);
                    if (i2 == enumC7579tT) {
                    }
                }
                if (bb2 == null) {
                }
            }
        }
        ya2 = new YA2(this, cs);
        Object obj2 = ya2.R;
        enumC7579tT = EnumC7579tT.N;
        i = ya2.T;
        if (i != 0) {
        }
        bb2 = (BB2) obj2;
        if (bb2 != null) {
        }
        mv0 = MV0.a;
        ya2.Q = bb2;
        ya2.T = 2;
        if (mv0.a(6000L, ya2) == enumC7579tT) {
        }
        MV0 mv0322 = MV0.a;
        ya2.Q = bb2;
        ya2.T = 3;
        i2 = mv0322.i(ya2);
        if (i2 == enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(Integer num, CS cs) {
        ZA2 za2;
        int i;
        Object obj;
        C3507dB2 c3507dB2;
        BB2 bb2;
        int C;
        Object na2;
        JSONObject optJSONObject;
        Integer num2 = num;
        if (cs instanceof ZA2) {
            za2 = (ZA2) cs;
            int i2 = za2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                za2.V = i2 - Integer.MIN_VALUE;
                Object obj2 = za2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = za2.V;
                if (i != 0) {
                    LX2.c(obj2);
                    MV0 mv0 = MV0.a;
                    if (MV0.e() == null) {
                        return new MA2(k());
                    }
                    if (num2 == null) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kaunsa? web_read me jo #id diya tha wo number bhejo (id).", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return new MA2(s);
                    }
                    BB2 bb22 = MV0.h;
                    if (bb22 == null) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Pehle web_read karo, phir #id ke saath.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return new MA2(s2);
                    }
                    int intValue = num.intValue();
                    Iterator it = bb22.f.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (((C3507dB2) obj).a == intValue) {
                            break;
                        }
                    }
                    c3507dB2 = (C3507dB2) obj;
                    if (c3507dB2 == null) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "#" + num2 + " is page ke last read me nahi hai. web_read karke sahi #id lo.", false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s3.put("_reason", "not_found");
                        }
                        return new MA2(s3);
                    }
                    String i3 = AbstractC7582tT2.i("var f=find(" + num.intValue() + "," + AbstractC7582tT2.h(bb22.c) + ");if(!f.el)return {page:W.__mayaPage,why:f.why};return {page:W.__mayaPage,found:true,el:desc(f.el,true)};");
                    za2.Q = num2;
                    za2.R = bb22;
                    za2.S = c3507dB2;
                    za2.V = 1;
                    obj2 = MV0.j(mv0, i3, za2);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bb2 = bb22;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C3507dB2 c3507dB22 = za2.S;
                    bb2 = za2.R;
                    Integer num3 = za2.Q;
                    LX2.c(obj2);
                    c3507dB2 = c3507dB22;
                    num2 = num3;
                }
                JSONObject a = C7004rA0.a((String) obj2);
                C3507dB2 r = (a != null || (optJSONObject = a.optJSONObject("el")) == null) ? null : AbstractC8082vT2.r(optJSONObject);
                Set set = AbstractC4510hB2.a;
                String str = bb2.c;
                String optString = a == null ? a.optString("page") : null;
                C = AbstractC8195vw.C((optString == null && optString.length() != 0 && optString.equals(str)) ? r == null ? 3 : TX2.b(AbstractC4510hB2.d(r), AbstractC4510hB2.d(c3507dB2)) ? 1 : 4 : 2);
                if (C != 0) {
                    if (r != null) {
                        c3507dB2 = r;
                    }
                    na2 = new NA2(c3507dB2, bb2);
                } else if (C == 1) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", "Page badal gaya hai, purane #id ab kaam nahi karte. Pehle web_read karo.", false);
                    if (!AbstractC2396Xa2.p("stale")) {
                        s4.put("_reason", "stale");
                    }
                    na2 = new MA2(s4);
                } else if (C == 2) {
                    JSONObject s5 = AbstractC8195vw.s("success", "message", "#" + num2 + " ab page pe nahi hai. web_read karke dobara dekho.", false);
                    if (!AbstractC2396Xa2.p("stale")) {
                        s5.put("_reason", "stale");
                    }
                    na2 = new MA2(s5);
                } else {
                    if (C != 3) {
                        throw new RuntimeException();
                    }
                    JSONObject s6 = AbstractC8195vw.s("success", "message", "#" + num2 + " ki jagah ab kuch aur hai. web_read karke sahi #id lo.", false);
                    if (!AbstractC2396Xa2.p("stale")) {
                        s6.put("_reason", "stale");
                    }
                    na2 = new MA2(s6);
                }
                return na2;
            }
        }
        za2 = new ZA2(this, cs);
        Object obj22 = za2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = za2.V;
        if (i != 0) {
        }
        JSONObject a2 = C7004rA0.a((String) obj22);
        if (a2 != null) {
        }
        Set set2 = AbstractC4510hB2.a;
        String str2 = bb2.c;
        if (a2 == null) {
        }
        C = AbstractC8195vw.C((optString == null && optString.length() != 0 && optString.equals(str2)) ? r == null ? 3 : TX2.b(AbstractC4510hB2.d(r), AbstractC4510hB2.d(c3507dB2)) ? 1 : 4 : 2);
        if (C != 0) {
        }
        return na2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(BB2 bb2, C3507dB2 c3507dB2, CS cs) {
        C2755aB2 c2755aB2;
        int i;
        String a;
        if (cs instanceof C2755aB2) {
            c2755aB2 = (C2755aB2) cs;
            int i2 = c2755aB2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2755aB2.T = i2 - Integer.MIN_VALUE;
                Object obj = c2755aB2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2755aB2.T;
                if (i != 0) {
                    LX2.c(obj);
                    MV0 mv0 = MV0.a;
                    int i3 = c3507dB2.a;
                    String str = bb2.c;
                    C1589Ph.a.a();
                    String format = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(AbstractC5216k03.j(C1589Ph.c().m) & 16777215)}, 1));
                    String h = AbstractC7582tT2.h(str);
                    String h2 = AbstractC7582tT2.h(format);
                    StringBuilder l = AbstractC8195vw.l("var f=find(", i3, ",", h, ");if(!f.el)return {ok:false,why:f.why};var el=f.el;if(W.__mayaHl&&W.__mayaHl!==el){try{W.__mayaHl.style.outline=W.__mayaHlWas||'';}catch(e){}}if(W.__mayaHl!==el){W.__mayaHlWas=el.style.outline;W.__mayaHl=el;}try{el.scrollIntoView({block:'center'});}catch(e){}el.style.outline='3px solid '+");
                    l.append(h2);
                    l.append(";el.style.outlineOffset='2px';try{el.focus();}catch(e){}return {ok:true};");
                    String i4 = AbstractC7582tT2.i(l.toString());
                    c2755aB2.Q = c3507dB2;
                    c2755aB2.T = 1;
                    if (MV0.j(mv0, i4, c2755aB2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c3507dB2 = c2755aB2.Q;
                    LX2.c(obj);
                }
                M92 m92 = MV0.d;
                a = c3507dB2.a();
                if (AbstractC2396Xa2.p(a)) {
                    a = "#" + c3507dB2.a;
                }
                C7088rV0 c7088rV0 = new C7088rV0(a);
                m92.getClass();
                m92.j(null, c7088rV0);
                return C0589Fq2.a;
            }
        }
        c2755aB2 = new C2755aB2(this, cs);
        Object obj2 = c2755aB2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2755aB2.T;
        if (i != 0) {
        }
        M92 m922 = MV0.d;
        a = c3507dB2.a();
        if (AbstractC2396Xa2.p(a)) {
        }
        C7088rV0 c7088rV02 = new C7088rV0(a);
        m922.getClass();
        m922.j(null, c7088rV02);
        return C0589Fq2.a;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002d. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x016a A[PHI: r1
      0x016a: PHI (r1v19 java.lang.Object) = (r1v18 java.lang.Object), (r1v1 java.lang.Object) binds: [B:36:0x0167, B:31:0x005d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0169 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(Integer num, boolean z, CS cs) {
        C3006bB2 c3006bB2;
        boolean z2;
        Object r;
        C3256cB2 c3256cB2;
        OA2 oa2;
        boolean z3;
        C3507dB2 c3507dB2;
        BB2 bb2;
        C3507dB2 c3507dB22;
        String str;
        String str2;
        String str3;
        String sb;
        BB2 bb22;
        C3507dB2 c3507dB23;
        int i;
        String str4;
        EnumC7579tT enumC7579tT;
        C3507dB2 c3507dB24;
        BB2 bb23;
        C3507dB2 c3507dB25;
        C3256cB2 c3256cB22;
        boolean p;
        if (cs instanceof C3006bB2) {
            c3006bB2 = (C3006bB2) cs;
            int i2 = c3006bB2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3006bB2.X = i2 - Integer.MIN_VALUE;
                Object obj = c3006bB2.V;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                String str5 = "";
                String str6 = "message";
                String str7 = "success";
                switch (c3006bB2.X) {
                    case 0:
                        LX2.c(obj);
                        c3006bB2.Q = this;
                        z2 = z;
                        c3006bB2.T = z2;
                        c3006bB2.X = 1;
                        r = r(num, c3006bB2);
                        if (r == enumC7579tT2) {
                            return enumC7579tT2;
                        }
                        c3256cB2 = this;
                        oa2 = (OA2) r;
                        if (!(oa2 instanceof MA2)) {
                            return ((MA2) oa2).a;
                        }
                        MV0 mv0 = MV0.a;
                        c3006bB2.Q = c3256cB2;
                        C3507dB2 c3507dB26 = ((NA2) oa2).b;
                        c3006bB2.R = c3507dB26;
                        c3006bB2.T = z2;
                        c3006bB2.X = 2;
                        Object i3 = mv0.i(c3006bB2);
                        if (i3 == enumC7579tT2) {
                            return enumC7579tT2;
                        }
                        z3 = z2;
                        obj = i3;
                        c3507dB2 = c3507dB26;
                        bb2 = (BB2) obj;
                        if (bb2 != null) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Page abhi padh nahi paayi. web_read karo.", false);
                            if (!AbstractC2396Xa2.p("unverified")) {
                                s.put("_reason", "unverified");
                            }
                            return s;
                        }
                        int i4 = c3507dB2.a;
                        Iterator it = bb2.f.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                c3507dB22 = it.next();
                                if (((C3507dB2) c3507dB22).a == i4) {
                                }
                            } else {
                                c3507dB22 = 0;
                            }
                        }
                        C3507dB2 c3507dB27 = c3507dB22;
                        if (c3507dB27 == null) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC5894mj.m(new StringBuilder("#"), c3507dB2.a, " ab page pe nahi hai. web_read karo."), false);
                            if (!AbstractC2396Xa2.p("stale")) {
                                s2.put("_reason", "stale");
                            }
                            return s2;
                        }
                        C2857ab0 a = AbstractC3108bb0.a(c3507dB27, bb2);
                        if (a.a == 3) {
                            c3256cB2.getClass();
                            return i();
                        }
                        if (!a.a()) {
                            MV0 mv02 = MV0.a;
                            Context context = c3256cB2.a;
                            c3006bB2.Q = c3256cB2;
                            c3006bB2.R = bb2;
                            c3006bB2.S = c3507dB27;
                            c3006bB2.X = 3;
                            if (mv02.c(context, c3006bB2) == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                            bb23 = bb2;
                            c3507dB25 = c3507dB27;
                            c3256cB22 = c3256cB2;
                            c3006bB2.Q = null;
                            c3006bB2.R = null;
                            c3006bB2.S = null;
                            c3006bB2.X = 4;
                            obj = c3256cB22.m(bb23, c3507dB25, c3006bB2);
                            return obj != enumC7579tT2 ? enumC7579tT2 : obj;
                        }
                        if (!a.b) {
                            c3006bB2.Q = null;
                            c3006bB2.R = null;
                            c3006bB2.X = 5;
                            obj = c3256cB2.n(bb2, c3507dB27, "cod", c3006bB2);
                            return obj == enumC7579tT2 ? enumC7579tT2 : obj;
                        }
                        StringBuilder sb2 = new StringBuilder("Site: ");
                        sb2.append(bb2.b());
                        sb2.append("\nButton: \"");
                        String a2 = c3507dB27.a();
                        boolean p2 = AbstractC2396Xa2.p(a2);
                        int i5 = c3507dB27.a;
                        if (p2) {
                            a2 = AbstractC4244g8.j("#", i5);
                        }
                        sb2.append(UG.S(a2));
                        sb2.append("\"\n");
                        ArrayList<C3507dB2> a3 = bb2.a(c3507dB27);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (C3507dB2 c3507dB28 : a3) {
                            String a4 = c3507dB28.a();
                            String str8 = str5;
                            if (AbstractC2396Xa2.p(a4)) {
                                StringBuilder sb3 = new StringBuilder("#");
                                str4 = str6;
                                sb3.append(c3507dB28.a);
                                a4 = sb3.toString();
                            } else {
                                str4 = str6;
                            }
                            String S = UG.S(a4);
                            int C = AbstractC8195vw.C(c3507dB28.c());
                            String str9 = str7;
                            if (C != 1) {
                                enumC7579tT = enumC7579tT2;
                                boolean z4 = c3507dB28.o;
                                c3507dB24 = c3507dB27;
                                if (C != 2) {
                                    boolean z5 = c3507dB28.m;
                                    String str10 = c3507dB28.l;
                                    if (z5 || (!AbstractC2396Xa2.p(str10))) {
                                        C4608ha0 c4608ha0 = C4608ha0.a;
                                        if (C4608ha0.b(c3507dB28, a3) != null) {
                                            arrayList.add(S + ": aapne bhara");
                                        } else if (C4608ha0.c(c3507dB28)) {
                                            arrayList.add(S + ": bhara hua (chhupa)");
                                        } else {
                                            arrayList.add(S + ": " + UG.S(AbstractC1564Pa2.p0(80, str10)));
                                        }
                                    } else if (z4) {
                                        arrayList2.add(S);
                                    }
                                } else if (c3507dB28.e()) {
                                    String str11 = (String) SK.N(c3507dB28.x, c3507dB28.w);
                                    if (str11 == null) {
                                        str11 = str8;
                                    }
                                    arrayList.add(S + ": " + UG.S(AbstractC1564Pa2.p0(80, str11)));
                                } else if (z4) {
                                    arrayList2.add(S);
                                }
                            } else {
                                enumC7579tT = enumC7579tT2;
                                c3507dB24 = c3507dB27;
                                if (TX2.b(c3507dB28.n, Boolean.TRUE)) {
                                    arrayList.add("[x] " + S);
                                }
                            }
                            c3507dB27 = c3507dB24;
                            str5 = str8;
                            str6 = str4;
                            str7 = str9;
                            enumC7579tT2 = enumC7579tT;
                        }
                        EnumC7579tT enumC7579tT3 = enumC7579tT2;
                        C3507dB2 c3507dB29 = c3507dB27;
                        str = str5;
                        str2 = str6;
                        str3 = str7;
                        sb2.append("Bhara hua:");
                        if (arrayList.isEmpty()) {
                            sb2.append(" kuch nahi");
                        } else {
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                String str12 = (String) it2.next();
                                sb2.append("\n- ");
                                sb2.append(str12);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            sb2.append("\nKhaali (zaroori): ");
                            sb2.append(SK.R(arrayList2, ", ", null, null, null, 62));
                        }
                        sb = sb2.toString();
                        StringBuilder q = AbstractC5894mj.q("web:", i5, bb2.b(), "#", "@");
                        q.append(bb2.c);
                        String sb4 = q.toString();
                        if (z3 && JT1.b(sb4, sb)) {
                            MV0.d.i(null);
                            c3006bB2.Q = null;
                            c3006bB2.R = null;
                            c3006bB2.X = 6;
                            obj = c3256cB2.n(bb2, c3507dB29, "confirmed", c3006bB2);
                            return obj == enumC7579tT3 ? enumC7579tT3 : obj;
                        }
                        int i6 = (z3 && JT1.a(sb4, sb)) ? 1 : 0;
                        JT1.e(JT1.a, sb4, sb);
                        MV0 mv03 = MV0.a;
                        Context context2 = c3256cB2.a;
                        c3006bB2.Q = bb2;
                        c3006bB2.R = c3507dB29;
                        c3006bB2.S = sb;
                        c3006bB2.T = z3;
                        c3006bB2.U = i6;
                        c3006bB2.X = 7;
                        if (mv03.c(context2, c3006bB2) == enumC7579tT3) {
                            return enumC7579tT3;
                        }
                        bb22 = bb2;
                        c3507dB23 = c3507dB29;
                        i = i6;
                        M92 m92 = MV0.d;
                        String a5 = c3507dB23.a();
                        p = AbstractC2396Xa2.p(a5);
                        int i7 = c3507dB23.a;
                        if (p) {
                            a5 = AbstractC4244g8.j("#", i7);
                        }
                        C6839qV0 c6839qV0 = new C6839qV0(a5);
                        m92.getClass();
                        m92.j(null, c6839qV0);
                        File file = W5.a;
                        String b = bb22.b();
                        boolean z6 = i == 0;
                        StringBuilder l = AbstractC8195vw.l("WEB submit #", i7, " host=", b, " STAGED confirmed_arg=");
                        l.append(z3);
                        l.append(" waiting=");
                        l.append(z6);
                        W5.c(l.toString());
                        return AbstractC8195vw.s(str3, str2, AbstractC3830eU.k("CONFIRM_REQUIRED - abhi kuch dabaya NAHI hai. Ye hoga:\n\n", sb, "\n\nYe user ko sunao (PROTECTED aur password ki value kabhi mat bolna) aur poochho \"daba dun?\". Saaf 'haan' ke baad wahi tool dobara call karo - same id ke saath aur confirmed=true.", i == 0 ? " (User ne abhi kuch bola nahi hai - pehle unki haan suno.)" : z3 ? " (Page badal gaya ya ye pehli call thi - is preview pe nayi haan chahiye.)" : str), true);
                    case 1:
                        boolean z7 = c3006bB2.T;
                        c3256cB2 = (C3256cB2) c3006bB2.Q;
                        LX2.c(obj);
                        r = obj;
                        z2 = z7;
                        oa2 = (OA2) r;
                        if (!(oa2 instanceof MA2)) {
                        }
                        break;
                    case 2:
                        z3 = c3006bB2.T;
                        C3507dB2 c3507dB210 = (C3507dB2) c3006bB2.R;
                        C3256cB2 c3256cB23 = (C3256cB2) c3006bB2.Q;
                        LX2.c(obj);
                        c3507dB2 = c3507dB210;
                        c3256cB2 = c3256cB23;
                        bb2 = (BB2) obj;
                        if (bb2 != null) {
                        }
                        break;
                    case 3:
                        c3507dB25 = (C3507dB2) c3006bB2.S;
                        bb23 = (BB2) c3006bB2.R;
                        c3256cB22 = (C3256cB2) c3006bB2.Q;
                        LX2.c(obj);
                        c3006bB2.Q = null;
                        c3006bB2.R = null;
                        c3006bB2.S = null;
                        c3006bB2.X = 4;
                        obj = c3256cB22.m(bb23, c3507dB25, c3006bB2);
                        if (obj != enumC7579tT2) {
                        }
                        break;
                    case 4:
                        LX2.c(obj);
                    case 5:
                        LX2.c(obj);
                    case 6:
                        LX2.c(obj);
                    case 7:
                        i = c3006bB2.U;
                        z3 = c3006bB2.T;
                        sb = (String) c3006bB2.S;
                        c3507dB23 = (C3507dB2) c3006bB2.R;
                        bb22 = (BB2) c3006bB2.Q;
                        LX2.c(obj);
                        str = "";
                        str2 = "message";
                        str3 = "success";
                        M92 m922 = MV0.d;
                        String a52 = c3507dB23.a();
                        p = AbstractC2396Xa2.p(a52);
                        int i72 = c3507dB23.a;
                        if (p) {
                        }
                        C6839qV0 c6839qV02 = new C6839qV0(a52);
                        m922.getClass();
                        m922.j(null, c6839qV02);
                        File file2 = W5.a;
                        String b2 = bb22.b();
                        if (i == 0) {
                        }
                        StringBuilder l2 = AbstractC8195vw.l("WEB submit #", i72, " host=", b2, " STAGED confirmed_arg=");
                        l2.append(z3);
                        l2.append(" waiting=");
                        l2.append(z6);
                        W5.c(l2.toString());
                        return AbstractC8195vw.s(str3, str2, AbstractC3830eU.k("CONFIRM_REQUIRED - abhi kuch dabaya NAHI hai. Ye hoga:\n\n", sb, "\n\nYe user ko sunao (PROTECTED aur password ki value kabhi mat bolna) aur poochho \"daba dun?\". Saaf 'haan' ke baad wahi tool dobara call karo - same id ke saath aur confirmed=true.", i == 0 ? " (User ne abhi kuch bola nahi hai - pehle unki haan suno.)" : z3 ? " (Page badal gaya ya ye pehli call thi - is preview pe nayi haan chahiye.)" : str), true);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c3006bB2 = new C3006bB2(this, cs);
        Object obj2 = c3006bB2.V;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        String str52 = "";
        String str62 = "message";
        String str72 = "success";
        switch (c3006bB2.X) {
        }
    }
}
