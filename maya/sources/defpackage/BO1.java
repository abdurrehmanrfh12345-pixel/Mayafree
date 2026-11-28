package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.scheduled.TaskAlarmReceiver;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class BO1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ DO1 S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BO1(String str, DO1 do1, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = do1;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((BO1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new BO1(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String f;
        LX2.c(obj);
        String str = this.R;
        int hashCode = str.hashCode();
        DO1 do1 = this.S;
        if (hashCode != -240536613) {
            JSONObject jSONObject = this.T;
            if (hashCode != 1677812269) {
                if (hashCode == 2141703740 && str.equals("cancel_scheduled_task")) {
                    C9061zO1 c9061zO1 = (C9061zO1) do1.d;
                    List<C8811yO1> a = c9061zO1.a();
                    if (a.isEmpty()) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Koi kaam schedule hi nahi hai.", false);
                        if (AbstractC2396Xa2.p("nothing_to_do")) {
                            return s;
                        }
                        s.put("_reason", "nothing_to_do");
                        return s;
                    }
                    if (!jSONObject.optBoolean("all", false)) {
                        String x0 = AbstractC1564Pa2.x0(AbstractC8195vw.k("id", jSONObject), '#');
                        String k = AbstractC8195vw.k("words", jSONObject);
                        if (x0.length() > 0) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : a) {
                                C8811yO1 c8811yO1 = (C8811yO1) obj2;
                                if (TX2.b(String.valueOf(c8811yO1.a), x0) || AbstractC2396Xa2.m(String.valueOf(c8811yO1.a), x0, false)) {
                                    arrayList.add(obj2);
                                }
                            }
                            a = arrayList;
                        } else {
                            if (k.length() <= 0) {
                                JSONObject s2 = AbstractC8195vw.s("success", "message", "Kaunsa kaam hatana hai? id ya uske kuch shabd bhejo.", false);
                                if (AbstractC2396Xa2.p("needs_input")) {
                                    return s2;
                                }
                                s2.put("_reason", "needs_input");
                                return s2;
                            }
                            String h = AbstractC5749m82.h(AbstractC5749m82.e(k));
                            int length = h.length();
                            H30 h30 = H30.N;
                            if (length != 0) {
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj3 : a) {
                                    Map map = AbstractC5749m82.a;
                                    if (AbstractC1564Pa2.x(AbstractC5749m82.h(AbstractC5749m82.e(((C8811yO1) obj3).c)), h, false)) {
                                        arrayList2.add(obj3);
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    a = arrayList2;
                                } else {
                                    List d0 = AbstractC1564Pa2.d0(h, new char[]{' '}, 0, 6);
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Object obj4 : d0) {
                                        if (((String) obj4).length() >= 3) {
                                            arrayList3.add(obj4);
                                        }
                                    }
                                    if (!arrayList3.isEmpty()) {
                                        ArrayList arrayList4 = new ArrayList();
                                        for (Object obj5 : a) {
                                            Map map2 = AbstractC5749m82.a;
                                            String h2 = AbstractC5749m82.h(AbstractC5749m82.e(((C8811yO1) obj5).c));
                                            if (!arrayList3.isEmpty()) {
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    if (!AbstractC1564Pa2.x(h2, (String) it.next(), false)) {
                                                        break;
                                                    }
                                                }
                                            }
                                            arrayList4.add(obj5);
                                        }
                                        a = arrayList4;
                                    }
                                }
                            }
                            a = h30;
                        }
                    }
                    if (a.isEmpty()) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Aisa koi scheduled kaam nahi mila. list_scheduled_tasks se dekh lo.", false);
                        if (AbstractC2396Xa2.p("not_found")) {
                            return s3;
                        }
                        s3.put("_reason", "not_found");
                        return s3;
                    }
                    if (a.size() > 1 && !jSONObject.optBoolean("all", false)) {
                        JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ek se zyada mile: ", SK.R(a, "; ", null, null, new AO1(do1, System.currentTimeMillis(), ZoneId.systemDefault(), 0), 30), ". Boss se poochho kaunsa, phir id ke saath bulao."), false);
                        if (AbstractC2396Xa2.p("ambiguous")) {
                            return s4;
                        }
                        s4.put("_reason", "ambiguous");
                        return s4;
                    }
                    for (C8811yO1 c8811yO12 : a) {
                        c9061zO1.h(c8811yO12.a, C8307wN1.j0);
                        Context context = (Context) do1.c;
                        long j = c8811yO12.a;
                        try {
                            ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j % Reader.READ_DONE), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j), 201326592));
                        } catch (Throwable unused) {
                        }
                    }
                    File file = W5.a;
                    W5.c("TASK cancelled n=" + a.size());
                    if (a.size() == 1) {
                        String str2 = ((C8811yO1) a.get(0)).c;
                        if (AbstractC2396Xa2.p(str2)) {
                            str2 = "wake-up call";
                        }
                        f = "Hata diya: \"" + ((Object) str2) + "\". Ab ye nahi hoga.";
                    } else {
                        f = AbstractC8195vw.f(a.size(), " scheduled kaam hata diye.");
                    }
                    return AbstractC8195vw.s("success", "message", f, true);
                }
            } else if (str.equals("schedule_task")) {
                return DO1.d(do1, jSONObject);
            }
        } else if (str.equals("list_scheduled_tasks")) {
            do1.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            ZoneId systemDefault = ZoneId.systemDefault();
            List a2 = ((C9061zO1) do1.d).a();
            return a2.isEmpty() ? AbstractC8195vw.s("success", "message", "Koi kaam schedule nahi hai.", true) : AbstractC8195vw.s("success", "message", "Scheduled:\n".concat(SK.R(a2, "\n", null, null, new AO1(do1, currentTimeMillis, systemDefault, 1), 30)), true);
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }
}
