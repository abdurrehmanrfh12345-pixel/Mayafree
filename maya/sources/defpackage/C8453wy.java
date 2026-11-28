package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: wy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8453wy implements InterfaceC6659pm2 {
    public static final Set c = AbstractC7835uU1.h("close", "stop", "off", "band", "exit", "shut");
    public final WW0 a;
    public final List b = TK.m("take_photo", "record_video", "stop_video_recording", "look_through_camera");

    public C8453wy(WW0 ww0) {
        this.a = ww0;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("take_photo"), C0573Fm2.a("record_video"), C0573Fm2.a("stop_video_recording"), C0573Fm2.a("look_through_camera"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:51:0x006a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C7703ty c7703ty;
        String lowerCase;
        C8453wy c8453wy;
        C7453sy c7453sy;
        JSONObject i;
        String str2;
        C7453sy c7453sy2;
        JSONObject i2;
        String str3;
        if (cs instanceof C7703ty) {
            c7703ty = (C7703ty) cs;
            int i3 = c7703ty.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c7703ty.U = i3 - Integer.MIN_VALUE;
                Object obj = c7703ty.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c7703ty.U) {
                    case 0:
                        LX2.c(obj);
                        int hashCode = str.hashCode();
                        WW0 ww0 = this.a;
                        switch (hashCode) {
                            case -2106940659:
                                if (str.equals("record_video")) {
                                    String optString = jSONObject.optString("camera", "back");
                                    int optInt = jSONObject.optInt("seconds", 0);
                                    c7703ty.U = 3;
                                    obj = d(optInt, c7703ty, optString);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -1549126785:
                                if (str.equals("look_through_camera")) {
                                    String k = AbstractC8195vw.k("action", jSONObject);
                                    Locale locale = Locale.ROOT;
                                    boolean contains = c.contains(k.toLowerCase(locale));
                                    String lowerCase2 = AbstractC1564Pa2.s0(jSONObject.optString("purpose")).toString().toLowerCase(locale);
                                    boolean z = AbstractC2396Xa2.u(lowerCase2, "face", false) || lowerCase2.equals("recognise") || lowerCase2.equals("recognize");
                                    String lowerCase3 = AbstractC1564Pa2.s0(jSONObject.optString("camera")).toString().toLowerCase(locale);
                                    if (AbstractC2396Xa2.p(lowerCase3)) {
                                        lowerCase3 = z ? "front" : "back";
                                    }
                                    if (!contains) {
                                        c7703ty.U = 6;
                                        obj = ww0.g(c7703ty, lowerCase3, z);
                                        if (obj == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        c7453sy2 = (C7453sy) obj;
                                        i2 = IB0.i("success", c7453sy2.a);
                                        i2.put("message", c7453sy2.b);
                                        str3 = c7453sy2.c;
                                        return str3 == null ? i2 : i2;
                                    }
                                    c7703ty.U = 5;
                                    obj = ww0.c(c7703ty);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c7453sy2 = (C7453sy) obj;
                                    i2 = IB0.i("success", c7453sy2.a);
                                    i2.put("message", c7453sy2.b);
                                    str3 = c7453sy2.c;
                                    if (str3 == null && !AbstractC2396Xa2.p(str3)) {
                                        i2.put("_reason", str3);
                                        return i2;
                                    }
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -778038150:
                                if (str.equals("take_photo")) {
                                    String optString2 = jSONObject.optString("camera", "back");
                                    Locale locale2 = Locale.ROOT;
                                    lowerCase = optString2.toLowerCase(locale2);
                                    if (AbstractC2396Xa2.p(lowerCase)) {
                                        lowerCase = "back";
                                    }
                                    if (lowerCase.equals("front")) {
                                        C6534pH1 c6534pH1 = YS1.a;
                                        String c2 = C8266wD0.c(3, 0L);
                                        if (c2 != null && !AbstractC2396Xa2.p(c2)) {
                                            List h = YS1.a.h(0, c2.toLowerCase(locale2));
                                            if (!h.isEmpty()) {
                                                Iterator it = h.iterator();
                                                while (it.hasNext()) {
                                                    if (YS1.b.contains((String) it.next())) {
                                                        c7703ty.Q = this;
                                                        c7703ty.R = lowerCase;
                                                        c7703ty.U = 1;
                                                        obj = ww0.s(c7703ty);
                                                        if (obj == enumC7579tT) {
                                                            return enumC7579tT;
                                                        }
                                                        c8453wy = this;
                                                        c7453sy = (C7453sy) obj;
                                                        if (c7453sy == null) {
                                                            c7703ty.Q = null;
                                                            c7703ty.R = null;
                                                            c7703ty.U = 2;
                                                            obj = c8453wy.e(lowerCase, c7703ty);
                                                            return obj == enumC7579tT ? enumC7579tT : obj;
                                                        }
                                                        JSONObject jSONObject2 = new JSONObject();
                                                        jSONObject2.put("success", c7453sy.a);
                                                        jSONObject2.put("message", c7453sy.b);
                                                        String str4 = c7453sy.c;
                                                        if (str4 == null || AbstractC2396Xa2.p(str4)) {
                                                            return jSONObject2;
                                                        }
                                                        jSONObject2.put("_reason", str4);
                                                        return jSONObject2;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c8453wy = this;
                                    c7453sy = null;
                                    if (c7453sy == null) {
                                    }
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 782076144:
                                if (str.equals("stop_video_recording")) {
                                    c7703ty.U = 4;
                                    obj = ww0.z(c7703ty);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    C7453sy c7453sy3 = (C7453sy) obj;
                                    i = IB0.i("success", c7453sy3.a);
                                    i.put("message", c7453sy3.b);
                                    str2 = c7453sy3.c;
                                    if (str2 == null && !AbstractC2396Xa2.p(str2)) {
                                        i.put("_reason", str2);
                                        return i;
                                    }
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            default:
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        }
                    case 1:
                        lowerCase = c7703ty.R;
                        c8453wy = c7703ty.Q;
                        LX2.c(obj);
                        c7453sy = (C7453sy) obj;
                        if (c7453sy == null) {
                        }
                        break;
                    case 2:
                        LX2.c(obj);
                    case 3:
                        LX2.c(obj);
                    case 4:
                        LX2.c(obj);
                        C7453sy c7453sy32 = (C7453sy) obj;
                        i = IB0.i("success", c7453sy32.a);
                        i.put("message", c7453sy32.b);
                        str2 = c7453sy32.c;
                        return str2 == null ? i : i;
                    case 5:
                        LX2.c(obj);
                        c7453sy2 = (C7453sy) obj;
                        i2 = IB0.i("success", c7453sy2.a);
                        i2.put("message", c7453sy2.b);
                        str3 = c7453sy2.c;
                        if (str3 == null) {
                        }
                        break;
                    case 6:
                        LX2.c(obj);
                        c7453sy2 = (C7453sy) obj;
                        i2 = IB0.i("success", c7453sy2.a);
                        i2.put("message", c7453sy2.b);
                        str3 = c7453sy2.c;
                        if (str3 == null) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c7703ty = new C7703ty(this, cs);
        Object obj2 = c7703ty.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c7703ty.U) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(int i, CS cs, String str) {
        C7953uy c7953uy;
        int i2;
        C7453sy c7453sy;
        JSONObject i3;
        String str2;
        if (cs instanceof C7953uy) {
            c7953uy = (C7953uy) cs;
            int i4 = c7953uy.S;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c7953uy.S = i4 - Integer.MIN_VALUE;
                Object obj = c7953uy.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7953uy.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    if (AbstractC2396Xa2.p(lowerCase)) {
                        lowerCase = "back";
                    }
                    WW0 ww0 = this.a;
                    if (i <= 0) {
                        c7953uy.S = 1;
                        obj = ww0.x(lowerCase, c7953uy);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c7453sy = (C7453sy) obj;
                    } else {
                        c7953uy.S = 2;
                        obj = ww0.q(i, c7953uy, lowerCase);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c7453sy = (C7453sy) obj;
                    }
                } else if (i2 == 1) {
                    LX2.c(obj);
                    c7453sy = (C7453sy) obj;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    c7453sy = (C7453sy) obj;
                }
                i3 = IB0.i("success", c7453sy.a);
                i3.put("message", c7453sy.b);
                str2 = c7453sy.c;
                if (str2 != null && !AbstractC2396Xa2.p(str2)) {
                    i3.put("_reason", str2);
                }
                return i3;
            }
        }
        c7953uy = new C7953uy(this, cs);
        Object obj2 = c7953uy.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7953uy.S;
        if (i2 != 0) {
        }
        i3 = IB0.i("success", c7453sy.a);
        i3.put("message", c7453sy.b);
        str2 = c7453sy.c;
        if (str2 != null) {
            i3.put("_reason", str2);
        }
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, CS cs) {
        C8203vy c8203vy;
        int i;
        boolean z;
        C8453wy c8453wy;
        Object A;
        C7453sy c7453sy;
        JSONObject i2;
        String str2;
        if (cs instanceof C8203vy) {
            c8203vy = (C8203vy) cs;
            int i3 = c8203vy.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8203vy.T = i3 - Integer.MIN_VALUE;
                Object obj = c8203vy.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8203vy.T;
                z = true;
                if (i != 0) {
                    LX2.c(obj);
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    if (AbstractC2396Xa2.p(lowerCase)) {
                        lowerCase = "back";
                    }
                    boolean equals = lowerCase.equals("both");
                    WW0 ww0 = this.a;
                    if (!equals) {
                        c8203vy.T = 3;
                        obj = ww0.A(lowerCase, c8203vy);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        C7453sy c7453sy2 = (C7453sy) obj;
                        i2 = IB0.i("success", c7453sy2.a);
                        i2.put("message", c7453sy2.b);
                        str2 = c7453sy2.c;
                        if (str2 != null) {
                            i2.put("_reason", str2);
                        }
                        return i2;
                    }
                    c8203vy.Q = this;
                    c8203vy.T = 1;
                    obj = ww0.A("back", c8203vy);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c8453wy = this;
                    C7453sy c7453sy3 = (C7453sy) obj;
                    WW0 ww02 = c8453wy.a;
                    c8203vy.Q = c7453sy3;
                    c8203vy.T = 2;
                    A = ww02.A("front", c8203vy);
                    if (A != enumC7579tT) {
                    }
                } else if (i == 1) {
                    c8453wy = (C8453wy) c8203vy.Q;
                    LX2.c(obj);
                    C7453sy c7453sy32 = (C7453sy) obj;
                    WW0 ww022 = c8453wy.a;
                    c8203vy.Q = c7453sy32;
                    c8203vy.T = 2;
                    A = ww022.A("front", c8203vy);
                    if (A != enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj = A;
                    c7453sy = c7453sy32;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        C7453sy c7453sy22 = (C7453sy) obj;
                        i2 = IB0.i("success", c7453sy22.a);
                        i2.put("message", c7453sy22.b);
                        str2 = c7453sy22.c;
                        if (str2 != null && !AbstractC2396Xa2.p(str2)) {
                            i2.put("_reason", str2);
                        }
                        return i2;
                    }
                    c7453sy = (C7453sy) c8203vy.Q;
                    LX2.c(obj);
                }
                C7453sy c7453sy4 = (C7453sy) obj;
                if (!c7453sy.a && !c7453sy4.a) {
                    z = false;
                }
                return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(c7453sy.b, "\n", c7453sy4.b, new StringBuilder()), z);
            }
        }
        c8203vy = new C8203vy(this, cs);
        Object obj2 = c8203vy.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8203vy.T;
        z = true;
        if (i != 0) {
        }
        C7453sy c7453sy42 = (C7453sy) obj2;
        if (!c7453sy.a) {
            z = false;
        }
        return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(c7453sy.b, "\n", c7453sy42.b, new StringBuilder()), z);
    }
}
