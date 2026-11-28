package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: xZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8606xZ2 {
    public static C1854Rv0 a;

    public static C7765uD a(String str) {
        C4808iN1 c4808iN1;
        ArrayList arrayList;
        C4808iN1 c4808iN12;
        Iterator it;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("profile")) {
                return null;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("profile");
            if (optJSONObject == null) {
                optJSONObject = new JSONObject();
            }
            int optInt = optJSONObject.optInt("rating", 200);
            int i = optInt >= 100 ? optInt : 100;
            int i2 = 0;
            int optInt2 = optJSONObject.optInt("games", 0);
            int i3 = optInt2 < 0 ? 0 : optInt2;
            boolean optBoolean = optJSONObject.optBoolean("auto", true);
            List list = F40.k;
            C5770mE c5770mE = new C5770mE(i, i3, optBoolean, PO2.a(optJSONObject.optInt("manualElo", 200)), optJSONObject.optBoolean("coach", false), SK.t0(d(optJSONObject.optJSONArray("steps"))), SK.t0(d(optJSONObject.optJSONArray("puzzles"))), optJSONObject.optString("lessonStep", ""));
            JSONObject optJSONObject2 = jSONObject.optJSONObject("current");
            if (optJSONObject2 != null) {
                String optString = optJSONObject2.optString("fen", "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1");
                c4808iN1 = new C4808iN1(AbstractC2396Xa2.p(optString) ? "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1" : optString, d(optJSONObject2.optJSONArray("moves")), BU2.l(optJSONObject2.optInt("userColour", 0), 0, 1), PO2.a(optJSONObject2.optInt("herElo", 200)), optJSONObject2.optInt("resignedBy", -1), optJSONObject2.optLong("startedAt", 0L), optJSONObject2.optInt("sinceComment", 0));
            } else {
                c4808iN1 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("finished");
            if (optJSONArray != null) {
                int length = optJSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject optJSONObject3 = optJSONArray.optJSONObject(i4);
                    if (optJSONObject3 != null) {
                        long optLong = optJSONObject3.optLong("id");
                        String optString2 = optJSONObject3.optString("pgn");
                        List d = d(optJSONObject3.optJSONArray("moves"));
                        String optString3 = optJSONObject3.optString("fen", "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1");
                        arrayList2.add(new C5863mb0(optLong, optString2, d, AbstractC2396Xa2.p(optString3) ? "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1" : optString3, optJSONObject3.optString("result"), optJSONObject3.optString("status"), optJSONObject3.optLong("endedAt"), optJSONObject3.optInt("userColour"), optJSONObject3.optInt("herElo"), optJSONObject3.optInt("ratingBefore"), optJSONObject3.optInt("ratingAfter")));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Long.valueOf(((C5863mb0) it2.next()).a));
            }
            Long l = (Long) SK.U(arrayList3);
            ArrayList c = AbstractC6966r03.c(Math.max(1L, (l != null ? l.longValue() : 0L) + 1), arrayList3);
            ArrayList arrayList4 = new ArrayList(UK.t(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                int i5 = i2 + 1;
                if (i2 < 0) {
                    TK.s();
                    throw null;
                }
                C5863mb0 c5863mb0 = (C5863mb0) next;
                if (c5863mb0.a != ((Number) c.get(i2)).longValue()) {
                    arrayList = c;
                    c4808iN12 = c4808iN1;
                    it = it3;
                    c5863mb0 = new C5863mb0(((Number) c.get(i2)).longValue(), c5863mb0.b, c5863mb0.c, c5863mb0.d, c5863mb0.e, c5863mb0.f, c5863mb0.g, c5863mb0.h, c5863mb0.i, c5863mb0.j, c5863mb0.k);
                } else {
                    arrayList = c;
                    c4808iN12 = c4808iN1;
                    it = it3;
                }
                arrayList4.add(c5863mb0);
                c = arrayList;
                i2 = i5;
                c4808iN1 = c4808iN12;
                it3 = it;
            }
            return new C7765uD(c5770mE, c4808iN1, SK.m0(50, arrayList4));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(C7765uD c7765uD) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        JSONObject jSONObject2 = new JSONObject();
        C5770mE c5770mE = c7765uD.a;
        jSONObject2.put("rating", c5770mE.a);
        jSONObject2.put("games", c5770mE.b);
        jSONObject2.put("auto", c5770mE.c);
        jSONObject2.put("manualElo", c5770mE.d);
        jSONObject2.put("coach", c5770mE.e);
        jSONObject2.put("steps", new JSONArray((Collection) SK.j0(c5770mE.f)));
        jSONObject2.put("puzzles", new JSONArray((Collection) SK.j0(c5770mE.g)));
        jSONObject2.put("lessonStep", c5770mE.h);
        jSONObject.put("profile", jSONObject2);
        C4808iN1 c4808iN1 = c7765uD.b;
        if (c4808iN1 != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("fen", c4808iN1.a);
            jSONObject3.put("moves", new JSONArray((Collection) c4808iN1.b));
            jSONObject3.put("userColour", c4808iN1.c);
            jSONObject3.put("herElo", c4808iN1.d);
            jSONObject3.put("resignedBy", c4808iN1.e);
            jSONObject3.put("startedAt", c4808iN1.f);
            jSONObject3.put("sinceComment", c4808iN1.g);
            jSONObject.put("current", jSONObject3);
        }
        JSONArray jSONArray = new JSONArray();
        for (C5863mb0 c5863mb0 : SK.m0(50, c7765uD.c)) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("id", c5863mb0.a);
            jSONObject4.put("pgn", c5863mb0.b);
            jSONObject4.put("moves", new JSONArray((Collection) c5863mb0.c));
            jSONObject4.put("fen", c5863mb0.d);
            jSONObject4.put("result", c5863mb0.e);
            jSONObject4.put("status", c5863mb0.f);
            jSONObject4.put("endedAt", c5863mb0.g);
            jSONObject4.put("userColour", c5863mb0.h);
            jSONObject4.put("herElo", c5863mb0.i);
            jSONObject4.put("ratingBefore", c5863mb0.j);
            jSONObject4.put("ratingAfter", c5863mb0.k);
            jSONArray.put(jSONObject4);
        }
        jSONObject.put("finished", jSONArray);
        return jSONObject.toString();
    }

    public static final boolean c(int i, int i2) {
        return i == i2;
    }

    public static List d(JSONArray jSONArray) {
        if (jSONArray == null) {
            return H30.N;
        }
        C9204zy0 v = BU2.v(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        C8954yy0 it = v.iterator();
        while (it.P) {
            String optString = jSONArray.optString(it.a());
            if (!(!AbstractC2396Xa2.p(optString))) {
                optString = null;
            }
            if (optString != null) {
                arrayList.add(optString);
            }
        }
        return arrayList;
    }
}
