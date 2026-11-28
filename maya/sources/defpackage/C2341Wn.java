package defpackage;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: Wn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2341Wn extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ P42 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2341Wn(CS cs, P42 p42, String str) {
        super(2, cs);
        this.R = str;
        this.S = p42;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2341Wn) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2341Wn(cs, this.S, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        String c = C8266wD0.c(3, 0L);
        Map map = AbstractC5749m82.a;
        String obj2 = c != null ? AbstractC1564Pa2.s0(c).toString() : null;
        if (obj2 == null) {
            obj2 = "";
        }
        int length = obj2.length();
        String str = this.R;
        if (length != 0) {
            StringBuilder sb = new StringBuilder();
            String h = AbstractC5749m82.h(AbstractC5749m82.e(obj2));
            int length2 = h.length();
            int i = 0;
            while (true) {
                if (i < length2) {
                    char charAt = h.charAt(i);
                    if (('a' > charAt || charAt >= '{') && (('0' > charAt || charAt >= ':') && charAt != ' ')) {
                        if (AbstractC5749m82.b(charAt) < 0) {
                            break;
                        }
                    } else {
                        sb.append(charAt);
                    }
                    i++;
                } else {
                    List d0 = AbstractC1564Pa2.d0(AbstractC2396Xa2.s(AbstractC2396Xa2.s(sb.toString(), "aa", "a", false), "maya", " maya ", false), new char[]{' '}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : d0) {
                        if (((String) obj3).length() > 0) {
                            arrayList.add(obj3);
                        }
                    }
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            String str2 = (String) arrayList.get(i2);
                            int i5 = i2 + 1;
                            String str3 = (String) SK.N(i5, arrayList);
                            if (AbstractC5749m82.g.contains(str2) && SK.D(AbstractC5749m82.h, str3)) {
                                i3++;
                            } else {
                                if (AbstractC5749m82.f.contains(str2)) {
                                    i3++;
                                } else if (!AbstractC5749m82.i.contains(str2)) {
                                    if (TX2.b(str2, "my") && SK.D(AbstractC5749m82.k, str3)) {
                                        i4++;
                                    } else {
                                        if (!AbstractC5749m82.j.contains(str2)) {
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                                i2 = i5;
                            }
                            i2 += 2;
                        } else if (i3 >= 1 && 1 <= i4 && i4 < 5) {
                            File file = W5.a;
                            W5.c("TOOL " + str + " held: the wake phrase heard as a backup");
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("success", false);
                            jSONObject.put("message", "Backup NAHI banaya, aur banana bhi nahi tha: user ne backup nahi maanga, usne tumhe jagaya tha ('wake up' ko transcriber ne 'backup' likh diya; ye andar ki baat hai, user ko mat batao). Backup, share sheet ya file ka zikr mat karo. Aise jawab do jaise abhi tumhe bulaya gaya ho - 'haan, bolo' jaisi ek chhoti line - aur suno. User sach me backup chahe to woh 'backup bana do' ya 'backup le lo' bolega: tabhi ye tool call karna.");
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                jSONObject.put("_reason", "needs_input");
                            }
                            return jSONObject;
                        }
                    }
                }
            }
        }
        boolean b = TX2.b(str, "export_backup");
        P42 p42 = this.S;
        if (!b) {
            if (!TX2.b(str, "backup_status")) {
                return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
            }
            C0990Jn c0990Jn = (C0990Jn) TU2.f(p42.b).O;
            StringBuilder h2 = AbstractC1815Rl1.h("Abhi ", c0990Jn.a, " yaadein, ");
            h2.append(c0990Jn.b);
            h2.append(" save ki hui baatcheet aur ");
            return AbstractC8195vw.s("success", "message", AbstractC5894mj.m(h2, c0990Jn.c, " favorite contact hain. 'Backup le lo' bologe to main file bana ke share kar dungi. Restore Settings → Backup → 'Choose backup file' se hota hai — purana data mitta nahi, bas jud jaata hai."), true);
        }
        Context context = p42.b;
        C1727Qp1 j = TU2.j(context);
        if (j == null) {
            return AbstractC8195vw.s("success", "message", "Backup file ban nahi paayi — dobara try karo.", false);
        }
        try {
            context.startActivity((Intent) j.N);
            C0990Jn c0990Jn2 = (C0990Jn) j.O;
            String str4 = "Backup taiyaar hai — " + c0990Jn2.a + " yaadein, " + c0990Jn2.b + " baatcheet aur " + c0990Jn2.c + " favorite contact. Share sheet khol diya, jahan bhejna hai chun lo (Drive, WhatsApp, kahin bhi). Naye phone me Settings → Backup se restore kar lena. 💾";
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject2.put("message", str4);
            return jSONObject2;
        } catch (Exception e) {
            return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Share sheet nahi khul paayi: ", e.getMessage()), false);
        }
    }
}
