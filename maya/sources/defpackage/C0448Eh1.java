package defpackage;

import android.content.Context;
import com.getmaya.android.automation.MayaNotificationListener;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: Eh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0448Eh1 implements InterfaceC6659pm2 {
    public final Context a;
    public final long b = 2000;
    public final List c = TK.m("read_notifications", "set_message_alerts");

    public C0448Eh1(Context context) {
        this.a = context;
    }

    public static final C8495x8 e(C8266wD0 c8266wD0, C8745y8 c8745y8, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        c8266wD0.getClass();
        String str = C8266wD0.e;
        String str2 = null;
        if (str == null || currentTimeMillis - C8266wD0.f > 60000) {
            str = null;
        }
        if (str != null && C8266wD0.f >= C8266wD0.c) {
            List singletonList = Collections.singletonList(str);
            c8745y8.getClass();
            return C8745y8.a(singletonList, z);
        }
        ArrayList a = C8266wD0.a(60000L, currentTimeMillis);
        String str3 = C8266wD0.b;
        if (str3 != null && currentTimeMillis - C8266wD0.c <= 60000) {
            str2 = str3;
        }
        ArrayList d0 = SK.d0(TK.n(str2), a);
        c8745y8.getClass();
        return C8745y8.a(d0, z);
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("read_notifications"), C0573Fm2.a("set_message_alerts"));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C0344Dh1 c0344Dh1;
        Object obj;
        int i;
        List m0;
        List list;
        List m02;
        C0448Eh1 c0448Eh1;
        if (cs instanceof C0344Dh1) {
            c0344Dh1 = (C0344Dh1) cs;
            int i2 = c0344Dh1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0344Dh1.U = i2 - Integer.MIN_VALUE;
                obj = c0344Dh1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0344Dh1.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (!TX2.b(str, "set_message_alerts")) {
                        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                        C1310Mp0.r(this.a);
                        if (!C1310Mp0.z(this.a)) {
                            return AbstractC8195vw.s("success", "message", "Notification access is OFF — enable it from the app's Permissions screen so I can read your notifications.", false);
                        }
                        String optString = jSONObject.optString("app");
                        if (AbstractC2396Xa2.p(optString)) {
                            C3886ei c3886ei = MayaNotificationListener.U;
                            synchronized (c3886ei) {
                                m02 = SK.m0(12, c3886ei);
                            }
                            list = m02;
                        } else {
                            C3886ei c3886ei2 = MayaNotificationListener.U;
                            synchronized (c3886ei2) {
                                try {
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = c3886ei2.iterator();
                                    while (it.hasNext()) {
                                        Object next = it.next();
                                        if (AbstractC1564Pa2.x(((C0966Jh) next).a, optString, true)) {
                                            arrayList.add(next);
                                        }
                                    }
                                    m0 = SK.m0(12, arrayList);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            list = m0;
                        }
                        InterfaceC0543Ff0 interfaceC0543Ff02 = MayaNotificationListener.N;
                        return AbstractC8195vw.s("success", "message", list.isEmpty() ? "No recent notifications captured." : SK.R(list, "\n", null, null, new C7147rk(new SimpleDateFormat("HH:mm", Locale.getDefault()), 2), 30), true);
                    }
                    boolean z = jSONObject.has("on") && jSONObject.optBoolean("on");
                    c0344Dh1.Q = this;
                    c0344Dh1.R = jSONObject;
                    c0344Dh1.U = 1;
                    obj = d(z, c0344Dh1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0448Eh1 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jSONObject = c0344Dh1.R;
                    c0448Eh1 = c0344Dh1.Q;
                    LX2.c(obj);
                }
                if (((C8495x8) obj).a) {
                    JSONObject s = AbstractC8195vw.s("success", "message", "Setting NAHI badli: user ne message batane ya na batane ke baare me kuch nahi kaha. Ye mat bolo ki kuch on ya off kiya. Jo usne maanga wahi karo: naye ya unread message dekhne ke liye read_notifications chalao ya us app ki screen padho.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s.put("_reason", "needs_input");
                    }
                    return s;
                }
                c0448Eh1.getClass();
                boolean optBoolean = jSONObject.has("on") ? jSONObject.optBoolean("on") : false;
                c0448Eh1.a.getApplicationContext().getSharedPreferences("maya_message_alerts", 0).edit().putBoolean("announce_whatsapp", optBoolean).apply();
                return AbstractC8195vw.s("success", "message", optBoolean ? "Theek hai — ab har naya WhatsApp message bataungi: baat chal rahi ho to agle chhote se pause me, aur so rahi hoon to speaker pe padh ke (phone silent / do-not-disturb pe ho to chup rahungi)." : "Samajh gayi — ab se main khud se WhatsApp message ke baare me nahi bolungi. Ye yaad rakh liya hai (phone restart hone par bhi). Jab poochhoge tabhi message padh ke sunaungi.", true);
            }
        }
        c0344Dh1 = new C0344Dh1(this, cs);
        obj = c0344Dh1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0344Dh1.U;
        if (i != 0) {
        }
        if (((C8495x8) obj).a) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00a6 -> B:10:0x00a8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(boolean z, CS cs) {
        C0240Ch1 c0240Ch1;
        C0448Eh1 c0448Eh1;
        int i;
        boolean z2;
        C8266wD0 c8266wD0;
        C0448Eh1 c0448Eh12;
        C8745y8 c8745y8;
        C0228Ce1 c0228Ce1;
        long j;
        C8495x8 c8495x8;
        long currentTimeMillis;
        long j2;
        boolean z3;
        long j3;
        int i2;
        String str;
        int i3 = 1;
        if (cs instanceof C0240Ch1) {
            c0240Ch1 = (C0240Ch1) cs;
            int i4 = c0240Ch1.Y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0240Ch1.Y = i4 - Integer.MIN_VALUE;
                c0448Eh1 = this;
                Object obj = c0240Ch1.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0240Ch1.Y;
                if (i != 0) {
                    LX2.c(obj);
                    C8266wD0 c8266wD02 = C8266wD0.a;
                    C8745y8 c8745y82 = C8745y8.a;
                    C0228Ce1 c0228Ce12 = C0228Ce1.a;
                    long currentTimeMillis2 = System.currentTimeMillis();
                    z2 = z;
                    C8495x8 e = e(c8266wD02, c8745y82, z2);
                    c8266wD0 = c8266wD02;
                    c0448Eh12 = c0448Eh1;
                    c8745y8 = c8745y82;
                    c0228Ce1 = c0228Ce12;
                    j = currentTimeMillis2;
                    c8495x8 = e;
                    if (c8495x8.a) {
                    }
                    currentTimeMillis = System.currentTimeMillis();
                    j2 = C8266wD0.c;
                    if (c8495x8.b != i3) {
                    }
                    j3 = c0448Eh12.b;
                    c0228Ce1.getClass();
                    C8266wD0 c8266wD03 = c8266wD0;
                    C0448Eh1 c0448Eh13 = c0448Eh12;
                    if (C0228Ce1.a(currentTimeMillis, j, j2, j3, z3)) {
                    }
                    File file = W5.a;
                    i2 = c8495x8.b;
                    if (i2 != 1) {
                    }
                    W5.c("ALERTS gate " + str + " waited_ms=" + (System.currentTimeMillis() - j));
                    return c8495x8;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = c0240Ch1.V;
                boolean z4 = c0240Ch1.U;
                c0228Ce1 = c0240Ch1.T;
                C8745y8 c8745y83 = c0240Ch1.S;
                C8266wD0 c8266wD04 = c0240Ch1.R;
                C0448Eh1 c0448Eh14 = c0240Ch1.Q;
                LX2.c(obj);
                c8745y8 = c8745y83;
                c8266wD0 = c8266wD04;
                c0448Eh12 = c0448Eh14;
                z2 = z4;
                c8495x8 = e(c8266wD0, c8745y8, z2);
                i3 = 1;
                if (c8495x8.a || c8495x8.b == i3) {
                    currentTimeMillis = System.currentTimeMillis();
                    j2 = C8266wD0.c;
                    z3 = c8495x8.b != i3 ? i3 : 0;
                    j3 = c0448Eh12.b;
                    c0228Ce1.getClass();
                    C8266wD0 c8266wD032 = c8266wD0;
                    C0448Eh1 c0448Eh132 = c0448Eh12;
                    if (C0228Ce1.a(currentTimeMillis, j, j2, j3, z3)) {
                        c0240Ch1.Q = c0448Eh132;
                        c0240Ch1.R = c8266wD032;
                        c0240Ch1.S = c8745y8;
                        c0240Ch1.T = c0228Ce1;
                        c0240Ch1.U = z2;
                        c0240Ch1.V = j;
                        c0240Ch1.Y = 1;
                        if (AbstractC4040fJ2.d(100L, c0240Ch1) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c8266wD0 = c8266wD032;
                        c0448Eh12 = c0448Eh132;
                        c8495x8 = e(c8266wD0, c8745y8, z2);
                        i3 = 1;
                        if (c8495x8.a) {
                        }
                        currentTimeMillis = System.currentTimeMillis();
                        j2 = C8266wD0.c;
                        if (c8495x8.b != i3) {
                        }
                        j3 = c0448Eh12.b;
                        c0228Ce1.getClass();
                        C8266wD0 c8266wD0322 = c8266wD0;
                        C0448Eh1 c0448Eh1322 = c0448Eh12;
                        if (C0228Ce1.a(currentTimeMillis, j, j2, j3, z3)) {
                        }
                    }
                }
                File file2 = W5.a;
                i2 = c8495x8.b;
                if (i2 != 1) {
                    str = "no_words";
                } else if (i2 == 2) {
                    str = "asked_off";
                } else if (i2 == 3) {
                    str = "asked_on";
                } else {
                    if (i2 != 4) {
                        throw null;
                    }
                    str = "not_asked";
                }
                W5.c("ALERTS gate " + str + " waited_ms=" + (System.currentTimeMillis() - j));
                return c8495x8;
            }
        }
        c0448Eh1 = this;
        c0240Ch1 = new C0240Ch1(c0448Eh1, cs);
        Object obj2 = c0240Ch1.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0240Ch1.Y;
        if (i != 0) {
        }
    }
}
