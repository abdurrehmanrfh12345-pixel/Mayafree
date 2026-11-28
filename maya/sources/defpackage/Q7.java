package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Q7 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q7(C7797uL c7797uL, Context context) {
        super(1);
        this.O = 15;
        this.P = context;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                long longValue = ((Number) obj).longValue();
                SharedPreferences.Editor e = AbstractC8195vw.e(0, this.P, "maya_agentic");
                e.putLong("llm_stand_in_at", longValue);
                e.apply();
                B7.d.a();
                return C0589Fq2.a;
            case 1:
                C0142Bj c0142Bj = (C0142Bj) obj;
                SharedPreferences.Editor e2 = AbstractC8195vw.e(0, this.P, "maya_agentic");
                JSONObject put = new JSONObject().put("model", c0142Bj.a).put("proved", c0142Bj.b).put("vision", c0142Bj.c).put("checked", c0142Bj.f);
                JSONArray jSONArray = new JSONArray();
                for (C0038Aj c0038Aj : c0142Bj.d) {
                    jSONArray.put(new JSONObject().put("id", c0038Aj.a).put("v", c0038Aj.b));
                }
                JSONObject put2 = put.put("candidates", jSONArray);
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : c0142Bj.e.entrySet()) {
                    jSONObject.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
                }
                e2.putString("auto_free_pick", put2.put("failed", jSONObject).toString()).apply();
                return C0589Fq2.a;
            case 2:
                int l = BU2.l(((Number) obj).intValue(), 0, AbstractC5266kD.b.size() - 1);
                C2663Zp1 c2663Zp1 = AbstractC5266kD.c;
                c2663Zp1.i(l);
                AbstractC8195vw.e(0, this.P, "chess_ui").putInt("board_theme", c2663Zp1.h()).apply();
                return C0589Fq2.a;
            case 3:
                int intValue = ((Number) obj).intValue();
                C3419cq1 c3419cq1 = AbstractC5266kD.a;
                int l2 = BU2.l(intValue, 0, 1);
                C2663Zp1 c2663Zp12 = AbstractC5266kD.d;
                c2663Zp12.i(l2);
                AbstractC8195vw.e(0, this.P, "chess_ui").putInt("piece_set", c2663Zp12.h()).apply();
                return C0589Fq2.a;
            case 4:
                if (((InterfaceC1090Km) obj) instanceof C0882Im) {
                    C1994Te0 c1994Te0 = C1994Te0.a;
                    if (C1994Te0.c(this.P).b) {
                        throw new RuntimeException();
                    }
                }
                return C0589Fq2.a;
            case 5:
                return new O2(this.P, 7);
            case 6:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.C(this.P, (String) obj);
                return C0589Fq2.a;
            case 7:
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                C3160bo0.C(this.P, (String) obj);
                return C0589Fq2.a;
            case 8:
                C3160bo0 c3160bo03 = MayaForegroundService.p5;
                C3160bo0.C(this.P, (String) obj);
                return C0589Fq2.a;
            case 9:
                String str = (String) obj;
                DC1 r = DC1.h.r(this.P);
                if (!AbstractC2396Xa2.p(str)) {
                    synchronized (r.c) {
                        Map c = r.c();
                        C1612Pm2 c1612Pm2 = (C1612Pm2) ((LinkedHashMap) c).get(str);
                        c.put(str, new C1612Pm2((c1612Pm2 != null ? c1612Pm2.b : 0) + 1, (c1612Pm2 != null ? c1612Pm2.d : 0) + 1, c1612Pm2 != null ? c1612Pm2.e : 0, System.currentTimeMillis(), str));
                    }
                    KX2.d(r.e, null, 0, new C1716Qm2(r, null), 3);
                }
                return C0589Fq2.a;
            case 10:
                String str2 = (String) obj;
                DC1 r2 = DC1.h.r(this.P);
                if (!AbstractC2396Xa2.p(str2)) {
                    synchronized (r2.c) {
                        Map c2 = r2.c();
                        C1612Pm2 c1612Pm22 = (C1612Pm2) ((LinkedHashMap) c2).get(str2);
                        c2.put(str2, new C1612Pm2((c1612Pm22 != null ? c1612Pm22.b : 0) + 1, c1612Pm22 != null ? c1612Pm22.d : 0, c1612Pm22 != null ? c1612Pm22.e : 0, System.currentTimeMillis(), str2));
                    }
                    KX2.d(r2.e, null, 0, new C1716Qm2(r2, null), 3);
                }
                return C0589Fq2.a;
            case 11:
                Bundle bundle = (Bundle) obj;
                C5129jf1 a = YJ2.a(this.P);
                if (bundle != null) {
                    bundle.setClassLoader(a.a.getClassLoader());
                    a.d = bundle.getBundle("android-support-nav:controller:navigatorState");
                    a.e = bundle.getParcelableArray("android-support-nav:controller:backStack");
                    LinkedHashMap linkedHashMap = a.n;
                    linkedHashMap.clear();
                    int[] intArray = bundle.getIntArray("android-support-nav:controller:backStackDestIds");
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("android-support-nav:controller:backStackIds");
                    if (intArray != null && stringArrayList != null) {
                        int length = intArray.length;
                        int i = 0;
                        int i2 = 0;
                        while (i < length) {
                            a.m.put(Integer.valueOf(intArray[i]), stringArrayList.get(i2));
                            i++;
                            i2++;
                        }
                    }
                    ArrayList<String> stringArrayList2 = bundle.getStringArrayList("android-support-nav:controller:backStackStates");
                    if (stringArrayList2 != null) {
                        for (String str3 : stringArrayList2) {
                            Parcelable[] parcelableArray = bundle.getParcelableArray("android-support-nav:controller:backStackStates:" + str3);
                            if (parcelableArray != null) {
                                C3886ei c3886ei = new C3886ei(parcelableArray.length);
                                int i3 = 0;
                                while (i3 < parcelableArray.length) {
                                    int i4 = i3 + 1;
                                    try {
                                        c3886ei.h((C2203Ve1) parcelableArray[i3]);
                                        i3 = i4;
                                    } catch (ArrayIndexOutOfBoundsException e3) {
                                        throw new NoSuchElementException(e3.getMessage());
                                    }
                                }
                                linkedHashMap.put(str3, c3886ei);
                            }
                        }
                    }
                    a.f = bundle.getBoolean("android-support-nav:controller:deepLinkHandled");
                }
                return a;
            case 12:
                J40 j40 = (J40) obj;
                InterfaceC2639Zj1 O = C0767Hj0.O(this.P, j40.b(), C0767Hj0.z(j40));
                C2535Yj1 c2535Yj1 = O instanceof C2535Yj1 ? (C2535Yj1) O : null;
                Double valueOf = c2535Yj1 != null ? Double.valueOf(c2535Yj1.a) : null;
                double d = 0.5d;
                if (valueOf != null && valueOf.doubleValue() > 0.0d) {
                    d = Math.max(0.5d, valueOf.doubleValue() * 1.45d);
                }
                return Double.valueOf(d);
            case TYPE_UINT32_VALUE:
                C0048Al1 c0048Al1 = C0048Al1.a;
                KX2.d(C0048Al1.g, null, 0, new C8903yl1(null, this.P.getApplicationContext(), (String) obj), 3);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                Context context = this.P;
                if (context.getPackageManager().canRequestPackageInstalls()) {
                    C7892ui2 c7892ui2 = C7892ui2.a;
                    C7892ui2.e(context, context);
                }
                return C0589Fq2.a;
            case 15:
                try {
                    this.P.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) obj)).addFlags(1).addFlags(268435456));
                } catch (Throwable unused) {
                }
                return C0589Fq2.a;
            default:
                Context context2 = this.P;
                String h = AbstractC8320wQ2.h(context2, R.string.shell_lic_ref_share_message, (String) obj);
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", h);
                try {
                    context2.startActivity(Intent.createChooser(intent, AbstractC8320wQ2.h(context2, R.string.shell_lic_ref_share_title, new Object[0])).addFlags(268435456));
                } catch (Throwable unused2) {
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q7(Context context, int i) {
        super(1);
        this.O = i;
        this.P = context;
    }
}
