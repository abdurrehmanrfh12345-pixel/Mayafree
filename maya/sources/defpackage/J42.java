package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.MayaApplication;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class J42 {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r10v2, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(CS cs, Context context, String str) {
        E42 e42;
        EnumC7579tT enumC7579tT;
        int i;
        J42 j42;
        Object c;
        C7482t42 c7482t42;
        Integer num;
        String str2;
        if (cs instanceof E42) {
            e42 = (E42) cs;
            int i2 = e42.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e42.V = i2 - Integer.MIN_VALUE;
                Object obj = e42.T;
                enumC7579tT = EnumC7579tT.N;
                i = e42.V;
                if (i != 0) {
                    LX2.c(obj);
                    try {
                        C3479d42.a.g(context);
                    } catch (Throwable unused) {
                    }
                    ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                    e42.Q = this;
                    e42.R = context;
                    e42.S = str;
                    e42.V = 1;
                    obj = AbstractC6067nP2.e(4000L, abstractC8122vd2, e42);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    j42 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c7482t42 = (C7482t42) e42.R;
                        str = (String) e42.Q;
                        LX2.c(obj);
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        List list = S42.a;
                        num = c7482t42 == null ? c7482t42.d : null;
                        Boolean valueOf = c7482t42 != null ? Boolean.valueOf(c7482t42.i) : null;
                        String j = S42.j(str);
                        if (num != null || valueOf == null) {
                            str2 = "Board aate hi dikhega kaun si goti kiski hai.";
                        } else {
                            str2 = AbstractC3830eU.k("Boss ki goti ", S42.a(num.intValue()), " hai. ", valueOf.booleanValue() ? "Pehle Boss phenkenge." : AbstractC1815Rl1.g("Pehle ", j, " phenkenge."));
                        }
                        StringBuilder h = AbstractC8232w42.h(j, " ke saath saanp-seedhi shuru. ", str2, " ", !booleanValue ? "Board screen pe hai. " : "");
                        h.append("Boss ka dice snakes_roll se; 'tu meri jagah phenk de' pe snakes_roll by_maya=true. Jo tum bologi wo sirf Boss ke phone pe hai, dost tak nahi jaata. Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
                        return AbstractC8195vw.s("success", "message", h.toString(), true);
                    }
                    str = e42.S;
                    context = (Context) e42.R;
                    j42 = (J42) e42.Q;
                    LX2.c(obj);
                }
                C7482t42 c7482t422 = (C7482t42) obj;
                e42.Q = str;
                e42.R = c7482t422;
                e42.S = null;
                e42.V = 2;
                c = j42.c(e42, context, "play_room");
                if (c != enumC7579tT) {
                    return enumC7579tT;
                }
                c7482t42 = c7482t422;
                obj = c;
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                List list2 = S42.a;
                if (c7482t42 == null) {
                }
                if (c7482t42 != null) {
                }
                String j2 = S42.j(str);
                if (num != null) {
                }
                str2 = "Board aate hi dikhega kaun si goti kiski hai.";
                StringBuilder h2 = AbstractC8232w42.h(j2, " ke saath saanp-seedhi shuru. ", str2, " ", !booleanValue2 ? "Board screen pe hai. " : "");
                h2.append("Boss ka dice snakes_roll se; 'tu meri jagah phenk de' pe snakes_roll by_maya=true. Jo tum bologi wo sirf Boss ke phone pe hai, dost tak nahi jaata. Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
                return AbstractC8195vw.s("success", "message", h2.toString(), true);
            }
        }
        e42 = new E42(this, cs);
        Object obj2 = e42.T;
        enumC7579tT = EnumC7579tT.N;
        i = e42.V;
        if (i != 0) {
        }
        C7482t42 c7482t4222 = (C7482t42) obj2;
        e42.Q = str;
        e42.R = c7482t4222;
        e42.S = null;
        e42.V = 2;
        c = j42.c(e42, context, "play_room");
        if (c != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(boolean z, CS cs) {
        H42 h42;
        int i;
        C3299cM1 c3299cM1;
        ZZ2 zz2;
        ArrayList l;
        JSONObject s;
        if (cs instanceof H42) {
            h42 = (H42) cs;
            int i2 = h42.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                h42.T = i2 - Integer.MIN_VALUE;
                Object obj = h42.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = h42.T;
                if (i != 0) {
                    LX2.c(obj);
                    Context context = MayaApplication.N;
                    Context context2 = MayaApplication.N;
                    if (z && context2 != null && (c3299cM1 = (C3299cM1) C0204By1.Y.n(context2).i.N.getValue()) != null && c3299cM1.c()) {
                        if (c3299cM1.h == EnumC3550dM1.P) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "Ye random match hai (anjaan khiladi ke saath): isme tum Boss ki jagah nahi chal sakti aur chaal bhi nahi bata sakti, ye fair nahi hoga. Kuch nahi chala. Boss se bas itna kaho: \"random match me main tere liye nahi chal sakti, ye fair nahi hoga\". Boss khud chalein.", false);
                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                s2.put("_reason", "blocked_by_policy");
                            }
                            return s2;
                        }
                    }
                    C3479d42 c3479d42 = C3479d42.a;
                    h42.Q = z;
                    h42.T = 1;
                    obj = c3479d42.h(z, true, h42);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = h42.Q;
                    LX2.c(obj);
                }
                S32 s32 = (S32) obj;
                C3479d42 c3479d422 = C3479d42.a;
                C7482t42 c7482t42 = (C7482t42) C3479d42.f.getValue();
                zz2 = s32.a;
                if (zz2 != null) {
                    C3857ea2 c3857ea2 = s32.b.g;
                    if (c7482t42 != null) {
                        l = C3479d42.j(c7482t42);
                    } else {
                        N32 n32 = N32.a;
                        l = N32.l(c3857ea2.j.a);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(z ? "Tumne Boss ki jagah dice phenka (server ne nikala, dost ko dikhega ki tumne phenka): " : "Boss ka dice (server ne nikala): ");
                    sb.append(c3857ea2.b + " aaya. " + S42.f(c3857ea2) + ". ");
                    sb.append(c3857ea2.i ? S42.c(c3857ea2.a, l) : S42.g(c3857ea2, l));
                    sb.append(' ');
                    sb.append(S42.l(c3857ea2.j, l));
                    sb.append(" Ek chhoti line bolo; jo tum bologi wo sirf Boss ke phone pe hai, dost ko nahi jaata. Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
                    return AbstractC8195vw.s("success", "message", sb.toString(), true);
                }
                if (zz2 instanceof Q32) {
                    Q32 q32 = (Q32) zz2;
                    int C = AbstractC8195vw.C(q32.a);
                    if (C != 0) {
                        if (C == 6) {
                            s = AbstractC8195vw.s("success", "message", "Ye rated game hai: isme tum Boss ki jagah nahi phenk sakti. Boss khud phenkein.", false);
                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                s.put("_reason", "blocked_by_policy");
                            }
                        } else if (C != 2) {
                            if (C != 3) {
                                s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye dice nahi phenka ja saka (", YK1.i(q32.a).toLowerCase(Locale.ROOT), ")."), false);
                                if (!AbstractC2396Xa2.p("error")) {
                                    s.put("_reason", "error");
                                }
                            } else {
                                s = AbstractC8195vw.s("success", "message", "Abhi Boss ki baari nahi: dost apne phone pe phenkenge.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s.put("_reason", "needs_input");
                                }
                            }
                        }
                    }
                    s = AbstractC8195vw.s("success", "message", "Dost wali game khatam ho chuki.", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s.put("_reason", "nothing_to_do");
                    }
                } else if (zz2.equals(P32.a)) {
                    s = AbstractC8195vw.s("success", "message", "Games server se connection nahi hai: dice nahi phenka.", false);
                    if (!AbstractC2396Xa2.p("unreachable")) {
                        s.put("_reason", "unreachable");
                    }
                } else if (zz2.equals(P32.c)) {
                    s = AbstractC8195vw.s("success", "message", "Dice bheja par server ka jawab nahi aaya: gaya ya nahi, board pe dikhega. Dobara mat phenkna jab tak board na hile.", false);
                    if (!AbstractC2396Xa2.p("unverified")) {
                        s.put("_reason", "unverified");
                    }
                } else if (zz2.equals(P32.b)) {
                    s = AbstractC8195vw.s("success", "message", "Server ne is baari ka dice pehle hi nikal diya tha par phone tak number nahi pahuncha. Thoda ruko, phir board dekho.", false);
                    if (!AbstractC2396Xa2.p("unverified")) {
                        s.put("_reason", "unverified");
                    }
                } else {
                    if (!(zz2 instanceof R32)) {
                        throw new RuntimeException();
                    }
                    s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Server ne mana kiya (", ((R32) zz2).a, ")."), false);
                    if (!AbstractC2396Xa2.p("error")) {
                        s.put("_reason", "error");
                    }
                }
                return s;
            }
        }
        h42 = new H42(this, cs);
        Object obj2 = h42.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = h42.T;
        if (i != 0) {
        }
        S32 s322 = (S32) obj2;
        C3479d42 c3479d4222 = C3479d42.a;
        C7482t42 c7482t422 = (C7482t42) C3479d42.f.getValue();
        zz2 = s322.a;
        if (zz2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a2 -> B:10:0x00a5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(CS cs, Context context, String str) {
        I42 i42;
        int i;
        C1310Mp0 c1310Mp0;
        String str2;
        int i2;
        int i3;
        if (cs instanceof I42) {
            i42 = (I42) cs;
            int i4 = i42.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                i42.W = i4 - Integer.MIN_VALUE;
                Object obj = i42.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = i42.W;
                if (i != 0) {
                    LX2.c(obj);
                    if (TX2.b(str, "snakes")) {
                        M92 m92 = N32.o;
                        m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
                    }
                    C1310Mp0 c1310Mp02 = MainActivity.k0;
                    if (MainActivity.l0 && TX2.b(MainActivity.o0, str)) {
                        return Boolean.TRUE;
                    }
                    if (MainActivity.l0) {
                        MainActivity.m0.i(str);
                    } else {
                        try {
                            Intent intent = new Intent(context, (Class<?>) MainActivity.class);
                            intent.addFlags(805306368);
                            intent.putExtra("open_route", str);
                            context.startActivity(intent);
                        } catch (Throwable unused) {
                        }
                    }
                    c1310Mp0 = c1310Mp02;
                    str2 = str;
                    i2 = 30;
                    i3 = 0;
                    if (i3 < i2) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = i42.T;
                    i2 = i42.S;
                    c1310Mp0 = i42.R;
                    String str3 = i42.Q;
                    LX2.c(obj);
                    str2 = str3;
                    c1310Mp0.getClass();
                    if (!MainActivity.l0 && TX2.b(MainActivity.o0, str2)) {
                        return Boolean.TRUE;
                    }
                    i3++;
                    if (i3 < i2) {
                        i42.Q = str2;
                        i42.R = c1310Mp0;
                        i42.S = i2;
                        i42.T = i3;
                        i42.W = 1;
                        if (AbstractC4040fJ2.d(100L, i42) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1310Mp0.getClass();
                        if (!MainActivity.l0) {
                        }
                        i3++;
                        if (i3 < i2) {
                            return Boolean.FALSE;
                        }
                    }
                }
            }
        }
        i42 = new I42(this, cs);
        Object obj2 = i42.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = i42.W;
        if (i != 0) {
        }
    }
}
