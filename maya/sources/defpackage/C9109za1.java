package defpackage;

import android.content.Context;
import android.util.Base64;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* renamed from: za1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9109za1 {
    public static final LinkedHashSet u = AbstractC7835uU1.f(AbstractC0004Aa1.b, AbstractC7835uU1.h("run_mission", "mission_status", "cancel_mission", "run_agent_task", "cancel_agent_task", "delegate_task", "deep_research", "cancel_research", "post_to_social", "go_to_sleep", "switch_persona", "start_screen_share", "stop_screen_share", "start_commentary", "stop_commentary", "sos_alert", "cancel_sos", "ask_my_pc", "call_my_pc", "duet_call_pc", "end_pc_call", "stop_pc_job", "send_file_to_pc", "answer_call", "reject_call", "end_call", "uninstall_app", "call_speaker", "whatsapp_handle_chat", "whatsapp_stop_handling", "record_macro", "cancel_recording", "play_macro", "huntercode_task", "look_through_camera", "web_fill", "schedule_task", "cancel_scheduled_task", "find_tool", "run_tool"));
    public final InterfaceC7329sT a;
    public final C0157Bm2 b;
    public final C9114zb2 c;
    public final C0628Ga1 d;
    public final InterfaceC0439Ef0 e;
    public final DC1 f;
    public final InterfaceC0543Ff0 g;
    public volatile String h;
    public volatile int j;
    public F82 k;
    public volatile T5 l;
    public volatile String m;
    public volatile String p;
    public volatile C1954Su0 q;
    public final String r;
    public Set s;
    public volatile int t = 1;
    public volatile String i = "";
    public volatile String n = "";
    public volatile List o = H30.N;

    public C9109za1(AS as, C0157Bm2 c0157Bm2, C9114zb2 c9114zb2, C0628Ga1 c0628Ga1, LW0 lw0, String str, DC1 dc1, C6343oW0 c6343oW0) {
        this.a = as;
        this.b = c0157Bm2;
        this.c = c9114zb2;
        this.d = c0628Ga1;
        this.e = lw0;
        this.f = dc1;
        this.g = c6343oW0;
        this.r = AbstractC2396Xa2.p(str) ? "" : AbstractC1815Rl1.g("LEARNED SKILLS — the user taught these playbooks. If the task matches one, FOLLOW its steps exactly instead of improvising:\n", str, "\n\n");
        this.s = M30.N;
    }

    public static EnumC2390Wz0 c(EnumC3257cC enumC3257cC) {
        int i = enumC3257cC == null ? -1 : AbstractC5860ma1.a[enumC3257cC.ordinal()];
        EnumC2390Wz0 enumC2390Wz0 = EnumC2390Wz0.W;
        switch (i) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
            case 10:
            case 11:
            case 12:
            case TYPE_UINT32_VALUE:
                return enumC2390Wz0;
            case 0:
            default:
                throw new RuntimeException();
            case 1:
                return EnumC2390Wz0.P;
            case 2:
            case 3:
            case 4:
                return EnumC2390Wz0.Q;
            case 5:
            case 6:
                return EnumC2390Wz0.R;
            case 7:
                return EnumC2390Wz0.S;
            case 8:
                return EnumC2390Wz0.T;
            case 9:
                return EnumC2390Wz0.U;
        }
    }

    public static String h(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C8233w5) obj).c == 3) {
                arrayList.add(obj);
            }
        }
        String R = SK.R(arrayList, ", ", null, null, C3995f81.U, 30);
        return AbstractC2396Xa2.p(R) ? "Kuch complete nahi hua tha." : AbstractC1815Rl1.g("Yahan tak hua: ", R, ".");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010d A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x017e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v9, types: [CS, lT] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x017f -> B:13:0x0185). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, String str2, CS cs) {
        C6110na1 c6110na1;
        C9109za1 c9109za1;
        int i;
        InterfaceC1974Sz0 interfaceC1974Sz0;
        CancellationException cancellationException;
        InterfaceC1974Sz0 interfaceC1974Sz02;
        C5615lb2 c5615lb2;
        C6110na1 c6110na12;
        C9109za1 c9109za12;
        int i2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i3;
        C5615lb2 c5615lb22;
        String str7;
        InterfaceC1974Sz0 interfaceC1974Sz03;
        CancellationException cancellationException2;
        InterfaceC1974Sz0 interfaceC1974Sz04;
        C9109za1 c9109za13;
        EnumC3257cC enumC3257cC;
        T5 t5;
        C9109za1 c9109za14;
        String str8;
        String str9;
        T5 t52;
        String str10;
        try {
            if (cs instanceof C6110na1) {
                c6110na1 = (C6110na1) cs;
                int i4 = c6110na1.X;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    c6110na1.X = i4 - Integer.MIN_VALUE;
                    c9109za1 = this;
                    Object obj = c6110na1.V;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = c6110na1.X;
                    H30 h30 = H30.N;
                    int i5 = 0;
                    int i6 = 1;
                    ?? r15 = 0;
                    CancellationException cancellationException3 = null;
                    r15 = 0;
                    r15 = 0;
                    char c = 2;
                    if (i != 0) {
                        LX2.c(obj);
                        c5615lb2 = new C5615lb2(null, "", h30, null, 56);
                        c6110na12 = c6110na1;
                        c9109za12 = c9109za1;
                        i2 = 0;
                        str3 = str;
                        str4 = str2;
                        if (i2 < 3) {
                        }
                        return c5615lb2;
                    }
                    if (i == 1) {
                        i3 = c6110na1.U;
                        InterfaceC1974Sz0 interfaceC1974Sz05 = (InterfaceC1974Sz0) c6110na1.T;
                        str6 = c6110na1.S;
                        str5 = c6110na1.R;
                        c9109za12 = c6110na1.Q;
                        LX2.c(obj);
                        interfaceC1974Sz0 = interfaceC1974Sz05;
                        c5615lb22 = (C5615lb2) obj;
                        str7 = str6;
                        c = 2;
                        interfaceC1974Sz04 = interfaceC1974Sz0;
                        cancellationException2 = r15;
                        c9109za13 = c9109za12;
                        String str11 = str5;
                        interfaceC1974Sz04.g(cancellationException2);
                        if (c5615lb22.a == null) {
                        }
                    } else if (i == 2) {
                        i3 = c6110na1.U;
                        InterfaceC1974Sz0 interfaceC1974Sz06 = (InterfaceC1974Sz0) c6110na1.T;
                        str10 = c6110na1.S;
                        str5 = c6110na1.R;
                        c9109za12 = c6110na1.Q;
                        LX2.c(obj);
                        interfaceC1974Sz03 = interfaceC1974Sz06;
                        c5615lb22 = (C5615lb2) obj;
                        str7 = str10;
                        interfaceC1974Sz04 = interfaceC1974Sz03;
                        cancellationException2 = cancellationException3;
                        c9109za13 = c9109za12;
                        String str112 = str5;
                        interfaceC1974Sz04.g(cancellationException2);
                        if (c5615lb22.a == null) {
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i7 = c6110na1.U;
                        C5615lb2 c5615lb23 = (C5615lb2) c6110na1.T;
                        String str12 = c6110na1.S;
                        String str13 = c6110na1.R;
                        c9109za12 = c6110na1.Q;
                        LX2.c(obj);
                        str3 = str13;
                        c6110na12 = c6110na1;
                        str4 = str12;
                        i2 = i7;
                        c5615lb2 = c5615lb23;
                        i5 = 0;
                        i6 = 1;
                        r15 = 0;
                        if (i2 < 3 || !AbstractC5815mP0.d(c9109za12.a)) {
                            return c5615lb2;
                        }
                        i3 = i2 + 1;
                        F82 d = KX2.d(c9109za12.a, r15, i5, new C6360oa1(c9109za12, r15), 3);
                        try {
                            if (AbstractC3637di0.f(c9109za12.t)) {
                                try {
                                    C9114zb2 c9114zb2 = c9109za12.c;
                                    c6110na12.Q = c9109za12;
                                    c6110na12.R = str3;
                                    c6110na12.S = str4;
                                    c6110na12.T = d;
                                    c6110na12.U = i3;
                                    c6110na12.X = i6;
                                    Object f = C9114zb2.f(c9114zb2, str3, str4, c6110na12);
                                    if (f == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    str5 = str3;
                                    obj = f;
                                    str6 = str4;
                                    c6110na1 = c6110na12;
                                    interfaceC1974Sz0 = d;
                                    r15 = r15;
                                    c5615lb22 = (C5615lb2) obj;
                                    str7 = str6;
                                    c = 2;
                                    interfaceC1974Sz04 = interfaceC1974Sz0;
                                    cancellationException2 = r15;
                                    c9109za13 = c9109za12;
                                    String str1122 = str5;
                                    interfaceC1974Sz04.g(cancellationException2);
                                    if (c5615lb22.a == null || (enumC3257cC = c5615lb22.e) == EnumC3257cC.O || enumC3257cC == EnumC3257cC.U || enumC3257cC == EnumC3257cC.V || enumC3257cC == EnumC3257cC.X || enumC3257cC == EnumC3257cC.Z) {
                                        return c5615lb22;
                                    }
                                    Objects.toString(enumC3257cC);
                                    t5 = c9109za13.l;
                                    if (t5 != null) {
                                        c9109za14 = c9109za13;
                                        str8 = str1122;
                                        str9 = str7;
                                        t52 = new T5(1, 56, "", null, h30);
                                    } else {
                                        c9109za14 = c9109za13;
                                        str8 = str1122;
                                        str9 = str7;
                                        t52 = t5;
                                    }
                                    T5 a = T5.a(t52, null, 0, "Model busy hai — thoda ruk rahi hoon…", null, null, 55);
                                    c9109za14.l = a;
                                    ZR0.r0.l(a);
                                    c6110na1.Q = c9109za14;
                                    c6110na1.R = str8;
                                    c6110na1.S = str9;
                                    c6110na1.T = c5615lb22;
                                    c6110na1.U = i3;
                                    c6110na1.X = 3;
                                    if (AbstractC4040fJ2.d(i3 * 1500, c6110na1) != enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c6110na12 = c6110na1;
                                    i2 = i3;
                                    c9109za12 = c9109za14;
                                    str4 = str9;
                                    c5615lb2 = c5615lb22;
                                    str3 = str8;
                                    i5 = 0;
                                    i6 = 1;
                                    r15 = 0;
                                    if (i2 < 3) {
                                    }
                                    return c5615lb2;
                                } catch (Throwable th) {
                                    th = th;
                                    interfaceC1974Sz0 = d;
                                    cancellationException = r15;
                                    interfaceC1974Sz02 = interfaceC1974Sz0;
                                    interfaceC1974Sz02.g(cancellationException);
                                    throw th;
                                }
                            }
                            C9114zb2 c9114zb22 = c9109za12.c;
                            c6110na12.Q = c9109za12;
                            c6110na12.R = str3;
                            c6110na12.S = str4;
                            c6110na12.T = d;
                            c6110na12.U = i3;
                            c = 2;
                            c6110na12.X = 2;
                            Object r = C9114zb2.r(c9114zb22, str3, str4, c6110na12);
                            if (r == enumC7579tT) {
                                return enumC7579tT;
                            }
                            str5 = str3;
                            obj = r;
                            str10 = str4;
                            c6110na1 = c6110na12;
                            interfaceC1974Sz03 = d;
                            cancellationException3 = r15;
                            try {
                                c5615lb22 = (C5615lb2) obj;
                                str7 = str10;
                                interfaceC1974Sz04 = interfaceC1974Sz03;
                                cancellationException2 = cancellationException3;
                                c9109za13 = c9109za12;
                                String str11222 = str5;
                                interfaceC1974Sz04.g(cancellationException2);
                                if (c5615lb22.a == null) {
                                    return c5615lb22;
                                }
                                Objects.toString(enumC3257cC);
                                t5 = c9109za13.l;
                                if (t5 != null) {
                                }
                                T5 a2 = T5.a(t52, null, 0, "Model busy hai — thoda ruk rahi hoon…", null, null, 55);
                                c9109za14.l = a2;
                                ZR0.r0.l(a2);
                                c6110na1.Q = c9109za14;
                                c6110na1.R = str8;
                                c6110na1.S = str9;
                                c6110na1.T = c5615lb22;
                                c6110na1.U = i3;
                                c6110na1.X = 3;
                                if (AbstractC4040fJ2.d(i3 * 1500, c6110na1) != enumC7579tT) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cancellationException = null;
                                interfaceC1974Sz02 = interfaceC1974Sz03;
                                interfaceC1974Sz02.g(cancellationException);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            interfaceC1974Sz03 = d;
                            cancellationException = null;
                            interfaceC1974Sz02 = interfaceC1974Sz03;
                            interfaceC1974Sz02.g(cancellationException);
                            throw th;
                        }
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
        c9109za1 = this;
        c6110na1 = new C6110na1(c9109za1, cs);
        Object obj2 = c6110na1.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6110na1.X;
        H30 h302 = H30.N;
        int i52 = 0;
        int i62 = 1;
        ?? r152 = 0;
        CancellationException cancellationException32 = null;
        r152 = 0;
        r152 = 0;
        char c2 = 2;
    }

    public final String e() {
        Set set;
        Iterator<String> keys;
        JSONArray optJSONArray;
        JSONArray d = C0157Bm2.d(this.b.g);
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        Map map = AbstractC2650Zm0.a;
        int i = this.t;
        Set set2 = u;
        if (AbstractC3637di0.f(i)) {
            set2 = AbstractC7835uU1.e(set2, AbstractC2650Zm0.b);
        }
        int length = d.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject optJSONObject = d.optJSONObject(i2);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("name");
                if (!AbstractC2396Xa2.p(optString) && !set2.contains(optString)) {
                    Map map2 = AbstractC2650Zm0.a;
                    if (!AbstractC3637di0.f(this.t) || AbstractC2650Zm0.c.contains(optString)) {
                        hashSet.add(optString);
                        JSONObject optJSONObject2 = optJSONObject.optJSONObject("parameters");
                        JSONObject optJSONObject3 = optJSONObject2 != null ? optJSONObject2.optJSONObject("properties") : null;
                        JSONObject optJSONObject4 = optJSONObject.optJSONObject("parameters");
                        if (optJSONObject4 == null || (optJSONArray = optJSONObject4.optJSONArray("required")) == null) {
                            set = M30.N;
                        } else {
                            C9204zy0 v = BU2.v(0, optJSONArray.length());
                            ArrayList arrayList = new ArrayList(UK.t(v, 10));
                            C8954yy0 it = v.iterator();
                            while (it.P) {
                                arrayList.add(optJSONArray.optString(it.a()));
                            }
                            set = SK.t0(arrayList);
                        }
                        String i3 = (optJSONObject3 == null || (keys = optJSONObject3.keys()) == null) ? "" : XT1.i(XT1.d(keys), ", ", new C6610pa1(optJSONObject3, set, 0), 30);
                        String replace = optJSONObject.optString("description").replace('\n', ' ');
                        if (replace.length() > 140) {
                            replace = AbstractC5894mj.j(AbstractC1564Pa2.u0(AbstractC1564Pa2.p0(140, replace)).toString(), "…");
                        }
                        sb.append(optString);
                        sb.append('(');
                        sb.append(i3);
                        sb.append(") — ");
                        sb.append(replace);
                        sb.append('\n');
                    }
                }
            }
        }
        sb.append("sleep(seconds:number) — Pause 3-120s while something slow finishes (image generating, download, page loading). Free: does not use up your tool budget. Always verify afterwards.\nlook_at_screen(question:string) — Take a screenshot of the phone screen and get your question about it answered (e.g. 'Is the generated image fully visible?'). Use to find buttons or CONFIRM visual state when tool results are not enough.\n");
        hashSet.add("sleep");
        hashSet.add("look_at_screen");
        this.s = hashSet;
        return sb.toString();
    }

    public final void f() {
        F82 f82 = this.k;
        if (f82 != null) {
            f82.g(null);
        }
        this.k = null;
        String str = this.m;
        if (str != null) {
            this.d.d(str, "cancelled", "User ne cancel kiya.");
        }
        this.m = null;
        if (this.l != null) {
            T5 t5 = this.l;
            if (t5 == null) {
                t5 = new T5(1, 56, "", null, H30.N);
            }
            T5 a = T5.a(t5, null, 6, "Cancelled", null, null, 51);
            this.l = a;
            ZR0.r0.l(a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(JSONObject jSONObject, CS cs) {
        C6860qa1 c6860qa1;
        int i;
        int i2;
        if (cs instanceof C6860qa1) {
            c6860qa1 = (C6860qa1) cs;
            int i3 = c6860qa1.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6860qa1.T = i3 - Integer.MIN_VALUE;
                Object obj = c6860qa1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6860qa1.T;
                if (i != 0) {
                    LX2.c(obj);
                    int l = BU2.l(jSONObject.optInt("seconds", 15), 3, 120);
                    T5 t5 = this.l;
                    if (t5 == null) {
                        t5 = new T5(1, 56, "", null, H30.N);
                    }
                    T5 a = T5.a(t5, null, 0, AbstractC5894mj.i("Intezaar kar rahi hoon (", l, "s)…"), null, null, 55);
                    this.l = a;
                    MayaForegroundService.p6.i(a);
                    File file = W5.a;
                    AbstractC8195vw.u("  MISSION SLEEP: ", l, "s");
                    c6860qa1.Q = l;
                    c6860qa1.T = 1;
                    if (AbstractC4040fJ2.d(l * 1000, c6860qa1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    i2 = l;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c6860qa1.Q;
                    LX2.c(obj);
                }
                return new JSONObject().put("success", true).put("message", "Slept " + i2 + "s. Now VERIFY whether the thing actually finished (look_at_screen or a read tool) — if not done yet, sleep again.");
            }
        }
        c6860qa1 = new C6860qa1(this, cs);
        Object obj2 = c6860qa1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6860qa1.T;
        if (i != 0) {
        }
        return new JSONObject().put("success", true).put("message", "Slept " + i2 + "s. Now VERIFY whether the thing actually finished (look_at_screen or a read tool) — if not done yet, sleep again.");
    }

    public final void i(String str, EnumC2390Wz0 enumC2390Wz0, String str2, Long l) {
        EnumC2390Wz0 enumC2390Wz02 = EnumC2390Wz0.N;
        boolean z = enumC2390Wz0 == enumC2390Wz02;
        File file = W5.a;
        String name = enumC2390Wz0.name();
        String q = AbstractC3637di0.q(this.t);
        int i = this.j;
        StringBuilder sb = new StringBuilder("MISSION FINISH success=");
        sb.append(z);
        sb.append(" end=");
        sb.append(name);
        sb.append(" kind=");
        AbstractC6454oy.h(i, q, " tools=", ": ", sb);
        AbstractC8195vw.y(sb, str2);
        String str3 = this.n;
        boolean z2 = enumC2390Wz0 == enumC2390Wz02 || enumC2390Wz0 == EnumC2390Wz0.V;
        boolean z3 = !AbstractC2396Xa2.p(this.n);
        H30 h30 = H30.N;
        if (z3) {
            if (z2 && this.t == 1) {
                try {
                    DC1 dc1 = this.f;
                    if (dc1 != null) {
                        dc1.e(this.n, this.o, z);
                    }
                } catch (Throwable unused) {
                }
            }
            this.n = "";
            this.o = h30;
        }
        this.d.d(str, z ? "done" : "failed", str2);
        this.m = null;
        T5 t5 = this.l;
        if (t5 == null) {
            t5 = new T5(1, 56, "", null, h30);
        }
        T5 a = T5.a(t5, null, z ? 4 : 5, AbstractC1564Pa2.p0(120, str2), null, null, 35);
        this.l = a;
        ZR0.r0.l(a);
        this.g.l(new C5610la1(enumC2390Wz0, str2, this.j, str3, this.t, this.h, l));
    }

    public final boolean k() {
        F82 f82 = this.k;
        return f82 != null && f82.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0119 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0147 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(String str, CS cs) {
        C7109ra1 c7109ra1;
        int i;
        String str2;
        byte[] bArr;
        C9109za1 c9109za1;
        Object a;
        String str3;
        MayaAccessibilityService mayaAccessibilityService;
        T5 t5;
        int i2;
        int i3;
        int i4;
        int i5;
        String str4;
        if (cs instanceof C7109ra1) {
            c7109ra1 = (C7109ra1) cs;
            int i6 = c7109ra1.X;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c7109ra1.X = i6 - Integer.MIN_VALUE;
                Object obj = c7109ra1.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7109ra1.X;
                int i7 = 0;
                if (i != 0) {
                    LX2.c(obj);
                    str2 = AbstractC2396Xa2.p(str) ? "Describe what is on the screen right now." : str;
                    if (!this.c.m()) {
                        return new JSONObject().put("success", false).put("message", "no vision agent available — decide from tool results instead");
                    }
                    bArr = (byte[]) this.e.a();
                    if (bArr == null) {
                        C3707e c3707e = C3707e.a;
                        c7109ra1.Q = this;
                        c7109ra1.R = str2;
                        c7109ra1.X = 1;
                        a = C3707e.a.a(2500L, c7109ra1);
                        if (a == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c9109za1 = this;
                        str3 = str2;
                        obj = a;
                    } else {
                        c9109za1 = this;
                        String encodeToString = Base64.encodeToString(bArr, 2);
                        t5 = c9109za1.l;
                        if (t5 == null) {
                        }
                        T5 a2 = T5.a(t5, null, 0, "Screen dekh rahi hoon…", null, null, 55);
                        c9109za1.l = a2;
                        MayaForegroundService.p6.i(a2);
                        i2 = XO.j;
                        int i8 = XO.k;
                        if (i2 > 0) {
                            i7 = 1;
                        }
                        if (i7 == 0) {
                        }
                        C9114zb2 c9114zb2 = c9109za1.c;
                        String s = AbstractC5894mj.s("You are the eyes of a phone-automation agent. Look at the phone screenshot and answer the agent's question factually in 1-3 short sentences. If the question is a yes/no check, START your answer with YES or NO. Never guess about things that are not visible.", r7);
                        List singletonList = Collections.singletonList(encodeToString);
                        c7109ra1.Q = null;
                        c7109ra1.R = null;
                        c7109ra1.S = i2;
                        c7109ra1.T = i8;
                        c7109ra1.U = i7;
                        c7109ra1.X = 3;
                        obj = c9114zb2.s(s, str2, singletonList, c7109ra1);
                        if (obj != enumC7579tT) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i4 = c7109ra1.U;
                            i5 = c7109ra1.T;
                            i3 = c7109ra1.S;
                            LX2.c(obj);
                            str4 = (String) obj;
                            if (str4 != null || AbstractC2396Xa2.p(str4)) {
                                return new JSONObject().put("success", false).put("message", "vision check failed (rate-limit/net) — try sleep then look again");
                            }
                            String e = i4 != 0 ? AbstractC6454oy.e(i3, i5, " [Any (x, y) above is in IMAGE space, ", "x", ". To tap it you MUST call tap_coordinates with space='image' — passing it raw taps the wrong place.]") : "";
                            return new JSONObject().put("success", true).put("message", "SCREEN: " + AbstractC1564Pa2.s0(str4).toString() + e);
                        }
                        str3 = c7109ra1.R;
                        c9109za1 = c7109ra1.Q;
                        LX2.c(obj);
                        String str5 = str3;
                        bArr = (byte[]) obj;
                        str2 = str5;
                        if (bArr == null) {
                            return new JSONObject().put("success", false).put("message", "no screen frame available — " + C3707e.f() + " — decide from tool results instead");
                        }
                        String encodeToString2 = Base64.encodeToString(bArr, 2);
                        t5 = c9109za1.l;
                        if (t5 == null) {
                            t5 = new T5(1, 56, "", null, H30.N);
                        }
                        T5 a22 = T5.a(t5, null, 0, "Screen dekh rahi hoon…", null, null, 55);
                        c9109za1.l = a22;
                        MayaForegroundService.p6.i(a22);
                        i2 = XO.j;
                        int i82 = XO.k;
                        if (i2 > 0 && i82 > 0) {
                            i7 = 1;
                        }
                        String e2 = i7 == 0 ? AbstractC6454oy.e(i2, i82, " The image is exactly ", "x", " pixels. If you give a position, give it as (x, y) in THAT image's pixels, top-left origin.") : "";
                        C9114zb2 c9114zb22 = c9109za1.c;
                        String s2 = AbstractC5894mj.s("You are the eyes of a phone-automation agent. Look at the phone screenshot and answer the agent's question factually in 1-3 short sentences. If the question is a yes/no check, START your answer with YES or NO. Never guess about things that are not visible.", e2);
                        List singletonList2 = Collections.singletonList(encodeToString2);
                        c7109ra1.Q = null;
                        c7109ra1.R = null;
                        c7109ra1.S = i2;
                        c7109ra1.T = i82;
                        c7109ra1.U = i7;
                        c7109ra1.X = 3;
                        obj = c9114zb22.s(s2, str2, singletonList2, c7109ra1);
                        if (obj != enumC7579tT) {
                            return enumC7579tT;
                        }
                        i3 = i2;
                        i4 = i7;
                        i5 = i82;
                        str4 = (String) obj;
                        if (str4 != null) {
                        }
                        return new JSONObject().put("success", false).put("message", "vision check failed (rate-limit/net) — try sleep then look again");
                    }
                    str3 = c7109ra1.R;
                    c9109za1 = c7109ra1.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService == null) {
                    c7109ra1.Q = c9109za1;
                    c7109ra1.R = str3;
                    c7109ra1.X = 2;
                    obj = MayaAccessibilityService.N(mayaAccessibilityService, c7109ra1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    String str52 = str3;
                    bArr = (byte[]) obj;
                    str2 = str52;
                    if (bArr == null) {
                    }
                    String encodeToString22 = Base64.encodeToString(bArr, 2);
                    t5 = c9109za1.l;
                    if (t5 == null) {
                    }
                    T5 a222 = T5.a(t5, null, 0, "Screen dekh rahi hoon…", null, null, 55);
                    c9109za1.l = a222;
                    MayaForegroundService.p6.i(a222);
                    i2 = XO.j;
                    int i822 = XO.k;
                    if (i2 > 0) {
                    }
                    if (i7 == 0) {
                    }
                    C9114zb2 c9114zb222 = c9109za1.c;
                    String s22 = AbstractC5894mj.s("You are the eyes of a phone-automation agent. Look at the phone screenshot and answer the agent's question factually in 1-3 short sentences. If the question is a yes/no check, START your answer with YES or NO. Never guess about things that are not visible.", e2);
                    List singletonList22 = Collections.singletonList(encodeToString22);
                    c7109ra1.Q = null;
                    c7109ra1.R = null;
                    c7109ra1.S = i2;
                    c7109ra1.T = i822;
                    c7109ra1.U = i7;
                    c7109ra1.X = 3;
                    obj = c9114zb222.s(s22, str2, singletonList22, c7109ra1);
                    if (obj != enumC7579tT) {
                    }
                } else {
                    str2 = str3;
                    bArr = null;
                    if (bArr == null) {
                    }
                    String encodeToString222 = Base64.encodeToString(bArr, 2);
                    t5 = c9109za1.l;
                    if (t5 == null) {
                    }
                    T5 a2222 = T5.a(t5, null, 0, "Screen dekh rahi hoon…", null, null, 55);
                    c9109za1.l = a2222;
                    MayaForegroundService.p6.i(a2222);
                    i2 = XO.j;
                    int i8222 = XO.k;
                    if (i2 > 0) {
                    }
                    if (i7 == 0) {
                    }
                    C9114zb2 c9114zb2222 = c9109za1.c;
                    String s222 = AbstractC5894mj.s("You are the eyes of a phone-automation agent. Look at the phone screenshot and answer the agent's question factually in 1-3 short sentences. If the question is a yes/no check, START your answer with YES or NO. Never guess about things that are not visible.", e2);
                    List singletonList222 = Collections.singletonList(encodeToString222);
                    c7109ra1.Q = null;
                    c7109ra1.R = null;
                    c7109ra1.S = i2;
                    c7109ra1.T = i8222;
                    c7109ra1.U = i7;
                    c7109ra1.X = 3;
                    obj = c9114zb2222.s(s222, str2, singletonList222, c7109ra1);
                    if (obj != enumC7579tT) {
                    }
                }
            }
        }
        c7109ra1 = new C7109ra1(this, cs);
        Object obj2 = c7109ra1.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7109ra1.X;
        int i72 = 0;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(String str, String str2, CS cs) {
        C7359sa1 c7359sa1;
        int i;
        C8763yC1 d;
        String str3;
        if (cs instanceof C7359sa1) {
            c7359sa1 = (C7359sa1) cs;
            int i2 = c7359sa1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7359sa1.S = i2 - Integer.MIN_VALUE;
                Object obj = c7359sa1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7359sa1.S;
                if (i != 0) {
                    LX2.c(obj);
                    String str4 = null;
                    DC1 dc1 = this.f;
                    if (dc1 != null && (d = dc1.d(str)) != null) {
                        if (d.a() != 3 || !(!d.d.isEmpty())) {
                            d = null;
                        }
                        if (d != null) {
                            str4 = AbstractC1815Rl1.g("PREVIOUSLY this kind of task was done as follows, but it has failed recently - treat it as a hint, verify each step, and change what no longer fits:\n", SK.R(d.d, "\n", null, null, C3995f81.V, 30), "\n\n");
                        }
                    }
                    if (str4 == null) {
                        str4 = "";
                    }
                    String k = AbstractC5894mj.k(this.r, str4, "You break a phone-assistant task into 2-8 ordered steps, each achievable with ONE tool call from the catalog. Keep steps short and imperative, in the task's own language. Output ONLY a JSON array of strings — no numbering, no prose, no markdown.", new StringBuilder());
                    String k2 = AbstractC3830eU.k("TASK: ", str, "\n\nTOOL CATALOG:\n", str2);
                    c7359sa1.S = 1;
                    obj = C9114zb2.q(this.c, k, k2, c7359sa1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                str3 = (String) obj;
                if (str3 != null) {
                    return H30.N;
                }
                List b = OZ2.b(str3);
                ArrayList arrayList = new ArrayList(UK.t(b, 10));
                Iterator it = b.iterator();
                while (it.hasNext()) {
                    AbstractC8195vw.w((String) it.next(), arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).length() > 0) {
                        arrayList2.add(next);
                    }
                }
                return SK.l0(arrayList2, 8);
            }
        }
        c7359sa1 = new C7359sa1(this, cs);
        Object obj2 = c7359sa1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7359sa1.S;
        if (i != 0) {
        }
        str3 = (String) obj2;
        if (str3 != null) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x003b. Please report as an issue. */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0f36  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0f7b  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0fa5  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0f3d  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0ecb A[Catch: all -> 0x011f, TRY_LEAVE, TryCatch #1 {all -> 0x011f, blocks: (B:238:0x0ce5, B:260:0x0d1f, B:261:0x0d47, B:263:0x0d4f, B:267:0x0daa, B:268:0x0dd6, B:270:0x0dfa, B:274:0x0e45, B:275:0x0e6b, B:279:0x0ec7, B:281:0x0ecb, B:333:0x00ee, B:336:0x0161, B:339:0x01c5), top: B:7:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0f17  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0314 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x07e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.lang.Object, za1] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:233:0x1002 -> B:13:0x1012). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:271:0x0b25 -> B:14:0x04ba). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x082b -> B:14:0x04ba). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(String str, CS cs) {
        C7609ta1 c7609ta1;
        C9109za1 c9109za1;
        C9109za1 c9109za12;
        String e;
        String str2;
        int i;
        Object h;
        String str3;
        String str4;
        C9109za1 c9109za13;
        C5360ka1 c5360ka1;
        EnumC2390Wz0 enumC2390Wz0;
        C9109za1 c9109za14;
        List list;
        T5 t5;
        int i2;
        long j;
        int i3;
        int i4;
        ArrayList arrayList;
        String str5;
        String str6;
        int i5;
        EnumC7579tT enumC7579tT;
        String str7;
        EnumC2390Wz0 enumC2390Wz02;
        C7609ta1 c7609ta12;
        String str8;
        int i6;
        int i7;
        int i8;
        int i9;
        C5360ka1 c5360ka12;
        String str9;
        UG1 ug1;
        UG1 ug12;
        long j2;
        String str10;
        int i10;
        int i11;
        UG1 ug13;
        Object obj;
        long j3;
        ArrayList arrayList2;
        String str11;
        int i12;
        String str12;
        String str13;
        int i13;
        long j4;
        int i14;
        UG1 ug14;
        ArrayList arrayList3;
        C5360ka1 c5360ka13;
        String str14;
        String str15;
        String str16;
        EnumC2390Wz0 enumC2390Wz03;
        int i15;
        String str17;
        int i16;
        String str18;
        String str19;
        EnumC7579tT enumC7579tT2;
        String str20;
        String str21;
        EnumC2390Wz0 enumC2390Wz04;
        JSONObject jSONObject;
        int i17;
        long j5;
        String str22;
        ArrayList arrayList4;
        C5360ka1 c5360ka14;
        String str23;
        int i18;
        String str24;
        int i19;
        UG1 ug15;
        EnumC7579tT enumC7579tT3;
        String str25;
        int i20;
        int i21;
        UG1 ug16;
        UG1 ug17;
        String str26;
        int i22;
        int i23;
        String str27;
        String str28;
        int i24;
        int i25;
        EnumC7579tT enumC7579tT4;
        ArrayList arrayList5;
        int i26;
        long j6;
        long j7;
        C9109za1 c9109za15;
        JSONObject jSONObject2;
        String str29;
        String str30;
        JSONObject jSONObject3;
        int i27;
        long j8;
        String str31;
        UG1 ug18;
        C1954Su0 c1954Su0;
        String str32;
        int i28;
        int i29;
        C7609ta1 c7609ta13;
        int i30;
        int i31;
        JSONObject jSONObject4;
        C9109za1 c9109za16;
        C9109za1 c9109za17;
        C9109za1 c9109za18;
        String optString;
        EnumC2390Wz0 enumC2390Wz05;
        int i32;
        EnumC7579tT enumC7579tT5;
        String str33;
        int i33;
        long j9;
        String str34;
        ArrayList arrayList6;
        String str35;
        String str36;
        JSONObject jSONObject5;
        int i34;
        int i35;
        int i36;
        int i37;
        String str37;
        String str38;
        int i38;
        String str39;
        String str40;
        String str41;
        int i39;
        int i40;
        int i41;
        String str42;
        UG1 ug19;
        H30 h30;
        C7609ta1 c7609ta14;
        String str43;
        int i42;
        String str44;
        int i43;
        int i44;
        UG1 ug110;
        ArrayList arrayList7;
        C9109za1 c9109za19;
        UG1 ug111;
        C5360ka1 c5360ka15;
        String str45;
        String str46;
        String R;
        String str47;
        String str48 = str;
        String str49 = ": ";
        String str50 = "(";
        String str51 = " ";
        try {
            if (cs instanceof C7609ta1) {
                c7609ta1 = (C7609ta1) cs;
                int i45 = c7609ta1.j0;
                if ((i45 & Integer.MIN_VALUE) != 0) {
                    c7609ta1.j0 = i45 - Integer.MIN_VALUE;
                    Object obj2 = c7609ta1.h0;
                    EnumC7579tT enumC7579tT6 = EnumC7579tT.N;
                    c9109za1 = c7609ta1.j0;
                    EnumC2390Wz0 enumC2390Wz06 = EnumC2390Wz0.O;
                    EnumC2390Wz0 enumC2390Wz07 = EnumC2390Wz0.V;
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    H30 h302 = H30.N;
                    switch (c9109za1) {
                        case 0:
                            LX2.c(obj2);
                            LV a = AbstractC7349sY.a();
                            C8109va1 c8109va1 = new C8109va1(this, str48, null);
                            c7609ta1.Q = this;
                            c7609ta1.R = str48;
                            c7609ta1.j0 = 1;
                            obj2 = KX2.h(a, c8109va1, c7609ta1);
                            if (obj2 == enumC7579tT6) {
                                return enumC7579tT6;
                            }
                            c9109za12 = this;
                            C5360ka1 c5360ka16 = (C5360ka1) obj2;
                            c9109za12.m = c5360ka16.b();
                            T5 unused = c9109za12.l;
                            T5 t52 = new T5(1, 48, "Mission: ".concat(AbstractC1564Pa2.p0(48, str48)), "Mission plan bana rahi hoon…", h302);
                            c9109za12.l = t52;
                            MayaForegroundService.p6.i(t52);
                            e = c9109za12.e();
                            str2 = "message";
                            String l = AbstractC3830eU.l(!AbstractC2396Xa2.p(c9109za12.i) ? "" : AbstractC5894mj.j(AbstractC1564Pa2.s0(c9109za12.i).toString(), "\n\n"), c9109za12.r, "You are Maya's mission executor on an Android phone. You complete a task by calling ONE tool per turn from the TOOL CATALOG, reading each result, and deciding the next call. Rules:\n(1) Only call tools that appear in the catalog, with args matching their params (types shown; '?' = optional).\n(2) READ the OUTPUT SO FAR before deciding — never repeat a call that already succeeded; if a call failed, try a different approach or revise the plan.\n(3) When the plan no longer fits reality, revise it.\n(4) When the task is complete (or truly stuck), emit done with an HONEST short Hinglish report of what actually happened — never claim unverified success. If you stopped only because the USER must answer or act (a yes, a permission, an app to install, a detail with no sensible default), set needs_user=true and put that exact short question in report.\n(5) SLOW WORK: when something needs time to finish (an image generating, a download, a page loading), do NOT spam tools — call sleep(seconds), then look_at_screen to check if it's done; if not, sleep again and re-check. Patience + verify beats guessing.\n(6) EYES: when a tool result is ambiguous, a button/element can't be found, or only the screen can confirm an outcome, use look_at_screen with a precise question — never assume what's on screen.\n(7) TAPPING: read_screen_elements prints a \"#N\" handle at the start of every element's line. Tap with tap_element(id=N) — it is looked up, so it cannot land off-target. tap_text(label) is fine when you want to match by name; tap_coordinates is a LAST resort, because copying x,y is how a tap ends up on the wrong control. If tap_element says the list is stale or tap_text says a label matches several things, that is the tool refusing to guess: call read_screen_elements again and tap the right #N.\n(8) DON'T GIVE UP EARLY. One failed tool call is information, not the end of the mission. Try the other route, look at the screen, or revise the plan. Only emit done-with-failure when you have actually run out of approaches — and then say exactly which ones you tried.\nTOOL CATALOG:\n", e, "\nACTION PROTOCOL — respond with ONE JSON object only, no prose, no markdown:\n{\"thought\":\"one short line\",\n \"action\":\"tool\" | \"revise_plan\" | \"done\",\n \"step\": <plan item number this serves>,\n \"tool\":\"tool_name\", \"args\":{...},\n \"plan\":[\"new step 1\",\"...\"],\n \"success\":true|false,\n \"needs_user\":true|false,\n \"report\":\"chhoti sacchi Hinglish summary\"}");
                            LV a2 = AbstractC7349sY.a();
                            C7859ua1 c7859ua1 = new C7859ua1(c9109za12, str48, null);
                            c7609ta1.Q = c9109za12;
                            c7609ta1.R = str48;
                            c7609ta1.S = c5360ka16;
                            c7609ta1.T = e;
                            c7609ta1.U = l;
                            i = 2;
                            c7609ta1.j0 = 2;
                            h = KX2.h(a2, c7859ua1, c7609ta1);
                            if (h != enumC7579tT6) {
                                return enumC7579tT6;
                            }
                            str3 = str48;
                            str4 = l;
                            c9109za13 = c9109za12;
                            c5360ka1 = c5360ka16;
                            obj2 = h;
                            C8763yC1 c8763yC1 = (C8763yC1) obj2;
                            if (c9109za13.t != i) {
                                String str52 = (String) XT1.g(AbstractC1564Pa2.R(str3));
                                list = AbstractC4716i03.g(str52 != null ? AbstractC1564Pa2.p0(120, str52) : AbstractC1564Pa2.p0(120, str3));
                                enumC2390Wz0 = enumC2390Wz06;
                            } else if (c8763yC1 == null || c8763yC1.a() != 2) {
                                enumC2390Wz0 = enumC2390Wz06;
                                c7609ta1.Q = c9109za13;
                                c7609ta1.R = str3;
                                c7609ta1.S = c5360ka1;
                                c7609ta1.T = str4;
                                c7609ta1.U = null;
                                c7609ta1.j0 = 3;
                                obj2 = c9109za13.m(str3, e, c7609ta1);
                                if (obj2 == enumC7579tT6) {
                                    return enumC7579tT6;
                                }
                                c9109za14 = c9109za13;
                                list = (List) obj2;
                                c9109za13 = c9109za14;
                            } else {
                                File file = W5.a;
                                enumC2390Wz0 = enumC2390Wz06;
                                W5.c("  MISSION: seeding plan from procedure " + c8763yC1.a + " (" + c8763yC1.e + " successes) - skipping the planning call");
                                T5 t53 = c9109za13.l;
                                if (t53 == null) {
                                    t53 = new T5(1, 56, "", null, h302);
                                }
                                T5 a3 = T5.a(t53, null, 0, "Pehle jaise hi kar rahi hoon...", null, null, 55);
                                c9109za13.l = a3;
                                MayaForegroundService.p6.i(a3);
                                list = c8763yC1.d;
                            }
                            if (list.isEmpty()) {
                                list = AbstractC4716i03.g(str3);
                            }
                            c9109za13.n = str3;
                            c9109za13.o = list;
                            c9109za13.d.j(c5360ka1.b(), list);
                            File file2 = W5.a;
                            W5.c("==== MISSION: " + str3 + "\nPLAN: " + list);
                            UG1 ug112 = new UG1();
                            ArrayList arrayList8 = new ArrayList(UK.t(list, 10));
                            int i46 = 0;
                            for (Object obj3 : list) {
                                String str53 = str4;
                                int i47 = i46 + 1;
                                if (i46 < 0) {
                                    TK.s();
                                    throw null;
                                }
                                arrayList8.add(new C8233w5(i47, (String) obj3));
                                i46 = i47;
                                str4 = str53;
                            }
                            String str54 = str4;
                            ug112.N = arrayList8;
                            t5 = c9109za13.l;
                            if (t5 == null) {
                                t5 = new T5(1, 56, "", null, h302);
                            }
                            T5 a4 = T5.a(t5, (List) ug112.N, 2, "Chalu…", null, null, 49);
                            c9109za13.l = a4;
                            MayaForegroundService.p6.i(a4);
                            long currentTimeMillis = System.currentTimeMillis();
                            i2 = c9109za13.t;
                            if (i2 == 1) {
                                j = 600000;
                            } else if (i2 == 2) {
                                j = 2700000;
                            } else {
                                if (i2 != 3) {
                                    throw null;
                                }
                                j = 1800000;
                            }
                            long j10 = j + currentTimeMillis;
                            i3 = c9109za13.t;
                            if (i3 == 1) {
                                i4 = 24;
                            } else if (i3 == 2) {
                                i4 = 60;
                            } else {
                                if (i3 != 3) {
                                    throw null;
                                }
                                i4 = 48;
                            }
                            arrayList = new ArrayList();
                            str5 = "(abhi koi tool nahi chala)";
                            str6 = str54;
                            i5 = i4;
                            enumC7579tT = enumC7579tT6;
                            str7 = "success";
                            enumC2390Wz02 = enumC2390Wz07;
                            c7609ta12 = c7609ta1;
                            str8 = "";
                            i6 = 0;
                            i7 = 0;
                            i8 = 0;
                            i9 = 0;
                            c5360ka12 = c5360ka1;
                            str9 = str3;
                            c9109za1 = c9109za13;
                            ug1 = ug112;
                            ug12 = new UG1();
                            j2 = j10;
                            if (i7 < i5) {
                                i10 = i6;
                                if (AbstractC5815mP0.d(c9109za1.a) && System.currentTimeMillis() < j2) {
                                    c9109za1.j = i7;
                                    String str55 = c9109za1.p;
                                    C7609ta1 c7609ta15 = c7609ta12;
                                    if (str55 != null) {
                                        c9109za1.p = null;
                                        String str56 = (String) ug12.N;
                                        if (str56 == null || (str47 = str56.concat(str51)) == null) {
                                            i44 = i5;
                                            str47 = "";
                                        } else {
                                            i44 = i5;
                                        }
                                        ug12.N = AbstractC3830eU.j(str47, "USER just said (live, highest priority — adjust accordingly): ", str55);
                                        C0108Ba1 c0108Ba1 = new C0108Ba1(arrayList.size() + 1, System.currentTimeMillis(), "user_guidance", "", str55, true);
                                        arrayList.add(c0108Ba1);
                                        i43 = i7;
                                        c9109za1.d.b(c5360ka12.b(), c0108Ba1);
                                        T5 t54 = c9109za1.l;
                                        if (t54 == null) {
                                            t54 = new T5(1, 56, "", null, h302);
                                        }
                                        T5 a5 = T5.a(t54, null, 0, "User ne bola: ".concat(AbstractC1564Pa2.p0(60, str55)), null, null, 55);
                                        c9109za1.l = a5;
                                        MayaForegroundService.p6.i(a5);
                                        File file3 = W5.a;
                                        W5.c("  MISSION GUIDE: ".concat(str55));
                                    } else {
                                        i43 = i7;
                                        i44 = i5;
                                    }
                                    List list2 = (List) ug1.N;
                                    String str57 = (String) ug12.N;
                                    String R2 = SK.R(list2, "\n", null, null, C3995f81.T, 30);
                                    if (arrayList.isEmpty()) {
                                        R = "(khaali — no tools run yet)";
                                        arrayList7 = arrayList;
                                        c9109za19 = c9109za1;
                                        ug111 = ug12;
                                        c5360ka15 = c5360ka12;
                                        str45 = str5;
                                        str46 = str57;
                                        ug110 = ug1;
                                    } else {
                                        ug110 = ug1;
                                        ArrayList arrayList9 = new ArrayList(UK.t(arrayList, 10));
                                        Iterator it = arrayList.iterator();
                                        int i48 = 0;
                                        C9109za1 c9109za110 = c9109za1;
                                        while (it.hasNext()) {
                                            Object next = it.next();
                                            int i49 = i48 + 1;
                                            if (i48 < 0) {
                                                TK.s();
                                                throw null;
                                            }
                                            Iterator it2 = it;
                                            C0108Ba1 c0108Ba12 = (C0108Ba1) next;
                                            ArrayList arrayList10 = arrayList;
                                            int i50 = i48 >= arrayList.size() + (-3) ? 400 : 120;
                                            int i51 = c0108Ba12.a;
                                            C5360ka1 c5360ka17 = c5360ka12;
                                            C9109za1 c9109za111 = c9109za110;
                                            String p0 = AbstractC1564Pa2.p0(120, c0108Ba12.c);
                                            String str58 = c0108Ba12.d ? "OK" : "FAIL";
                                            UG1 ug113 = ug12;
                                            String p02 = AbstractC1564Pa2.p0(i50, c0108Ba12.e.replace('\n', ' '));
                                            StringBuilder h2 = AbstractC1815Rl1.h("#", i51, str51);
                                            AbstractC3637di0.o(h2, c0108Ba12.b, str50, p0, ") -> ");
                                            h2.append(str58);
                                            h2.append(str49);
                                            h2.append(p02);
                                            arrayList9.add(h2.toString());
                                            it = it2;
                                            i48 = i49;
                                            arrayList = arrayList10;
                                            c5360ka12 = c5360ka17;
                                            c9109za110 = c9109za111;
                                            ug12 = ug113;
                                            str57 = str57;
                                            str5 = str5;
                                        }
                                        arrayList7 = arrayList;
                                        c9109za19 = c9109za110;
                                        ug111 = ug12;
                                        c5360ka15 = c5360ka12;
                                        str45 = str5;
                                        str46 = str57;
                                        R = SK.R(arrayList9, "\n", null, null, null, 62);
                                    }
                                    long f = BU2.f((j2 - System.currentTimeMillis()) / 60000, 0L);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("TASK: " + str9);
                                    sb.append("\nPLAN:\n");
                                    sb.append(R2);
                                    sb.append("\nOUTPUT SO FAR (oldest first):\n");
                                    sb.append(R);
                                    sb.append('\n');
                                    String str59 = str45;
                                    sb.append("LAST RESULT: ".concat(AbstractC1564Pa2.p0(600, str59)));
                                    sb.append('\n');
                                    int i52 = i44;
                                    StringBuilder p = AbstractC5894mj.p(i43 + 1, i52, "BUDGET: tool call ", "/", ", ~");
                                    p.append(f);
                                    p.append(" min left.");
                                    sb.append(p.toString());
                                    sb.append('\n');
                                    if (str46 != null) {
                                        sb.append("CORRECTION: ".concat(str46));
                                        sb.append('\n');
                                    }
                                    sb.append("Decide the single next action per the ACTION PROTOCOL.");
                                    String sb2 = sb.toString();
                                    UG1 ug114 = ug111;
                                    ug114.N = null;
                                    C9109za1 c9109za112 = c9109za19;
                                    c7609ta15.Q = c9109za112;
                                    c7609ta15.R = str9;
                                    C5360ka1 c5360ka18 = c5360ka15;
                                    c7609ta15.S = c5360ka18;
                                    String str60 = str6;
                                    c7609ta15.T = str60;
                                    UG1 ug115 = ug110;
                                    c7609ta15.U = ug115;
                                    arrayList2 = arrayList7;
                                    c7609ta15.V = arrayList2;
                                    str10 = str51;
                                    String str61 = str8;
                                    c7609ta15.W = str61;
                                    c7609ta15.X = str59;
                                    c7609ta15.Y = ug114;
                                    c7609ta15.a0 = j2;
                                    c7609ta15.c0 = i52;
                                    long j11 = j2;
                                    int i53 = i43;
                                    c7609ta15.d0 = i53;
                                    c7609ta15.e0 = i10;
                                    int i54 = i8;
                                    c7609ta15.f0 = i54;
                                    int i55 = i9;
                                    c7609ta15.g0 = i55;
                                    c7609ta15.j0 = 4;
                                    Object d = c9109za112.d(str60, sb2, c7609ta15);
                                    EnumC7579tT enumC7579tT7 = enumC7579tT;
                                    if (d == enumC7579tT7) {
                                        return enumC7579tT7;
                                    }
                                    enumC7579tT = enumC7579tT7;
                                    str13 = str61;
                                    str12 = str59;
                                    ug13 = ug115;
                                    i11 = i52;
                                    i12 = i54;
                                    i9 = i55;
                                    i7 = i53;
                                    obj = d;
                                    j3 = j11;
                                    ug12 = ug114;
                                    c9109za1 = c9109za112;
                                    c7609ta12 = c7609ta15;
                                    c5360ka12 = c5360ka18;
                                    str11 = str60;
                                    C5615lb2 c5615lb2 = (C5615lb2) obj;
                                    long j12 = j3;
                                    str34 = c5615lb2.a;
                                    if (str34 == null) {
                                        EnumC3257cC enumC3257cC = c5615lb2.e;
                                        c9109za1.getClass();
                                        EnumC2390Wz0 c = c(enumC3257cC);
                                        File file4 = W5.a;
                                        W5.c("  MISSION: brain gave nothing fault=" + c5615lb2.e + " -> " + c.name());
                                        String b = c5360ka12.b();
                                        switch (c.ordinal()) {
                                            case 3:
                                                str44 = "free key ka aaj ka quota khatam";
                                                break;
                                            case 4:
                                                str44 = "rate-limit";
                                                break;
                                            case 5:
                                                str44 = "key ka issue";
                                                break;
                                            case 6:
                                                str44 = "network nahi";
                                                break;
                                            case 7:
                                                str44 = "model ne mana kiya";
                                                break;
                                            case 8:
                                                str44 = "plan ne mana kiya";
                                                break;
                                            default:
                                                str44 = "model busy ya bahut slow";
                                                break;
                                        }
                                        c9109za1.i(b, c, AbstractC3830eU.k("Sub-agent brain jawab nahi de raha (", str44, ") — mission ruk gaya. ", h((List) ug13.N)), c5615lb2.b());
                                        return c0589Fq2;
                                    }
                                    String c2 = OZ2.c(str34);
                                    if (c2 == null) {
                                        str35 = str11;
                                        arrayList6 = arrayList2;
                                        str36 = str9;
                                    } else {
                                        arrayList6 = arrayList2;
                                        str35 = str11;
                                        int K = AbstractC1564Pa2.K(c2, '{', 0, false, 6);
                                        str36 = str9;
                                        int P = AbstractC1564Pa2.P(c2, '}', 0, 6);
                                        if (K >= 0 && P > K) {
                                            jSONObject5 = new JSONObject(c2.substring(K, P + 1));
                                            if (jSONObject5 != null) {
                                                int i56 = i10 + 1;
                                                File file5 = W5.a;
                                                W5.c("  MISSION: unparseable reply (" + i56 + "x): " + AbstractC1564Pa2.p0(160, str34));
                                                if (i56 >= 3) {
                                                    String b2 = c5360ka12.b();
                                                    List list3 = (List) ug13.N;
                                                    c9109za1.getClass();
                                                    c9109za1.i(b2, enumC2390Wz02, "Sub-agent baar-baar galat format me jawab de raha tha — mission ruk gaya. " + h(list3), null);
                                                    return c0589Fq2;
                                                }
                                                ug12.N = "Your last reply was NOT a valid JSON object. Reply with ONLY the single JSON object per the ACTION PROTOCOL — no prose, no markdown.";
                                                str5 = str12;
                                                ug1 = ug13;
                                                j2 = j12;
                                                str9 = str36;
                                                i6 = i56;
                                                str51 = str10;
                                                str6 = str35;
                                                int i57 = i11;
                                                str8 = str13;
                                                arrayList = arrayList6;
                                                i8 = i12;
                                                i5 = i57;
                                            } else {
                                                EnumC2390Wz0 enumC2390Wz08 = enumC2390Wz02;
                                                File file6 = W5.a;
                                                W5.c("  MISSION ACTION: ".concat(AbstractC1564Pa2.p0(300, jSONObject5.toString())));
                                                String optString2 = jSONObject5.optString("action");
                                                if (TX2.b(optString2, "done")) {
                                                    boolean optBoolean = jSONObject5.optBoolean(str7, true);
                                                    String optString3 = jSONObject5.optString("report");
                                                    if (AbstractC2396Xa2.p(optString3)) {
                                                        optString3 = optBoolean ? "Mission poora ho gaya ✅" : "Mission poora nahi ho paya.";
                                                    }
                                                    if (optBoolean) {
                                                        Iterable iterable = (Iterable) ug13.N;
                                                        ArrayList arrayList11 = new ArrayList(UK.t(iterable, 10));
                                                        Iterator it3 = iterable.iterator();
                                                        while (it3.hasNext()) {
                                                            arrayList11.add(C8233w5.a((C8233w5) it3.next(), 0, 3, 3));
                                                        }
                                                        ug13.N = arrayList11;
                                                    }
                                                    T5 t55 = c9109za1.l;
                                                    if (t55 == null) {
                                                        t55 = new T5(1, 56, "", null, h302);
                                                    }
                                                    T5 a6 = T5.a(t55, (List) ug13.N, 0, null, null, null, 61);
                                                    c9109za1.l = a6;
                                                    MayaForegroundService.p6.i(a6);
                                                    c9109za1.i(c5360ka12.b(), optBoolean ? EnumC2390Wz0.N : jSONObject5.optBoolean("needs_user", false) ? enumC2390Wz0 : enumC2390Wz08, optString3, null);
                                                    return c0589Fq2;
                                                }
                                                String str62 = str7;
                                                if (TX2.b(optString2, "revise_plan")) {
                                                    JSONArray optJSONArray = jSONObject5.optJSONArray("plan");
                                                    if (optJSONArray != null) {
                                                        C9204zy0 v = BU2.v(0, optJSONArray.length());
                                                        ug19 = ug12;
                                                        ArrayList arrayList12 = new ArrayList(UK.t(v, 10));
                                                        Iterator it4 = v.iterator();
                                                        while (((C8954yy0) it4).hasNext()) {
                                                            arrayList12.add(optJSONArray.optString(((AbstractC7704ty0) it4).a()));
                                                        }
                                                        ArrayList arrayList13 = new ArrayList();
                                                        Iterator it5 = arrayList12.iterator();
                                                        while (it5.hasNext()) {
                                                            Object next2 = it5.next();
                                                            if (!AbstractC2396Xa2.p((String) next2)) {
                                                                arrayList13.add(next2);
                                                            }
                                                        }
                                                        h30 = arrayList13;
                                                    } else {
                                                        ug19 = ug12;
                                                        h30 = null;
                                                    }
                                                    if (h30 == null) {
                                                        h30 = h302;
                                                    }
                                                    int i58 = i12 + 1;
                                                    if (h30.isEmpty() || i58 > 3) {
                                                        c7609ta14 = c7609ta12;
                                                        str43 = str62;
                                                        str5 = AbstractC1815Rl1.g("FAIL: plan revision rejected (", h30.isEmpty() ? "empty plan" : "too many revisions", ") — continue with the current plan or emit done.");
                                                    } else {
                                                        Iterable iterable2 = (Iterable) ug13.N;
                                                        if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                                                            i42 = 0;
                                                        } else {
                                                            Iterator it6 = iterable2.iterator();
                                                            i42 = 0;
                                                            while (it6.hasNext()) {
                                                                if (((C8233w5) it6.next()).d() == 3 && (i42 = i42 + 1) < 0) {
                                                                    TK.r();
                                                                    throw null;
                                                                }
                                                            }
                                                        }
                                                        c9109za1.d.j(c5360ka12.b(), h30);
                                                        ArrayList arrayList14 = new ArrayList(UK.t(h30, 10));
                                                        Iterator it7 = h30.iterator();
                                                        int i59 = 0;
                                                        while (it7.hasNext()) {
                                                            Object next3 = it7.next();
                                                            Iterator it8 = it7;
                                                            int i60 = i59 + 1;
                                                            if (i59 < 0) {
                                                                TK.s();
                                                                throw null;
                                                            }
                                                            C7609ta1 c7609ta16 = c7609ta12;
                                                            String str63 = str62;
                                                            arrayList14.add(new C8233w5(i60, (String) next3, i59 < i42 ? 3 : 1));
                                                            i59 = i60;
                                                            c7609ta12 = c7609ta16;
                                                            str62 = str63;
                                                            it7 = it8;
                                                        }
                                                        c7609ta14 = c7609ta12;
                                                        str43 = str62;
                                                        ug13.N = arrayList14;
                                                        c9109za1.o = h30;
                                                        File file7 = W5.a;
                                                        W5.c("  MISSION REVISED PLAN (" + i58 + "): " + h30);
                                                        T5 t56 = c9109za1.l;
                                                        if (t56 == null) {
                                                            t56 = new T5(1, 56, "", null, h302);
                                                        }
                                                        T5 a7 = T5.a(t56, (List) ug13.N, 0, "Plan update kiya", null, null, 53);
                                                        c9109za1.l = a7;
                                                        MayaForegroundService.p6.i(a7);
                                                        str5 = "Plan revised. Continue with the new plan.";
                                                    }
                                                    ug1 = ug13;
                                                    ug12 = ug19;
                                                    c7609ta12 = c7609ta14;
                                                    i5 = i11;
                                                    str7 = str43;
                                                    str9 = str36;
                                                    i6 = 0;
                                                    str8 = str13;
                                                    enumC2390Wz02 = enumC2390Wz08;
                                                    j2 = j12;
                                                    arrayList = arrayList6;
                                                    i8 = i58;
                                                    str51 = str10;
                                                    str6 = str35;
                                                } else {
                                                    UG1 ug116 = ug12;
                                                    C7609ta1 c7609ta17 = c7609ta12;
                                                    str15 = AbstractC8195vw.k("tool", jSONObject5);
                                                    jSONObject = jSONObject5.optJSONObject("args");
                                                    if (jSONObject == null) {
                                                        jSONObject = new JSONObject();
                                                    }
                                                    if (!AbstractC2396Xa2.p(str15)) {
                                                        c9109za1.getClass();
                                                        Map map = AbstractC2650Zm0.a;
                                                        int i61 = c9109za1.t;
                                                        Set set = u;
                                                        if (AbstractC3637di0.f(i61)) {
                                                            set = AbstractC7835uU1.e(set, AbstractC2650Zm0.b);
                                                        }
                                                        if (!set.contains(str15) && c9109za1.s.contains(str15)) {
                                                            String str64 = str15 + "|" + jSONObject;
                                                            String str65 = "sleep";
                                                            if (TX2.b(str15, "sleep")) {
                                                                i36 = 0;
                                                            } else {
                                                                if (TX2.b(str64, str13)) {
                                                                    i35 = i9 + 1;
                                                                    i34 = 3;
                                                                } else {
                                                                    i34 = 3;
                                                                    i35 = 0;
                                                                }
                                                                if (i35 == i34) {
                                                                    str5 = "STOP: you called the EXACT same tool with the same args 3 times. Do something DIFFERENT or emit done with an honest report.";
                                                                    ug1 = ug13;
                                                                    i9 = i35;
                                                                    ug12 = ug116;
                                                                    str51 = str10;
                                                                    str7 = str62;
                                                                    arrayList = arrayList6;
                                                                    str6 = str35;
                                                                    str9 = str36;
                                                                    i6 = 0;
                                                                    i8 = i12;
                                                                    i5 = i11;
                                                                    str8 = str64;
                                                                    c7609ta12 = c7609ta17;
                                                                    enumC2390Wz02 = enumC2390Wz08;
                                                                    j2 = j12;
                                                                } else {
                                                                    if (i35 > i34) {
                                                                        c9109za1.i(c5360ka12.b(), enumC2390Wz08, AbstractC3830eU.k("Ek hi tool baar-baar repeat ho raha tha (", str15, ") — mission rok diya. ", h((List) ug13.N)), null);
                                                                        return c0589Fq2;
                                                                    }
                                                                    i36 = i35;
                                                                }
                                                            }
                                                            if (!TX2.b(str15, "sleep")) {
                                                                i7++;
                                                            }
                                                            enumC2390Wz03 = enumC2390Wz08;
                                                            int l2 = BU2.l(jSONObject5.optInt("step", 0), 0, ((List) ug13.N).size());
                                                            if (l2 > 0) {
                                                                Iterable iterable3 = (Iterable) ug13.N;
                                                                i37 = i36;
                                                                i38 = i12;
                                                                ArrayList arrayList15 = new ArrayList(UK.t(iterable3, 10));
                                                                Iterator it9 = iterable3.iterator();
                                                                int i62 = 0;
                                                                while (it9.hasNext()) {
                                                                    Object next4 = it9.next();
                                                                    int i63 = i62 + 1;
                                                                    if (i62 < 0) {
                                                                        TK.s();
                                                                        throw null;
                                                                    }
                                                                    C8233w5 c8233w5 = (C8233w5) next4;
                                                                    Iterator it10 = it9;
                                                                    if (i63 < l2) {
                                                                        str41 = str64;
                                                                        i40 = 3;
                                                                        if (c8233w5.d() != 3) {
                                                                            c8233w5 = C8233w5.a(c8233w5, 0, 3, 3);
                                                                            i41 = i63;
                                                                            str42 = str65;
                                                                            arrayList15.add(c8233w5);
                                                                            i62 = i41;
                                                                            it9 = it10;
                                                                            str64 = str41;
                                                                            str65 = str42;
                                                                        } else {
                                                                            i39 = 0;
                                                                        }
                                                                    } else {
                                                                        str41 = str64;
                                                                        i39 = 0;
                                                                        i40 = 3;
                                                                    }
                                                                    i41 = i63;
                                                                    if (i63 == l2) {
                                                                        str42 = str65;
                                                                        if (c8233w5.d() == 1) {
                                                                            c8233w5 = C8233w5.a(c8233w5, i39, 2, i40);
                                                                            arrayList15.add(c8233w5);
                                                                            i62 = i41;
                                                                            it9 = it10;
                                                                            str64 = str41;
                                                                            str65 = str42;
                                                                        }
                                                                        arrayList15.add(c8233w5);
                                                                        i62 = i41;
                                                                        it9 = it10;
                                                                        str64 = str41;
                                                                        str65 = str42;
                                                                    }
                                                                    str42 = str65;
                                                                    arrayList15.add(c8233w5);
                                                                    i62 = i41;
                                                                    it9 = it10;
                                                                    str64 = str41;
                                                                    str65 = str42;
                                                                }
                                                                str37 = str64;
                                                                str38 = str65;
                                                                ug13.N = arrayList15;
                                                            } else {
                                                                i37 = i36;
                                                                str37 = str64;
                                                                str38 = "sleep";
                                                                i38 = i12;
                                                            }
                                                            T5 t57 = c9109za1.l;
                                                            if (t57 == null) {
                                                                t57 = new T5(1, 56, "", null, h302);
                                                            }
                                                            T5 t58 = t57;
                                                            List list4 = (List) ug13.N;
                                                            Integer a8 = GX2.a(l2);
                                                            Integer num = a8.intValue() > 0 ? a8 : null;
                                                            String optString4 = jSONObject5.optString("thought");
                                                            if (AbstractC2396Xa2.p(optString4)) {
                                                                optString4 = str15;
                                                            }
                                                            T5 a9 = T5.a(t58, list4, 0, AbstractC1564Pa2.p0(80, optString4), num, null, 37);
                                                            c9109za1.l = a9;
                                                            MayaForegroundService.p6.i(a9);
                                                            File file8 = W5.a;
                                                            AbstractC8195vw.z(AbstractC8195vw.l("  MISSION TOOL #", i7, str49, str15, str50), AbstractC1564Pa2.p0(200, jSONObject.toString()), ")");
                                                            if (C0157Bm2.p.contains(str15)) {
                                                                Context context = MayaApplication.N;
                                                                if (MayaApplication.N == null ? false : !WZ2.a(r2)) {
                                                                    c9109za1.i(c5360ka12.b(), enumC2390Wz0, "Phone lock ho gaya — unlock karke dobara bolo. " + h((List) ug13.N), null);
                                                                    return c0589Fq2;
                                                                }
                                                            }
                                                            EnumC2390Wz0 enumC2390Wz09 = enumC2390Wz0;
                                                            JSONObject b3 = AbstractC0004Aa1.b(jSONObject);
                                                            long o = c9109za1.o(str15, b3);
                                                            String optString5 = b3.optString("command");
                                                            if (AbstractC2396Xa2.p(optString5)) {
                                                                optString5 = b3.optString("name");
                                                            }
                                                            String a10 = AbstractC3637di0.f(c9109za1.t) ? AbstractC2650Zm0.a(str15, optString5) : null;
                                                            String U = C0767Hj0.e0.U(str15);
                                                            str18 = str49;
                                                            str19 = str50;
                                                            c9109za1.q = new C1954Su0(str15, optString5, System.currentTimeMillis());
                                                            if (U != null) {
                                                                str40 = str62;
                                                                str39 = str2;
                                                                jSONObject3 = new JSONObject().put(str40, false).put(str39, U);
                                                            } else {
                                                                str39 = str2;
                                                                str40 = str62;
                                                                if (a10 != null) {
                                                                    W5.c("  MISSION: refused " + str15 + " - waits for a person");
                                                                    jSONObject3 = new JSONObject().put(str40, false).put(str39, a10);
                                                                } else if (TX2.b(str15, str38)) {
                                                                    c7609ta1 = c7609ta17;
                                                                    c7609ta1.Q = c9109za1;
                                                                    str14 = str36;
                                                                    c7609ta1.R = str14;
                                                                    c7609ta1.S = c5360ka12;
                                                                    str20 = str35;
                                                                    c7609ta1.T = str20;
                                                                    c7609ta1.U = ug13;
                                                                    ArrayList arrayList16 = arrayList6;
                                                                    c7609ta1.V = arrayList16;
                                                                    String str66 = str37;
                                                                    c7609ta1.W = str66;
                                                                    c7609ta1.X = ug116;
                                                                    c7609ta1.Y = str15;
                                                                    c7609ta1.Z = jSONObject;
                                                                    j4 = j12;
                                                                    c7609ta1.a0 = j4;
                                                                    enumC2390Wz04 = enumC2390Wz09;
                                                                    int i64 = i11;
                                                                    c7609ta1.c0 = i64;
                                                                    c7609ta1.d0 = i7;
                                                                    str17 = str66;
                                                                    c7609ta1.e0 = 0;
                                                                    int i65 = i38;
                                                                    c7609ta1.f0 = i65;
                                                                    str21 = str39;
                                                                    int i66 = i37;
                                                                    c7609ta1.g0 = i66;
                                                                    i16 = i65;
                                                                    c7609ta1.j0 = 5;
                                                                    Object g = c9109za1.g(jSONObject, c7609ta1);
                                                                    str16 = str40;
                                                                    enumC7579tT2 = enumC7579tT;
                                                                    if (g == enumC7579tT2) {
                                                                        return enumC7579tT2;
                                                                    }
                                                                    c5360ka13 = c5360ka12;
                                                                    i14 = i66;
                                                                    ug14 = ug116;
                                                                    i13 = 0;
                                                                    arrayList3 = arrayList16;
                                                                    i15 = i64;
                                                                    obj2 = g;
                                                                    c9109za17 = c9109za1;
                                                                    JSONObject jSONObject6 = (JSONObject) obj2;
                                                                    enumC7579tT = enumC7579tT2;
                                                                    i28 = i13;
                                                                    j8 = j4;
                                                                    arrayList5 = arrayList3;
                                                                    c5360ka12 = c5360ka13;
                                                                    str27 = str17;
                                                                    c1954Su0 = null;
                                                                    str31 = str15;
                                                                    i27 = i15;
                                                                    ug18 = ug13;
                                                                    str29 = str21;
                                                                    str30 = str16;
                                                                    str32 = str14;
                                                                    jSONObject3 = jSONObject6;
                                                                    C7609ta1 c7609ta18 = c7609ta1;
                                                                    jSONObject4 = jSONObject;
                                                                    ug12 = ug14;
                                                                    i29 = i7;
                                                                    c7609ta13 = c7609ta18;
                                                                    int i67 = i14;
                                                                    i30 = i16;
                                                                    i31 = i67;
                                                                    c9109za18 = c9109za17;
                                                                    c9109za18.q = c1954Su0;
                                                                    boolean optBoolean2 = jSONObject3.optBoolean(str30);
                                                                    str7 = str30;
                                                                    optString = jSONObject3.optString(str29, optBoolean2 ? "ok" : "failed");
                                                                    str2 = str29;
                                                                    C0108Ba1 c0108Ba13 = new C0108Ba1(arrayList5.size() + 1, System.currentTimeMillis(), str31, AbstractC1564Pa2.p0(300, jSONObject4.toString()), optString, optBoolean2);
                                                                    arrayList5.add(c0108Ba13);
                                                                    c9109za18.d.b(c5360ka12.b(), c0108Ba13);
                                                                    if (AbstractC0004Aa1.a(optString)) {
                                                                        File file9 = W5.a;
                                                                        W5.c("  MISSION HAND-BACK: " + str31 + " staged a preview — stopping for the user");
                                                                        c9109za18.i(c5360ka12.b(), enumC2390Wz04, AbstractC3830eU.k("Is step ke liye tumhari haan chahiye, isliye mission yahin rok diya. ", str31, " ne ye taiyaar kiya hai:\n", optString), null);
                                                                        return c0589Fq2;
                                                                    }
                                                                    enumC2390Wz05 = enumC2390Wz04;
                                                                    String concat = (optBoolean2 ? "OK: " : "FAIL: ").concat(optString);
                                                                    File file10 = W5.a;
                                                                    W5.c("  MISSION RESULT: ".concat(AbstractC1564Pa2.p0(160, concat)));
                                                                    c7609ta13.Q = c9109za18;
                                                                    c7609ta13.R = str32;
                                                                    c7609ta13.S = c5360ka12;
                                                                    c7609ta13.T = str20;
                                                                    c7609ta13.U = ug18;
                                                                    c7609ta13.V = arrayList5;
                                                                    c7609ta13.W = str27;
                                                                    c7609ta13.X = concat;
                                                                    c7609ta13.Y = ug12;
                                                                    c7609ta13.Z = null;
                                                                    String str67 = str32;
                                                                    long j13 = j8;
                                                                    c7609ta13.a0 = j13;
                                                                    c7609ta13.c0 = i27;
                                                                    int i68 = i29;
                                                                    c7609ta13.d0 = i68;
                                                                    i32 = i28;
                                                                    c7609ta13.e0 = i32;
                                                                    c7609ta13.f0 = i30;
                                                                    c7609ta13.g0 = i31;
                                                                    c7609ta13.j0 = 8;
                                                                    enumC7579tT5 = enumC7579tT;
                                                                    if (AbstractC4040fJ2.d(400L, c7609ta13) == enumC7579tT5) {
                                                                        return enumC7579tT5;
                                                                    }
                                                                    arrayList = arrayList5;
                                                                    str8 = str27;
                                                                    c7609ta12 = c7609ta13;
                                                                    str33 = str67;
                                                                    i33 = i27;
                                                                    i9 = i31;
                                                                    i8 = i30;
                                                                    j9 = j13;
                                                                    str5 = concat;
                                                                    i7 = i68;
                                                                    c9109za1 = c9109za18;
                                                                    enumC7579tT = enumC7579tT5;
                                                                    enumC2390Wz0 = enumC2390Wz05;
                                                                    i6 = i32;
                                                                    str50 = str19;
                                                                    str9 = str33;
                                                                    enumC2390Wz02 = enumC2390Wz03;
                                                                    long j14 = j9;
                                                                    i5 = i33;
                                                                    ug1 = ug18;
                                                                    j2 = j14;
                                                                    str51 = str10;
                                                                    str6 = str20;
                                                                    str49 = str18;
                                                                } else {
                                                                    enumC2390Wz04 = enumC2390Wz09;
                                                                    str24 = str40;
                                                                    str25 = str39;
                                                                    int i69 = i38;
                                                                    c7609ta1 = c7609ta17;
                                                                    int i70 = i11;
                                                                    j5 = j12;
                                                                    arrayList5 = arrayList6;
                                                                    str20 = str35;
                                                                    str23 = str36;
                                                                    str27 = str37;
                                                                    ug15 = ug116;
                                                                    if (TX2.b(str15, "look_at_screen")) {
                                                                        String optString6 = jSONObject.optString("question");
                                                                        c7609ta1.Q = c9109za1;
                                                                        c7609ta1.R = str23;
                                                                        c7609ta1.S = c5360ka12;
                                                                        c7609ta1.T = str20;
                                                                        c7609ta1.U = ug13;
                                                                        c7609ta1.V = arrayList5;
                                                                        c7609ta1.W = str27;
                                                                        c7609ta1.X = ug15;
                                                                        c7609ta1.Y = str15;
                                                                        c7609ta1.Z = jSONObject;
                                                                        c7609ta1.a0 = j5;
                                                                        c7609ta1.c0 = i70;
                                                                        c7609ta1.d0 = i7;
                                                                        i20 = i7;
                                                                        c7609ta1.e0 = 0;
                                                                        c7609ta1.f0 = i69;
                                                                        int i71 = i37;
                                                                        c7609ta1.g0 = i71;
                                                                        i19 = i71;
                                                                        c7609ta1.j0 = 6;
                                                                        Object l3 = c9109za1.l(optString6, c7609ta1);
                                                                        enumC7579tT3 = enumC7579tT;
                                                                        if (l3 == enumC7579tT3) {
                                                                            return enumC7579tT3;
                                                                        }
                                                                        c5360ka14 = c5360ka12;
                                                                        arrayList4 = arrayList5;
                                                                        str22 = str27;
                                                                        i18 = i69;
                                                                        i17 = 0;
                                                                        i21 = i70;
                                                                        obj2 = l3;
                                                                        c9109za16 = c9109za1;
                                                                        JSONObject jSONObject7 = (JSONObject) obj2;
                                                                        j8 = j5;
                                                                        i29 = i20;
                                                                        str27 = str22;
                                                                        arrayList5 = arrayList4;
                                                                        i30 = i18;
                                                                        i31 = i19;
                                                                        str31 = str15;
                                                                        i27 = i21;
                                                                        i28 = i17;
                                                                        enumC7579tT = enumC7579tT3;
                                                                        c7609ta13 = c7609ta1;
                                                                        str29 = str25;
                                                                        c5360ka12 = c5360ka14;
                                                                        c1954Su0 = null;
                                                                        jSONObject4 = jSONObject;
                                                                        ug12 = ug15;
                                                                        ug18 = ug13;
                                                                        str30 = str24;
                                                                        str32 = str23;
                                                                        jSONObject3 = jSONObject7;
                                                                        c9109za18 = c9109za16;
                                                                        c9109za18.q = c1954Su0;
                                                                        boolean optBoolean22 = jSONObject3.optBoolean(str30);
                                                                        str7 = str30;
                                                                        optString = jSONObject3.optString(str29, optBoolean22 ? "ok" : "failed");
                                                                        str2 = str29;
                                                                        C0108Ba1 c0108Ba132 = new C0108Ba1(arrayList5.size() + 1, System.currentTimeMillis(), str31, AbstractC1564Pa2.p0(300, jSONObject4.toString()), optString, optBoolean22);
                                                                        arrayList5.add(c0108Ba132);
                                                                        c9109za18.d.b(c5360ka12.b(), c0108Ba132);
                                                                        if (AbstractC0004Aa1.a(optString)) {
                                                                        }
                                                                    } else {
                                                                        C8609xa1 c8609xa1 = new C8609xa1(c9109za1, str15, b3, null);
                                                                        c7609ta1.Q = c9109za1;
                                                                        c7609ta1.R = str23;
                                                                        c7609ta1.S = c5360ka12;
                                                                        c7609ta1.T = str20;
                                                                        c7609ta1.U = ug13;
                                                                        c7609ta1.V = arrayList5;
                                                                        c7609ta1.W = str27;
                                                                        c7609ta1.X = ug15;
                                                                        c7609ta1.Y = str15;
                                                                        c7609ta1.Z = jSONObject;
                                                                        c7609ta1.a0 = j5;
                                                                        c7609ta1.c0 = i70;
                                                                        i23 = i7;
                                                                        c7609ta1.d0 = i23;
                                                                        c7609ta1.e0 = 0;
                                                                        c7609ta1.f0 = i69;
                                                                        i24 = i69;
                                                                        int i72 = i37;
                                                                        c7609ta1.g0 = i72;
                                                                        i26 = i70;
                                                                        str28 = str20;
                                                                        c7609ta1.b0 = o;
                                                                        i22 = i72;
                                                                        c7609ta1.j0 = 7;
                                                                        Object e2 = AbstractC6067nP2.e(o, c8609xa1, c7609ta1);
                                                                        enumC7579tT4 = enumC7579tT;
                                                                        if (e2 == enumC7579tT4) {
                                                                            return enumC7579tT4;
                                                                        }
                                                                        ug16 = ug15;
                                                                        ug17 = ug13;
                                                                        j6 = j5;
                                                                        j7 = o;
                                                                        i25 = 0;
                                                                        obj2 = e2;
                                                                        str26 = str23;
                                                                        c9109za15 = c9109za1;
                                                                        jSONObject2 = (JSONObject) obj2;
                                                                        if (jSONObject2 != null) {
                                                                            str30 = str24;
                                                                            String str68 = str26;
                                                                            String str69 = str15;
                                                                            str29 = str25;
                                                                            jSONObject3 = new JSONObject().put(str30, false).put(str29, "tool timed out after " + (j7 / 1000) + "s");
                                                                            str32 = str68;
                                                                            enumC7579tT = enumC7579tT4;
                                                                            i27 = i26;
                                                                            j8 = j6;
                                                                            str31 = str69;
                                                                            ug18 = ug17;
                                                                            c1954Su0 = null;
                                                                        } else {
                                                                            String str70 = str26;
                                                                            String str71 = str15;
                                                                            str29 = str25;
                                                                            str30 = str24;
                                                                            jSONObject3 = jSONObject2;
                                                                            enumC7579tT = enumC7579tT4;
                                                                            i27 = i26;
                                                                            j8 = j6;
                                                                            str31 = str71;
                                                                            ug18 = ug17;
                                                                            c1954Su0 = null;
                                                                            str32 = str70;
                                                                        }
                                                                        i28 = i25;
                                                                        i29 = i23;
                                                                        c7609ta13 = c7609ta1;
                                                                        i30 = i24;
                                                                        i31 = i22;
                                                                        str20 = str28;
                                                                        jSONObject4 = jSONObject;
                                                                        ug12 = ug16;
                                                                        c9109za18 = c9109za15;
                                                                        c9109za18.q = c1954Su0;
                                                                        boolean optBoolean222 = jSONObject3.optBoolean(str30);
                                                                        str7 = str30;
                                                                        optString = jSONObject3.optString(str29, optBoolean222 ? "ok" : "failed");
                                                                        str2 = str29;
                                                                        C0108Ba1 c0108Ba1322 = new C0108Ba1(arrayList5.size() + 1, System.currentTimeMillis(), str31, AbstractC1564Pa2.p0(300, jSONObject4.toString()), optString, optBoolean222);
                                                                        arrayList5.add(c0108Ba1322);
                                                                        c9109za18.d.b(c5360ka12.b(), c0108Ba1322);
                                                                        if (AbstractC0004Aa1.a(optString)) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            str31 = str15;
                                                            enumC2390Wz04 = enumC2390Wz09;
                                                            jSONObject4 = jSONObject;
                                                            ug18 = ug13;
                                                            str29 = str39;
                                                            i29 = i7;
                                                            i30 = i38;
                                                            ug12 = ug116;
                                                            c7609ta13 = c7609ta17;
                                                            i27 = i11;
                                                            j8 = j12;
                                                            arrayList5 = arrayList6;
                                                            i31 = i37;
                                                            str20 = str35;
                                                            str32 = str36;
                                                            str27 = str37;
                                                            i28 = 0;
                                                            str30 = str40;
                                                            c1954Su0 = null;
                                                            c9109za18 = c9109za1;
                                                            c9109za18.q = c1954Su0;
                                                            boolean optBoolean2222 = jSONObject3.optBoolean(str30);
                                                            str7 = str30;
                                                            optString = jSONObject3.optString(str29, optBoolean2222 ? "ok" : "failed");
                                                            str2 = str29;
                                                            C0108Ba1 c0108Ba13222 = new C0108Ba1(arrayList5.size() + 1, System.currentTimeMillis(), str31, AbstractC1564Pa2.p0(300, jSONObject4.toString()), optString, optBoolean2222);
                                                            arrayList5.add(c0108Ba13222);
                                                            c9109za18.d.b(c5360ka12.b(), c0108Ba13222);
                                                            if (AbstractC0004Aa1.a(optString)) {
                                                            }
                                                        }
                                                    }
                                                    String str72 = str13;
                                                    String str73 = str49;
                                                    String str74 = str50;
                                                    int i73 = i12;
                                                    String str75 = str2;
                                                    EnumC2390Wz0 enumC2390Wz010 = enumC2390Wz0;
                                                    int i74 = i11;
                                                    ArrayList arrayList17 = arrayList6;
                                                    i7++;
                                                    enumC7579tT = enumC7579tT;
                                                    String g2 = AbstractC1815Rl1.g("FAIL: tool '", str15, "' is not in the TOOL CATALOG — pick one that is, or emit done.");
                                                    AbstractC8195vw.v("  MISSION: rejected tool '", str15, "'");
                                                    enumC2390Wz0 = enumC2390Wz010;
                                                    str2 = str75;
                                                    str7 = str62;
                                                    i8 = i73;
                                                    arrayList = arrayList17;
                                                    j2 = j12;
                                                    c7609ta12 = c7609ta17;
                                                    str49 = str73;
                                                    str50 = str74;
                                                    i5 = i74;
                                                    str8 = str72;
                                                    str9 = str36;
                                                    enumC2390Wz02 = enumC2390Wz08;
                                                    str5 = g2;
                                                    ug12 = ug116;
                                                    ug1 = ug13;
                                                    i6 = 0;
                                                    str51 = str10;
                                                    str6 = str35;
                                                }
                                            }
                                            if (i7 < i5) {
                                            }
                                        }
                                    }
                                    jSONObject5 = null;
                                    if (jSONObject5 != null) {
                                    }
                                    if (i7 < i5) {
                                    }
                                }
                            }
                            C9109za1 c9109za113 = c9109za1;
                            int i75 = i7;
                            c9109za113.j = i75;
                            c9109za113.i(c5360ka12.b(), enumC2390Wz02, AT0.d(i75, "Mission ka step/time budget khatam ho gaya (", " tools chale). ", h((List) ug1.N)), null);
                            return c0589Fq2;
                        case 1:
                            str48 = c7609ta1.R;
                            c9109za12 = c7609ta1.Q;
                            LX2.c(obj2);
                            C5360ka1 c5360ka162 = (C5360ka1) obj2;
                            c9109za12.m = c5360ka162.b();
                            T5 unused2 = c9109za12.l;
                            T5 t522 = new T5(1, 48, "Mission: ".concat(AbstractC1564Pa2.p0(48, str48)), "Mission plan bana rahi hoon…", h302);
                            c9109za12.l = t522;
                            MayaForegroundService.p6.i(t522);
                            e = c9109za12.e();
                            str2 = "message";
                            String l4 = AbstractC3830eU.l(!AbstractC2396Xa2.p(c9109za12.i) ? "" : AbstractC5894mj.j(AbstractC1564Pa2.s0(c9109za12.i).toString(), "\n\n"), c9109za12.r, "You are Maya's mission executor on an Android phone. You complete a task by calling ONE tool per turn from the TOOL CATALOG, reading each result, and deciding the next call. Rules:\n(1) Only call tools that appear in the catalog, with args matching their params (types shown; '?' = optional).\n(2) READ the OUTPUT SO FAR before deciding — never repeat a call that already succeeded; if a call failed, try a different approach or revise the plan.\n(3) When the plan no longer fits reality, revise it.\n(4) When the task is complete (or truly stuck), emit done with an HONEST short Hinglish report of what actually happened — never claim unverified success. If you stopped only because the USER must answer or act (a yes, a permission, an app to install, a detail with no sensible default), set needs_user=true and put that exact short question in report.\n(5) SLOW WORK: when something needs time to finish (an image generating, a download, a page loading), do NOT spam tools — call sleep(seconds), then look_at_screen to check if it's done; if not, sleep again and re-check. Patience + verify beats guessing.\n(6) EYES: when a tool result is ambiguous, a button/element can't be found, or only the screen can confirm an outcome, use look_at_screen with a precise question — never assume what's on screen.\n(7) TAPPING: read_screen_elements prints a \"#N\" handle at the start of every element's line. Tap with tap_element(id=N) — it is looked up, so it cannot land off-target. tap_text(label) is fine when you want to match by name; tap_coordinates is a LAST resort, because copying x,y is how a tap ends up on the wrong control. If tap_element says the list is stale or tap_text says a label matches several things, that is the tool refusing to guess: call read_screen_elements again and tap the right #N.\n(8) DON'T GIVE UP EARLY. One failed tool call is information, not the end of the mission. Try the other route, look at the screen, or revise the plan. Only emit done-with-failure when you have actually run out of approaches — and then say exactly which ones you tried.\nTOOL CATALOG:\n", e, "\nACTION PROTOCOL — respond with ONE JSON object only, no prose, no markdown:\n{\"thought\":\"one short line\",\n \"action\":\"tool\" | \"revise_plan\" | \"done\",\n \"step\": <plan item number this serves>,\n \"tool\":\"tool_name\", \"args\":{...},\n \"plan\":[\"new step 1\",\"...\"],\n \"success\":true|false,\n \"needs_user\":true|false,\n \"report\":\"chhoti sacchi Hinglish summary\"}");
                            LV a22 = AbstractC7349sY.a();
                            C7859ua1 c7859ua12 = new C7859ua1(c9109za12, str48, null);
                            c7609ta1.Q = c9109za12;
                            c7609ta1.R = str48;
                            c7609ta1.S = c5360ka162;
                            c7609ta1.T = e;
                            c7609ta1.U = l4;
                            i = 2;
                            c7609ta1.j0 = 2;
                            h = KX2.h(a22, c7859ua12, c7609ta1);
                            if (h != enumC7579tT6) {
                            }
                            break;
                        case 2:
                            str4 = (String) c7609ta1.U;
                            String str76 = c7609ta1.T;
                            C5360ka1 c5360ka19 = c7609ta1.S;
                            String str77 = c7609ta1.R;
                            C9109za1 c9109za114 = c7609ta1.Q;
                            LX2.c(obj2);
                            str2 = "message";
                            c9109za13 = c9109za114;
                            e = str76;
                            c5360ka1 = c5360ka19;
                            str3 = str77;
                            i = 2;
                            C8763yC1 c8763yC12 = (C8763yC1) obj2;
                            if (c9109za13.t != i) {
                            }
                            if (list.isEmpty()) {
                            }
                            c9109za13.n = str3;
                            c9109za13.o = list;
                            c9109za13.d.j(c5360ka1.b(), list);
                            File file22 = W5.a;
                            W5.c("==== MISSION: " + str3 + "\nPLAN: " + list);
                            UG1 ug1122 = new UG1();
                            ArrayList arrayList82 = new ArrayList(UK.t(list, 10));
                            int i462 = 0;
                            while (r2.hasNext()) {
                            }
                            String str542 = str4;
                            ug1122.N = arrayList82;
                            t5 = c9109za13.l;
                            if (t5 == null) {
                            }
                            T5 a42 = T5.a(t5, (List) ug1122.N, 2, "Chalu…", null, null, 49);
                            c9109za13.l = a42;
                            MayaForegroundService.p6.i(a42);
                            long currentTimeMillis2 = System.currentTimeMillis();
                            i2 = c9109za13.t;
                            if (i2 == 1) {
                            }
                            long j102 = j + currentTimeMillis2;
                            i3 = c9109za13.t;
                            if (i3 == 1) {
                            }
                            arrayList = new ArrayList();
                            str5 = "(abhi koi tool nahi chala)";
                            str6 = str542;
                            i5 = i4;
                            enumC7579tT = enumC7579tT6;
                            str7 = "success";
                            enumC2390Wz02 = enumC2390Wz07;
                            c7609ta12 = c7609ta1;
                            str8 = "";
                            i6 = 0;
                            i7 = 0;
                            i8 = 0;
                            i9 = 0;
                            c5360ka12 = c5360ka1;
                            str9 = str3;
                            c9109za1 = c9109za13;
                            ug1 = ug1122;
                            ug12 = new UG1();
                            j2 = j102;
                            if (i7 < i5) {
                            }
                            C9109za1 c9109za1132 = c9109za1;
                            int i752 = i7;
                            c9109za1132.j = i752;
                            c9109za1132.i(c5360ka12.b(), enumC2390Wz02, AT0.d(i752, "Mission ka step/time budget khatam ho gaya (", " tools chale). ", h((List) ug1.N)), null);
                            return c0589Fq2;
                        case 3:
                            str4 = c7609ta1.T;
                            c5360ka1 = c7609ta1.S;
                            str3 = c7609ta1.R;
                            c9109za14 = c7609ta1.Q;
                            LX2.c(obj2);
                            str2 = "message";
                            enumC2390Wz0 = enumC2390Wz06;
                            list = (List) obj2;
                            c9109za13 = c9109za14;
                            if (list.isEmpty()) {
                            }
                            c9109za13.n = str3;
                            c9109za13.o = list;
                            c9109za13.d.j(c5360ka1.b(), list);
                            File file222 = W5.a;
                            W5.c("==== MISSION: " + str3 + "\nPLAN: " + list);
                            UG1 ug11222 = new UG1();
                            ArrayList arrayList822 = new ArrayList(UK.t(list, 10));
                            int i4622 = 0;
                            while (r2.hasNext()) {
                            }
                            String str5422 = str4;
                            ug11222.N = arrayList822;
                            t5 = c9109za13.l;
                            if (t5 == null) {
                            }
                            T5 a422 = T5.a(t5, (List) ug11222.N, 2, "Chalu…", null, null, 49);
                            c9109za13.l = a422;
                            MayaForegroundService.p6.i(a422);
                            long currentTimeMillis22 = System.currentTimeMillis();
                            i2 = c9109za13.t;
                            if (i2 == 1) {
                            }
                            long j1022 = j + currentTimeMillis22;
                            i3 = c9109za13.t;
                            if (i3 == 1) {
                            }
                            arrayList = new ArrayList();
                            str5 = "(abhi koi tool nahi chala)";
                            str6 = str5422;
                            i5 = i4;
                            enumC7579tT = enumC7579tT6;
                            str7 = "success";
                            enumC2390Wz02 = enumC2390Wz07;
                            c7609ta12 = c7609ta1;
                            str8 = "";
                            i6 = 0;
                            i7 = 0;
                            i8 = 0;
                            i9 = 0;
                            c5360ka12 = c5360ka1;
                            str9 = str3;
                            c9109za1 = c9109za13;
                            ug1 = ug11222;
                            ug12 = new UG1();
                            j2 = j1022;
                            if (i7 < i5) {
                            }
                            C9109za1 c9109za11322 = c9109za1;
                            int i7522 = i7;
                            c9109za11322.j = i7522;
                            c9109za11322.i(c5360ka12.b(), enumC2390Wz02, AT0.d(i7522, "Mission ka step/time budget khatam ho gaya (", " tools chale). ", h((List) ug1.N)), null);
                            return c0589Fq2;
                        case 4:
                            int i76 = c7609ta1.g0;
                            int i77 = c7609ta1.f0;
                            int i78 = c7609ta1.e0;
                            int i79 = c7609ta1.d0;
                            int i80 = c7609ta1.c0;
                            long j15 = c7609ta1.a0;
                            UG1 ug117 = (UG1) c7609ta1.Y;
                            String str78 = (String) c7609ta1.X;
                            String str79 = c7609ta1.W;
                            ArrayList arrayList18 = c7609ta1.V;
                            UG1 ug118 = (UG1) c7609ta1.U;
                            String str80 = c7609ta1.T;
                            C5360ka1 c5360ka110 = c7609ta1.S;
                            String str81 = c7609ta1.R;
                            C9109za1 c9109za115 = c7609ta1.Q;
                            LX2.c(obj2);
                            str10 = " ";
                            i10 = i78;
                            enumC7579tT = enumC7579tT6;
                            i11 = i80;
                            i9 = i76;
                            ug13 = ug118;
                            c5360ka12 = c5360ka110;
                            obj = obj2;
                            enumC2390Wz0 = enumC2390Wz06;
                            str7 = "success";
                            j3 = j15;
                            c7609ta12 = c7609ta1;
                            arrayList2 = arrayList18;
                            str11 = str80;
                            str9 = str81;
                            i12 = i77;
                            str2 = "message";
                            enumC2390Wz02 = enumC2390Wz07;
                            i7 = i79;
                            ug12 = ug117;
                            c9109za1 = c9109za115;
                            str12 = str78;
                            str13 = str79;
                            C5615lb2 c5615lb22 = (C5615lb2) obj;
                            long j122 = j3;
                            str34 = c5615lb22.a;
                            if (str34 == null) {
                            }
                            break;
                        case 5:
                            int i81 = c7609ta1.g0;
                            int i82 = c7609ta1.f0;
                            i13 = c7609ta1.e0;
                            int i83 = c7609ta1.d0;
                            int i84 = c7609ta1.c0;
                            j4 = c7609ta1.a0;
                            i14 = i81;
                            JSONObject jSONObject8 = c7609ta1.Z;
                            String str82 = (String) c7609ta1.Y;
                            ug14 = (UG1) c7609ta1.X;
                            String str83 = c7609ta1.W;
                            arrayList3 = c7609ta1.V;
                            UG1 ug119 = (UG1) c7609ta1.U;
                            String str84 = c7609ta1.T;
                            c5360ka13 = c7609ta1.S;
                            str14 = c7609ta1.R;
                            C9109za1 c9109za116 = c7609ta1.Q;
                            LX2.c(obj2);
                            str15 = str82;
                            str10 = " ";
                            str16 = "success";
                            enumC2390Wz03 = enumC2390Wz07;
                            i7 = i83;
                            i15 = i84;
                            str17 = str83;
                            i16 = i82;
                            str18 = ": ";
                            str19 = "(";
                            enumC7579tT2 = enumC7579tT6;
                            ug13 = ug119;
                            str20 = str84;
                            str21 = "message";
                            enumC2390Wz04 = enumC2390Wz06;
                            jSONObject = jSONObject8;
                            c9109za17 = c9109za116;
                            JSONObject jSONObject62 = (JSONObject) obj2;
                            enumC7579tT = enumC7579tT2;
                            i28 = i13;
                            j8 = j4;
                            arrayList5 = arrayList3;
                            c5360ka12 = c5360ka13;
                            str27 = str17;
                            c1954Su0 = null;
                            str31 = str15;
                            i27 = i15;
                            ug18 = ug13;
                            str29 = str21;
                            str30 = str16;
                            str32 = str14;
                            jSONObject3 = jSONObject62;
                            C7609ta1 c7609ta182 = c7609ta1;
                            jSONObject4 = jSONObject;
                            ug12 = ug14;
                            i29 = i7;
                            c7609ta13 = c7609ta182;
                            int i672 = i14;
                            i30 = i16;
                            i31 = i672;
                            c9109za18 = c9109za17;
                            c9109za18.q = c1954Su0;
                            boolean optBoolean22222 = jSONObject3.optBoolean(str30);
                            str7 = str30;
                            optString = jSONObject3.optString(str29, optBoolean22222 ? "ok" : "failed");
                            str2 = str29;
                            C0108Ba1 c0108Ba132222 = new C0108Ba1(arrayList5.size() + 1, System.currentTimeMillis(), str31, AbstractC1564Pa2.p0(300, jSONObject4.toString()), optString, optBoolean22222);
                            arrayList5.add(c0108Ba132222);
                            c9109za18.d.b(c5360ka12.b(), c0108Ba132222);
                            if (AbstractC0004Aa1.a(optString)) {
                            }
                            break;
                        case 6:
                            int i85 = c7609ta1.g0;
                            int i86 = c7609ta1.f0;
                            i17 = c7609ta1.e0;
                            int i87 = c7609ta1.d0;
                            int i88 = c7609ta1.c0;
                            j5 = c7609ta1.a0;
                            JSONObject jSONObject9 = c7609ta1.Z;
                            String str85 = (String) c7609ta1.Y;
                            UG1 ug120 = (UG1) c7609ta1.X;
                            str22 = c7609ta1.W;
                            arrayList4 = c7609ta1.V;
                            UG1 ug121 = (UG1) c7609ta1.U;
                            String str86 = c7609ta1.T;
                            c5360ka14 = c7609ta1.S;
                            str23 = c7609ta1.R;
                            i18 = i86;
                            C9109za1 c9109za117 = c7609ta1.Q;
                            LX2.c(obj2);
                            str15 = str85;
                            str10 = " ";
                            str24 = "success";
                            enumC2390Wz03 = enumC2390Wz07;
                            i19 = i85;
                            ug15 = ug120;
                            enumC7579tT3 = enumC7579tT6;
                            ug13 = ug121;
                            str25 = "message";
                            jSONObject = jSONObject9;
                            i20 = i87;
                            str18 = ": ";
                            str20 = str86;
                            enumC2390Wz04 = enumC2390Wz06;
                            str19 = "(";
                            i21 = i88;
                            c9109za16 = c9109za117;
                            JSONObject jSONObject72 = (JSONObject) obj2;
                            j8 = j5;
                            i29 = i20;
                            str27 = str22;
                            arrayList5 = arrayList4;
                            i30 = i18;
                            i31 = i19;
                            str31 = str15;
                            i27 = i21;
                            i28 = i17;
                            enumC7579tT = enumC7579tT3;
                            c7609ta13 = c7609ta1;
                            str29 = str25;
                            c5360ka12 = c5360ka14;
                            c1954Su0 = null;
                            jSONObject4 = jSONObject;
                            ug12 = ug15;
                            ug18 = ug13;
                            str30 = str24;
                            str32 = str23;
                            jSONObject3 = jSONObject72;
                            c9109za18 = c9109za16;
                            c9109za18.q = c1954Su0;
                            boolean optBoolean222222 = jSONObject3.optBoolean(str30);
                            str7 = str30;
                            optString = jSONObject3.optString(str29, optBoolean222222 ? "ok" : "failed");
                            str2 = str29;
                            C0108Ba1 c0108Ba1322222 = new C0108Ba1(arrayList5.size() + 1, System.currentTimeMillis(), str31, AbstractC1564Pa2.p0(300, jSONObject4.toString()), optString, optBoolean222222);
                            arrayList5.add(c0108Ba1322222);
                            c9109za18.d.b(c5360ka12.b(), c0108Ba1322222);
                            if (AbstractC0004Aa1.a(optString)) {
                            }
                            break;
                        case 7:
                            long j16 = c7609ta1.b0;
                            int i89 = c7609ta1.g0;
                            int i90 = c7609ta1.f0;
                            int i91 = c7609ta1.e0;
                            int i92 = c7609ta1.d0;
                            int i93 = c7609ta1.c0;
                            long j17 = c7609ta1.a0;
                            JSONObject jSONObject10 = c7609ta1.Z;
                            String str87 = (String) c7609ta1.Y;
                            ug16 = (UG1) c7609ta1.X;
                            String str88 = c7609ta1.W;
                            ArrayList arrayList19 = c7609ta1.V;
                            ug17 = (UG1) c7609ta1.U;
                            String str89 = c7609ta1.T;
                            C5360ka1 c5360ka111 = c7609ta1.S;
                            str26 = c7609ta1.R;
                            C9109za1 c9109za118 = c7609ta1.Q;
                            LX2.c(obj2);
                            str15 = str87;
                            str24 = "success";
                            enumC2390Wz03 = enumC2390Wz07;
                            i22 = i89;
                            i23 = i92;
                            str27 = str88;
                            str28 = str89;
                            i24 = i90;
                            str18 = ": ";
                            str19 = "(";
                            str25 = "message";
                            i25 = i91;
                            enumC7579tT4 = enumC7579tT6;
                            jSONObject = jSONObject10;
                            c5360ka12 = c5360ka111;
                            str10 = " ";
                            enumC2390Wz04 = enumC2390Wz06;
                            arrayList5 = arrayList19;
                            i26 = i93;
                            j6 = j17;
                            j7 = j16;
                            c9109za15 = c9109za118;
                            jSONObject2 = (JSONObject) obj2;
                            if (jSONObject2 != null) {
                            }
                            i28 = i25;
                            i29 = i23;
                            c7609ta13 = c7609ta1;
                            i30 = i24;
                            i31 = i22;
                            str20 = str28;
                            jSONObject4 = jSONObject;
                            ug12 = ug16;
                            c9109za18 = c9109za15;
                            c9109za18.q = c1954Su0;
                            boolean optBoolean2222222 = jSONObject3.optBoolean(str30);
                            str7 = str30;
                            optString = jSONObject3.optString(str29, optBoolean2222222 ? "ok" : "failed");
                            str2 = str29;
                            C0108Ba1 c0108Ba13222222 = new C0108Ba1(arrayList5.size() + 1, System.currentTimeMillis(), str31, AbstractC1564Pa2.p0(300, jSONObject4.toString()), optString, optBoolean2222222);
                            arrayList5.add(c0108Ba13222222);
                            c9109za18.d.b(c5360ka12.b(), c0108Ba13222222);
                            if (AbstractC0004Aa1.a(optString)) {
                            }
                            break;
                        case 8:
                            int i94 = c7609ta1.g0;
                            int i95 = c7609ta1.f0;
                            int i96 = c7609ta1.e0;
                            int i97 = c7609ta1.d0;
                            int i98 = c7609ta1.c0;
                            j9 = c7609ta1.a0;
                            UG1 ug122 = (UG1) c7609ta1.Y;
                            String str90 = (String) c7609ta1.X;
                            String str91 = c7609ta1.W;
                            ArrayList arrayList20 = c7609ta1.V;
                            UG1 ug123 = (UG1) c7609ta1.U;
                            String str92 = c7609ta1.T;
                            C5360ka1 c5360ka112 = c7609ta1.S;
                            str33 = c7609ta1.R;
                            C9109za1 c9109za119 = c7609ta1.Q;
                            LX2.c(obj2);
                            str10 = " ";
                            i8 = i95;
                            enumC7579tT5 = enumC7579tT6;
                            enumC2390Wz03 = enumC2390Wz07;
                            i7 = i97;
                            i33 = i98;
                            i9 = i94;
                            str8 = str91;
                            ug18 = ug123;
                            c9109za1 = c9109za119;
                            str18 = ": ";
                            str19 = "(";
                            enumC2390Wz05 = enumC2390Wz06;
                            str7 = "success";
                            c7609ta12 = c7609ta1;
                            str5 = str90;
                            arrayList = arrayList20;
                            str20 = str92;
                            str2 = "message";
                            i32 = i96;
                            c5360ka12 = c5360ka112;
                            ug12 = ug122;
                            enumC7579tT = enumC7579tT5;
                            enumC2390Wz0 = enumC2390Wz05;
                            i6 = i32;
                            str50 = str19;
                            str9 = str33;
                            enumC2390Wz02 = enumC2390Wz03;
                            long j142 = j9;
                            i5 = i33;
                            ug1 = ug18;
                            j2 = j142;
                            str51 = str10;
                            str6 = str20;
                            str49 = str18;
                            if (i7 < i5) {
                            }
                            C9109za1 c9109za113222 = c9109za1;
                            int i75222 = i7;
                            c9109za113222.j = i75222;
                            c9109za113222.i(c5360ka12.b(), enumC2390Wz02, AT0.d(i75222, "Mission ka step/time budget khatam ho gaya (", " tools chale). ", h((List) ug1.N)), null);
                            return c0589Fq2;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            switch (c9109za1) {
            }
        } catch (Throwable th) {
            c9109za1.q = null;
            throw th;
        }
        c7609ta1 = new C7609ta1(this, cs);
        Object obj22 = c7609ta1.h0;
        EnumC7579tT enumC7579tT62 = EnumC7579tT.N;
        c9109za1 = c7609ta1.j0;
        EnumC2390Wz0 enumC2390Wz062 = EnumC2390Wz0.O;
        EnumC2390Wz0 enumC2390Wz072 = EnumC2390Wz0.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        H30 h3022 = H30.N;
    }

    public final long o(String str, JSONObject jSONObject) {
        if (!TX2.b(str, "termux_run") || !AbstractC3637di0.f(this.t)) {
            return 90000L;
        }
        double optDouble = jSONObject.optDouble("timeout_sec", 30.0d);
        long m = BU2.m((long) (Double.isNaN(optDouble) ? 30.0d : optDouble), 30L, 600L);
        jSONObject.put("timeout_sec", m);
        return (m + 30) * 1000;
    }
}
