package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: Hm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0779Hm0 implements OT, InterfaceC3970f20, InterfaceC4221g20, InterfaceC0685Go2 {
    public static C0779Hm0 N;

    public static final int b(int i) {
        return (i & 2) != 0 ? i | 64 : i;
    }

    public static String e(IE2 ie2) {
        String R = SK.R(ie2.g, ",", null, null, C4514hC2.d0, 30);
        float f = ie2.e;
        return SK.R(TK.m("1", ie2.a ? "1" : "0", String.valueOf(ie2.b), String.valueOf(ie2.c), String.valueOf(ie2.d), Float.isNaN(f) ? "-" : String.valueOf(f), String.valueOf(ie2.f), R), ";", null, null, null, 62);
    }

    public static boolean k(String str) {
        String obj = AbstractC1564Pa2.s0(AbstractC1564Pa2.X("~", AbstractC1564Pa2.s0(str).toString())).toString();
        if (obj.length() == 0) {
            return false;
        }
        int length = obj.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = obj.charAt(i2);
            if (Character.isDigit(charAt)) {
                i++;
            } else if (charAt != '+' && charAt != '-' && charAt != ' ' && charAt != '(' && charAt != ')' && charAt != '.') {
                return false;
            }
        }
        return i >= 7;
    }

    public static EnumC0831Hz0 l(String str) {
        Object obj;
        C2980b50 c2980b50 = EnumC0831Hz0.Y;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                obj = null;
                break;
            }
            obj = j.next();
            EnumC0831Hz0 enumC0831Hz0 = (EnumC0831Hz0) obj;
            if (enumC0831Hz0.N.length() > 0 && TX2.b(enumC0831Hz0.N, str)) {
                break;
            }
        }
        return (EnumC0831Hz0) obj;
    }

    public static String m(String str, String str2) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        return (obj.length() == 0 || AbstractC1564Pa2.x(obj, str2, true) || AbstractC1564Pa2.x(obj, "माया", false)) ? "ek contact" : k(obj) ? "ek anjaan number" : obj;
    }

    public static String n(String str, String str2) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            String str3 = (String) obj;
            if (!AbstractC1564Pa2.x(str3, str2, true) && !AbstractC1564Pa2.x(str3, "माया", false)) {
                arrayList.add(obj);
            }
        }
        return AbstractC1564Pa2.s0(SK.R(arrayList, " ", null, null, null, 62)).toString();
    }

    public static long p() {
        return TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00fe, code lost:
    
        if (r1 == null) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r0v2, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(CS cs, Context context, String str) {
        C8810yO0 c8810yO0;
        EnumC7579tT enumC7579tT;
        int i;
        String str2;
        Object L;
        String str3;
        C3306cO0 c3306cO0;
        String str4;
        String str5;
        Context context2 = context;
        if (cs instanceof C8810yO0) {
            c8810yO0 = (C8810yO0) cs;
            int i2 = c8810yO0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8810yO0.U = i2 - Integer.MIN_VALUE;
                Object obj = c8810yO0.S;
                enumC7579tT = EnumC7579tT.N;
                i = c8810yO0.U;
                if (i != 0) {
                    LX2.c(obj);
                    try {
                        KN0.a.f(context2);
                    } catch (Throwable unused) {
                    }
                    ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                    c8810yO0.Q = context2;
                    str2 = str;
                    c8810yO0.R = str2;
                    c8810yO0.U = 1;
                    obj = AbstractC6067nP2.e(4000L, abstractC8122vd2, c8810yO0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c3306cO0 = (C3306cO0) c8810yO0.R;
                        str3 = (String) c8810yO0.Q;
                        LX2.c(obj);
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        if (c3306cO0 != null) {
                            int i3 = c3306cO0.d;
                            int i4 = i3 < 0 ? 0 : i3;
                            C8060vO0 c8060vO0 = c3306cO0.h;
                            int ordinal = c8060vO0.c(i4).ordinal();
                            String str6 = "laal";
                            if (ordinal == 0) {
                                str5 = "laal";
                            } else if (ordinal == 1) {
                                str5 = "hari";
                            } else if (ordinal == 2) {
                                str5 = "peeli";
                            } else {
                                if (ordinal != 3) {
                                    throw new RuntimeException();
                                }
                                str5 = "neeli";
                            }
                            int ordinal2 = c8060vO0.c(i3 == 0 ? 1 : 0).ordinal();
                            if (ordinal2 != 0) {
                                if (ordinal2 == 1) {
                                    str6 = "hari";
                                } else if (ordinal2 == 2) {
                                    str6 = "peeli";
                                } else {
                                    if (ordinal2 != 3) {
                                        throw new RuntimeException();
                                    }
                                    str6 = "neeli";
                                }
                            }
                            str4 = AbstractC5894mj.k(str6, ". ", c3306cO0.j ? "Pehli baari Boss ki: dice phenkna hai (ludo_roll)." : AbstractC1815Rl1.g("Pehli baari ", str3, " ki."), AbstractC8195vw.o("Boss ", str5, " hain, ", str3, " "));
                        }
                        str4 = "Board aate hi dikhega kaun sa rang kiska hai.";
                        StringBuilder h = AbstractC8232w42.h(str3, " ke saath Ludo shuru. ", str4, " ", !booleanValue ? "Board screen pe hai. " : "");
                        h.append("Boss ka dice ludo_roll se, goti ludo_move se, 'tu chal de' pe ludo_play_for_me. Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. ");
                        return AbstractC8195vw.s("success", "message", h.toString(), true);
                    }
                    String str7 = (String) c8810yO0.R;
                    Context context3 = (Context) c8810yO0.Q;
                    LX2.c(obj);
                    str2 = str7;
                    context2 = context3;
                }
                C3306cO0 c3306cO02 = (C3306cO0) obj;
                q13 q13Var = q13.V;
                c8810yO0.Q = str2;
                c8810yO0.R = c3306cO02;
                c8810yO0.U = 2;
                L = q13Var.L(context2, c8810yO0);
                if (L != enumC7579tT) {
                    return enumC7579tT;
                }
                str3 = str2;
                c3306cO0 = c3306cO02;
                obj = L;
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                if (c3306cO0 != null) {
                }
                str4 = "Board aate hi dikhega kaun sa rang kiska hai.";
                StringBuilder h2 = AbstractC8232w42.h(str3, " ke saath Ludo shuru. ", str4, " ", !booleanValue2 ? "Board screen pe hai. " : "");
                h2.append("Boss ka dice ludo_roll se, goti ludo_move se, 'tu chal de' pe ludo_play_for_me. Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. ");
                return AbstractC8195vw.s("success", "message", h2.toString(), true);
            }
        }
        c8810yO0 = new C8810yO0(this, cs);
        Object obj2 = c8810yO0.S;
        enumC7579tT = EnumC7579tT.N;
        i = c8810yO0.U;
        if (i != 0) {
        }
        C3306cO0 c3306cO022 = (C3306cO0) obj2;
        q13 q13Var2 = q13.V;
        c8810yO0.Q = str2;
        c8810yO0.R = c3306cO022;
        c8810yO0.U = 2;
        L = q13Var2.L(context2, c8810yO0);
        if (L != enumC7579tT) {
        }
    }

    @Override // defpackage.InterfaceC0685Go2
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.InterfaceC3970f20
    public int c(Context context, String str) {
        return C4472h20.a(context, str);
    }

    @Override // defpackage.InterfaceC3970f20
    public int d(Context context, String str, boolean z) {
        return C4472h20.d(context, str, z);
    }

    public C4911in1 f(Context context) {
        C4911in1 c4911in1 = C4911in1.h;
        if (c4911in1 == null) {
            synchronized (this) {
                c4911in1 = C4911in1.h;
                if (c4911in1 == null) {
                    c4911in1 = new C4911in1(context.getApplicationContext());
                    C4911in1.h = c4911in1;
                }
            }
        }
        return c4911in1;
    }

    public C3455cz1 g(Context context) {
        C3455cz1 c3455cz1 = C3455cz1.g;
        if (c3455cz1 == null) {
            synchronized (this) {
                c3455cz1 = C3455cz1.g;
                if (c3455cz1 == null) {
                    c3455cz1 = new C3455cz1(context.getApplicationContext(), 0);
                    C3455cz1.g = c3455cz1;
                }
            }
        }
        return c3455cz1;
    }

    @Override // defpackage.InterfaceC4221g20
    public H10 h(Context context, String str, InterfaceC3970f20 interfaceC3970f20) {
        H10 h10 = new H10();
        int c = interfaceC3970f20.c(context, str);
        h10.a = c;
        if (c != 0) {
            h10.c = -1;
        } else {
            int d = interfaceC3970f20.d(context, str, true);
            h10.b = d;
            if (d != 0) {
                h10.c = 1;
            }
        }
        return h10;
    }

    public B02 i(Context context) {
        B02 b02 = B02.i;
        if (b02 == null) {
            synchronized (this) {
                b02 = B02.i;
                if (b02 == null) {
                    b02 = new B02(context.getApplicationContext());
                    B02.i = b02;
                }
            }
        }
        return b02;
    }

    public C0993Jn2 j(Context context) {
        C0993Jn2 c0993Jn2 = C0993Jn2.e;
        if (c0993Jn2 == null) {
            synchronized (this) {
                c0993Jn2 = C0993Jn2.e;
                if (c0993Jn2 == null) {
                    c0993Jn2 = new C0993Jn2(context.getApplicationContext());
                    C0993Jn2.e = c0993Jn2;
                }
            }
        }
        return c0993Jn2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0098 -> B:10:0x009b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o(Context context, CS cs) {
        BO0 bo0;
        int i;
        C1310Mp0 c1310Mp0;
        int i2;
        int i3;
        if (cs instanceof BO0) {
            bo0 = (BO0) cs;
            int i4 = bo0.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bo0.V = i4 - Integer.MIN_VALUE;
                Object obj = bo0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = bo0.V;
                if (i != 0) {
                    LX2.c(obj);
                    M92 m92 = C5056jN0.f;
                    m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
                    C1310Mp0 c1310Mp02 = MainActivity.k0;
                    if (MainActivity.l0 && TX2.b(MainActivity.o0, "ludo")) {
                        return Boolean.TRUE;
                    }
                    if (MainActivity.l0) {
                        M92 m922 = MainActivity.m0;
                        m922.getClass();
                        m922.j(null, "ludo");
                    } else {
                        try {
                            Intent intent = new Intent(context, (Class<?>) MainActivity.class);
                            intent.addFlags(805306368);
                            intent.putExtra("open_route", "ludo");
                            context.startActivity(intent);
                        } catch (Throwable unused) {
                        }
                    }
                    c1310Mp0 = c1310Mp02;
                    i2 = 30;
                    i3 = 0;
                    if (i3 < i2) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = bo0.S;
                    i2 = bo0.R;
                    c1310Mp0 = bo0.Q;
                    LX2.c(obj);
                    c1310Mp0.getClass();
                    if (!MainActivity.l0 && TX2.b(MainActivity.o0, "ludo")) {
                        return Boolean.TRUE;
                    }
                    i3++;
                    if (i3 < i2) {
                        bo0.Q = c1310Mp0;
                        bo0.R = i2;
                        bo0.S = i3;
                        bo0.V = 1;
                        if (AbstractC4040fJ2.d(100L, bo0) == enumC7579tT) {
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
        bo0 = new BO0(this, cs);
        Object obj2 = bo0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = bo0.V;
        if (i != 0) {
        }
    }
}
