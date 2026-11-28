package defpackage;

import java.io.IOException;
import org.json.JSONObject;

/* renamed from: wG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8280wG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ WB R;
    public final /* synthetic */ String S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8280wG2(WB wb, String str, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = wb;
        this.S = str;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8280wG2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8280wG2(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        JSONObject g;
        String str = this.S;
        LX2.c(obj);
        WB wb = this.R;
        if (AbstractC2396Xa2.p((String) wb.c)) {
            return AbstractC8195vw.s("success", "message", "YouTube analysis ke liye ek API key chahiye — Settings > Advanced me 'YouTube API key' daal do (YouTube Data API v3 enabled wala).", false);
        }
        try {
            int hashCode = str.hashCode();
            JSONObject jSONObject = this.T;
            if (hashCode == 1407688895) {
                if (str.equals("youtube_video_stats")) {
                    g = WB.g(wb, jSONObject.getString("video"));
                    return g;
                }
                String str2 = "Unknown tool: " + str;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", false);
                jSONObject2.put("message", str2);
                g = jSONObject2;
                return g;
            }
            if (hashCode == 1524423239) {
                if (str.equals("youtube_channel_stats")) {
                    g = WB.d(wb, jSONObject.optString("channel"));
                    return g;
                }
                String str22 = "Unknown tool: " + str;
                JSONObject jSONObject22 = new JSONObject();
                jSONObject22.put("success", false);
                jSONObject22.put("message", str22);
                g = jSONObject22;
                return g;
            }
            if (hashCode == 1574283680 && str.equals("youtube_recent_videos")) {
                g = WB.f(wb, jSONObject.optString("channel"), jSONObject.optInt("max", 5));
                return g;
            }
            String str222 = "Unknown tool: " + str;
            JSONObject jSONObject222 = new JSONObject();
            jSONObject222.put("success", false);
            jSONObject222.put("message", str222);
            g = jSONObject222;
            return g;
        } catch (IOException e) {
            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Internet ya YouTube tak nahi pahunch payi (", e.getMessage(), ")."), false);
        } catch (C8030vG2 e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "YouTube API error.";
            }
            return AbstractC8195vw.s("success", "message", message, false);
        }
    }
}
